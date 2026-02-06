package oOOO0O0O.oo0oOO0;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.video.MediaCodecVideoDecoderException;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.cWbN6pumKk;
import com.inmobi.commons.core.configs.CrashConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O000.C1868OooO0oO;
import oOOO0O0O.o00O000.C1907OooooOO;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1915OooOOo0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.o00O00o0.C1973OooOoO0;
import oOOO0O0O.o00O00o0.OooO00o;
import oOOO0O0O.o00O00o0.OooOo;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O00o0.OyIbF7L6XB;
import oOOO0O0O.o00O0O00.C2066OooO0Oo;
import oOOO0O0O.o00O0O00.C2071OooOOOo;
import oOOO0O0O.o00O0O00.C2076OooOo0O;
import oOOO0O0O.o00O0O00.OooO0O0;
import oOOO0O0O.o00O0O00.OooO0o;
import oOOO0O0O.o00O0O00.OooOOO;
import oOOO0O0O.o00O0O00.OooOOOO;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.oo0oOO0.OooO0o0  reason: case insensitive filesystem */
public final class C3535OooO0o0 extends OooOOO implements OooO {
    private static final int HEVC_MAX_INPUT_SIZE_THRESHOLD = 2097152;
    private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5f;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final long MIN_EARLY_US_LATE_THRESHOLD = -30000;
    private static final long MIN_EARLY_US_VERY_LATE_THRESHOLD = -500000;
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final String TAG = "MediaCodecVideoRenderer";
    private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private int buffersInCodecCount;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private OooO0OO codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    private final Context context;
    private C1907OooooOO decodedVideoSize;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    /* access modifiers changed from: private */
    public Surface displaySurface;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private final C3542OooOOoo eventDispatcher;
    private C3536OooO0oO frameMetadataListener;
    private boolean hasSetVideoSink;
    private boolean haveReportedFirstFrameRenderedForCurrentSurface;
    private long lastFrameReleaseTimeNs;
    private final int maxDroppedFramesToNotify = 50;
    public C3534OooO0Oo o0000OO;
    private C1915OooOOo0 outputResolution;
    private final boolean ownsVideoSink;
    private PlaceholderSurface placeholderSurface;
    private int rendererPriority;
    private C1907OooooOO reportedVideoSize;
    private int scalingMode;
    private long totalVideoFrameProcessingOffsetUs;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    private List<C1868OooO0oO> videoEffects;
    private int videoFrameProcessingOffsetCount;
    private final OooOO0 videoFrameReleaseControl;
    private final C3537OooO0oo videoFrameReleaseInfo;
    private C3544OooOo0O videoSink;
    private final C3545OooOo0o videoSinkProvider = null;

    public C3535OooO0o0(Context context2, OooO0O0 oooO0O0, OooOOOO oooOOOO, long j, boolean z, Handler handler, OooOo oooOo) {
        super(2, oooO0O0, oooOOOO, z, 30.0f);
        Context applicationContext = context2.getApplicationContext();
        this.context = applicationContext;
        this.eventDispatcher = new C3542OooOOoo(handler, oooOo);
        this.ownsVideoSink = true;
        this.videoFrameReleaseControl = new OooOO0(applicationContext, this, j);
        this.videoFrameReleaseInfo = new C3537OooO0oo();
        this.deviceNeedsNoPostProcessWorkaround = "NVIDIA".equals(C1919OooOo0o.eyd3OXAZgV);
        this.outputResolution = C1915OooOOo0.HISPj7KHQ7;
        this.scalingMode = 1;
        this.decodedVideoSize = C1907OooooOO.BsUTWEAMAI;
        this.tunnelingAudioSessionId = 0;
        this.reportedVideoSize = null;
        this.rendererPriority = -1000;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0070, code lost:
        if (r9.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_H265) == false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0026, code lost:
        r12 = ((java.lang.Integer) r12.first).intValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int o0000OO(oOOO0O0O.o00O0O00.OooO0o r11, androidx.media3.common.Wja3o2vx62 r12) {
        /*
            r0 = 3
            r1 = 4
            java.lang.String r2 = "video/hevc"
            java.lang.String r3 = "video/avc"
            r4 = 2
            r5 = 1
            int r6 = r12.OooOO0O
            r7 = -1
            if (r6 == r7) goto L_0x00d8
            int r8 = r12.OooOO0o
            if (r8 != r7) goto L_0x0013
            goto L_0x00d8
        L_0x0013:
            java.lang.String r9 = r12.OooO0o0
            r9.getClass()
            java.lang.String r10 = "video/dolby-vision"
            boolean r10 = r10.equals(r9)
            if (r10 == 0) goto L_0x0039
            android.util.Pair r12 = oOOO0O0O.o00O0O00.C2076OooOo0O.DxDJysLV5r(r12)
            if (r12 == 0) goto L_0x0038
            java.lang.Object r12 = r12.first
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r9 = 512(0x200, float:7.175E-43)
            if (r12 == r9) goto L_0x0036
            if (r12 == r5) goto L_0x0036
            if (r12 != r4) goto L_0x0038
        L_0x0036:
            r9 = r3
            goto L_0x0039
        L_0x0038:
            r9 = r2
        L_0x0039:
            int r12 = r9.hashCode()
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
            boolean r12 = r9.equals(r12)
            if (r12 != 0) goto L_0x004b
            goto L_0x0040
        L_0x004b:
            r4 = 6
            goto L_0x0088
        L_0x004d:
            java.lang.String r12 = "video/x-vnd.on2.vp8"
            boolean r12 = r9.equals(r12)
            if (r12 != 0) goto L_0x0056
            goto L_0x0040
        L_0x0056:
            r4 = 5
            goto L_0x0088
        L_0x0058:
            boolean r12 = r9.equals(r3)
            if (r12 != 0) goto L_0x005f
            goto L_0x0040
        L_0x005f:
            r4 = r1
            goto L_0x0088
        L_0x0061:
            java.lang.String r12 = "video/mp4v-es"
            boolean r12 = r9.equals(r12)
            if (r12 != 0) goto L_0x006a
            goto L_0x0040
        L_0x006a:
            r4 = r0
            goto L_0x0088
        L_0x006c:
            boolean r12 = r9.equals(r2)
            if (r12 != 0) goto L_0x0088
            goto L_0x0040
        L_0x0073:
            java.lang.String r12 = "video/av01"
            boolean r12 = r9.equals(r12)
            if (r12 != 0) goto L_0x007c
            goto L_0x0040
        L_0x007c:
            r4 = r5
            goto L_0x0088
        L_0x007e:
            java.lang.String r12 = "video/3gpp"
            boolean r12 = r9.equals(r12)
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
            java.lang.String r12 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r
            java.lang.String r0 = "BRAVIA 4K 2015"
            boolean r0 = r0.equals(r12)
            if (r0 != 0) goto L_0x00c9
            java.lang.String r0 = "Amazon"
            java.lang.String r2 = oOOO0O0O.o00O00O.C1919OooOo0o.eyd3OXAZgV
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
            int r12 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r6, r11)
            int r11 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r8, r11)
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.C3535OooO0o0.o0000OO(oOOO0O0O.o00O0O00.OooO0o, androidx.media3.common.Wja3o2vx62):int");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:424:0x074f, code lost:
        if (r14.equals("A10-70L") == false) goto L_0x0123;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:505:0x08b7, code lost:
        if (r1.equals("JSN-L21") == false) goto L_0x08b9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean o0000OO0(java.lang.String r17) {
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
            java.lang.Class<oOOO0O0O.oo0oOO0.OooO0o0> r12 = oOOO0O0O.oo0oOO0.C3535OooO0o0.class
            monitor-enter(r12)
            boolean r14 = evaluatedDeviceNeedsSetOutputSurfaceWorkaround     // Catch:{ all -> 0x08be }
            if (r14 != 0) goto L_0x08c0
            int r14 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7     // Catch:{ all -> 0x08be }
            if (r14 > r3) goto L_0x0092
            java.lang.String r15 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62     // Catch:{ all -> 0x08be }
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
            java.lang.String r15 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62     // Catch:{ all -> 0x08be }
            boolean r1 = r1.equals(r15)     // Catch:{ all -> 0x08be }
            if (r1 == 0) goto L_0x009f
            goto L_0x008f
        L_0x009f:
            java.lang.String r1 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r     // Catch:{ all -> 0x08be }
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
            java.lang.String r14 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62     // Catch:{ all -> 0x08be }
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.C3535OooO0o0.o0000OO0(java.lang.String):boolean");
    }

    public static List o0000OOO(Context context2, OooOOOO oooOOOO, Wja3o2vx62 wja3o2vx62, boolean z, boolean z2) {
        List list;
        String str = wja3o2vx62.OooO0o0;
        if (str == null) {
            return ImmutableList.of();
        }
        if (C1919OooOo0o.HISPj7KHQ7 >= 26 && "video/dolby-vision".equals(str) && !OooO0O0.HISPj7KHQ7(context2)) {
            String Wja3o2vx62 = C2076OooOo0O.Wja3o2vx62(wja3o2vx62);
            if (Wja3o2vx62 == null) {
                list = ImmutableList.of();
            } else {
                ((C1956SJowARcXwM) oooOOOO).getClass();
                list = C2076OooOo0O.BsUTWEAMAI(Wja3o2vx62, z, z2);
            }
            if (!list.isEmpty()) {
                return list;
            }
        }
        return C2076OooOo0O.cWbN6pumKk(oooOOOO, wja3o2vx62, z, z2);
    }

    public static int o0000OOo(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.OooO0o == -1) {
            return o0000OO(oooO0o, wja3o2vx62);
        }
        List list = wja3o2vx62.OooO0oo;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ((byte[]) list.get(i2)).length;
        }
        return wja3o2vx62.OooO0o + i;
    }

    public final void OooOo(long j, boolean z) {
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).HISPj7KHQ7(true);
            ((cWbN6pumKk) this.videoSink).OooO0O0(o0OoOo0());
        }
        super.OooOo(j, z);
        if (this.videoSink == null) {
            this.videoFrameReleaseControl.OooO00o();
        }
        if (z) {
            this.videoFrameReleaseControl.DxDJysLV5r(false);
        }
        o0000Oo();
        this.consecutiveDroppedFrameCount = 0;
    }

    public final void OooOo0O() {
        this.reportedVideoSize = null;
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).HISPj7KHQ7.videoFrameReleaseControl.BsUTWEAMAI(0);
        } else {
            this.videoFrameReleaseControl.BsUTWEAMAI(0);
        }
        o0000Oo();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.o0000OO = null;
        try {
            super.OooOo0O();
        } finally {
            this.eventDispatcher.OooO0Oo(this.o0000OO0);
            this.eventDispatcher.OooOO0O(C1907OooooOO.BsUTWEAMAI);
        }
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [oOOO0O0O.o00O00o0.OyIbF7L6XB, java.lang.Object] */
    public final void OooOo0o(boolean z, boolean z2) {
        this.o0000OO0 = new Object();
        boolean z3 = OooO0oo().Wja3o2vx62;
        C8253OooO0Oo.OooOOO0(!z3 || this.tunnelingAudioSessionId != 0);
        if (this.tunneling != z3) {
            this.tunneling = z3;
            o00000O();
        }
        this.eventDispatcher.OooO0o(this.o0000OO0);
        if (!this.hasSetVideoSink) {
            if ((this.videoEffects != null || !this.ownsVideoSink) && this.videoSink == null) {
                Object obj = this.videoSinkProvider;
                if (obj == null) {
                    Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(this.context, this.videoFrameReleaseControl);
                    wja3o2vx62.R7N8DF4OVS(OooO0oO());
                    obj = wja3o2vx62.BsUTWEAMAI();
                }
                this.videoSink = ((SJowARcXwM) obj).OooO0oO();
            }
            this.hasSetVideoSink = true;
        }
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).OooO00o(new C3471R7N8DF4OVS(this, 28), cWbN6pumKk.HISPj7KHQ7());
            C3536OooO0oO oooO0oO = this.frameMetadataListener;
            if (oooO0oO != null) {
                SJowARcXwM.DxDJysLV5r(((cWbN6pumKk) this.videoSink).HISPj7KHQ7, oooO0oO);
            }
            if (this.displaySurface != null && !this.outputResolution.equals(C1915OooOOo0.HISPj7KHQ7)) {
                ((cWbN6pumKk) this.videoSink).HISPj7KHQ7.OooOO0(this.displaySurface, this.outputResolution);
            }
            SJowARcXwM.BsUTWEAMAI(((cWbN6pumKk) this.videoSink).HISPj7KHQ7, o00O0O());
            List<C1868OooO0oO> list = this.videoEffects;
            if (list != null) {
                ((cWbN6pumKk) this.videoSink).OooO0OO(list);
            }
            ((cWbN6pumKk) this.videoSink).HISPj7KHQ7.videoFrameReleaseControl.R7N8DF4OVS(z2);
            return;
        }
        this.videoFrameReleaseControl.OooO0OO(OooO0oO());
        this.videoFrameReleaseControl.R7N8DF4OVS(z2);
    }

