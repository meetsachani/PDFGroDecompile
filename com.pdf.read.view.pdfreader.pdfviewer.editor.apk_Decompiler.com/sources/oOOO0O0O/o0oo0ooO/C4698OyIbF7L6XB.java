package oOOO0O0O.o0Oo0OoO;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import com.google.android.exoplayer2.video.MediaCodecVideoDecoderException;
import com.google.android.exoplayer2.video.PlaceholderSurface;
import com.google.android.gms.common.Scopes;
import com.google.common.collect.ImmutableList;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O0O00.C2071OooOOOo;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.OooOo00;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0o0.C4304R7N8DF4OVS;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0OOo0o0.OooO00o;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0OOoo0O.C4477OooO0o0;
import oOOO0O0O.o0OOoo0O.C4478OooO0oO;
import oOOO0O0O.o0OOoo0O.C4479OooO0oo;
import oOOO0O0O.o0OOoo0O.OooO;
import oOOO0O0O.o0OOoo0O.OooO0O0;
import oOOO0O0O.o0OOoo0O.OooO0OO;
import oOOO0O0O.o0OOoo0O.OooOOOO;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4635OooOOoo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o0Oo0OoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C4698OyIbF7L6XB extends C4478OooO0oO {
    private static final int HEVC_MAX_INPUT_SIZE_THRESHOLD = 2097152;
    private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5f;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final String TAG = "MediaCodecVideoRenderer";
    private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private C4702cWbN6pumKk codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final Context context;
    private int currentHeight;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private final C4696OooOOO0 eventDispatcher;
    @Nullable
    private C4686OooO0OO frameMetadataListener;
    private final C4692OooOO0 frameReleaseHelper;
    private boolean haveReportedFirstFrameRenderedForCurrentSurface;
    private long initialPositionUs;
    private long joiningDeadlineMs;
    private long lastBufferPresentationTimeUs;
    private long lastRenderRealtimeUs;
    private final int maxDroppedFramesToNotify = 50;
    private boolean mayRenderFirstFrameAfterEnableIfNotStarted;
    public C4700SJowARcXwM o0000OO;
    @Nullable
    private PlaceholderSurface placeholderSurface;
    private boolean renderedFirstFrameAfterEnable;
    private boolean renderedFirstFrameAfterReset;
    @Nullable
    private C4697OooOOOO reportedVideoSize;
    private int scalingMode;
    @Nullable
    private Surface surface;
    private long totalVideoFrameProcessingOffsetUs;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    private int videoFrameProcessingOffsetCount;

    public C4698OyIbF7L6XB(Context context2, OooO0O0 oooO0O0, C4479OooO0oo oooO0oo, long j, boolean z, Handler handler, OooOo00 oooOo00) {
        super(2, oooO0O0, oooO0oo, z, 30.0f);
        this.allowedJoiningTimeMs = j;
        Context applicationContext = context2.getApplicationContext();
        this.context = applicationContext;
        this.frameReleaseHelper = new C4692OooOO0(applicationContext);
        this.eventDispatcher = new C4696OooOOO0(handler, oooOo00);
        this.deviceNeedsNoPostProcessWorkaround = "NVIDIA".equals(C4650Oooo0o0.eyd3OXAZgV);
        this.joiningDeadlineMs = C.TIME_UNSET;
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.scalingMode = 1;
        this.tunnelingAudioSessionId = 0;
        this.reportedVideoSize = null;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0070, code lost:
        if (r10.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H265) == false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0023, code lost:
        r12 = ((java.lang.Integer) r12.first).intValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int o000000(oOOO0O0O.o0OOoo0O.C4477OooO0o0 r11, oOOO0O0O.o0OOo0O.Oooo000 r12) {
        /*
            r0 = 3
            r1 = 4
            java.lang.String r2 = "video/hevc"
            java.lang.String r3 = "video/avc"
            r4 = 2
            r5 = 1
            int r6 = r12.o000
            r7 = -1
            if (r6 == r7) goto L_0x00d8
            int r8 = r12.o000O000
            if (r8 != r7) goto L_0x0013
            goto L_0x00d8
        L_0x0013:
            java.lang.String r9 = "video/dolby-vision"
            java.lang.String r10 = r12.o0000oO0
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x0036
            android.util.Pair r12 = oOOO0O0O.o0OOoo0O.OooOOOO.DxDJysLV5r(r12)
            if (r12 == 0) goto L_0x0035
            java.lang.Object r12 = r12.first
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r9 = 512(0x200, float:7.175E-43)
            if (r12 == r9) goto L_0x0033
            if (r12 == r5) goto L_0x0033
            if (r12 != r4) goto L_0x0035
        L_0x0033:
            r10 = r3
            goto L_0x0036
        L_0x0035:
            r10 = r2
        L_0x0036:
            r10.getClass()
            int r12 = r10.hashCode()
            switch(r12) {
                case -1664118616: goto L_0x007e;
                case -1662735862: goto L_0x0073;
                case -1662541442: goto L_0x006c;
                case 1187890754: goto L_0x0061;
                case 1331836730: goto L_0x0058;
                case 1599127256: goto L_0x004d;
                case 1599127257: goto L_0x0042;
                default: goto L_0x0040;
            }
        L_0x0040:
            r4 = r7
            goto L_0x0088
        L_0x0042:
            java.lang.String r12 = "video/x-vnd.on2.vp9"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L_0x004b
            goto L_0x0040
        L_0x004b:
            r4 = 6
            goto L_0x0088
        L_0x004d:
            java.lang.String r12 = "video/x-vnd.on2.vp8"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L_0x0056
            goto L_0x0040
        L_0x0056:
            r4 = 5
            goto L_0x0088
        L_0x0058:
            boolean r12 = r10.equals(r3)
            if (r12 != 0) goto L_0x005f
            goto L_0x0040
        L_0x005f:
            r4 = r1
            goto L_0x0088
        L_0x0061:
            java.lang.String r12 = "video/mp4v-es"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L_0x006a
            goto L_0x0040
        L_0x006a:
            r4 = r0
            goto L_0x0088
        L_0x006c:
            boolean r12 = r10.equals(r2)
            if (r12 != 0) goto L_0x0088
            goto L_0x0040
        L_0x0073:
            java.lang.String r12 = "video/av01"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L_0x007c
            goto L_0x0040
        L_0x007c:
            r4 = r5
            goto L_0x0088
        L_0x007e:
            java.lang.String r12 = "video/3gpp"
            boolean r12 = r10.equals(r12)
            if (r12 != 0) goto L_0x0087
            goto L_0x0040
        L_0x0087:
            r4 = 0
        L_0x0088:
            switch(r4) {
                case 0: goto L_0x00d4;
                case 1: goto L_0x00d4;
                case 2: goto L_0x00ca;
                case 3: goto L_0x00d4;
                case 4: goto L_0x0091;
                case 5: goto L_0x00d4;
                case 6: goto L_0x008c;
                default: goto L_0x008b;
            }
        L_0x008b:
            return r7
        L_0x008c:
            int r6 = r6 * r8
            int r6 = r6 * r0
            int r6 = r6 / 8
            return r6
        L_0x0091:
            java.lang.String r12 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            java.lang.String r0 = "BRAVIA 4K 2015"
            boolean r0 = r0.equals(r12)
            if (r0 != 0) goto L_0x00c9
            java.lang.String r0 = "Amazon"
            java.lang.String r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.eyd3OXAZgV
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x00ba
            java.lang.String r0 = "KFSOWI"
            boolean r0 = r0.equals(r12)
            if (r0 != 0) goto L_0x00c9
            java.lang.String r0 = "AFTS"
            boolean r12 = r0.equals(r12)
            if (r12 == 0) goto L_0x00ba
            boolean r11 = r11.R7N8DF4OVS
            if (r11 == 0) goto L_0x00ba
            goto L_0x00c9
        L_0x00ba:
            r11 = 16
            int r12 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.cWbN6pumKk(r6, r11)
            int r11 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.cWbN6pumKk(r8, r11)
            int r11 = r11 * r12
            int r11 = r11 * 768
            int r11 = r11 / r1
            return r11
        L_0x00c9:
            return r7
        L_0x00ca:
            int r6 = r6 * r8
            int r6 = r6 * r0
            int r6 = r6 / r1
            r11 = 2097152(0x200000, float:2.938736E-39)
            int r11 = java.lang.Math.max(r11, r6)
            return r11
        L_0x00d4:
            int r6 = r6 * r8
            int r6 = r6 * r0
            int r6 = r6 / r1
            return r6
        L_0x00d8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OoO.C4698OyIbF7L6XB.o000000(oOOO0O0O.o0OOoo0O.OooO0o0, oOOO0O0O.o0OOo0O.Oooo000):int");
    }

    public static ImmutableList o000000O(Context context2, C4479OooO0oo oooO0oo, Oooo000 oooo000, boolean z, boolean z2) {
        String str = oooo000.o0000oO0;
        if (str == null) {
            return ImmutableList.of();
        }
        ((C4430OooOo0) oooO0oo).getClass();
        List BsUTWEAMAI = OooOOOO.BsUTWEAMAI(str, z, z2);
        String Wja3o2vx62 = OooOOOO.Wja3o2vx62(oooo000);
        if (Wja3o2vx62 == null) {
            return ImmutableList.copyOf(BsUTWEAMAI);
        }
        List BsUTWEAMAI2 = OooOOOO.BsUTWEAMAI(Wja3o2vx62, z, z2);
        if (C4650Oooo0o0.HISPj7KHQ7 >= 26 && "video/dolby-vision".equals(oooo000.o0000oO0) && !BsUTWEAMAI2.isEmpty() && !C4699R7N8DF4OVS.HISPj7KHQ7(context2)) {
            return ImmutableList.copyOf(BsUTWEAMAI2);
        }
        o00O0O builder = ImmutableList.builder();
        builder.OooooOo(BsUTWEAMAI);
        builder.OooooOo(BsUTWEAMAI2);
        return builder.OoooooO();
    }

    public static int o000000o(C4477OooO0o0 oooO0o0, Oooo000 oooo000) {
        if (oooo000.o0000oOO == -1) {
            return o000000(oooO0o0, oooo000);
        }
        List list = oooo000.o0000oOo;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((byte[]) list.get(i2)).length;
        }
        return oooo000.o0000oOO + i;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:424:0x074f, code lost:
        if (r14.equals("A10-70L") == false) goto L_0x0123;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:505:0x08b7, code lost:
        if (r1.equals("JSN-L21") == false) goto L_0x08b9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean o000OOo(java.lang.String r17) {
        /*
            r0 = 26
            r2 = 27
            r3 = 28
            r4 = 7
            r5 = 6
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = -1
            r11 = 1
            java.lang.String r12 = "OMX.google"
            r13 = r17
            boolean r12 = r13.startsWith(r12)
            r13 = 0
            if (r12 == 0) goto L_0x001a
            return r13
        L_0x001a:
            java.lang.Class<oOOO0O0O.o0Oo0OoO.OyIbF7L6XB> r12 = oOOO0O0O.o0Oo0OoO.C4698OyIbF7L6XB.class
            monitor-enter(r12)
            boolean r14 = evaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch:{ all -> 0x08be }
            if (r14 != 0) goto L_0x08c0
            int r14 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7     // Catch:{ all -> 0x08be }
            if (r14 > r3) goto L_0x0092
            java.lang.String r15 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62     // Catch:{ all -> 0x08be }
            r15.getClass()     // Catch:{ all -> 0x08be }
            int r16 = r15.hashCode()
            switch(r16) {
                case -1339091551: goto L_0x0081;
                case -1220081023: goto L_0x0076;
                case -1220066608: goto L_0x006b;
                case -1012436106: goto L_0x0060;
                case -760312546: goto L_0x0055;
                case -64886864: goto L_0x004a;
                case 3415681: goto L_0x003f;
                case 825323514: goto L_0x0034;
                default: goto L_0x0031;
            }
        L_0x0031:
            r1 = r10
            goto L_0x008b
        L_0x0034:
            java.lang.String r1 = "machuca"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x003d
            goto L_0x0031
        L_0x003d:
            r1 = r4
            goto L_0x008b
        L_0x003f:
            java.lang.String r1 = "once"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x0048
            goto L_0x0031
        L_0x0048:
            r1 = r5
            goto L_0x008b
        L_0x004a:
            java.lang.String r1 = "magnolia"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x0053
            goto L_0x0031
        L_0x0053:
            r1 = r6
            goto L_0x008b
        L_0x0055:
            java.lang.String r1 = "aquaman"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x005e
            goto L_0x0031
        L_0x005e:
            r1 = r7
            goto L_0x008b
        L_0x0060:
            java.lang.String r1 = "oneday"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x0069
            goto L_0x0031
        L_0x0069:
            r1 = r8
            goto L_0x008b
        L_0x006b:
            java.lang.String r1 = "dangalUHD"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x0074
            goto L_0x0031
        L_0x0074:
            r1 = r9
            goto L_0x008b
        L_0x0076:
            java.lang.String r1 = "dangalFHD"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x007f
            goto L_0x0031
        L_0x007f:
            r1 = r11
            goto L_0x008b
        L_0x0081:
            java.lang.String r1 = "dangal"
            boolean r1 = r15.equals(r1)
            if (r1 != 0) goto L_0x008a
            goto L_0x0031
        L_0x008a:
            r1 = r13
        L_0x008b:
            switch(r1) {
                case 0: goto L_0x008f;
                case 1: goto L_0x008f;
                case 2: goto L_0x008f;
                case 3: goto L_0x008f;
                case 4: goto L_0x008f;
                case 5: goto L_0x008f;
                case 6: goto L_0x008f;
                case 7: goto L_0x008f;
                default: goto L_0x008e;
            }
        L_0x008e:
            goto L_0x0092
        L_0x008f:
            r13 = r11
            goto L_0x08b9
        L_0x0092:
            if (r14 > r2) goto L_0x009f
            java.lang.String r1 = "HWEML"
            java.lang.String r15 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62     // Catch:{ all -> 0x08be }
            boolean r1 = r1.equals(r15)     // Catch:{ all -> 0x08be }
            if (r1 == 0) goto L_0x009f
            goto L_0x008f
        L_0x009f:
            java.lang.String r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r     // Catch:{ all -> 0x08be }
            r1.getClass()     // Catch:{ all -> 0x08be }
            int r15 = r1.hashCode()
            switch(r15) {
                case -349662828: goto L_0x0108;
                case -321033677: goto L_0x00fd;
                case 2006354: goto L_0x00f2;
                case 2006367: goto L_0x00e7;
                case 2006371: goto L_0x00dc;
                case 1785421873: goto L_0x00d1;
                case 1785421876: goto L_0x00c6;
                case 1798172390: goto L_0x00bb;
                case 2119412532: goto L_0x00ae;
                default: goto L_0x00ab;
            }
        L_0x00ab:
            r15 = r10
            goto L_0x0112
        L_0x00ae:
            java.lang.String r15 = "AFTEUFF014"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x00b7
            goto L_0x00ab
        L_0x00b7:
            r15 = 8
            goto L_0x0112
        L_0x00bb:
            java.lang.String r15 = "AFTSO001"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x00c4
            goto L_0x00ab
        L_0x00c4:
            r15 = r4
            goto L_0x0112
        L_0x00c6:
            java.lang.String r15 = "AFTEU014"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x00cf
            goto L_0x00ab
        L_0x00cf:
            r15 = r5
            goto L_0x0112
        L_0x00d1:
            java.lang.String r15 = "AFTEU011"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x00da
            goto L_0x00ab
        L_0x00da:
            r15 = r6
            goto L_0x0112
        L_0x00dc:
            java.lang.String r15 = "AFTR"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x00e5
            goto L_0x00ab
        L_0x00e5:
            r15 = r7
            goto L_0x0112
        L_0x00e7:
            java.lang.String r15 = "AFTN"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x00f0
            goto L_0x00ab
        L_0x00f0:
            r15 = r8
            goto L_0x0112
        L_0x00f2:
            java.lang.String r15 = "AFTA"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x00fb
            goto L_0x00ab
        L_0x00fb:
            r15 = r9
            goto L_0x0112
        L_0x00fd:
            java.lang.String r15 = "AFTKMST12"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x0106
            goto L_0x00ab
        L_0x0106:
            r15 = r11
            goto L_0x0112
        L_0x0108:
            java.lang.String r15 = "AFTJMST12"
            boolean r15 = r1.equals(r15)
            if (r15 != 0) goto L_0x0111
            goto L_0x00ab
        L_0x0111:
            r15 = r13
        L_0x0112:
            switch(r15) {
                case 0: goto L_0x008f;
                case 1: goto L_0x008f;
                case 2: goto L_0x008f;
                case 3: goto L_0x008f;
                case 4: goto L_0x008f;
                case 5: goto L_0x008f;
                case 6: goto L_0x008f;
                case 7: goto L_0x008f;
                case 8: goto L_0x008f;
                default: goto L_0x0115;
            }
        L_0x0115:
            if (r14 > r0) goto L_0x08b9
            java.lang.String r14 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62     // Catch:{ all -> 0x08be }
            r14.getClass()     // Catch:{ all -> 0x08be }
            int r15 = r14.hashCode()
            switch(r15) {
                case -2144781245: goto L_0x08a3;
                case -2144781185: goto L_0x0897;
                case -2144781160: goto L_0x088b;
                case -2097309513: goto L_0x087f;
                case -2022874474: goto L_0x0873;
                case -1978993182: goto L_0x0867;
                case -1978990237: goto L_0x085b;
                case -1936688988: goto L_0x084f;
                case -1936688066: goto L_0x0841;
                case -1936688065: goto L_0x0833;
                case -1931988508: goto L_0x0825;
                case -1885099851: goto L_0x0817;
                case -1696512866: goto L_0x0809;
                case -1680025915: goto L_0x07fb;
                case -1615810839: goto L_0x07ed;
                case -1600724499: goto L_0x07df;
                case -1554255044: goto L_0x07d1;
                case -1481772737: goto L_0x07c3;
                case -1481772730: goto L_0x07b5;
                case -1481772729: goto L_0x07a7;
                case -1320080169: goto L_0x0799;
                case -1217592143: goto L_0x078b;
                case -1180384755: goto L_0x077d;
                case -1139198265: goto L_0x076f;
                case -1052835013: goto L_0x0761;
                case -993250464: goto L_0x0753;
                case -993250458: goto L_0x0749;
                case -965403638: goto L_0x073c;
                case -958336948: goto L_0x072f;
                case -879245230: goto L_0x0721;
                case -842500323: goto L_0x0713;
                case -821392978: goto L_0x0705;
                case -797483286: goto L_0x06f7;
                case -794946968: goto L_0x06e9;
                case -788334647: goto L_0x06db;
                case -782144577: goto L_0x06cd;
                case -575125681: goto L_0x06bf;
                case -521118391: goto L_0x06b1;
                case -430914369: goto L_0x06a3;
                case -290434366: goto L_0x0695;
                case -282781963: goto L_0x0687;
                case -277133239: goto L_0x0679;
                case -173639913: goto L_0x066b;
                case -56598463: goto L_0x065d;
                case 2126: goto L_0x064f;
                case 2564: goto L_0x0641;
                case 2715: goto L_0x0633;
                case 2719: goto L_0x0625;
                case 3091: goto L_0x0617;
                case 3483: goto L_0x0609;
                case 73405: goto L_0x05fb;
                case 75537: goto L_0x05ed;
                case 75739: goto L_0x05df;
                case 76779: goto L_0x05d1;
                case 78669: goto L_0x05c3;
                case 79305: goto L_0x05b5;
                case 80618: goto L_0x05a7;
                case 88274: goto L_0x0599;
                case 98846: goto L_0x058b;
                case 98848: goto L_0x057d;
                case 99329: goto L_0x056f;
                case 101481: goto L_0x0561;
                case 1513190: goto L_0x0553;
                case 1514184: goto L_0x0545;
                case 1514185: goto L_0x0537;
                case 2133089: goto L_0x0529;
                case 2133091: goto L_0x051b;
                case 2133120: goto L_0x050d;
                case 2133151: goto L_0x04ff;
                case 2133182: goto L_0x04f1;
                case 2133184: goto L_0x04e3;
                case 2436959: goto L_0x04d5;
                case 2463773: goto L_0x04c7;
                case 2464648: goto L_0x04b9;
                case 2689555: goto L_0x04ab;
                case 3154429: goto L_0x049d;
                case 3284551: goto L_0x048f;
                case 3351335: goto L_0x0481;
                case 3386211: goto L_0x0473;
                case 41325051: goto L_0x0465;
                case 51349633: goto L_0x0457;
                case 51350594: goto L_0x0449;
                case 55178625: goto L_0x043b;
                case 61542055: goto L_0x042d;
                case 65355429: goto L_0x041f;
                case 66214468: goto L_0x0411;
                case 66214470: goto L_0x0403;
                case 66214473: goto L_0x03f5;
                case 66215429: goto L_0x03e7;
                case 66215431: goto L_0x03d9;
                case 66215433: goto L_0x03cb;
                case 66216390: goto L_0x03bd;
                case 76402249: goto L_0x03af;
                case 76404105: goto L_0x03a1;
                case 76404911: goto L_0x0393;
                case 80963634: goto L_0x0385;
                case 82882791: goto L_0x0377;
                case 98715550: goto L_0x0369;
                case 101370885: goto L_0x035b;
                case 102844228: goto L_0x034d;
                case 165221241: goto L_0x033f;
                case 182191441: goto L_0x0331;
                case 245388979: goto L_0x0323;
                case 287431619: goto L_0x0315;
                case 307593612: goto L_0x0307;
                case 308517133: goto L_0x02f9;
                case 316215098: goto L_0x02eb;
                case 316215116: goto L_0x02dd;
                case 316246811: goto L_0x02cf;
                case 316246818: goto L_0x02c1;
                case 407160593: goto L_0x02b3;
                case 507412548: goto L_0x02a5;
                case 793982701: goto L_0x0297;
                case 794038622: goto L_0x0289;
                case 794040393: goto L_0x027b;
                case 835649806: goto L_0x026d;
                case 917340916: goto L_0x025f;
                case 958008161: goto L_0x0251;
                case 1060579533: goto L_0x0243;
                case 1150207623: goto L_0x0235;
                case 1176899427: goto L_0x0227;
                case 1280332038: goto L_0x0219;
                case 1306947716: goto L_0x020b;
                case 1349174697: goto L_0x01fd;
                case 1522194893: goto L_0x01ef;
                case 1691543273: goto L_0x01e1;
                case 1691544261: goto L_0x01d3;
                case 1709443163: goto L_0x01c5;
                case 1865889110: goto L_0x01b7;
                case 1906253259: goto L_0x01a9;
                case 1977196784: goto L_0x019b;
                case 2006372676: goto L_0x018e;
                case 2019281702: goto L_0x0181;
                case 2029784656: goto L_0x0174;
                case 2030379515: goto L_0x0167;
                case 2033393791: goto L_0x015a;
                case 2047190025: goto L_0x014d;
                case 2047252157: goto L_0x0140;
                case 2048319463: goto L_0x0133;
                case 2048855701: goto L_0x0126;
                default: goto L_0x0123;
            }
        L_0x0123:
            r0 = r10
            goto L_0x08ae
        L_0x0126:
            java.lang.String r0 = "HWWAS-H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x012f
            goto L_0x0123
        L_0x012f:
            r0 = 139(0x8b, float:1.95E-43)
            goto L_0x08ae
        L_0x0133:
            java.lang.String r0 = "HWVNS-H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x013c
            goto L_0x0123
        L_0x013c:
            r0 = 138(0x8a, float:1.93E-43)
            goto L_0x08ae
        L_0x0140:
            java.lang.String r0 = "ELUGA_Prim"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0149
            goto L_0x0123
        L_0x0149:
            r0 = 137(0x89, float:1.92E-43)
            goto L_0x08ae
        L_0x014d:
            java.lang.String r0 = "ELUGA_Note"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0156
            goto L_0x0123
        L_0x0156:
            r0 = 136(0x88, float:1.9E-43)
            goto L_0x08ae
        L_0x015a:
            java.lang.String r0 = "ASUS_X00AD_2"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0163
            goto L_0x0123
        L_0x0163:
            r0 = 135(0x87, float:1.89E-43)
            goto L_0x08ae
        L_0x0167:
            java.lang.String r0 = "HWCAM-H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0170
            goto L_0x0123
        L_0x0170:
            r0 = 134(0x86, float:1.88E-43)
            goto L_0x08ae
        L_0x0174:
            java.lang.String r0 = "HWBLN-H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x017d
            goto L_0x0123
        L_0x017d:
            r0 = 133(0x85, float:1.86E-43)
            goto L_0x08ae
        L_0x0181:
            java.lang.String r0 = "DM-01K"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x018a
            goto L_0x0123
        L_0x018a:
            r0 = 132(0x84, float:1.85E-43)
            goto L_0x08ae
        L_0x018e:
            java.lang.String r0 = "BRAVIA_ATV3_4K"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0197
            goto L_0x0123
        L_0x0197:
            r0 = 131(0x83, float:1.84E-43)
            goto L_0x08ae
        L_0x019b:
            java.lang.String r0 = "Infinix-X572"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x01a5
            goto L_0x0123
        L_0x01a5:
            r0 = 130(0x82, float:1.82E-43)
            goto L_0x08ae
        L_0x01a9:
            java.lang.String r0 = "PB2-670M"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x01b3
            goto L_0x0123
        L_0x01b3:
            r0 = 129(0x81, float:1.81E-43)
            goto L_0x08ae
        L_0x01b7:
            java.lang.String r0 = "santoni"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x01c1
            goto L_0x0123
        L_0x01c1:
            r0 = 128(0x80, float:1.794E-43)
            goto L_0x08ae
        L_0x01c5:
            java.lang.String r0 = "iball8735_9806"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x01cf
            goto L_0x0123
        L_0x01cf:
            r0 = 127(0x7f, float:1.78E-43)
            goto L_0x08ae
        L_0x01d3:
            java.lang.String r0 = "CPH1715"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x01dd
            goto L_0x0123
        L_0x01dd:
            r0 = 126(0x7e, float:1.77E-43)
            goto L_0x08ae
        L_0x01e1:
            java.lang.String r0 = "CPH1609"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x01eb
            goto L_0x0123
        L_0x01eb:
            r0 = 125(0x7d, float:1.75E-43)
            goto L_0x08ae
        L_0x01ef:
            java.lang.String r0 = "woods_f"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x01f9
            goto L_0x0123
        L_0x01f9:
            r0 = 124(0x7c, float:1.74E-43)
            goto L_0x08ae
        L_0x01fd:
            java.lang.String r0 = "htc_e56ml_dtul"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0207
            goto L_0x0123
        L_0x0207:
            r0 = 123(0x7b, float:1.72E-43)
            goto L_0x08ae
        L_0x020b:
            java.lang.String r0 = "EverStar_S"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0215
            goto L_0x0123
        L_0x0215:
            r0 = 122(0x7a, float:1.71E-43)
            goto L_0x08ae
        L_0x0219:
            java.lang.String r0 = "hwALE-H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0223
            goto L_0x0123
        L_0x0223:
            r0 = 121(0x79, float:1.7E-43)
            goto L_0x08ae
        L_0x0227:
            java.lang.String r0 = "itel_S41"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0231
            goto L_0x0123
        L_0x0231:
            r0 = 120(0x78, float:1.68E-43)
            goto L_0x08ae
        L_0x0235:
            java.lang.String r0 = "LS-5017"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x023f
            goto L_0x0123
        L_0x023f:
            r0 = 119(0x77, float:1.67E-43)
            goto L_0x08ae
        L_0x0243:
            java.lang.String r0 = "panell_d"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x024d
            goto L_0x0123
        L_0x024d:
            r0 = 118(0x76, float:1.65E-43)
            goto L_0x08ae
        L_0x0251:
            java.lang.String r0 = "j2xlteins"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x025b
            goto L_0x0123
        L_0x025b:
            r0 = 117(0x75, float:1.64E-43)
            goto L_0x08ae
        L_0x025f:
            java.lang.String r0 = "A7000plus"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0269
            goto L_0x0123
        L_0x0269:
            r0 = 116(0x74, float:1.63E-43)
            goto L_0x08ae
        L_0x026d:
            java.lang.String r0 = "manning"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0277
            goto L_0x0123
        L_0x0277:
            r0 = 115(0x73, float:1.61E-43)
            goto L_0x08ae
        L_0x027b:
            java.lang.String r0 = "GIONEE_WBL7519"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0285
            goto L_0x0123
        L_0x0285:
            r0 = 114(0x72, float:1.6E-43)
            goto L_0x08ae
        L_0x0289:
            java.lang.String r0 = "GIONEE_WBL7365"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0293
            goto L_0x0123
        L_0x0293:
            r0 = 113(0x71, float:1.58E-43)
            goto L_0x08ae
        L_0x0297:
            java.lang.String r0 = "GIONEE_WBL5708"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02a1
            goto L_0x0123
        L_0x02a1:
            r0 = 112(0x70, float:1.57E-43)
            goto L_0x08ae
        L_0x02a5:
            java.lang.String r0 = "QM16XE_U"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02af
            goto L_0x0123
        L_0x02af:
            r0 = 111(0x6f, float:1.56E-43)
            goto L_0x08ae
        L_0x02b3:
            java.lang.String r0 = "Pixi5-10_4G"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02bd
            goto L_0x0123
        L_0x02bd:
            r0 = 110(0x6e, float:1.54E-43)
            goto L_0x08ae
        L_0x02c1:
            java.lang.String r0 = "TB3-850M"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02cb
            goto L_0x0123
        L_0x02cb:
            r0 = 109(0x6d, float:1.53E-43)
            goto L_0x08ae
        L_0x02cf:
            java.lang.String r0 = "TB3-850F"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02d9
            goto L_0x0123
        L_0x02d9:
            r0 = 108(0x6c, float:1.51E-43)
            goto L_0x08ae
        L_0x02dd:
            java.lang.String r0 = "TB3-730X"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02e7
            goto L_0x0123
        L_0x02e7:
            r0 = 107(0x6b, float:1.5E-43)
            goto L_0x08ae
        L_0x02eb:
            java.lang.String r0 = "TB3-730F"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x02f5
            goto L_0x0123
        L_0x02f5:
            r0 = 106(0x6a, float:1.49E-43)
            goto L_0x08ae
        L_0x02f9:
            java.lang.String r0 = "A7020a48"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0303
            goto L_0x0123
        L_0x0303:
            r0 = 105(0x69, float:1.47E-43)
            goto L_0x08ae
        L_0x0307:
            java.lang.String r0 = "A7010a48"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0311
            goto L_0x0123
        L_0x0311:
            r0 = 104(0x68, float:1.46E-43)
            goto L_0x08ae
        L_0x0315:
            java.lang.String r0 = "griffin"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x031f
            goto L_0x0123
        L_0x031f:
            r0 = 103(0x67, float:1.44E-43)
            goto L_0x08ae
        L_0x0323:
            java.lang.String r0 = "marino_f"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x032d
            goto L_0x0123
        L_0x032d:
            r0 = 102(0x66, float:1.43E-43)
            goto L_0x08ae
        L_0x0331:
            java.lang.String r0 = "CPY83_I00"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x033b
            goto L_0x0123
        L_0x033b:
            r0 = 101(0x65, float:1.42E-43)
            goto L_0x08ae
        L_0x033f:
            java.lang.String r0 = "A2016a40"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0349
            goto L_0x0123
        L_0x0349:
            r0 = 100
            goto L_0x08ae
        L_0x034d:
            java.lang.String r0 = "le_x6"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0357
            goto L_0x0123
        L_0x0357:
            r0 = 99
            goto L_0x08ae
        L_0x035b:
            java.lang.String r0 = "l5460"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0365
            goto L_0x0123
        L_0x0365:
            r0 = 98
            goto L_0x08ae
        L_0x0369:
            java.lang.String r0 = "i9031"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0373
            goto L_0x0123
        L_0x0373:
            r0 = 97
            goto L_0x08ae
        L_0x0377:
            java.lang.String r0 = "X3_HK"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0381
            goto L_0x0123
        L_0x0381:
            r0 = 96
            goto L_0x08ae
        L_0x0385:
            java.lang.String r0 = "V23GB"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x038f
            goto L_0x0123
        L_0x038f:
            r0 = 95
            goto L_0x08ae
        L_0x0393:
            java.lang.String r0 = "Q4310"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x039d
            goto L_0x0123
        L_0x039d:
            r0 = 94
            goto L_0x08ae
        L_0x03a1:
            java.lang.String r0 = "Q4260"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x03ab
            goto L_0x0123
        L_0x03ab:
            r0 = 93
            goto L_0x08ae
        L_0x03af:
            java.lang.String r0 = "PRO7S"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x03b9
            goto L_0x0123
        L_0x03b9:
            r0 = 92
            goto L_0x08ae
        L_0x03bd:
            java.lang.String r0 = "F3311"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x03c7
            goto L_0x0123
        L_0x03c7:
            r0 = 91
            goto L_0x08ae
        L_0x03cb:
            java.lang.String r0 = "F3215"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x03d5
            goto L_0x0123
        L_0x03d5:
            r0 = 90
            goto L_0x08ae
        L_0x03d9:
            java.lang.String r0 = "F3213"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x03e3
            goto L_0x0123
        L_0x03e3:
            r0 = 89
            goto L_0x08ae
        L_0x03e7:
            java.lang.String r0 = "F3211"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x03f1
            goto L_0x0123
        L_0x03f1:
            r0 = 88
            goto L_0x08ae
        L_0x03f5:
            java.lang.String r0 = "F3116"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x03ff
            goto L_0x0123
        L_0x03ff:
            r0 = 87
            goto L_0x08ae
        L_0x0403:
            java.lang.String r0 = "F3113"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x040d
            goto L_0x0123
        L_0x040d:
            r0 = 86
            goto L_0x08ae
        L_0x0411:
            java.lang.String r0 = "F3111"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x041b
            goto L_0x0123
        L_0x041b:
            r0 = 85
            goto L_0x08ae
        L_0x041f:
            java.lang.String r0 = "E5643"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0429
            goto L_0x0123
        L_0x0429:
            r0 = 84
            goto L_0x08ae
        L_0x042d:
            java.lang.String r0 = "A1601"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0437
            goto L_0x0123
        L_0x0437:
            r0 = 83
            goto L_0x08ae
        L_0x043b:
            java.lang.String r0 = "Aura_Note_2"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0445
            goto L_0x0123
        L_0x0445:
            r0 = 82
            goto L_0x08ae
        L_0x0449:
            java.lang.String r0 = "602LV"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0453
            goto L_0x0123
        L_0x0453:
            r0 = 81
            goto L_0x08ae
        L_0x0457:
            java.lang.String r0 = "601LV"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0461
            goto L_0x0123
        L_0x0461:
            r0 = 80
            goto L_0x08ae
        L_0x0465:
            java.lang.String r0 = "MEIZU_M5"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x046f
            goto L_0x0123
        L_0x046f:
            r0 = 79
            goto L_0x08ae
        L_0x0473:
            java.lang.String r0 = "p212"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x047d
            goto L_0x0123
        L_0x047d:
            r0 = 78
            goto L_0x08ae
        L_0x0481:
            java.lang.String r0 = "mido"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x048b
            goto L_0x0123
        L_0x048b:
            r0 = 77
            goto L_0x08ae
        L_0x048f:
            java.lang.String r0 = "kate"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0499
            goto L_0x0123
        L_0x0499:
            r0 = 76
            goto L_0x08ae
        L_0x049d:
            java.lang.String r0 = "fugu"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x04a7
            goto L_0x0123
        L_0x04a7:
            r0 = 75
            goto L_0x08ae
        L_0x04ab:
            java.lang.String r0 = "XE2X"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x04b5
            goto L_0x0123
        L_0x04b5:
            r0 = 74
            goto L_0x08ae
        L_0x04b9:
            java.lang.String r0 = "Q427"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x04c3
            goto L_0x0123
        L_0x04c3:
            r0 = 73
            goto L_0x08ae
        L_0x04c7:
            java.lang.String r0 = "Q350"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x04d1
            goto L_0x0123
        L_0x04d1:
            r0 = 72
            goto L_0x08ae
        L_0x04d5:
            java.lang.String r0 = "P681"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x04df
            goto L_0x0123
        L_0x04df:
            r0 = 71
            goto L_0x08ae
        L_0x04e3:
            java.lang.String r0 = "F04J"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x04ed
            goto L_0x0123
        L_0x04ed:
            r0 = 70
            goto L_0x08ae
        L_0x04f1:
            java.lang.String r0 = "F04H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x04fb
            goto L_0x0123
        L_0x04fb:
            r0 = 69
            goto L_0x08ae
        L_0x04ff:
            java.lang.String r0 = "F03H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0509
            goto L_0x0123
        L_0x0509:
            r0 = 68
            goto L_0x08ae
        L_0x050d:
            java.lang.String r0 = "F02H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0517
            goto L_0x0123
        L_0x0517:
            r0 = 67
            goto L_0x08ae
        L_0x051b:
            java.lang.String r0 = "F01J"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0525
            goto L_0x0123
        L_0x0525:
            r0 = 66
            goto L_0x08ae
        L_0x0529:
            java.lang.String r0 = "F01H"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0533
            goto L_0x0123
        L_0x0533:
            r0 = 65
            goto L_0x08ae
        L_0x0537:
            java.lang.String r0 = "1714"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0541
            goto L_0x0123
        L_0x0541:
            r0 = 64
            goto L_0x08ae
        L_0x0545:
            java.lang.String r0 = "1713"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x054f
            goto L_0x0123
        L_0x054f:
            r0 = 63
            goto L_0x08ae
        L_0x0553:
            java.lang.String r0 = "1601"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x055d
            goto L_0x0123
        L_0x055d:
            r0 = 62
            goto L_0x08ae
        L_0x0561:
            java.lang.String r0 = "flo"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x056b
            goto L_0x0123
        L_0x056b:
            r0 = 61
            goto L_0x08ae
        L_0x056f:
            java.lang.String r0 = "deb"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0579
            goto L_0x0123
        L_0x0579:
            r0 = 60
            goto L_0x08ae
        L_0x057d:
            java.lang.String r0 = "cv3"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0587
            goto L_0x0123
        L_0x0587:
            r0 = 59
            goto L_0x08ae
        L_0x058b:
            java.lang.String r0 = "cv1"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0595
            goto L_0x0123
        L_0x0595:
            r0 = 58
            goto L_0x08ae
        L_0x0599:
            java.lang.String r0 = "Z80"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x05a3
            goto L_0x0123
        L_0x05a3:
            r0 = 57
            goto L_0x08ae
        L_0x05a7:
            java.lang.String r0 = "QX1"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x05b1
            goto L_0x0123
        L_0x05b1:
            r0 = 56
            goto L_0x08ae
        L_0x05b5:
            java.lang.String r0 = "PLE"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x05bf
            goto L_0x0123
        L_0x05bf:
            r0 = 55
            goto L_0x08ae
        L_0x05c3:
            java.lang.String r0 = "P85"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x05cd
            goto L_0x0123
        L_0x05cd:
            r0 = 54
            goto L_0x08ae
        L_0x05d1:
            java.lang.String r0 = "MX6"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x05db
            goto L_0x0123
        L_0x05db:
            r0 = 53
            goto L_0x08ae
        L_0x05df:
            java.lang.String r0 = "M5c"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x05e9
            goto L_0x0123
        L_0x05e9:
            r0 = 52
            goto L_0x08ae
        L_0x05ed:
            java.lang.String r0 = "M04"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x05f7
            goto L_0x0123
        L_0x05f7:
            r0 = 51
            goto L_0x08ae
        L_0x05fb:
            java.lang.String r0 = "JGZ"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0605
            goto L_0x0123
        L_0x0605:
            r0 = 50
            goto L_0x08ae
        L_0x0609:
            java.lang.String r0 = "mh"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0613
            goto L_0x0123
        L_0x0613:
            r0 = 49
            goto L_0x08ae
        L_0x0617:
            java.lang.String r0 = "b5"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0621
            goto L_0x0123
        L_0x0621:
            r0 = 48
            goto L_0x08ae
        L_0x0625:
            java.lang.String r0 = "V5"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x062f
            goto L_0x0123
        L_0x062f:
            r0 = 47
            goto L_0x08ae
        L_0x0633:
            java.lang.String r0 = "V1"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x063d
            goto L_0x0123
        L_0x063d:
            r0 = 46
            goto L_0x08ae
        L_0x0641:
            java.lang.String r0 = "Q5"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x064b
            goto L_0x0123
        L_0x064b:
            r0 = 45
            goto L_0x08ae
        L_0x064f:
            java.lang.String r0 = "C1"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0659
            goto L_0x0123
        L_0x0659:
            r0 = 44
            goto L_0x08ae
        L_0x065d:
            java.lang.String r0 = "woods_fn"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0667
            goto L_0x0123
        L_0x0667:
            r0 = 43
            goto L_0x08ae
        L_0x066b:
            java.lang.String r0 = "ELUGA_A3_Pro"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0675
            goto L_0x0123
        L_0x0675:
            r0 = 42
            goto L_0x08ae
        L_0x0679:
            java.lang.String r0 = "Z12_PRO"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0683
            goto L_0x0123
        L_0x0683:
            r0 = 41
            goto L_0x08ae
        L_0x0687:
            java.lang.String r0 = "BLACK-1X"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0691
            goto L_0x0123
        L_0x0691:
            r0 = 40
            goto L_0x08ae
        L_0x0695:
            java.lang.String r0 = "taido_row"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x069f
            goto L_0x0123
        L_0x069f:
            r0 = 39
            goto L_0x08ae
        L_0x06a3:
            java.lang.String r0 = "Pixi4-7_3G"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x06ad
            goto L_0x0123
        L_0x06ad:
            r0 = 38
            goto L_0x08ae
        L_0x06b1:
            java.lang.String r0 = "GIONEE_GBL7360"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x06bb
            goto L_0x0123
        L_0x06bb:
            r0 = 37
            goto L_0x08ae
        L_0x06bf:
            java.lang.String r0 = "GiONEE_CBL7513"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x06c9
            goto L_0x0123
        L_0x06c9:
            r0 = 36
            goto L_0x08ae
        L_0x06cd:
            java.lang.String r0 = "OnePlus5T"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x06d7
            goto L_0x0123
        L_0x06d7:
            r0 = 35
            goto L_0x08ae
        L_0x06db:
            java.lang.String r0 = "whyred"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x06e5
            goto L_0x0123
        L_0x06e5:
            r0 = 34
            goto L_0x08ae
        L_0x06e9:
            java.lang.String r0 = "watson"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x06f3
            goto L_0x0123
        L_0x06f3:
            r0 = 33
            goto L_0x08ae
        L_0x06f7:
            java.lang.String r0 = "SVP-DTV15"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0701
            goto L_0x0123
        L_0x0701:
            r0 = 32
            goto L_0x08ae
        L_0x0705:
            java.lang.String r0 = "A7000-a"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x070f
            goto L_0x0123
        L_0x070f:
            r0 = 31
            goto L_0x08ae
        L_0x0713:
            java.lang.String r0 = "nicklaus_f"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x071d
            goto L_0x0123
        L_0x071d:
            r0 = 30
            goto L_0x08ae
        L_0x0721:
            java.lang.String r0 = "tcl_eu"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x072b
            goto L_0x0123
        L_0x072b:
            r0 = 29
            goto L_0x08ae
        L_0x072f:
            java.lang.String r0 = "ELUGA_Ray_X"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0739
            goto L_0x0123
        L_0x0739:
            r0 = r3
            goto L_0x08ae
        L_0x073c:
            java.lang.String r0 = "s905x018"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0746
            goto L_0x0123
        L_0x0746:
            r0 = r2
            goto L_0x08ae
        L_0x0749:
            java.lang.String r2 = "A10-70L"
            boolean r2 = r14.equals(r2)
            if (r2 != 0) goto L_0x08ae
            goto L_0x0123
        L_0x0753:
            java.lang.String r0 = "A10-70F"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x075d
            goto L_0x0123
        L_0x075d:
            r0 = 25
            goto L_0x08ae
        L_0x0761:
            java.lang.String r0 = "namath"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x076b
            goto L_0x0123
        L_0x076b:
            r0 = 24
            goto L_0x08ae
        L_0x076f:
            java.lang.String r0 = "Slate_Pro"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0779
            goto L_0x0123
        L_0x0779:
            r0 = 23
            goto L_0x08ae
        L_0x077d:
            java.lang.String r0 = "iris60"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0787
            goto L_0x0123
        L_0x0787:
            r0 = 22
            goto L_0x08ae
        L_0x078b:
            java.lang.String r0 = "BRAVIA_ATV2"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0795
            goto L_0x0123
        L_0x0795:
            r0 = 21
            goto L_0x08ae
        L_0x0799:
            java.lang.String r0 = "GiONEE_GBL7319"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x07a3
            goto L_0x0123
        L_0x07a3:
            r0 = 20
            goto L_0x08ae
        L_0x07a7:
            java.lang.String r0 = "panell_dt"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x07b1
            goto L_0x0123
        L_0x07b1:
            r0 = 19
            goto L_0x08ae
        L_0x07b5:
            java.lang.String r0 = "panell_ds"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x07bf
            goto L_0x0123
        L_0x07bf:
            r0 = 18
            goto L_0x08ae
        L_0x07c3:
            java.lang.String r0 = "panell_dl"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x07cd
            goto L_0x0123
        L_0x07cd:
            r0 = 17
            goto L_0x08ae
        L_0x07d1:
            java.lang.String r0 = "vernee_M5"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x07db
            goto L_0x0123
        L_0x07db:
            r0 = 16
            goto L_0x08ae
        L_0x07df:
            java.lang.String r0 = "pacificrim"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x07e9
            goto L_0x0123
        L_0x07e9:
            r0 = 15
            goto L_0x08ae
        L_0x07ed:
            java.lang.String r0 = "Phantom6"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x07f7
            goto L_0x0123
        L_0x07f7:
            r0 = 14
            goto L_0x08ae
        L_0x07fb:
            java.lang.String r0 = "ComioS1"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0805
            goto L_0x0123
        L_0x0805:
            r0 = 13
            goto L_0x08ae
        L_0x0809:
            java.lang.String r0 = "XT1663"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0813
            goto L_0x0123
        L_0x0813:
            r0 = 12
            goto L_0x08ae
        L_0x0817:
            java.lang.String r0 = "RAIJIN"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0821
            goto L_0x0123
        L_0x0821:
            r0 = 11
            goto L_0x08ae
        L_0x0825:
            java.lang.String r0 = "AquaPowerM"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x082f
            goto L_0x0123
        L_0x082f:
            r0 = 10
            goto L_0x08ae
        L_0x0833:
            java.lang.String r0 = "PGN611"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x083d
            goto L_0x0123
        L_0x083d:
            r0 = 9
            goto L_0x08ae
        L_0x0841:
            java.lang.String r0 = "PGN610"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x084b
            goto L_0x0123
        L_0x084b:
            r0 = 8
            goto L_0x08ae
        L_0x084f:
            java.lang.String r0 = "PGN528"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0859
            goto L_0x0123
        L_0x0859:
            r0 = r4
            goto L_0x08ae
        L_0x085b:
            java.lang.String r0 = "NX573J"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0865
            goto L_0x0123
        L_0x0865:
            r0 = r5
            goto L_0x08ae
        L_0x0867:
            java.lang.String r0 = "NX541J"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0871
            goto L_0x0123
        L_0x0871:
            r0 = r6
            goto L_0x08ae
        L_0x0873:
            java.lang.String r0 = "CP8676_I02"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x087d
            goto L_0x0123
        L_0x087d:
            r0 = r7
            goto L_0x08ae
        L_0x087f:
            java.lang.String r0 = "K50a40"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0889
            goto L_0x0123
        L_0x0889:
            r0 = r8
            goto L_0x08ae
        L_0x088b:
            java.lang.String r0 = "GIONEE_SWW1631"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x0895
            goto L_0x0123
        L_0x0895:
            r0 = r9
            goto L_0x08ae
        L_0x0897:
            java.lang.String r0 = "GIONEE_SWW1627"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x08a1
            goto L_0x0123
        L_0x08a1:
            r0 = r11
            goto L_0x08ae
        L_0x08a3:
            java.lang.String r0 = "GIONEE_SWW1609"
            boolean r0 = r14.equals(r0)
            if (r0 != 0) goto L_0x08ad
            goto L_0x0123
        L_0x08ad:
            r0 = r13
        L_0x08ae:
            switch(r0) {
                case 0: goto L_0x008f;
                case 1: goto L_0x008f;
                case 2: goto L_0x008f;
                case 3: goto L_0x008f;
                case 4: goto L_0x008f;
                case 5: goto L_0x008f;
                case 6: goto L_0x008f;
                case 7: goto L_0x008f;
                case 8: goto L_0x008f;
                case 9: goto L_0x008f;
                case 10: goto L_0x008f;
                case 11: goto L_0x008f;
                case 12: goto L_0x008f;
                case 13: goto L_0x008f;
                case 14: goto L_0x008f;
                case 15: goto L_0x008f;
                case 16: goto L_0x008f;
                case 17: goto L_0x008f;
                case 18: goto L_0x008f;
                case 19: goto L_0x008f;
                case 20: goto L_0x008f;
                case 21: goto L_0x008f;
                case 22: goto L_0x008f;
                case 23: goto L_0x008f;
                case 24: goto L_0x008f;
                case 25: goto L_0x008f;
                case 26: goto L_0x008f;
                case 27: goto L_0x008f;
                case 28: goto L_0x008f;
                case 29: goto L_0x008f;
                case 30: goto L_0x008f;
                case 31: goto L_0x008f;
                case 32: goto L_0x008f;
                case 33: goto L_0x008f;
                case 34: goto L_0x008f;
                case 35: goto L_0x008f;
                case 36: goto L_0x008f;
                case 37: goto L_0x008f;
                case 38: goto L_0x008f;
                case 39: goto L_0x008f;
                case 40: goto L_0x008f;
                case 41: goto L_0x008f;
                case 42: goto L_0x008f;
                case 43: goto L_0x008f;
                case 44: goto L_0x008f;
                case 45: goto L_0x008f;
                case 46: goto L_0x008f;
                case 47: goto L_0x008f;
                case 48: goto L_0x008f;
                case 49: goto L_0x008f;
                case 50: goto L_0x008f;
                case 51: goto L_0x008f;
                case 52: goto L_0x008f;
                case 53: goto L_0x008f;
                case 54: goto L_0x008f;
                case 55: goto L_0x008f;
                case 56: goto L_0x008f;
                case 57: goto L_0x008f;
                case 58: goto L_0x008f;
                case 59: goto L_0x008f;
                case 60: goto L_0x008f;
                case 61: goto L_0x008f;
                case 62: goto L_0x008f;
                case 63: goto L_0x008f;
                case 64: goto L_0x008f;
                case 65: goto L_0x008f;
                case 66: goto L_0x008f;
                case 67: goto L_0x008f;
                case 68: goto L_0x008f;
                case 69: goto L_0x008f;
                case 70: goto L_0x008f;
                case 71: goto L_0x008f;
                case 72: goto L_0x008f;
                case 73: goto L_0x008f;
                case 74: goto L_0x008f;
                case 75: goto L_0x008f;
                case 76: goto L_0x008f;
                case 77: goto L_0x008f;
                case 78: goto L_0x008f;
                case 79: goto L_0x008f;
                case 80: goto L_0x008f;
                case 81: goto L_0x008f;
                case 82: goto L_0x008f;
                case 83: goto L_0x008f;
                case 84: goto L_0x008f;
                case 85: goto L_0x008f;
                case 86: goto L_0x008f;
                case 87: goto L_0x008f;
                case 88: goto L_0x008f;
                case 89: goto L_0x008f;
                case 90: goto L_0x008f;
                case 91: goto L_0x008f;
                case 92: goto L_0x008f;
                case 93: goto L_0x008f;
                case 94: goto L_0x008f;
                case 95: goto L_0x008f;
                case 96: goto L_0x008f;
                case 97: goto L_0x008f;
                case 98: goto L_0x008f;
                case 99: goto L_0x008f;
                case 100: goto L_0x008f;
                case 101: goto L_0x008f;
                case 102: goto L_0x008f;
                case 103: goto L_0x008f;
                case 104: goto L_0x008f;
                case 105: goto L_0x008f;
                case 106: goto L_0x008f;
                case 107: goto L_0x008f;
                case 108: goto L_0x008f;
                case 109: goto L_0x008f;
                case 110: goto L_0x008f;
                case 111: goto L_0x008f;
                case 112: goto L_0x008f;
                case 113: goto L_0x008f;
                case 114: goto L_0x008f;
                case 115: goto L_0x008f;
                case 116: goto L_0x008f;
                case 117: goto L_0x008f;
                case 118: goto L_0x008f;
                case 119: goto L_0x008f;
                case 120: goto L_0x008f;
                case 121: goto L_0x008f;
                case 122: goto L_0x008f;
                case 123: goto L_0x008f;
                case 124: goto L_0x008f;
                case 125: goto L_0x008f;
                case 126: goto L_0x008f;
                case 127: goto L_0x008f;
                case 128: goto L_0x008f;
                case 129: goto L_0x008f;
                case 130: goto L_0x008f;
                case 131: goto L_0x008f;
                case 132: goto L_0x008f;
                case 133: goto L_0x008f;
                case 134: goto L_0x008f;
                case 135: goto L_0x008f;
                case 136: goto L_0x008f;
                case 137: goto L_0x008f;
                case 138: goto L_0x008f;
                case 139: goto L_0x008f;
                default: goto L_0x08b1;
            }
        L_0x08b1:
            java.lang.String r0 = "JSN-L21"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x008f
        L_0x08b9:
            deviceNeedsSetOutputSurfaceWorkaround = r13     // Catch:{ all -> 0x08be }
            evaluatedDeviceNeedsSetOutputSurfaceWorkaround = r11     // Catch:{ all -> 0x08be }
            goto L_0x08c0
        L_0x08be:
            r0 = move-exception
            goto L_0x08c4
        L_0x08c0:
            monitor-exit(r12)     // Catch:{ all -> 0x08be }
            boolean r0 = deviceNeedsSetOutputSurfaceWorkaround
            return r0
        L_0x08c4:
            monitor-exit(r12)     // Catch:{ all -> 0x08be }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OoO.C4698OyIbF7L6XB.o000OOo(java.lang.String):boolean");
    }

    public final void OooOOOO() {
        this.reportedVideoSize = null;
        o0O0O00();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.o0000OO = null;
        try {
            super.OooOOOO();
        } finally {
            this.eventDispatcher.OooO0Oo(this.o0000OO0);
        }
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o0OOo0o0.R7N8DF4OVS, java.lang.Object] */
    public final void OooOOOo(boolean z, boolean z2) {
        this.o0000OO0 = new Object();
        boolean z3 = OooO0O0().HISPj7KHQ7;
        C3607eyd3OXAZgV.OooO0Oo(!z3 || this.tunnelingAudioSessionId != 0);
        if (this.tunneling != z3) {
            this.tunneling = z3;
            o00Oo0();
        }
        this.eventDispatcher.OooO0o(this.o0000OO0);
        this.mayRenderFirstFrameAfterEnableIfNotStarted = z2;
        this.renderedFirstFrameAfterEnable = false;
    }

    public final void OooOOo() {
        try {
            super.OooOOo();
            PlaceholderSurface placeholderSurface2 = this.placeholderSurface;
            if (placeholderSurface2 != null) {
                if (this.surface == placeholderSurface2) {
                    this.surface = null;
                }
                placeholderSurface2.release();
                this.placeholderSurface = null;
            }
        } catch (Throwable th) {
            if (this.placeholderSurface != null) {
                Surface surface2 = this.surface;
                PlaceholderSurface placeholderSurface3 = this.placeholderSurface;
                if (surface2 == placeholderSurface3) {
                    this.surface = null;
                }
                placeholderSurface3.release();
                this.placeholderSurface = null;
            }
            throw th;
        }
    }

    public final void OooOOo0(long j, boolean z) {
        super.OooOOo0(j, z);
        o0O0O00();
        this.frameReleaseHelper.OooO00o();
        long j2 = C.TIME_UNSET;
        this.lastBufferPresentationTimeUs = C.TIME_UNSET;
        this.initialPositionUs = C.TIME_UNSET;
        this.consecutiveDroppedFrameCount = 0;
        if (z) {
            if (this.allowedJoiningTimeMs > 0) {
                j2 = SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs;
            }
            this.joiningDeadlineMs = j2;
            return;
        }
        this.joiningDeadlineMs = C.TIME_UNSET;
    }

    public final void OooOOoo() {
        this.droppedFrames = 0;
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.totalVideoFrameProcessingOffsetUs = 0;
        this.videoFrameProcessingOffsetCount = 0;
        this.frameReleaseHelper.cWbN6pumKk();
    }

    public final void OooOo00() {
        this.joiningDeadlineMs = C.TIME_UNSET;
        if (this.droppedFrames > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.OooO0o0(this.droppedFrames, elapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
        int i = this.videoFrameProcessingOffsetCount;
        if (i != 0) {
            this.eventDispatcher.OooO(i, this.totalVideoFrameProcessingOffsetUs);
            this.totalVideoFrameProcessingOffsetUs = 0;
            this.videoFrameProcessingOffsetCount = 0;
        }
        this.frameReleaseHelper.SJowARcXwM();
    }

    public final OooO00o OooOooo(C4477OooO0o0 oooO0o0, Oooo000 oooo000, Oooo000 oooo0002) {
        OooO00o Wja3o2vx62 = oooO0o0.Wja3o2vx62(oooo000, oooo0002);
        C4702cWbN6pumKk cwbn6pumkk = this.codecMaxValues;
        int i = cwbn6pumkk.HISPj7KHQ7;
        int i2 = Wja3o2vx62.BsUTWEAMAI;
        if (oooo0002.o000 > i || oooo0002.o000O000 > cwbn6pumkk.Wja3o2vx62) {
            i2 |= 256;
        }
        if (o000000o(oooO0o0, oooo0002) > this.codecMaxValues.eyd3OXAZgV) {
            i2 |= 64;
        }
        int i3 = i2;
        return new OooO00o(oooO0o0.HISPj7KHQ7, oooo000, oooo0002, i3 != 0 ? 0 : Wja3o2vx62.DxDJysLV5r, i3);
    }

    public final boolean Oooo() {
        return this.tunneling && C4650Oooo0o0.HISPj7KHQ7 < 23;
    }

    public final MediaCodecDecoderException Oooo000(IllegalStateException illegalStateException, C4477OooO0o0 oooO0o0) {
        return new MediaCodecVideoDecoderException(illegalStateException, oooO0o0, this.surface);
    }

    public final float OoooO00(float f, Oooo000[] oooo000Arr) {
        float f2 = -1.0f;
        for (Oooo000 oooo000 : oooo000Arr) {
            float f3 = oooo000.o000OoO;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    public final ArrayList OoooO0O(C4479OooO0oo oooO0oo, Oooo000 oooo000, boolean z) {
        ImmutableList o000000O = o000000O(this.context, oooO0oo, oooo000, z, this.tunneling);
        int i = OooOOOO.HISPj7KHQ7;
        ArrayList arrayList = new ArrayList(o000000O);
        Collections.sort(arrayList, new C2071OooOOOo(new OooO(oooo000), 2));
        return arrayList;
    }

    public final oOOO0O0O.o0OOoo0O.OooO00o OoooOO0(C4477OooO0o0 oooO0o0, Oooo000 oooo000, MediaCrypto mediaCrypto, float f) {
        String str;
        int i;
        int i2;
        C4701Wja3o2vx62 wja3o2vx62;
        C4702cWbN6pumKk cwbn6pumkk;
        boolean z;
        Pair DxDJysLV5r;
        int i3;
        Point point;
        float f2;
        Point point2;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i4;
        char c;
        int o000000;
        C4477OooO0o0 oooO0o02 = oooO0o0;
        Oooo000 oooo0002 = oooo000;
        float f3 = f;
        PlaceholderSurface placeholderSurface2 = this.placeholderSurface;
        if (!(placeholderSurface2 == null || placeholderSurface2.o0000OO0 == oooO0o02.R7N8DF4OVS)) {
            if (this.surface == placeholderSurface2) {
                this.surface = null;
            }
            placeholderSurface2.release();
            this.placeholderSurface = null;
        }
        String str2 = oooO0o02.eyd3OXAZgV;
        Oooo000[] OooO0oo = OooO0oo();
        int i5 = oooo0002.o000;
        int o000000o = o000000o(oooO0o0, oooo000);
        int length = OooO0oo.length;
        float f4 = oooo0002.o000OoO;
        int i6 = oooo0002.o000;
        C4701Wja3o2vx62 wja3o2vx622 = oooo0002.o000O00;
        int i7 = oooo0002.o000O000;
        if (length == 1) {
            if (!(o000000o == -1 || (o000000 = o000000(oooO0o0, oooo000)) == -1)) {
                o000000o = Math.min((int) (((float) o000000o) * INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR), o000000);
            }
            cwbn6pumkk = new C4702cWbN6pumKk(i5, i7, o000000o);
            str = str2;
            i = i6;
            wja3o2vx62 = wja3o2vx622;
            i2 = i7;
        } else {
            int length2 = OooO0oo.length;
            int i8 = i7;
            int i9 = 0;
            boolean z2 = false;
            while (i9 < length2) {
                Oooo000 oooo0003 = OooO0oo[i9];
                Oooo000[] oooo000Arr = OooO0oo;
                if (wja3o2vx622 != null && oooo0003.o000O00 == null) {
                    C4166OooOooo oooOooo = new C4166OooOooo(oooo0003);
                    oooOooo.OooOoO(wja3o2vx622);
                    oooo0003 = new Oooo000(oooOooo);
                }
                if (oooO0o02.Wja3o2vx62(oooo0002, oooo0003).DxDJysLV5r != 0) {
                    int i10 = oooo0003.o000O000;
                    i4 = length2;
                    int i11 = oooo0003.o000;
                    c = 65535;
                    z2 |= i11 == -1 || i10 == -1;
                    i5 = Math.max(i5, i11);
                    i8 = Math.max(i8, i10);
                    o000000o = Math.max(o000000o, o000000o(oooO0o02, oooo0003));
                } else {
                    i4 = length2;
                    c = 65535;
                }
                i9++;
                char c2 = c;
                OooO0oo = oooo000Arr;
                length2 = i4;
                float f5 = f;
            }
            if (z2) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "Resolutions unknown. Codec max resolution: " + i5 + "x" + i8);
                boolean z3 = i7 > i6;
                int i12 = z3 ? i7 : i6;
                if (z3) {
                    i3 = i6;
                    wja3o2vx62 = wja3o2vx622;
                } else {
                    wja3o2vx62 = wja3o2vx622;
                    i3 = i7;
                }
                i2 = i7;
                float f6 = ((float) i3) / ((float) i12);
                int[] iArr = STANDARD_LONG_EDGE_VIDEO_PX;
                i = i6;
                int length3 = iArr.length;
                str = str2;
                int i13 = 0;
                while (true) {
                    if (i13 >= length3) {
                        break;
                    }
                    int i14 = length3;
                    int i15 = iArr[i13];
                    int[] iArr2 = iArr;
                    int i16 = (int) (((float) i15) * f6);
                    if (i15 <= i12 || i16 <= i3) {
                        break;
                    }
                    int i17 = i12;
                    int i18 = i3;
                    if (C4650Oooo0o0.HISPj7KHQ7 >= 21) {
                        int i19 = z3 ? i16 : i15;
                        if (!z3) {
                            i15 = i16;
                        }
                        MediaCodecInfo.CodecCapabilities codecCapabilities = oooO0o02.DxDJysLV5r;
                        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                            f2 = f6;
                            point2 = null;
                        } else {
                            int widthAlignment = videoCapabilities.getWidthAlignment();
                            int heightAlignment = videoCapabilities.getHeightAlignment();
                            f2 = f6;
                            point2 = new Point(C4650Oooo0o0.cWbN6pumKk(i19, widthAlignment) * widthAlignment, C4650Oooo0o0.cWbN6pumKk(i15, heightAlignment) * heightAlignment);
                        }
                        point = point2;
                        if (oooO0o02.BsUTWEAMAI(point2.x, point2.y, (double) f4)) {
                            break;
                        }
                    } else {
                        f2 = f6;
                        try {
                            int cWbN6pumKk = C4650Oooo0o0.cWbN6pumKk(i15, 16) * 16;
                            int cWbN6pumKk2 = C4650Oooo0o0.cWbN6pumKk(i16, 16) * 16;
                            if (cWbN6pumKk * cWbN6pumKk2 <= OooOOOO.OyIbF7L6XB()) {
                                int i20 = z3 ? cWbN6pumKk2 : cWbN6pumKk;
                                if (!z3) {
                                    cWbN6pumKk = cWbN6pumKk2;
                                }
                                point = new Point(i20, cWbN6pumKk);
                            }
                        } catch (MediaCodecUtil$DecoderQueryException unused) {
                        }
                    }
                    i13++;
                    length3 = i14;
                    iArr = iArr2;
                    i12 = i17;
                    i3 = i18;
                    f6 = f2;
                }
                point = null;
                if (point != null) {
                    i5 = Math.max(i5, point.x);
                    i8 = Math.max(i8, point.y);
                    C4166OooOooo oooOooo2 = new C4166OooOooo(oooo0002);
                    oooOooo2.OoooOoO(i5);
                    oooOooo2.Oooo00O(i8);
                    o000000o = Math.max(o000000o, o000000(oooO0o02, new Oooo000(oooOooo2)));
                    C4632OooOOOo.R7N8DF4OVS(TAG, "Codec max resolution adjusted to: " + i5 + "x" + i8);
                }
            } else {
                str = str2;
                i = i6;
                wja3o2vx62 = wja3o2vx622;
                i2 = i7;
            }
            cwbn6pumkk = new C4702cWbN6pumKk(i5, i8, o000000o);
        }
        this.codecMaxValues = cwbn6pumkk;
        boolean z4 = this.deviceNeedsNoPostProcessWorkaround;
        int i21 = this.tunneling ? this.tunnelingAudioSessionId : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i);
        mediaFormat.setInteger("height", i2);
        C4635OooOOoo.Wja3o2vx62(mediaFormat, oooo0002.o0000oOo);
        if (f4 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f4);
        }
        C4635OooOOoo.HISPj7KHQ7(mediaFormat, "rotation-degrees", oooo0002.o000O0o);
        if (wja3o2vx62 != null) {
            C4701Wja3o2vx62 wja3o2vx623 = wja3o2vx62;
            C4635OooOOoo.HISPj7KHQ7(mediaFormat, "color-transfer", wja3o2vx623.o0000OOO);
            C4635OooOOoo.HISPj7KHQ7(mediaFormat, "color-standard", wja3o2vx623.o0000OO0);
            C4635OooOOoo.HISPj7KHQ7(mediaFormat, "color-range", wja3o2vx623.o0000OO);
            byte[] bArr = wja3o2vx623.o0000OOo;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(oooo0002.o0000oO0) && (DxDJysLV5r = OooOOOO.DxDJysLV5r(oooo000)) != null) {
            C4635OooOOoo.HISPj7KHQ7(mediaFormat, Scopes.PROFILE, ((Integer) DxDJysLV5r.first).intValue());
        }
        mediaFormat.setInteger("max-width", cwbn6pumkk.HISPj7KHQ7);
        mediaFormat.setInteger("max-height", cwbn6pumkk.Wja3o2vx62);
        C4635OooOOoo.HISPj7KHQ7(mediaFormat, "max-input-size", cwbn6pumkk.eyd3OXAZgV);
        if (C4650Oooo0o0.HISPj7KHQ7 >= 23) {
            mediaFormat.setInteger("priority", 0);
            float f7 = f;
            if (f7 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f7);
            }
        }
        if (z4) {
            z = true;
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z = true;
        }
        if (i21 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z);
            mediaFormat.setInteger("audio-session-id", i21);
        }
        if (this.surface == null) {
            if (o00000Oo(oooO0o0)) {
                if (this.placeholderSurface == null) {
                    this.placeholderSurface = PlaceholderSurface.BsUTWEAMAI(this.context, oooO0o02.R7N8DF4OVS);
                }
                this.surface = this.placeholderSurface;
            } else {
                throw new IllegalStateException();
            }
        }
        return new oOOO0O0O.o0OOoo0O.OooO00o(oooO0o0, mediaFormat, oooo000, this.surface, mediaCrypto);
    }

    public final void OoooOOo(C4306cWbN6pumKk cwbn6pumkk) {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = cwbn6pumkk.o0000Oo0;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 != -75 || s != 60 || s2 != 1 || b3 != 4) {
                    return;
                }
                if (b4 == 0 || b4 == 1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    OooO0OO Oooo0oO = Oooo0oO();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    Oooo0oO.HISPj7KHQ7(bundle);
                }
            }
        }
    }

    public final void Ooooo00(Exception exc) {
        C4632OooOOOo.DxDJysLV5r(TAG, "Video codec error", exc);
        this.eventDispatcher.OooOO0(exc);
    }

    public final void Ooooo0o(String str, long j, long j2) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        this.eventDispatcher.OooO0O0(str, j, j2);
        this.codecNeedsSetOutputSurfaceWorkaround = o000OOo(str);
        C4477OooO0o0 Oooo0oo = Oooo0oo();
        Oooo0oo.getClass();
        boolean z = false;
        if (C4650Oooo0o0.HISPj7KHQ7 >= 29 && MimeTypes.VIDEO_VP9.equals(Oooo0oo.Wja3o2vx62)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = Oooo0oo.DxDJysLV5r;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (codecProfileLevelArr[i].profile == 16384) {
                    z = true;
                    break;
                } else {
                    i++;
                }
            }
        }
        this.codecHandlesHdr10PlusOutOfBandMetadata = z;
        if (C4650Oooo0o0.HISPj7KHQ7 >= 23 && this.tunneling) {
            OooO0OO Oooo0oO = Oooo0oO();
            Oooo0oO.getClass();
            this.o0000OO = new C4700SJowARcXwM(this, Oooo0oO);
        }
    }

    public final void OooooO0(String str) {
        this.eventDispatcher.OooO0OO(str);
    }

    public final OooO00o OooooOO(C4168Oooo00O oooo00O) {
        OooO00o OooooOO = super.OooooOO(oooo00O);
        this.eventDispatcher.OooO0oO(oooo00O.Wja3o2vx62, OooooOO);
        return OooooOO;
    }

    public final void OooooOo(Oooo000 oooo000, MediaFormat mediaFormat) {
        OooO0OO Oooo0oO = Oooo0oO();
        if (Oooo0oO != null) {
            Oooo0oO.setVideoScalingMode(this.scalingMode);
        }
        if (this.tunneling) {
            this.currentWidth = oooo000.o000;
            this.currentHeight = oooo000.o000O000;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey(KEY_CROP_RIGHT) && mediaFormat.containsKey(KEY_CROP_LEFT) && mediaFormat.containsKey(KEY_CROP_BOTTOM) && mediaFormat.containsKey(KEY_CROP_TOP);
            this.currentWidth = z ? (mediaFormat.getInteger(KEY_CROP_RIGHT) - mediaFormat.getInteger(KEY_CROP_LEFT)) + 1 : mediaFormat.getInteger("width");
            this.currentHeight = z ? (mediaFormat.getInteger(KEY_CROP_BOTTOM) - mediaFormat.getInteger(KEY_CROP_TOP)) + 1 : mediaFormat.getInteger("height");
        }
        float f = oooo000.o000Ooo;
        this.currentPixelWidthHeightRatio = f;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        int i2 = oooo000.o000O0o;
        if (i < 21) {
            this.currentUnappliedRotationDegrees = i2;
        } else if (i2 == 90 || i2 == 270) {
            int i3 = this.currentWidth;
            this.currentWidth = this.currentHeight;
            this.currentHeight = i3;
            this.currentPixelWidthHeightRatio = 1.0f / f;
        }
        this.frameReleaseHelper.DxDJysLV5r(oooo000.o000OoO);
    }

    public final void Oooooo(long j) {
        super.Oooooo(j);
        if (!this.tunneling) {
            this.buffersInCodecCount--;
        }
    }

    public final void OoooooO() {
        o0O0O00();
    }

    public final void Ooooooo(C4306cWbN6pumKk cwbn6pumkk) {
        boolean z = this.tunneling;
        if (!z) {
            this.buffersInCodecCount++;
        }
        if (C4650Oooo0o0.HISPj7KHQ7 < 23 && z) {
            long j = cwbn6pumkk.o0000OOo;
            oo0o0Oo(j);
            o00000O0();
            this.o0000OO0.BsUTWEAMAI++;
            o00000();
            Oooooo(j);
        }
    }

    public final void Wja3o2vx62(float f, float f2) {
        super.Wja3o2vx62(f, f2);
        this.frameReleaseHelper.R7N8DF4OVS(f);
    }

    public final String getName() {
        return TAG;
    }

    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 1
            if (r5 == r0) goto L_0x004f
            r0 = 7
            if (r5 == r0) goto L_0x0049
            r0 = 10
            if (r5 == r0) goto L_0x0034
            r0 = 4
            if (r5 == r0) goto L_0x001f
            r0 = 5
            if (r5 == r0) goto L_0x0012
            goto L_0x00f1
        L_0x0012:
            oOOO0O0O.o0Oo0OoO.OooOO0 r5 = r4.frameReleaseHelper
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r5.OooO0O0(r6)
            goto L_0x00f1
        L_0x001f:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.scalingMode = r5
            oOOO0O0O.o0OOoo0O.OooO0OO r5 = r4.Oooo0oO()
            if (r5 == 0) goto L_0x00f1
            int r6 = r4.scalingMode
            r5.setVideoScalingMode(r6)
            goto L_0x00f1
        L_0x0034:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            int r6 = r4.tunnelingAudioSessionId
            if (r6 == r5) goto L_0x00f1
            r4.tunnelingAudioSessionId = r5
            boolean r5 = r4.tunneling
            if (r5 == 0) goto L_0x00f1
            r4.o00Oo0()
            goto L_0x00f1
        L_0x0049:
            oOOO0O0O.o0Oo0OoO.OooO0OO r6 = (oOOO0O0O.o0Oo0OoO.C4686OooO0OO) r6
            r4.frameMetadataListener = r6
            goto L_0x00f1
        L_0x004f:
            boolean r5 = r6 instanceof android.view.Surface
            r0 = 0
            if (r5 == 0) goto L_0x0057
            android.view.Surface r6 = (android.view.Surface) r6
            goto L_0x0058
        L_0x0057:
            r6 = r0
        L_0x0058:
            if (r6 != 0) goto L_0x0076
            com.google.android.exoplayer2.video.PlaceholderSurface r5 = r4.placeholderSurface
            if (r5 == 0) goto L_0x0060
            r6 = r5
            goto L_0x0076
        L_0x0060:
            oOOO0O0O.o0OOoo0O.OooO0o0 r5 = r4.Oooo0oo()
            if (r5 == 0) goto L_0x0076
            boolean r1 = r4.o00000Oo(r5)
            if (r1 == 0) goto L_0x0076
            android.content.Context r6 = r4.context
            boolean r5 = r5.R7N8DF4OVS
            com.google.android.exoplayer2.video.PlaceholderSurface r6 = com.google.android.exoplayer2.video.PlaceholderSurface.BsUTWEAMAI(r6, r5)
            r4.placeholderSurface = r6
        L_0x0076:
            android.view.Surface r5 = r4.surface
            if (r5 == r6) goto L_0x00d7
            r4.surface = r6
            oOOO0O0O.o0Oo0OoO.OooOO0 r5 = r4.frameReleaseHelper
            r5.OyIbF7L6XB(r6)
            r5 = 0
            r4.haveReportedFirstFrameRenderedForCurrentSurface = r5
            int r5 = r4.OooO0o()
            oOOO0O0O.o0OOoo0O.OooO0OO r1 = r4.Oooo0oO()
            if (r1 == 0) goto L_0x00a4
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r3 = 23
            if (r2 < r3) goto L_0x009e
            if (r6 == 0) goto L_0x009e
            boolean r2 = r4.codecNeedsSetOutputSurfaceWorkaround
            if (r2 != 0) goto L_0x009e
            r1.BsUTWEAMAI(r6)
            goto L_0x00a4
        L_0x009e:
            r4.o00Oo0()
            r4.OoooOoO()
        L_0x00a4:
            if (r6 == 0) goto L_0x00d1
            com.google.android.exoplayer2.video.PlaceholderSurface r1 = r4.placeholderSurface
            if (r6 == r1) goto L_0x00d1
            oOOO0O0O.o0Oo0OoO.OooOOOO r6 = r4.reportedVideoSize
            if (r6 == 0) goto L_0x00b3
            oOOO0O0O.o0Oo0OoO.OooOOO0 r0 = r4.eventDispatcher
            r0.OooOO0O(r6)
        L_0x00b3:
            r4.o0O0O00()
            r6 = 2
            if (r5 != r6) goto L_0x00f1
            long r5 = r4.allowedJoiningTimeMs
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 <= 0) goto L_0x00c9
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r0 = r4.allowedJoiningTimeMs
            long r5 = r5 + r0
            goto L_0x00ce
        L_0x00c9:
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L_0x00ce:
            r4.joiningDeadlineMs = r5
            goto L_0x00f1
        L_0x00d1:
            r4.reportedVideoSize = r0
            r4.o0O0O00()
            goto L_0x00f1
        L_0x00d7:
            if (r6 == 0) goto L_0x00f1
            com.google.android.exoplayer2.video.PlaceholderSurface r5 = r4.placeholderSurface
            if (r6 == r5) goto L_0x00f1
            oOOO0O0O.o0Oo0OoO.OooOOOO r5 = r4.reportedVideoSize
            if (r5 == 0) goto L_0x00e6
            oOOO0O0O.o0Oo0OoO.OooOOO0 r6 = r4.eventDispatcher
            r6.OooOO0O(r5)
        L_0x00e6:
            boolean r5 = r4.haveReportedFirstFrameRenderedForCurrentSurface
            if (r5 == 0) goto L_0x00f1
            oOOO0O0O.o0Oo0OoO.OooOOO0 r5 = r4.eventDispatcher
            android.view.Surface r6 = r4.surface
            r5.OooO0oo(r6)
        L_0x00f1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OoO.C4698OyIbF7L6XB.handleMessage(int, java.lang.Object):void");
    }

    public final boolean isReady() {
        PlaceholderSurface placeholderSurface2;
        if (super.isReady() && (this.renderedFirstFrameAfterReset || (((placeholderSurface2 = this.placeholderSurface) != null && this.surface == placeholderSurface2) || Oooo0oO() == null || this.tunneling))) {
            this.joiningDeadlineMs = C.TIME_UNSET;
            return true;
        } else if (this.joiningDeadlineMs == C.TIME_UNSET) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
                return true;
            }
            this.joiningDeadlineMs = C.TIME_UNSET;
            return false;
        }
    }

    public final void o00000() {
        this.renderedFirstFrameAfterEnable = true;
        if (!this.renderedFirstFrameAfterReset) {
            this.renderedFirstFrameAfterReset = true;
            this.eventDispatcher.OooO0oo(this.surface);
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
    }

    public final void o00000O(OooO0OO oooO0OO, int i) {
        o00000O0();
        C3595DxDJysLV5r.OooOO0("releaseOutputBuffer");
        oooO0OO.OooO00o(i, true);
        C3595DxDJysLV5r.OooOo00();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.o0000OO0.BsUTWEAMAI++;
        this.consecutiveDroppedFrameCount = 0;
        o00000();
    }

    public final void o00000O0() {
        int i = this.currentWidth;
        if (i != -1 || this.currentHeight != -1) {
            C4697OooOOOO oooOOOO = this.reportedVideoSize;
            if (oooOOOO == null || oooOOOO.o0000OO0 != i || oooOOOO.o0000OO != this.currentHeight || oooOOOO.o0000OOO != this.currentUnappliedRotationDegrees || oooOOOO.o0000OOo != this.currentPixelWidthHeightRatio) {
                C4697OooOOOO oooOOOO2 = new C4697OooOOOO(i, this.currentPixelWidthHeightRatio, this.currentHeight, this.currentUnappliedRotationDegrees);
                this.reportedVideoSize = oooOOOO2;
                this.eventDispatcher.OooOO0O(oooOOOO2);
            }
        }
    }

    public final void o00000OO(OooO0OO oooO0OO, int i, long j) {
        o00000O0();
        C3595DxDJysLV5r.OooOO0("releaseOutputBuffer");
        oooO0OO.cWbN6pumKk(i, j);
        C3595DxDJysLV5r.OooOo00();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.o0000OO0.BsUTWEAMAI++;
        this.consecutiveDroppedFrameCount = 0;
        o00000();
    }

    public final boolean o00000Oo(C4477OooO0o0 oooO0o0) {
        return C4650Oooo0o0.HISPj7KHQ7 >= 23 && !this.tunneling && !o000OOo(oooO0o0.HISPj7KHQ7) && (!oooO0o0.R7N8DF4OVS || PlaceholderSurface.eyd3OXAZgV(this.context));
    }

    public final void o00000o0(OooO0OO oooO0OO, int i) {
        C3595DxDJysLV5r.OooOO0("skipVideoBuffer");
        oooO0OO.OooO00o(i, false);
        C3595DxDJysLV5r.OooOo00();
        this.o0000OO0.R7N8DF4OVS++;
    }

    public final void o00000oO(long j) {
        C4304R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.OooO0O0 += j;
        r7n8df4ovs.OooO0OO++;
        this.totalVideoFrameProcessingOffsetUs += j;
        this.videoFrameProcessingOffsetCount++;
    }

    public final void o0000Ooo(int i, int i2) {
        int i3;
        C4304R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.SJowARcXwM += i;
        int i4 = i + i2;
        r7n8df4ovs.cWbN6pumKk += i4;
        this.droppedFrames += i4;
        int i5 = this.consecutiveDroppedFrameCount + i4;
        this.consecutiveDroppedFrameCount = i5;
        r7n8df4ovs.OyIbF7L6XB = Math.max(i5, r7n8df4ovs.OyIbF7L6XB);
        int i6 = this.maxDroppedFramesToNotify;
        if (i6 > 0 && (i3 = this.droppedFrames) >= i6 && i3 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.OooO0o0(this.droppedFrames, elapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
    }

    public final void o00o0O() {
        super.o00o0O();
        this.buffersInCodecCount = 0;
    }

    public final void o0O0O00() {
        OooO0OO Oooo0oO;
        this.renderedFirstFrameAfterReset = false;
        if (C4650Oooo0o0.HISPj7KHQ7 >= 23 && this.tunneling && (Oooo0oO = Oooo0oO()) != null) {
            this.o0000OO = new C4700SJowARcXwM(this, Oooo0oO);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int o0OOO0o(oOOO0O0O.o0OOoo0O.C4479OooO0oo r12, oOOO0O0O.o0OOo0O.Oooo000 r13) {
        /*
            r11 = this;
            r0 = 2
            r1 = 1
            java.lang.String r2 = r13.o0000oO0
            boolean r2 = oOOO0O0O.o0Oo0Oo.OooOo00.OyIbF7L6XB(r2)
            r3 = 0
            if (r2 != 0) goto L_0x0010
            int r12 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r3, r3, r3)
            return r12
        L_0x0010:
            com.google.android.exoplayer2.drm.DrmInitData r2 = r13.o0000oo0
            if (r2 == 0) goto L_0x0016
            r2 = r1
            goto L_0x0017
        L_0x0016:
            r2 = r3
        L_0x0017:
            android.content.Context r4 = r11.context
            com.google.common.collect.ImmutableList r4 = o000000O(r4, r12, r13, r2, r3)
            if (r2 == 0) goto L_0x002b
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x002b
            android.content.Context r4 = r11.context
            com.google.common.collect.ImmutableList r4 = o000000O(r4, r12, r13, r3, r3)
        L_0x002b:
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L_0x0036
            int r12 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r1, r3, r3)
            return r12
        L_0x0036:
            int r5 = r13.o000O0oO
            if (r5 == 0) goto L_0x0042
            if (r5 != r0) goto L_0x003d
            goto L_0x0042
        L_0x003d:
            int r12 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r0, r3, r3)
            return r12
        L_0x0042:
            java.lang.Object r5 = r4.get(r3)
            oOOO0O0O.o0OOoo0O.OooO0o0 r5 = (oOOO0O0O.o0OOoo0O.C4477OooO0o0) r5
            boolean r6 = r5.eyd3OXAZgV(r13)
            if (r6 != 0) goto L_0x0067
            r7 = r1
        L_0x004f:
            int r8 = r4.size()
            if (r7 >= r8) goto L_0x0067
            java.lang.Object r8 = r4.get(r7)
            oOOO0O0O.o0OOoo0O.OooO0o0 r8 = (oOOO0O0O.o0OOoo0O.C4477OooO0o0) r8
            boolean r9 = r8.eyd3OXAZgV(r13)
            if (r9 == 0) goto L_0x0065
            r6 = r1
            r4 = r3
            r5 = r8
            goto L_0x0068
        L_0x0065:
            int r7 = r7 + r1
            goto L_0x004f
        L_0x0067:
            r4 = r1
        L_0x0068:
            if (r6 == 0) goto L_0x006c
            r7 = 4
            goto L_0x006d
        L_0x006c:
            r7 = 3
        L_0x006d:
            boolean r8 = r5.DxDJysLV5r(r13)
            if (r8 == 0) goto L_0x0076
            r8 = 16
            goto L_0x0078
        L_0x0076:
            r8 = 8
        L_0x0078:
            boolean r5 = r5.cWbN6pumKk
            if (r5 == 0) goto L_0x007f
            r5 = 64
            goto L_0x0080
        L_0x007f:
            r5 = r3
        L_0x0080:
            if (r4 == 0) goto L_0x0085
            r4 = 128(0x80, float:1.794E-43)
            goto L_0x0086
        L_0x0085:
            r4 = r3
        L_0x0086:
            int r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r10 = 26
            if (r9 < r10) goto L_0x00a0
            java.lang.String r9 = "video/dolby-vision"
            java.lang.String r10 = r13.o0000oO0
            boolean r9 = r9.equals(r10)
            if (r9 == 0) goto L_0x00a0
            android.content.Context r9 = r11.context
            boolean r9 = oOOO0O0O.o0Oo0OoO.C4699R7N8DF4OVS.HISPj7KHQ7(r9)
            if (r9 != 0) goto L_0x00a0
            r4 = 256(0x100, float:3.59E-43)
        L_0x00a0:
            if (r6 == 0) goto L_0x00d6
            android.content.Context r6 = r11.context
            com.google.common.collect.ImmutableList r12 = o000000O(r6, r12, r13, r2, r1)
            boolean r1 = r12.isEmpty()
            if (r1 != 0) goto L_0x00d6
            int r1 = oOOO0O0O.o0OOoo0O.OooOOOO.HISPj7KHQ7
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r12)
            oOOO0O0O.o0OOoo0O.OooO r12 = new oOOO0O0O.o0OOoo0O.OooO
            r12.<init>(r13)
            oOOO0O0O.o00O0O00.OooOOOo r2 = new oOOO0O0O.o00O0O00.OooOOOo
            r2.<init>(r12, r0)
            java.util.Collections.sort(r1, r2)
            java.lang.Object r12 = r1.get(r3)
            oOOO0O0O.o0OOoo0O.OooO0o0 r12 = (oOOO0O0O.o0OOoo0O.C4477OooO0o0) r12
            boolean r0 = r12.eyd3OXAZgV(r13)
            if (r0 == 0) goto L_0x00d6
            boolean r12 = r12.DxDJysLV5r(r13)
            if (r12 == 0) goto L_0x00d6
            r3 = 32
        L_0x00d6:
            r12 = r7 | r8
            r12 = r12 | r3
            r12 = r12 | r5
            r12 = r12 | r4
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OoO.C4698OyIbF7L6XB.o0OOO0o(oOOO0O0O.o0OOoo0O.OooO0oo, oOOO0O0O.o0OOo0O.Oooo000):int");
    }

    public final boolean o0ooOOo(C4477OooO0o0 oooO0o0) {
        return this.surface != null || o00000Oo(oooO0o0);
    }

    public final boolean ooOO(long j, long j2, OooO0OO oooO0OO, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Oooo000 oooo000) {
        long j4;
        boolean z3;
        int OooOoOO;
        int i4;
        boolean z4;
        long j5 = j;
        OooO0OO oooO0OO2 = oooO0OO;
        int i5 = i;
        long j6 = j3;
        oooO0OO.getClass();
        if (this.initialPositionUs == C.TIME_UNSET) {
            this.initialPositionUs = j5;
        }
        if (j6 != this.lastBufferPresentationTimeUs) {
            this.frameReleaseHelper.BsUTWEAMAI(j6);
            this.lastBufferPresentationTimeUs = j6;
        }
        long o000oOoO = o000oOoO();
        long j7 = j6 - o000oOoO;
        if (!z || z2) {
            double OoooOOO = (double) OoooOOO();
            boolean z5 = OooO0o() == 2;
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            long j8 = (long) (((double) (j6 - j5)) / OoooOOO);
            if (z5) {
                j8 -= elapsedRealtime - j2;
            }
            if (this.surface != this.placeholderSurface) {
                long j9 = elapsedRealtime - this.lastRenderRealtimeUs;
                if (this.renderedFirstFrameAfterEnable ? this.renderedFirstFrameAfterReset : !z5 && !this.mayRenderFirstFrameAfterEnableIfNotStarted) {
                    z3 = false;
                    j4 = j9;
                } else {
                    j4 = j9;
                    z3 = true;
                }
                if (this.joiningDeadlineMs == C.TIME_UNSET && j5 >= o000oOoO && (z3 || (z5 && j8 < -30000 && j4 > 100000))) {
                    long nanoTime = System.nanoTime();
                    C4686OooO0OO oooO0OO3 = this.frameMetadataListener;
                    if (oooO0OO3 != null) {
                        i4 = 21;
                        z4 = true;
                        oooO0OO3.eyd3OXAZgV(j7, nanoTime, oooo000, OoooO0());
                    } else {
                        i4 = 21;
                        z4 = true;
                    }
                    if (C4650Oooo0o0.HISPj7KHQ7 >= i4) {
                        o00000OO(oooO0OO2, i5, nanoTime);
                    } else {
                        o00000O(oooO0OO2, i5);
                    }
                    o00000oO(j8);
                    return z4;
                } else if (!z5 || j5 == this.initialPositionUs) {
                    return false;
                } else {
                    long nanoTime2 = System.nanoTime();
                    long Wja3o2vx62 = this.frameReleaseHelper.Wja3o2vx62((j8 * 1000) + nanoTime2);
                    long j10 = (Wja3o2vx62 - nanoTime2) / 1000;
                    boolean z6 = this.joiningDeadlineMs != C.TIME_UNSET;
                    if (j10 < -500000 && !z2 && (OooOoOO = OooOoOO(j)) != 0) {
                        if (z6) {
                            C4304R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
                            r7n8df4ovs.DxDJysLV5r += OooOoOO;
                            r7n8df4ovs.R7N8DF4OVS += this.buffersInCodecCount;
                        } else {
                            this.o0000OO0.OooO00o++;
                            o0000Ooo(OooOoOO, this.buffersInCodecCount);
                        }
                        if (!Oooo0o0()) {
                            return false;
                        }
                        OoooOoO();
                        return false;
                    } else if (j10 >= -30000 || z2) {
                        if (C4650Oooo0o0.HISPj7KHQ7 >= 21) {
                            if (j10 < 50000) {
                                C4686OooO0OO oooO0OO4 = this.frameMetadataListener;
                                if (oooO0OO4 != null) {
                                    oooO0OO4.eyd3OXAZgV(j7, Wja3o2vx62, oooo000, OoooO0());
                                }
                                o00000OO(oooO0OO2, i5, Wja3o2vx62);
                                o00000oO(j10);
                                return true;
                            }
                        } else if (j10 < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
                            if (j10 > 11000) {
                                try {
                                    Thread.sleep((j10 - 10000) / 1000);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    return false;
                                }
                            }
                            C4686OooO0OO oooO0OO5 = this.frameMetadataListener;
                            if (oooO0OO5 != null) {
                                oooO0OO5.eyd3OXAZgV(j7, Wja3o2vx62, oooo000, OoooO0());
                            }
                            o00000O(oooO0OO2, i5);
                            o00000oO(j10);
                            return true;
                        }
                        return false;
                    } else {
                        if (z6) {
                            o00000o0(oooO0OO2, i5);
                        } else {
                            C3595DxDJysLV5r.OooOO0("dropVideoBuffer");
                            oooO0OO2.OooO00o(i5, false);
                            C3595DxDJysLV5r.OooOo00();
                            o0000Ooo(0, 1);
                        }
                        o00000oO(j10);
                        return true;
                    }
                }
            } else if (j8 >= -30000) {
                return false;
            } else {
                o00000o0(oooO0OO2, i5);
                o00000oO(j8);
                return true;
            }
        } else {
            o00000o0(oooO0OO2, i5);
            return true;
        }
    }
}