    public final void OooOoO0() {
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null && this.ownsVideoSink) {
            ((cWbN6pumKk) oooOo0O).HISPj7KHQ7.OooO0oo();
        }
    }

    public final void OooOoOO() {
        try {
            super.OooOoOO();
        } finally {
            this.hasSetVideoSink = false;
            if (this.placeholderSurface != null) {
                o0000o0O();
            }
        }
    }

    public final void OooOoo() {
        if (this.droppedFrames > 0) {
            OooO0oO();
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
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).HISPj7KHQ7.videoFrameReleaseControl.OyIbF7L6XB();
        } else {
            this.videoFrameReleaseControl.OyIbF7L6XB();
        }
    }

    public final void OooOoo0() {
        this.droppedFrames = 0;
        OooO0oO();
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.totalVideoFrameProcessingOffsetUs = 0;
        this.videoFrameProcessingOffsetCount = 0;
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).HISPj7KHQ7.videoFrameReleaseControl.SJowARcXwM();
        } else {
            this.videoFrameReleaseControl.SJowARcXwM();
        }
    }

    public final OooO00o OoooO0(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        OooO00o Wja3o2vx62 = oooO0o.Wja3o2vx62(wja3o2vx62, wja3o2vx622);
        OooO0OO oooO0OO = this.codecMaxValues;
        oooO0OO.getClass();
        int i = wja3o2vx622.OooOO0O;
        int i2 = oooO0OO.HISPj7KHQ7;
        int i3 = Wja3o2vx62.BsUTWEAMAI;
        if (i > i2 || wja3o2vx622.OooOO0o > oooO0OO.Wja3o2vx62) {
            i3 |= 256;
        }
        if (o0000OOo(oooO0o, wja3o2vx622) > oooO0OO.eyd3OXAZgV) {
            i3 |= 64;
        }
        int i4 = i3;
        return new OooO00o(oooO0o.HISPj7KHQ7, wja3o2vx62, wja3o2vx622, i4 != 0 ? 0 : Wja3o2vx62.DxDJysLV5r, i4);
    }

    public final MediaCodecDecoderException OoooO0O(IllegalStateException illegalStateException, OooO0o oooO0o) {
        return new MediaCodecVideoDecoderException(illegalStateException, oooO0o, this.displaySurface);
    }

    public final int Ooooo00(C1930R7N8DF4OVS r7n8df4ovs) {
        return (C1919OooOo0o.HISPj7KHQ7 < 34 || !this.tunneling || r7n8df4ovs.o0000Oo0 >= OooOO0()) ? 0 : 32;
    }

    public final boolean OooooO0() {
        return this.tunneling && C1919OooOo0o.HISPj7KHQ7 < 23;
    }

    public final float OooooOO(float f, Wja3o2vx62[] wja3o2vx62Arr) {
        float f2 = -1.0f;
        for (Wja3o2vx62 wja3o2vx62 : wja3o2vx62Arr) {
            float f3 = wja3o2vx62.OooOOO0;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    public final ArrayList Oooooo0(OooOOOO oooOOOO, Wja3o2vx62 wja3o2vx62, boolean z) {
        List o0000OOO = o0000OOO(this.context, oooOOOO, wja3o2vx62, z, this.tunneling);
        int i = C2076OooOo0O.HISPj7KHQ7;
        ArrayList arrayList = new ArrayList(o0000OOO);
        Collections.sort(arrayList, new C2071OooOOOo(new com.facebook.gamingservices.Wja3o2vx62(wja3o2vx62, 15), 0));
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0269  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0276  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0287  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0298  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x02cd  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x02dd  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0174  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01fa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00O0O00.OooO00o Ooooooo(oOOO0O0O.o00O0O00.OooO0o r26, androidx.media3.common.Wja3o2vx62 r27, android.media.MediaCrypto r28, float r29) {
        /*
            r25 = this;
            r0 = r25
            r2 = r26
            r4 = r27
            r1 = r29
            androidx.media3.exoplayer.video.PlaceholderSurface r3 = r0.placeholderSurface
            boolean r5 = r2.R7N8DF4OVS
            if (r3 == 0) goto L_0x0015
            boolean r3 = r3.o0000OO0
            if (r3 == r5) goto L_0x0015
            r25.o0000o0O()
        L_0x0015:
            androidx.media3.common.Wja3o2vx62[] r3 = r25.OooOOOO()
            int r6 = r4.OooOO0O
            int r7 = o0000OOo(r26, r27)
            int r8 = r3.length
            r9 = 1
            float r12 = r4.OooOOO0
            int r13 = r4.OooOO0O
            oOOO0O0O.o00O000.OooO0OO r14 = r4.OooOOo
            int r15 = r4.OooOO0o
            r10 = -1
            if (r8 != r9) goto L_0x004c
            if (r7 == r10) goto L_0x003d
            int r3 = o0000OO(r26, r27)
            if (r3 == r10) goto L_0x003d
            float r7 = (float) r7
            r8 = 1069547520(0x3fc00000, float:1.5)
            float r7 = r7 * r8
            int r7 = (int) r7
            int r7 = java.lang.Math.min(r7, r3)
        L_0x003d:
            oOOO0O0O.oo0oOO0.OooO0OO r3 = new oOOO0O0O.oo0oOO0.OooO0OO
            r3.<init>(r6, r15, r7)
            r20 = r5
            r18 = r13
            r16 = r14
            r17 = r15
            goto L_0x01bb
        L_0x004c:
            int r8 = r3.length
            r11 = r15
            r9 = 0
            r16 = 0
        L_0x0051:
            if (r9 >= r8) goto L_0x00a8
            r10 = r3[r9]
            r18 = r3
            if (r14 == 0) goto L_0x006a
            oOOO0O0O.o00O000.OooO0OO r3 = r10.OooOOo
            if (r3 != 0) goto L_0x006a
            oOOO0O0O.o00O000.OooOO0O r3 = new oOOO0O0O.o00O000.OooOO0O
            r3.<init>(r10)
            r3.Oooo00O(r14)
            androidx.media3.common.Wja3o2vx62 r10 = new androidx.media3.common.Wja3o2vx62
            r10.<init>(r3)
        L_0x006a:
            oOOO0O0O.o00O00o0.OooO00o r3 = r2.Wja3o2vx62(r4, r10)
            int r3 = r3.DxDJysLV5r
            if (r3 == 0) goto L_0x0099
            int r3 = r10.OooOO0o
            r19 = r8
            int r8 = r10.OooOO0O
            r20 = r5
            r5 = -1
            if (r8 == r5) goto L_0x0083
            if (r3 != r5) goto L_0x0080
            goto L_0x0083
        L_0x0080:
            r17 = 0
            goto L_0x0085
        L_0x0083:
            r17 = 1
        L_0x0085:
            r16 = r16 | r17
            int r6 = java.lang.Math.max(r6, r8)
            int r11 = java.lang.Math.max(r11, r3)
            int r3 = o0000OOo(r2, r10)
            int r3 = java.lang.Math.max(r7, r3)
            r7 = r3
            goto L_0x009e
        L_0x0099:
            r20 = r5
            r19 = r8
            r5 = -1
        L_0x009e:
            int r9 = r9 + 1
            r10 = r5
            r3 = r18
            r8 = r19
            r5 = r20
            goto L_0x0051
        L_0x00a8:
            r20 = r5
            if (r16 == 0) goto L_0x01b0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Resolutions unknown. Codec max resolution: "
            r3.<init>(r5)
            r3.append(r6)
            java.lang.String r5 = "x"
            r3.append(r5)
            r3.append(r11)
            java.lang.String r3 = r3.toString()
            java.lang.String r8 = "MediaCodecVideoRenderer"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r8, r3)
            if (r15 <= r13) goto L_0x00cb
            r3 = 1
            goto L_0x00cc
        L_0x00cb:
            r3 = 0
        L_0x00cc:
            if (r3 == 0) goto L_0x00d0
            r9 = r15
            goto L_0x00d1
        L_0x00d0:
            r9 = r13
        L_0x00d1:
            if (r3 == 0) goto L_0x00d5
            r10 = r13
            goto L_0x00d6
        L_0x00d5:
            r10 = r15
        L_0x00d6:
            float r1 = (float) r10
            r16 = r14
            float r14 = (float) r9
            float r1 = r1 / r14
            int[] r14 = STANDARD_LONG_EDGE_VIDEO_PX
            r17 = r15
            int r15 = r14.length
            r18 = r13
            r13 = 0
        L_0x00e3:
            if (r13 >= r15) goto L_0x0171
            r19 = r15
            r15 = r14[r13]
            r21 = r14
            float r14 = (float) r15
            float r14 = r14 * r1
            int r14 = (int) r14
            if (r15 <= r9) goto L_0x0171
            if (r14 > r10) goto L_0x00f4
            goto L_0x0171
        L_0x00f4:
            r22 = r1
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r23 = r9
            r9 = 21
            if (r1 < r9) goto L_0x013d
            if (r3 == 0) goto L_0x0102
            r1 = r14
            goto L_0x0103
        L_0x0102:
            r1 = r15
        L_0x0103:
            if (r3 == 0) goto L_0x0106
            goto L_0x0107
        L_0x0106:
            r15 = r14
        L_0x0107:
            android.media.MediaCodecInfo$CodecCapabilities r9 = r2.DxDJysLV5r
            if (r9 != 0) goto L_0x010f
        L_0x010b:
            r24 = r10
            r10 = 0
            goto L_0x012f
        L_0x010f:
            android.media.MediaCodecInfo$VideoCapabilities r9 = r9.getVideoCapabilities()
            if (r9 != 0) goto L_0x0116
            goto L_0x010b
        L_0x0116:
            int r14 = r9.getWidthAlignment()
            int r9 = r9.getHeightAlignment()
            r24 = r10
            android.graphics.Point r10 = new android.graphics.Point
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r1, r14)
            int r1 = r1 * r14
            int r14 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r15, r9)
            int r14 = r14 * r9
            r10.<init>(r1, r14)
        L_0x012f:
            if (r10 == 0) goto L_0x0163
            int r1 = r10.x
            int r9 = r10.y
            double r14 = (double) r12
            boolean r1 = r2.R7N8DF4OVS(r1, r9, r14)
            if (r1 == 0) goto L_0x0163
            goto L_0x0172
        L_0x013d:
            r24 = r10
            r1 = 16
            int r9 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r15, r1)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x0171 }
            int r9 = r9 * r1
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r14, r1)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x0171 }
            int r10 = r10 * r1
            int r1 = r9 * r10
            int r14 = oOOO0O0O.o00O0O00.C2076OooOo0O.OooO00o()     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x0171 }
            if (r1 > r14) goto L_0x0163
            android.graphics.Point r1 = new android.graphics.Point     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x0171 }
            if (r3 == 0) goto L_0x0159
            r13 = r10
            goto L_0x015a
        L_0x0159:
            r13 = r9
        L_0x015a:
            if (r3 == 0) goto L_0x015d
            goto L_0x015e
        L_0x015d:
            r9 = r10
        L_0x015e:
            r1.<init>(r13, r9)     // Catch:{ MediaCodecUtil$DecoderQueryException -> 0x0171 }
            r10 = r1
            goto L_0x0172
        L_0x0163:
            int r13 = r13 + 1
            r15 = r19
            r14 = r21
            r1 = r22
            r9 = r23
            r10 = r24
            goto L_0x00e3
        L_0x0171:
            r10 = 0
        L_0x0172:
            if (r10 == 0) goto L_0x01b6
            int r1 = r10.x
            int r6 = java.lang.Math.max(r6, r1)
            int r1 = r10.y
            int r11 = java.lang.Math.max(r11, r1)
            oOOO0O0O.o00O000.OooOO0O r1 = new oOOO0O0O.o00O000.OooOO0O
            r1.<init>(r4)
            r1.o00O0O(r6)
            r1.Oooo(r11)
            androidx.media3.common.Wja3o2vx62 r3 = new androidx.media3.common.Wja3o2vx62
            r3.<init>(r1)
            int r1 = o0000OO(r2, r3)
            int r7 = java.lang.Math.max(r7, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Codec max resolution adjusted to: "
            r1.<init>(r3)
            r1.append(r6)
            r1.append(r5)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r8, r1)
            goto L_0x01b6
        L_0x01b0:
            r18 = r13
            r16 = r14
            r17 = r15
        L_0x01b6:
            oOOO0O0O.oo0oOO0.OooO0OO r3 = new oOOO0O0O.oo0oOO0.OooO0OO
            r3.<init>(r6, r11, r7)
        L_0x01bb:
            r0.codecMaxValues = r3
            boolean r1 = r0.deviceNeedsNoPostProcessWorkaround
            boolean r5 = r0.tunneling
            if (r5 == 0) goto L_0x01c6
            int r5 = r0.tunnelingAudioSessionId
            goto L_0x01c7
        L_0x01c6:
            r5 = 0
        L_0x01c7:
            android.media.MediaFormat r6 = new android.media.MediaFormat
            r6.<init>()
            java.lang.String r7 = "mime"
            java.lang.String r8 = r2.eyd3OXAZgV
            r6.setString(r7, r8)
            java.lang.String r7 = "width"
            r8 = r18
            r6.setInteger(r7, r8)
            java.lang.String r7 = "height"
            r8 = r17
            r6.setInteger(r7, r8)
            java.util.List r7 = r4.OooO0oo
            oOOO0O0O.o00O00O.C1912OooOO0o.Wja3o2vx62(r6, r7)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r8 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r8 == 0) goto L_0x01f1
            java.lang.String r8 = "frame-rate"
            r6.setFloat(r8, r12)
        L_0x01f1:
            java.lang.String r8 = "rotation-degrees"
            int r9 = r4.OooOOO
            oOOO0O0O.o00O00O.C1912OooOO0o.HISPj7KHQ7(r6, r8, r9)
            if (r16 == 0) goto L_0x021e
            java.lang.String r8 = "color-transfer"
            r9 = r16
            int r10 = r9.eyd3OXAZgV
            oOOO0O0O.o00O00O.C1912OooOO0o.HISPj7KHQ7(r6, r8, r10)
            java.lang.String r8 = "color-standard"
            int r10 = r9.HISPj7KHQ7
            oOOO0O0O.o00O00O.C1912OooOO0o.HISPj7KHQ7(r6, r8, r10)
            java.lang.String r8 = "color-range"
            int r10 = r9.Wja3o2vx62
            oOOO0O0O.o00O00O.C1912OooOO0o.HISPj7KHQ7(r6, r8, r10)
            byte[] r8 = r9.DxDJysLV5r
            if (r8 == 0) goto L_0x021e
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.wrap(r8)
            java.lang.String r9 = "hdr-static-info"
            r6.setByteBuffer(r9, r8)
        L_0x021e:
            java.lang.String r8 = "video/dolby-vision"
            java.lang.String r9 = r4.OooO0o0
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x023b
            android.util.Pair r8 = oOOO0O0O.o00O0O00.C2076OooOo0O.DxDJysLV5r(r27)
            if (r8 == 0) goto L_0x023b
            java.lang.Object r8 = r8.first
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            java.lang.String r9 = "profile"
            oOOO0O0O.o00O00O.C1912OooOO0o.HISPj7KHQ7(r6, r9, r8)
        L_0x023b:
            int r8 = r3.HISPj7KHQ7
            java.lang.String r9 = "max-width"
            r6.setInteger(r9, r8)
            java.lang.String r8 = "max-height"
            int r9 = r3.Wja3o2vx62
            r6.setInteger(r8, r9)
            java.lang.String r8 = "max-input-size"
            int r3 = r3.eyd3OXAZgV
            oOOO0O0O.o00O00O.C1912OooOO0o.HISPj7KHQ7(r6, r8, r3)
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r8 = 23
            if (r3 < r8) goto L_0x0267
            java.lang.String r8 = "priority"
            r9 = 0
            r6.setInteger(r8, r9)
            r8 = r29
            int r7 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r7 == 0) goto L_0x0267
            java.lang.String r7 = "operating-rate"
            r6.setFloat(r7, r8)
        L_0x0267:
            if (r1 == 0) goto L_0x0276
            java.lang.String r1 = "no-post-process"
            r7 = 1
            r6.setInteger(r1, r7)
            java.lang.String r1 = "auto-frc"
            r8 = 0
            r6.setInteger(r1, r8)
            goto L_0x0277
        L_0x0276:
            r7 = 1
        L_0x0277:
            if (r5 == 0) goto L_0x0283
            java.lang.String r1 = "tunneled-playback"
            r6.setFeatureEnabled(r1, r7)
            java.lang.String r1 = "audio-session-id"
            r6.setInteger(r1, r5)
        L_0x0283:
            r1 = 35
            if (r3 < r1) goto L_0x0294
            int r1 = r0.rendererPriority
            int r1 = -r1
            r3 = 0
            int r1 = java.lang.Math.max(r3, r1)
            java.lang.String r3 = "importance"
            r6.setInteger(r3, r1)
        L_0x0294:
            android.view.Surface r1 = r0.displaySurface
            if (r1 != 0) goto L_0x02b7
            boolean r1 = r25.o0000oOO(r26)
            if (r1 == 0) goto L_0x02b1
            androidx.media3.exoplayer.video.PlaceholderSurface r1 = r0.placeholderSurface
            if (r1 != 0) goto L_0x02ac
            android.content.Context r1 = r0.context
            r3 = r20
            androidx.media3.exoplayer.video.PlaceholderSurface r1 = androidx.media3.exoplayer.video.PlaceholderSurface.eyd3OXAZgV(r1, r3)
            r0.placeholderSurface = r1
        L_0x02ac:
            androidx.media3.exoplayer.video.PlaceholderSurface r1 = r0.placeholderSurface
            r0.displaySurface = r1
            goto L_0x02b7
        L_0x02b1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x02b7:
            oOOO0O0O.oo0oOO0.OooOo0O r1 = r0.videoSink
            if (r1 == 0) goto L_0x02c9
            oOOO0O0O.oo0oOO0.cWbN6pumKk r1 = (oOOO0O0O.oo0oOO0.cWbN6pumKk) r1
            boolean r1 = r1.Wja3o2vx62()
            if (r1 != 0) goto L_0x02c9
            java.lang.String r1 = "allow-frame-drop"
            r3 = 0
            r6.setInteger(r1, r3)
        L_0x02c9:
            oOOO0O0O.oo0oOO0.OooOo0O r1 = r0.videoSink
            if (r1 != 0) goto L_0x02dd
            android.view.Surface r5 = r0.displaySurface
            oOOO0O0O.o00O0O00.OooO00o r7 = new oOOO0O0O.o00O0O00.OooO00o
            r1 = r7
            r2 = r26
            r3 = r6
            r4 = r27
            r6 = r28
            r1.<init>(r2, r3, r4, r5, r6)
            return r7
        L_0x02dd:
            r1 = 0
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r1)
            r1 = 0
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r1)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.C3535OooO0o0.Ooooooo(oOOO0O0O.o00O0O00.OooO0o, androidx.media3.common.Wja3o2vx62, android.media.MediaCrypto, float):oOOO0O0O.o00O0O00.OooO00o");
    }

    public final void Wja3o2vx62(float f, float f2) {
        super.Wja3o2vx62(f, f2);
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            SJowARcXwM.BsUTWEAMAI(((cWbN6pumKk) oooOo0O).HISPj7KHQ7, f);
        } else {
            this.videoFrameReleaseControl.OooO0o(f);
        }
    }

    public final void eyd3OXAZgV() {
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).HISPj7KHQ7.videoFrameReleaseControl.HISPj7KHQ7();
        } else {
            this.videoFrameReleaseControl.HISPj7KHQ7();
        }
    }

    public final String getName() {
        return TAG;
    }

    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(int r6, java.lang.Object r7) {
        /*
            r5 = this;
            r0 = 0
            r1 = 1
            if (r6 == r1) goto L_0x00dc
            r1 = 7
            if (r6 == r1) goto L_0x00c8
            r1 = 10
            if (r6 == r1) goto L_0x00b0
            r1 = 16
            if (r6 == r1) goto L_0x0081
            r0 = 4
            if (r6 == r0) goto L_0x0069
            r0 = 5
            if (r6 == r0) goto L_0x0059
            r0 = 13
            if (r6 == r0) goto L_0x0047
            r0 = 14
            if (r6 == r0) goto L_0x0022
            super.handleMessage(r6, r7)
            goto L_0x017d
        L_0x0022:
            r7.getClass()
            oOOO0O0O.o00O00O.OooOOo0 r7 = (oOOO0O0O.o00O00O.C1915OooOOo0) r7
            int r6 = r7.Wja3o2vx62()
            if (r6 == 0) goto L_0x017d
            int r6 = r7.HISPj7KHQ7()
            if (r6 == 0) goto L_0x017d
            r5.outputResolution = r7
            oOOO0O0O.oo0oOO0.OooOo0O r6 = r5.videoSink
            if (r6 == 0) goto L_0x017d
            android.view.Surface r0 = r5.displaySurface
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r0)
            oOOO0O0O.oo0oOO0.cWbN6pumKk r6 = (oOOO0O0O.oo0oOO0.cWbN6pumKk) r6
            oOOO0O0O.oo0oOO0.SJowARcXwM r6 = r6.HISPj7KHQ7
            r6.OooOO0(r0, r7)
            goto L_0x017d
        L_0x0047:
            r7.getClass()
            java.util.List r7 = (java.util.List) r7
            r5.videoEffects = r7
            oOOO0O0O.oo0oOO0.OooOo0O r6 = r5.videoSink
            if (r6 == 0) goto L_0x017d
            oOOO0O0O.oo0oOO0.cWbN6pumKk r6 = (oOOO0O0O.oo0oOO0.cWbN6pumKk) r6
            r6.OooO0OO(r7)
            goto L_0x017d
        L_0x0059:
            oOOO0O0O.oo0oOO0.OooOO0 r6 = r5.videoFrameReleaseControl
            r7.getClass()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r6.OooO0O0(r7)
            goto L_0x017d
        L_0x0069:
            r7.getClass()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.scalingMode = r6
            oOOO0O0O.o00O0O00.OooO0Oo r6 = r5.OoooOoo()
            if (r6 == 0) goto L_0x017d
            int r7 = r5.scalingMode
            r6.setVideoScalingMode(r7)
            goto L_0x017d
        L_0x0081:
            r7.getClass()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.rendererPriority = r6
            oOOO0O0O.o00O0O00.OooO0Oo r6 = r5.OoooOoo()
            if (r6 != 0) goto L_0x0094
            goto L_0x017d
        L_0x0094:
            int r7 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r1 = 35
            if (r7 < r1) goto L_0x017d
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            int r1 = r5.rendererPriority
            int r1 = -r1
            int r0 = java.lang.Math.max(r0, r1)
            java.lang.String r1 = "importance"
            r7.putInt(r1, r0)
            r6.HISPj7KHQ7(r7)
            goto L_0x017d
        L_0x00b0:
            r7.getClass()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            int r7 = r5.tunnelingAudioSessionId
            if (r7 == r6) goto L_0x017d
            r5.tunnelingAudioSessionId = r6
            boolean r6 = r5.tunneling
            if (r6 == 0) goto L_0x017d
            r5.o00000O()
            goto L_0x017d
        L_0x00c8:
            r7.getClass()
            oOOO0O0O.oo0oOO0.OooO0oO r7 = (oOOO0O0O.oo0oOO0.C3536OooO0oO) r7
            r5.frameMetadataListener = r7
            oOOO0O0O.oo0oOO0.OooOo0O r6 = r5.videoSink
            if (r6 == 0) goto L_0x017d
            oOOO0O0O.oo0oOO0.cWbN6pumKk r6 = (oOOO0O0O.oo0oOO0.cWbN6pumKk) r6
            oOOO0O0O.oo0oOO0.SJowARcXwM r6 = r6.HISPj7KHQ7
            oOOO0O0O.oo0oOO0.SJowARcXwM.DxDJysLV5r(r6, r7)
            goto L_0x017d
        L_0x00dc:
            boolean r6 = r7 instanceof android.view.Surface
            r2 = 0
            if (r6 == 0) goto L_0x00e4
            android.view.Surface r7 = (android.view.Surface) r7
            goto L_0x00e5
        L_0x00e4:
            r7 = r2
        L_0x00e5:
            if (r7 != 0) goto L_0x0103
            androidx.media3.exoplayer.video.PlaceholderSurface r6 = r5.placeholderSurface
            if (r6 == 0) goto L_0x00ed
            r7 = r6
            goto L_0x0103
        L_0x00ed:
            oOOO0O0O.o00O0O00.OooO0o r6 = r5.Ooooo0o()
            if (r6 == 0) goto L_0x0103
            boolean r3 = r5.o0000oOO(r6)
            if (r3 == 0) goto L_0x0103
            android.content.Context r7 = r5.context
            boolean r6 = r6.R7N8DF4OVS
            androidx.media3.exoplayer.video.PlaceholderSurface r7 = androidx.media3.exoplayer.video.PlaceholderSurface.eyd3OXAZgV(r7, r6)
            r5.placeholderSurface = r7
        L_0x0103:
            android.view.Surface r6 = r5.displaySurface
            if (r6 == r7) goto L_0x0161
            r5.displaySurface = r7
            oOOO0O0O.oo0oOO0.OooOo0O r6 = r5.videoSink
            if (r6 != 0) goto L_0x0112
            oOOO0O0O.oo0oOO0.OooOO0 r6 = r5.videoFrameReleaseControl
            r6.OooO0o0(r7)
        L_0x0112:
            r5.haveReportedFirstFrameRenderedForCurrentSurface = r0
            int r6 = r5.OooOOO0()
            oOOO0O0O.o00O0O00.OooO0Oo r0 = r5.OoooOoo()
            if (r0 == 0) goto L_0x0138
            oOOO0O0O.oo0oOO0.OooOo0O r3 = r5.videoSink
            if (r3 != 0) goto L_0x0138
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r4 = 23
            if (r3 < r4) goto L_0x0132
            if (r7 == 0) goto L_0x0132
            boolean r3 = r5.codecNeedsSetOutputSurfaceWorkaround
            if (r3 != 0) goto L_0x0132
            r0.BsUTWEAMAI(r7)
            goto L_0x0138
        L_0x0132:
            r5.o00000O()
            r5.o00oO0O()
        L_0x0138:
            if (r7 == 0) goto L_0x0150
            androidx.media3.exoplayer.video.PlaceholderSurface r0 = r5.placeholderSurface
            if (r7 == r0) goto L_0x0150
            oOOO0O0O.o00O000.OooooOO r7 = r5.reportedVideoSize
            if (r7 == 0) goto L_0x0147
            oOOO0O0O.oo0oOO0.OooOOoo r0 = r5.eventDispatcher
            r0.OooOO0O(r7)
        L_0x0147:
            r7 = 2
            if (r6 != r7) goto L_0x015d
            oOOO0O0O.oo0oOO0.OooOO0 r6 = r5.videoFrameReleaseControl
            r6.DxDJysLV5r(r1)
            goto L_0x015d
        L_0x0150:
            r5.reportedVideoSize = r2
            oOOO0O0O.oo0oOO0.OooOo0O r6 = r5.videoSink
            if (r6 == 0) goto L_0x015d
            oOOO0O0O.oo0oOO0.cWbN6pumKk r6 = (oOOO0O0O.oo0oOO0.cWbN6pumKk) r6
            oOOO0O0O.oo0oOO0.SJowARcXwM r6 = r6.HISPj7KHQ7
            r6.OooO0o()
        L_0x015d:
            r5.o0000Oo()
            goto L_0x017d
        L_0x0161:
            if (r7 == 0) goto L_0x017d
            androidx.media3.exoplayer.video.PlaceholderSurface r6 = r5.placeholderSurface
            if (r7 == r6) goto L_0x017d
            oOOO0O0O.o00O000.OooooOO r6 = r5.reportedVideoSize
            if (r6 == 0) goto L_0x0170
            oOOO0O0O.oo0oOO0.OooOOoo r7 = r5.eventDispatcher
            r7.OooOO0O(r6)
        L_0x0170:
            android.view.Surface r6 = r5.displaySurface
            if (r6 == 0) goto L_0x017d
            boolean r7 = r5.haveReportedFirstFrameRenderedForCurrentSurface
            if (r7 == 0) goto L_0x017d
            oOOO0O0O.oo0oOO0.OooOOoo r7 = r5.eventDispatcher
            r7.OooO0oo(r6)
        L_0x017d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.C3535OooO0o0.handleMessage(int, java.lang.Object):void");
    }

    public final boolean isEnded() {
        if (super.isEnded()) {
            C3544OooOo0O oooOo0O = this.videoSink;
            if (oooOo0O == null) {
                return true;
            }
            oooOo0O.getClass();
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0026 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isReady() {
        /*
            r4 = this;
            boolean r0 = super.isReady()
            r1 = 1
            if (r0 == 0) goto L_0x0011
            oOOO0O0O.oo0oOO0.OooOo0O r0 = r4.videoSink
            if (r0 == 0) goto L_0x000f
            r0.getClass()
            goto L_0x0011
        L_0x000f:
            r0 = r1
            goto L_0x0012
        L_0x0011:
            r0 = 0
        L_0x0012:
            if (r0 == 0) goto L_0x0027
            androidx.media3.exoplayer.video.PlaceholderSurface r2 = r4.placeholderSurface
            if (r2 == 0) goto L_0x001c
            android.view.Surface r3 = r4.displaySurface
            if (r3 == r2) goto L_0x0026
        L_0x001c:
            oOOO0O0O.o00O0O00.OooO0Oo r2 = r4.OoooOoo()
            if (r2 == 0) goto L_0x0026
            boolean r2 = r4.tunneling
            if (r2 == 0) goto L_0x0027
        L_0x0026:
            return r1
        L_0x0027:
            oOOO0O0O.oo0oOO0.OooOO0 r1 = r4.videoFrameReleaseControl
            boolean r0 = r1.eyd3OXAZgV(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.C3535OooO0o0.isReady():boolean");
    }

    public final boolean o00000(long j, long j2, C2066OooO0Oo oooO0Oo, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Wja3o2vx62 wja3o2vx62) {
        long j4;
        long j5;
        C2066OooO0Oo oooO0Oo2 = oooO0Oo;
        int i4 = i;
        oooO0Oo.getClass();
        long o0OoOo0 = j3 - o0OoOo0();
        int Wja3o2vx62 = this.videoFrameReleaseControl.Wja3o2vx62(j3, j, j2, ooOO(), z2, this.videoFrameReleaseInfo);
        if (Wja3o2vx62 == 4) {
            return false;
        }
        if (z && !z2) {
            o0000oOo(oooO0Oo2, i4);
            return true;
        } else if (this.displaySurface != this.placeholderSurface || this.videoSink != null) {
            C3544OooOo0O oooOo0O = this.videoSink;
            if (oooOo0O != null) {
                try {
                    ((cWbN6pumKk) oooOo0O).OyIbF7L6XB(j, j2);
                    ((cWbN6pumKk) this.videoSink).cWbN6pumKk();
                    return false;
                } catch (VideoSink$VideoSinkException e) {
                    throw OooO0Oo(e, e.format, false, 7001);
                }
            } else if (Wja3o2vx62 == 0) {
                OooO0oO();
                long nanoTime = System.nanoTime();
                C3536OooO0oO oooO0oO = this.frameMetadataListener;
                if (oooO0oO != null) {
                    ((C1973OooOoO0) oooO0oO).BsUTWEAMAI(o0OoOo0, nanoTime, wja3o2vx62, OooooOo());
                }
                if (C1919OooOo0o.HISPj7KHQ7 >= 21) {
                    o0000o(oooO0Oo2, i4, nanoTime);
                } else {
                    o0000o0o(oooO0Oo2, i4);
                }
                o0000ooO(this.videoFrameReleaseInfo.R7N8DF4OVS());
                return true;
            } else if (Wja3o2vx62 == 1) {
                long cWbN6pumKk = this.videoFrameReleaseInfo.cWbN6pumKk();
                long R7N8DF4OVS = this.videoFrameReleaseInfo.R7N8DF4OVS();
                if (C1919OooOo0o.HISPj7KHQ7 >= 21) {
                    if (cWbN6pumKk == this.lastFrameReleaseTimeNs) {
                        o0000oOo(oooO0Oo2, i4);
                        j5 = R7N8DF4OVS;
                    } else {
                        C3536OooO0oO oooO0oO2 = this.frameMetadataListener;
                        if (oooO0oO2 != null) {
                            long j6 = R7N8DF4OVS;
                            long j7 = o0OoOo0;
                            j5 = j6;
                            ((C1973OooOoO0) oooO0oO2).BsUTWEAMAI(j7, cWbN6pumKk, wja3o2vx62, OooooOo());
                        } else {
                            j5 = R7N8DF4OVS;
                        }
                        o0000o(oooO0Oo2, i4, cWbN6pumKk);
                    }
                    o0000ooO(j5);
                    this.lastFrameReleaseTimeNs = cWbN6pumKk;
                } else if (R7N8DF4OVS >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
                    return false;
                } else {
                    if (R7N8DF4OVS > 11000) {
                        try {
                            Thread.sleep((R7N8DF4OVS - 10000) / 1000);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            return false;
                        }
                    }
                    C3536OooO0oO oooO0oO3 = this.frameMetadataListener;
                    if (oooO0oO3 != null) {
                        long j8 = R7N8DF4OVS;
                        long j9 = o0OoOo0;
                        j4 = j8;
                        ((C1973OooOoO0) oooO0oO3).BsUTWEAMAI(j9, cWbN6pumKk, wja3o2vx62, OooooOo());
                    } else {
                        j4 = R7N8DF4OVS;
                    }
                    o0000o0o(oooO0Oo2, i4);
                    o0000ooO(j4);
                }
                return true;
            } else if (Wja3o2vx62 == 2) {
                Trace.beginSection("dropVideoBuffer");
                oooO0Oo2.OooO00o(i4, false);
                Trace.endSection();
                o0000oo0(0, 1);
                o0000ooO(this.videoFrameReleaseInfo.R7N8DF4OVS());
                return true;
            } else if (Wja3o2vx62 == 3) {
                o0000oOo(oooO0Oo2, i4);
                o0000ooO(this.videoFrameReleaseInfo.R7N8DF4OVS());
                return true;
            } else if (Wja3o2vx62 == 5) {
                return false;
            } else {
                throw new IllegalStateException(String.valueOf(Wja3o2vx62));
            }
        } else if (this.videoFrameReleaseInfo.R7N8DF4OVS() >= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            return false;
        } else {
            o0000oOo(oooO0Oo2, i4);
            o0000ooO(this.videoFrameReleaseInfo.R7N8DF4OVS());
            return true;
        }
    }

    public final void o000000(C1930R7N8DF4OVS r7n8df4ovs) {
        boolean z = this.tunneling;
        if (!z) {
            this.buffersInCodecCount++;
        }
        if (C1919OooOo0o.HISPj7KHQ7 < 23 && z) {
            o0000o0(r7n8df4ovs.o0000Oo0);
        }
    }

    public final void o000000O(Wja3o2vx62 wja3o2vx62) {
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            try {
                SJowARcXwM.OooO0o0(((cWbN6pumKk) oooOo0O).HISPj7KHQ7, wja3o2vx62);
                throw null;
            } catch (VideoSink$VideoSinkException e) {
                throw OooO0Oo(e, wja3o2vx62, false, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED);
            }
        }
    }

    public final void o00000Oo() {
        super.o00000Oo();
        this.buffersInCodecCount = 0;
    }

    public final boolean o0000O00(OooO0o oooO0o) {
        return this.displaySurface != null || o0000oOO(oooO0o);
    }

    public final void o0000Oo() {
        int i;
        C2066OooO0Oo OoooOoo;
        if (this.tunneling && (i = C1919OooOo0o.HISPj7KHQ7) >= 23 && (OoooOoo = OoooOoo()) != null) {
            this.o0000OO = new C3534OooO0Oo(this, OoooOoo);
            if (i >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                OoooOoo.HISPj7KHQ7(bundle);
            }
        }
    }

    public final void o0000Oo0(C1907OooooOO oooooOO) {
        if (!oooooOO.equals(C1907OooooOO.BsUTWEAMAI) && !oooooOO.equals(this.reportedVideoSize)) {
            this.reportedVideoSize = oooooOO;
            this.eventDispatcher.OooOO0O(oooooOO);
        }
    }

    public final void o0000OoO() {
        this.eventDispatcher.OooO0oo(this.displaySurface);
        this.haveReportedFirstFrameRenderedForCurrentSurface = true;
    }

    public final void o0000o(C2066OooO0Oo oooO0Oo, int i, long j) {
        Trace.beginSection("releaseOutputBuffer");
        oooO0Oo.cWbN6pumKk(i, j);
        Trace.endSection();
        this.o0000OO0.BsUTWEAMAI++;
        this.consecutiveDroppedFrameCount = 0;
        if (this.videoSink == null) {
            o0000Oo0(this.decodedVideoSize);
            if (this.videoFrameReleaseControl.cWbN6pumKk() && this.displaySurface != null) {
                o0000OoO();
            }
        }
    }

    public final void o0000o0(long j) {
        o000OO(j);
        o0000Oo0(this.decodedVideoSize);
        this.o0000OO0.BsUTWEAMAI++;
        if (this.videoFrameReleaseControl.cWbN6pumKk() && this.displaySurface != null) {
            o0000OoO();
        }
        o0O0O00(j);
    }

    public final void o0000o0O() {
        Surface surface = this.displaySurface;
        PlaceholderSurface placeholderSurface2 = this.placeholderSurface;
        if (surface == placeholderSurface2) {
            this.displaySurface = null;
        }
        if (placeholderSurface2 != null) {
            placeholderSurface2.release();
            this.placeholderSurface = null;
        }
    }

    public final void o0000o0o(C2066OooO0Oo oooO0Oo, int i) {
        Trace.beginSection("releaseOutputBuffer");
        oooO0Oo.OooO00o(i, true);
        Trace.endSection();
        this.o0000OO0.BsUTWEAMAI++;
        this.consecutiveDroppedFrameCount = 0;
        if (this.videoSink == null) {
            o0000Oo0(this.decodedVideoSize);
            if (this.videoFrameReleaseControl.cWbN6pumKk() && this.displaySurface != null) {
                o0000OoO();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int o0000oO(oOOO0O0O.o00O0O00.OooOOOO r11, androidx.media3.common.Wja3o2vx62 r12) {
        /*
            r10 = this;
            r0 = 1
            java.lang.String r1 = r12.OooO0o0
            boolean r1 = oOOO0O0O.o00O000.C1886Oooo00O.SJowARcXwM(r1)
            r2 = 0
            if (r1 != 0) goto L_0x000f
            int r11 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r2, r2, r2, r2)
            return r11
        L_0x000f:
            androidx.media3.common.DrmInitData r1 = r12.OooO
            if (r1 == 0) goto L_0x0015
            r1 = r0
            goto L_0x0016
        L_0x0015:
            r1 = r2
        L_0x0016:
            android.content.Context r3 = r10.context
            java.util.List r3 = o0000OOO(r3, r11, r12, r1, r2)
            if (r1 == 0) goto L_0x002a
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x002a
            android.content.Context r3 = r10.context
            java.util.List r3 = o0000OOO(r3, r11, r12, r2, r2)
        L_0x002a:
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0035
            int r11 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r0, r2, r2, r2)
            return r11
        L_0x0035:
            int r4 = r12.OooOoo0
            if (r4 == 0) goto L_0x0042
            r5 = 2
            if (r4 != r5) goto L_0x003d
            goto L_0x0042
        L_0x003d:
            int r11 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r5, r2, r2, r2)
            return r11
        L_0x0042:
            java.lang.Object r4 = r3.get(r2)
            oOOO0O0O.o00O0O00.OooO0o r4 = (oOOO0O0O.o00O0O00.OooO0o) r4
            boolean r5 = r4.DxDJysLV5r(r12)
            if (r5 != 0) goto L_0x0067
            r6 = r0
        L_0x004f:
            int r7 = r3.size()
            if (r6 >= r7) goto L_0x0067
            java.lang.Object r7 = r3.get(r6)
            oOOO0O0O.o00O0O00.OooO0o r7 = (oOOO0O0O.o00O0O00.OooO0o) r7
            boolean r8 = r7.DxDJysLV5r(r12)
            if (r8 == 0) goto L_0x0065
            r5 = r0
            r3 = r2
            r4 = r7
            goto L_0x0068
        L_0x0065:
            int r6 = r6 + r0
            goto L_0x004f
        L_0x0067:
            r3 = r0
        L_0x0068:
            if (r5 == 0) goto L_0x006c
            r6 = 4
            goto L_0x006d
        L_0x006c:
            r6 = 3
        L_0x006d:
            boolean r7 = r4.BsUTWEAMAI(r12)
            if (r7 == 0) goto L_0x0076
            r7 = 16
            goto L_0x0078
        L_0x0076:
            r7 = 8
        L_0x0078:
            boolean r4 = r4.cWbN6pumKk
            if (r4 == 0) goto L_0x007f
            r4 = 64
            goto L_0x0080
        L_0x007f:
            r4 = r2
        L_0x0080:
            if (r3 == 0) goto L_0x0085
            r3 = 128(0x80, float:1.794E-43)
            goto L_0x0086
        L_0x0085:
            r3 = r2
        L_0x0086:
            int r8 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r9 = 26
            if (r8 < r9) goto L_0x00a0
            java.lang.String r8 = "video/dolby-vision"
            java.lang.String r9 = r12.OooO0o0
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L_0x00a0
            android.content.Context r8 = r10.context
            boolean r8 = oOOO0O0O.oo0oOO0.OooO0O0.HISPj7KHQ7(r8)
            if (r8 != 0) goto L_0x00a0
            r3 = 256(0x100, float:3.59E-43)
        L_0x00a0:
            if (r5 == 0) goto L_0x00d8
            android.content.Context r5 = r10.context
            java.util.List r11 = o0000OOO(r5, r11, r12, r1, r0)
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto L_0x00d8
            int r0 = oOOO0O0O.o00O0O00.C2076OooOo0O.HISPj7KHQ7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r11)
            com.facebook.gamingservices.Wja3o2vx62 r11 = new com.facebook.gamingservices.Wja3o2vx62
            r1 = 15
            r11.<init>(r12, r1)
            oOOO0O0O.o00O0O00.OooOOOo r1 = new oOOO0O0O.o00O0O00.OooOOOo
            r1.<init>(r11, r2)
            java.util.Collections.sort(r0, r1)
            java.lang.Object r11 = r0.get(r2)
            oOOO0O0O.o00O0O00.OooO0o r11 = (oOOO0O0O.o00O0O00.OooO0o) r11
            boolean r0 = r11.DxDJysLV5r(r12)
            if (r0 == 0) goto L_0x00d8
            boolean r11 = r11.BsUTWEAMAI(r12)
            if (r11 == 0) goto L_0x00d8
            r2 = 32
        L_0x00d8:
            r11 = r6 | r7
            r11 = r11 | r2
            r11 = r11 | r4
            r11 = r11 | r3
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.C3535OooO0o0.o0000oO(oOOO0O0O.o00O0O00.OooOOOO, androidx.media3.common.Wja3o2vx62):int");
    }

    public final boolean o0000oO0(long j, long j2, boolean z, boolean z2) {
        int Oooo0o;
        if (j >= MIN_EARLY_US_VERY_LATE_THRESHOLD || z || (Oooo0o = Oooo0o(j2)) == 0) {
            return false;
        }
        if (z2) {
            OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
            oyIbF7L6XB.DxDJysLV5r += Oooo0o;
            oyIbF7L6XB.R7N8DF4OVS += this.buffersInCodecCount;
        } else {
            this.o0000OO0.OooO00o++;
            o0000oo0(Oooo0o, this.buffersInCodecCount);
        }
        if (OoooOo0()) {
            o00oO0O();
        }
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).HISPj7KHQ7(false);
        }
        return true;
    }

    public final boolean o0000oOO(OooO0o oooO0o) {
        return C1919OooOo0o.HISPj7KHQ7 >= 23 && !this.tunneling && !o0000OO0(oooO0o.HISPj7KHQ7) && (!oooO0o.R7N8DF4OVS || PlaceholderSurface.HISPj7KHQ7(this.context));
    }

    public final void o0000oOo(C2066OooO0Oo oooO0Oo, int i) {
        Trace.beginSection("skipVideoBuffer");
        oooO0Oo.OooO00o(i, false);
        Trace.endSection();
        this.o0000OO0.R7N8DF4OVS++;
    }

    public final void o0000oo0(int i, int i2) {
        int i3;
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        oyIbF7L6XB.SJowARcXwM += i;
        int i4 = i + i2;
        oyIbF7L6XB.cWbN6pumKk += i4;
        this.droppedFrames += i4;
        int i5 = this.consecutiveDroppedFrameCount + i4;
        this.consecutiveDroppedFrameCount = i5;
        oyIbF7L6XB.OyIbF7L6XB = Math.max(i5, oyIbF7L6XB.OyIbF7L6XB);
        int i6 = this.maxDroppedFramesToNotify;
        if (i6 > 0 && (i3 = this.droppedFrames) >= i6 && i3 > 0) {
            OooO0oO();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.OooO0o0(this.droppedFrames, elapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
    }

    public final void o0000ooO(long j) {
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        oyIbF7L6XB.OooO0O0 += j;
        oyIbF7L6XB.OooO0OO++;
        this.totalVideoFrameProcessingOffsetUs += j;
        this.videoFrameProcessingOffsetCount++;
    }

    public final void o000OOo() {
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            ((cWbN6pumKk) oooOo0O).OooO0O0(o0OoOo0());
        } else {
            this.videoFrameReleaseControl.BsUTWEAMAI(2);
        }
        o0000Oo();
    }

    public final void o00Ooo(C1930R7N8DF4OVS r7n8df4ovs) {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = r7n8df4ovs.o0000Oo;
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
                    C2066OooO0Oo OoooOoo = OoooOoo();
                    OoooOoo.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("hdr10-plus-info", bArr);
                    OoooOoo.HISPj7KHQ7(bundle);
                }
            }
        }
    }

    public final void o0O0O00(long j) {
        super.o0O0O00(j);
        if (!this.tunneling) {
            this.buffersInCodecCount--;
        }
    }

    public final void o0OO00O(Wja3o2vx62 wja3o2vx62, MediaFormat mediaFormat) {
        int i;
        int i2;
        C2066OooO0Oo OoooOoo = OoooOoo();
        if (OoooOoo != null) {
            OoooOoo.setVideoScalingMode(this.scalingMode);
        }
        int i3 = 0;
        if (this.tunneling) {
            i = wja3o2vx62.OooOO0O;
            i2 = wja3o2vx62.OooOO0o;
        } else {
            mediaFormat.getClass();
            boolean z = mediaFormat.containsKey(KEY_CROP_RIGHT) && mediaFormat.containsKey(KEY_CROP_LEFT) && mediaFormat.containsKey(KEY_CROP_BOTTOM) && mediaFormat.containsKey(KEY_CROP_TOP);
            int integer = z ? (mediaFormat.getInteger(KEY_CROP_RIGHT) - mediaFormat.getInteger(KEY_CROP_LEFT)) + 1 : mediaFormat.getInteger("width");
            i2 = z ? (mediaFormat.getInteger(KEY_CROP_BOTTOM) - mediaFormat.getInteger(KEY_CROP_TOP)) + 1 : mediaFormat.getInteger("height");
            i = integer;
        }
        float f = wja3o2vx62.OooOOOO;
        int i4 = C1919OooOo0o.HISPj7KHQ7;
        int i5 = wja3o2vx62.OooOOO;
        if (i4 >= 21) {
            if (i5 == 90 || i5 == 270) {
                f = 1.0f / f;
                int i6 = i2;
                i2 = i;
                i = i6;
            }
        } else if (this.videoSink == null) {
            i3 = i5;
        }
        this.decodedVideoSize = new C1907OooooOO(i, f, i2, i3);
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
            oooOO0O.o00O0O(i);
            oooOO0O.Oooo(i2);
            oooOO0O.OooooOO(i3);
            oooOO0O.Ooooo00(f);
            ((cWbN6pumKk) oooOo0O).SJowARcXwM(new Wja3o2vx62(oooOO0O));
            return;
        }
        this.videoFrameReleaseControl.OooO0Oo(wja3o2vx62.OooOOO0);
    }

    public final void o0OOO0o(String str) {
        this.eventDispatcher.OooO0OO(str);
    }

    public final OooO00o o0Oo0oo(Oooo0 oooo0) {
        OooO00o o0Oo0oo = super.o0Oo0oo(oooo0);
        C3542OooOOoo oooOOoo = this.eventDispatcher;
        Wja3o2vx62 wja3o2vx62 = oooo0.Wja3o2vx62;
        wja3o2vx62.getClass();
        oooOOoo.OooO0oO(wja3o2vx62, o0Oo0oo);
        return o0Oo0oo;
    }

    public final void o0ooOOo(Exception exc) {
        OooO.DxDJysLV5r(TAG, "Video codec error", exc);
        this.eventDispatcher.OooOO0(exc);
    }

    public final void o0ooOoO(String str, long j, long j2) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        this.eventDispatcher.OooO0O0(str, j, j2);
        this.codecNeedsSetOutputSurfaceWorkaround = o0000OO0(str);
        OooO0o Ooooo0o = Ooooo0o();
        Ooooo0o.getClass();
        boolean z = false;
        if (C1919OooOo0o.HISPj7KHQ7 >= 29 && MimeTypes.VIDEO_VP9.equals(Ooooo0o.Wja3o2vx62)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = Ooooo0o.DxDJysLV5r;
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
        o0000Oo();
    }

    public final void render(long j, long j2) {
        super.render(j, j2);
        C3544OooOo0O oooOo0O = this.videoSink;
        if (oooOo0O != null) {
            try {
                ((cWbN6pumKk) oooOo0O).OyIbF7L6XB(j, j2);
            } catch (VideoSink$VideoSinkException e) {
                throw OooO0Oo(e, e.format, false, 7001);
            }
        }
    }
}
