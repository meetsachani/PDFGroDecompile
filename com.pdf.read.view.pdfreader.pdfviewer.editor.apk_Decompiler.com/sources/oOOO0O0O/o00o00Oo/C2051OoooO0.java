package oOOO0O0O.o00O00oO;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.Wja3o2vx62;
import androidx.media3.exoplayer.audio.AudioSink$ConfigurationException;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;
import androidx.media3.exoplayer.audio.AudioSink$WriteException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import oOOO0O0O.o00O000.C1887Oooo00o;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O000.OyIbF7L6XB;
import oOOO0O0O.o00O000.SJowARcXwM;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o0.C1987Oooo0oo;
import oOOO0O0O.o00O00o0.OooO00o;
import oOOO0O0O.o00O00o0.OooOo;
import oOOO0O0O.o00O00o0.Oooo0;
import oOOO0O0O.o00O0O00.C2066OooO0Oo;
import oOOO0O0O.o00O0O00.C2071OooOOOo;
import oOOO0O0O.o00O0O00.C2076OooOo0O;
import oOOO0O0O.o00O0O00.OooO0O0;
import oOOO0O0O.o00O0O00.OooO0o;
import oOOO0O0O.o00O0O00.OooOOO;
import oOOO0O0O.o00O0O00.OooOOOO;

/* renamed from: oOOO0O0O.o00O00oO.OoooO0  reason: case insensitive filesystem */
public final class C2051OoooO0 extends OooOOO implements C1987Oooo0oo {
    private static final String TAG = "MediaCodecAudioRenderer";
    private static final String VIVO_BITS_PER_SAMPLE_KEY = "v-bits-per-sample";
    private boolean allowPositionDiscontinuity;
    private final OooOOOO audioSink;
    private boolean audioSinkNeedsReset;
    private int codecMaxInputSize;
    private boolean codecNeedsDiscardChannelsWorkaround;
    private boolean codecNeedsVorbisToAndroidChannelMappingWorkaround;
    private final Context context;
    private long currentPositionUs;
    private Wja3o2vx62 decryptOnlyCodecFormat;
    /* access modifiers changed from: private */
    public final C2024OooOO0o eventDispatcher;
    /* access modifiers changed from: private */
    public boolean hasPendingReportedSkippedSilence;
    private Wja3o2vx62 inputFormat;
    private boolean isStarted;
    private long nextBufferToWritePresentationTimeUs;
    private int rendererPriority = -1000;

    public C2051OoooO0(Context context2, OooO0O0 oooO0O0, OooOOOO oooOOOO, boolean z, Handler handler, OooOo oooOo, C2048Oooo0oO oooo0oO) {
        super(1, oooO0O0, oooOOOO, z, 44100.0f);
        this.context = context2.getApplicationContext();
        this.audioSink = oooo0oO;
        this.eventDispatcher = new C2024OooOO0o(handler, oooOo);
        this.nextBufferToWritePresentationTimeUs = C.TIME_UNSET;
        oooo0oO.Oooo00O(new eyd3OXAZgV(this, 18));
    }

    public final boolean DxDJysLV5r() {
        boolean z = this.hasPendingReportedSkippedSilence;
        this.hasPendingReportedSkippedSilence = false;
        return z;
    }

    public final void OooOo(long j, boolean z) {
        super.OooOo(j, z);
        ((C2048Oooo0oO) this.audioSink).OooO0o0();
        this.currentPositionUs = j;
        this.hasPendingReportedSkippedSilence = false;
        this.allowPositionDiscontinuity = true;
    }

    public final void OooOo0O() {
        this.audioSinkNeedsReset = true;
        this.inputFormat = null;
        try {
            ((C2048Oooo0oO) this.audioSink).OooO0o0();
            try {
                super.OooOo0O();
            } finally {
                this.eventDispatcher.OooOO0(this.o0000OO0);
            }
        } catch (Throwable th) {
            super.OooOo0O();
            throw th;
        } finally {
            this.eventDispatcher.OooOO0(this.o0000OO0);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o00O00o0.OyIbF7L6XB, java.lang.Object] */
    public final void OooOo0o(boolean z, boolean z2) {
        ? obj = new Object();
        this.o0000OO0 = obj;
        this.eventDispatcher.OooOO0O(obj);
        if (OooO0oo().Wja3o2vx62) {
            ((C2048Oooo0oO) this.audioSink).OooO0Oo();
        } else {
            ((C2048Oooo0oO) this.audioSink).OooO0O0();
        }
        ((C2048Oooo0oO) this.audioSink).Oooo0OO(OooOO0O());
        ((C2048Oooo0oO) this.audioSink).Oooo000(OooO0oO());
    }

    public final void OooOoO0() {
        ((C2048Oooo0oO) this.audioSink).OooOoO();
    }

    public final void OooOoOO() {
        this.hasPendingReportedSkippedSilence = false;
        try {
            super.OooOoOO();
        } finally {
            if (this.audioSinkNeedsReset) {
                this.audioSinkNeedsReset = false;
                ((C2048Oooo0oO) this.audioSink).OooOoOO();
            }
        }
    }

    public final void OooOoo() {
        o0000Oo0();
        this.isStarted = false;
        ((C2048Oooo0oO) this.audioSink).OooOo0();
    }

    public final void OooOoo0() {
        ((C2048Oooo0oO) this.audioSink).OooOo0O();
        this.isStarted = true;
    }

    public final OooO00o OoooO0(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        OooO00o Wja3o2vx62 = oooO0o.Wja3o2vx62(wja3o2vx62, wja3o2vx622);
        boolean oo000o = oo000o(wja3o2vx622);
        int i = Wja3o2vx62.BsUTWEAMAI;
        if (oo000o) {
            i |= 32768;
        }
        if (o0000OOO(oooO0o, wja3o2vx622) > this.codecMaxInputSize) {
            i |= 64;
        }
        int i2 = i;
        return new OooO00o(oooO0o.HISPj7KHQ7, wja3o2vx62, wja3o2vx622, i2 != 0 ? 0 : Wja3o2vx62.DxDJysLV5r, i2);
    }

    public final float OooooOO(float f, Wja3o2vx62[] wja3o2vx62Arr) {
        int i = -1;
        for (Wja3o2vx62 wja3o2vx62 : wja3o2vx62Arr) {
            int i2 = wja3o2vx62.OooOo00;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return f * ((float) i);
    }

    public final long Oooooo(long j, long j2) {
        long j3 = this.nextBufferToWritePresentationTimeUs;
        if (j3 == C.TIME_UNSET) {
            return 10000;
        }
        long j4 = (long) ((((float) (j3 - j)) / (getPlaybackParameters() != null ? getPlaybackParameters().HISPj7KHQ7 : 1.0f)) / 2.0f);
        if (this.isStarted) {
            OooO0oO();
            j4 -= C1919OooOo0o.OooOo0O(SystemClock.elapsedRealtime()) - j2;
        }
        return Math.max(10000, j4);
    }

    public final ArrayList Oooooo0(OooOOOO oooOOOO, Wja3o2vx62 wja3o2vx62, boolean z) {
        ImmutableList immutableList;
        OooOOOO oooOOOO2 = this.audioSink;
        if (wja3o2vx62.OooO0o0 == null) {
            immutableList = ImmutableList.of();
        } else {
            if (((C2048Oooo0oO) oooOOOO2).OooO0oo(wja3o2vx62) != 0) {
                List BsUTWEAMAI = C2076OooOo0O.BsUTWEAMAI(MimeTypes.AUDIO_RAW, false, false);
                OooO0o oooO0o = BsUTWEAMAI.isEmpty() ? null : (OooO0o) BsUTWEAMAI.get(0);
                if (oooO0o != null) {
                    immutableList = ImmutableList.of(oooO0o);
                }
            }
            immutableList = C2076OooOo0O.cWbN6pumKk(oooOOOO, wja3o2vx62, z, false);
        }
        int i = C2076OooOo0O.HISPj7KHQ7;
        ArrayList arrayList = new ArrayList(immutableList);
        Collections.sort(arrayList, new C2071OooOOOo(new com.facebook.gamingservices.Wja3o2vx62(wja3o2vx62, 15), 0));
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00cf, code lost:
        if ("AXON 7 mini".equals(r2) == false) goto L_0x00d2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0142  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00O0O00.OooO00o Ooooooo(oOOO0O0O.o00O0O00.OooO0o r12, androidx.media3.common.Wja3o2vx62 r13, android.media.MediaCrypto r14, float r15) {
        /*
            r11 = this;
            androidx.media3.common.Wja3o2vx62[] r0 = r11.OooOOOO()
            int r1 = r11.o0000OOO(r12, r13)
            int r2 = r0.length
            r3 = 1
            r4 = 0
            if (r2 != r3) goto L_0x000e
            goto L_0x0027
        L_0x000e:
            int r2 = r0.length
            r5 = r4
        L_0x0010:
            if (r5 >= r2) goto L_0x0027
            r6 = r0[r5]
            oOOO0O0O.o00O00o0.OooO00o r7 = r12.Wja3o2vx62(r13, r6)
            int r7 = r7.DxDJysLV5r
            if (r7 == 0) goto L_0x0024
            int r6 = r11.o0000OOO(r12, r6)
            int r1 = java.lang.Math.max(r1, r6)
        L_0x0024:
            int r5 = r5 + 1
            goto L_0x0010
        L_0x0027:
            r11.codecMaxInputSize = r1
            int r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r1 = 24
            java.lang.String r2 = r12.HISPj7KHQ7
            if (r0 >= r1) goto L_0x005f
            java.lang.String r5 = "OMX.SEC.aac.dec"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L_0x005f
            java.lang.String r5 = "samsung"
            java.lang.String r6 = oOOO0O0O.o00O00O.C1919OooOo0o.eyd3OXAZgV
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L_0x005f
            java.lang.String r5 = oOOO0O0O.o00O00O.C1919OooOo0o.Wja3o2vx62
            java.lang.String r6 = "zeroflte"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x005d
            java.lang.String r6 = "herolte"
            boolean r6 = r5.startsWith(r6)
            if (r6 != 0) goto L_0x005d
            java.lang.String r6 = "heroqlte"
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L_0x005f
        L_0x005d:
            r5 = r3
            goto L_0x0060
        L_0x005f:
            r5 = r4
        L_0x0060:
            r11.codecNeedsDiscardChannelsWorkaround = r5
            java.lang.String r5 = "OMX.google.opus.decoder"
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0085
            java.lang.String r5 = "c2.android.opus.decoder"
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0085
            java.lang.String r5 = "OMX.google.vorbis.decoder"
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L_0x0085
            java.lang.String r5 = "c2.android.vorbis.decoder"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x0083
            goto L_0x0085
        L_0x0083:
            r2 = r4
            goto L_0x0086
        L_0x0085:
            r2 = r3
        L_0x0086:
            r11.codecNeedsVorbisToAndroidChannelMappingWorkaround = r2
            int r2 = r11.codecMaxInputSize
            android.media.MediaFormat r7 = new android.media.MediaFormat
            r7.<init>()
            java.lang.String r5 = "mime"
            java.lang.String r6 = r12.eyd3OXAZgV
            r7.setString(r5, r6)
            int r5 = r13.OooOOoo
            java.lang.String r6 = "channel-count"
            r7.setInteger(r6, r5)
            java.lang.String r5 = "sample-rate"
            int r6 = r13.OooOo00
            r7.setInteger(r5, r6)
            java.util.List r5 = r13.OooO0oo
            oOOO0O0O.o00O00O.C1912OooOO0o.Wja3o2vx62(r7, r5)
            java.lang.String r5 = "max-input-size"
            oOOO0O0O.o00O00O.C1912OooOO0o.HISPj7KHQ7(r7, r5, r2)
            r2 = 23
            if (r0 < r2) goto L_0x00d7
            java.lang.String r5 = "priority"
            r7.setInteger(r5, r4)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            if (r5 == 0) goto L_0x00d7
            if (r0 != r2) goto L_0x00d2
            java.lang.String r2 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r
            java.lang.String r5 = "ZTE B2017G"
            boolean r5 = r5.equals(r2)
            if (r5 != 0) goto L_0x00d7
            java.lang.String r5 = "AXON 7 mini"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x00d2
            goto L_0x00d7
        L_0x00d2:
            java.lang.String r2 = "operating-rate"
            r7.setFloat(r2, r15)
        L_0x00d7:
            r15 = 28
            java.lang.String r2 = r13.OooO0o0
            if (r0 > r15) goto L_0x00ea
            java.lang.String r15 = "audio/ac4"
            boolean r15 = r15.equals(r2)
            if (r15 == 0) goto L_0x00ea
            java.lang.String r15 = "ac4-is-sync"
            r7.setInteger(r15, r3)
        L_0x00ea:
            java.lang.String r15 = "audio/raw"
            if (r0 < r1) goto L_0x0117
            oOOO0O0O.o00O00oO.OooOOOO r1 = r11.audioSink
            oOOO0O0O.o00O000.OooOO0O r3 = new oOOO0O0O.o00O000.OooOO0O
            r3.<init>()
            r3.OooooOo(r15)
            int r5 = r13.OooOOoo
            r3.OooOooo(r5)
            r3.Oooooo0(r6)
            r5 = 4
            r3.OoooOoO(r5)
            androidx.media3.common.Wja3o2vx62 r6 = new androidx.media3.common.Wja3o2vx62
            r6.<init>(r3)
            oOOO0O0O.o00O00oO.Oooo0oO r1 = (oOOO0O0O.o00O00oO.C2048Oooo0oO) r1
            int r1 = r1.OooO0oo(r6)
            r3 = 2
            if (r1 != r3) goto L_0x0117
            java.lang.String r1 = "pcm-encoding"
            r7.setInteger(r1, r5)
        L_0x0117:
            r1 = 32
            if (r0 < r1) goto L_0x0122
            java.lang.String r1 = "max-output-channel-count"
            r3 = 99
            r7.setInteger(r1, r3)
        L_0x0122:
            r1 = 35
            if (r0 < r1) goto L_0x0132
            int r0 = r11.rendererPriority
            int r0 = -r0
            int r0 = java.lang.Math.max(r4, r0)
            java.lang.String r1 = "importance"
            r7.setInteger(r1, r0)
        L_0x0132:
            java.lang.String r0 = r12.Wja3o2vx62
            boolean r0 = r15.equals(r0)
            if (r0 == 0) goto L_0x0142
            boolean r15 = r15.equals(r2)
            if (r15 != 0) goto L_0x0142
            r15 = r13
            goto L_0x0143
        L_0x0142:
            r15 = 0
        L_0x0143:
            r11.decryptOnlyCodecFormat = r15
            oOOO0O0O.o00O0O00.OooO00o r15 = new oOOO0O0O.o00O0O00.OooO00o
            r9 = 0
            r5 = r15
            r6 = r12
            r8 = r13
            r10 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2051OoooO0.Ooooooo(oOOO0O0O.o00O0O00.OooO0o, androidx.media3.common.Wja3o2vx62, android.media.MediaCrypto, float):oOOO0O0O.o00O0O00.OooO00o");
    }

    public final void OyIbF7L6XB(C1887Oooo00o oooo00o) {
        ((C2048Oooo0oO) this.audioSink).Oooo0O0(oooo00o);
    }

    public final C1987Oooo0oo getMediaClock() {
        return this;
    }

    public final String getName() {
        return TAG;
    }

    public final C1887Oooo00o getPlaybackParameters() {
        return ((C2048Oooo0oO) this.audioSink).OooO();
    }

    public final long getPositionUs() {
        if (OooOOO0() == 2) {
            o0000Oo0();
        }
        return this.currentPositionUs;
    }

    public final void handleMessage(int i, Object obj) {
        if (i == 2) {
            OooOOOO oooOOOO = this.audioSink;
            obj.getClass();
            ((C2048Oooo0oO) oooOOOO).Oooo0oO(((Float) obj).floatValue());
        } else if (i == 3) {
            SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
            OooOOOO oooOOOO2 = this.audioSink;
            sJowARcXwM.getClass();
            ((C2048Oooo0oO) oooOOOO2).OooOoo0(sJowARcXwM);
        } else if (i == 6) {
            OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
            OooOOOO oooOOOO3 = this.audioSink;
            oyIbF7L6XB.getClass();
            ((C2048Oooo0oO) oooOOOO3).OooOooo(oyIbF7L6XB);
        } else if (i != 12) {
            if (i == 16) {
                obj.getClass();
                this.rendererPriority = ((Integer) obj).intValue();
                C2066OooO0Oo OoooOoo = OoooOoo();
                if (OoooOoo != null && C1919OooOo0o.HISPj7KHQ7 >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.rendererPriority));
                    OoooOoo.HISPj7KHQ7(bundle);
                }
            } else if (i == 9) {
                OooOOOO oooOOOO4 = this.audioSink;
                obj.getClass();
                ((C2048Oooo0oO) oooOOOO4).Oooo0o(((Boolean) obj).booleanValue());
            } else if (i != 10) {
                super.handleMessage(i, obj);
            } else {
                OooOOOO oooOOOO5 = this.audioSink;
                obj.getClass();
                ((C2048Oooo0oO) oooOOOO5).OooOoo(((Integer) obj).intValue());
            }
        } else if (C1919OooOo0o.HISPj7KHQ7 >= 23) {
            C2052OoooO00.HISPj7KHQ7(this.audioSink, obj);
        }
    }

    public final boolean isEnded() {
        return super.isEnded() && ((C2048Oooo0oO) this.audioSink).OooOOo0();
    }

    public final boolean isReady() {
        return ((C2048Oooo0oO) this.audioSink).OooOOO() || super.isReady();
    }

    public final boolean o00000(long j, long j2, C2066OooO0Oo oooO0Oo, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Wja3o2vx62 wja3o2vx62) {
        byteBuffer.getClass();
        this.nextBufferToWritePresentationTimeUs = C.TIME_UNSET;
        if (this.decryptOnlyCodecFormat != null && (i2 & 2) != 0) {
            oooO0Oo.getClass();
            oooO0Oo.OooO00o(i, false);
            return true;
        } else if (z) {
            if (oooO0Oo != null) {
                oooO0Oo.OooO00o(i, false);
            }
            this.o0000OO0.R7N8DF4OVS += i3;
            ((C2048Oooo0oO) this.audioSink).OooOOO0();
            return true;
        } else {
            try {
                if (((C2048Oooo0oO) this.audioSink).OooOO0o(byteBuffer, j3, i3)) {
                    if (oooO0Oo != null) {
                        oooO0Oo.OooO00o(i, false);
                    }
                    this.o0000OO0.BsUTWEAMAI += i3;
                    return true;
                }
                this.nextBufferToWritePresentationTimeUs = j3;
                return false;
            } catch (AudioSink$InitializationException e) {
                throw OooO0Oo(e, this.inputFormat, e.isRecoverable, (!o00ooo() || OooO0oo().HISPj7KHQ7 == 0) ? 5001 : 5004);
            } catch (AudioSink$WriteException e2) {
                throw OooO0Oo(e2, wja3o2vx62, e2.isRecoverable, (!o00ooo() || OooO0oo().HISPj7KHQ7 == 0) ? 5002 : 5003);
            }
        }
    }

    public final void o00000OO() {
        try {
            ((C2048Oooo0oO) this.audioSink).OooOo();
            if (OoooooO() != C.TIME_UNSET) {
                this.nextBufferToWritePresentationTimeUs = OoooooO();
            }
        } catch (AudioSink$WriteException e) {
            throw OooO0Oo(e, e.format, e.isRecoverable, o00ooo() ? 5003 : 5002);
        }
    }

    public final int o0000OO(Wja3o2vx62 wja3o2vx62) {
        C2017OooO0Oo OooO0oO = ((C2048Oooo0oO) this.audioSink).OooO0oO(wja3o2vx62);
        if (!OooO0oO.HISPj7KHQ7) {
            return 0;
        }
        int i = OooO0oO.Wja3o2vx62 ? 1536 : 512;
        return OooO0oO.eyd3OXAZgV ? i | 2048 : i;
    }

    public final int o0000OOO(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62) {
        int i;
        if (!"OMX.google.raw.decoder".equals(oooO0o.HISPj7KHQ7) || (i = C1919OooOo0o.HISPj7KHQ7) >= 24 || (i == 23 && C1919OooOo0o.OooOo0(this.context))) {
            return wja3o2vx62.OooO0o;
        }
        return -1;
    }

    public final void o0000OOo() {
        this.allowPositionDiscontinuity = true;
    }

    public final void o0000Oo0() {
        long OooO0o = ((C2048Oooo0oO) this.audioSink).OooO0o(isEnded());
        if (OooO0o != Long.MIN_VALUE) {
            if (!this.allowPositionDiscontinuity) {
                OooO0o = Math.max(this.currentPositionUs, OooO0o);
            }
            this.currentPositionUs = OooO0o;
            this.allowPositionDiscontinuity = false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004f, code lost:
        if ((r6.isEmpty() ? null : (oOOO0O0O.o00O0O00.OooO0o) r6.get(0)) != null) goto L_0x0051;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0121  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int o0000oO(oOOO0O0O.o00O0O00.OooOOOO r17, androidx.media3.common.Wja3o2vx62 r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            java.lang.String r2 = r1.OooO0o0
            java.lang.String r3 = "audio"
            java.lang.String r2 = oOOO0O0O.o00O000.C1886Oooo00O.DxDJysLV5r(r2)
            boolean r2 = r3.equals(r2)
            r3 = 0
            if (r2 != 0) goto L_0x0018
            int r1 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r3, r3, r3, r3)
            return r1
        L_0x0018:
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r4 = 21
            if (r2 < r4) goto L_0x0021
            r2 = 32
            goto L_0x0022
        L_0x0021:
            r2 = r3
        L_0x0022:
            r4 = 1
            int r5 = r1.OooOoo0
            if (r5 == 0) goto L_0x0029
            r6 = r4
            goto L_0x002a
        L_0x0029:
            r6 = r3
        L_0x002a:
            r7 = 2
            if (r5 == 0) goto L_0x0032
            if (r5 != r7) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r5 = r3
            goto L_0x0033
        L_0x0032:
            r5 = r4
        L_0x0033:
            r8 = 0
            java.lang.String r9 = "audio/raw"
            r10 = 8
            r11 = 4
            if (r5 == 0) goto L_0x0064
            if (r6 == 0) goto L_0x0051
            java.util.List r6 = oOOO0O0O.o00O0O00.C2076OooOo0O.BsUTWEAMAI(r9, r3, r3)
            boolean r12 = r6.isEmpty()
            if (r12 == 0) goto L_0x0049
            r6 = r8
            goto L_0x004f
        L_0x0049:
            java.lang.Object r6 = r6.get(r3)
            oOOO0O0O.o00O0O00.OooO0o r6 = (oOOO0O0O.o00O0O00.OooO0o) r6
        L_0x004f:
            if (r6 == 0) goto L_0x0064
        L_0x0051:
            int r6 = r0.o0000OO(r1)
            oOOO0O0O.o00O00oO.OooOOOO r12 = r0.audioSink
            oOOO0O0O.o00O00oO.Oooo0oO r12 = (oOOO0O0O.o00O00oO.C2048Oooo0oO) r12
            int r12 = r12.OooO0oo(r1)
            if (r12 == 0) goto L_0x0065
            int r1 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r11, r10, r2, r6)
            return r1
        L_0x0064:
            r6 = r3
        L_0x0065:
            java.lang.String r12 = r1.OooO0o0
            boolean r13 = r9.equals(r12)
            if (r13 == 0) goto L_0x007d
            oOOO0O0O.o00O00oO.OooOOOO r13 = r0.audioSink
            oOOO0O0O.o00O00oO.Oooo0oO r13 = (oOOO0O0O.o00O00oO.C2048Oooo0oO) r13
            int r13 = r13.OooO0oo(r1)
            if (r13 == 0) goto L_0x0078
            goto L_0x007d
        L_0x0078:
            int r1 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r4, r3, r3, r3)
            return r1
        L_0x007d:
            oOOO0O0O.o00O00oO.OooOOOO r13 = r0.audioSink
            oOOO0O0O.o00O000.OooOO0O r14 = new oOOO0O0O.o00O000.OooOO0O
            r14.<init>()
            r14.OooooOo(r9)
            int r15 = r1.OooOOoo
            r14.OooOooo(r15)
            int r15 = r1.OooOo00
            r14.Oooooo0(r15)
            r14.OoooOoO(r7)
            androidx.media3.common.Wja3o2vx62 r15 = new androidx.media3.common.Wja3o2vx62
            r15.<init>(r14)
            oOOO0O0O.o00O00oO.Oooo0oO r13 = (oOOO0O0O.o00O00oO.C2048Oooo0oO) r13
            int r13 = r13.OooO0oo(r15)
            if (r13 == 0) goto L_0x012a
            oOOO0O0O.o00O00oO.OooOOOO r13 = r0.audioSink
            if (r12 != 0) goto L_0x00aa
            com.google.common.collect.ImmutableList r8 = com.google.common.collect.ImmutableList.of()
            goto L_0x00d0
        L_0x00aa:
            oOOO0O0O.o00O00oO.Oooo0oO r13 = (oOOO0O0O.o00O00oO.C2048Oooo0oO) r13
            int r12 = r13.OooO0oo(r1)
            if (r12 == 0) goto L_0x00ca
            java.util.List r9 = oOOO0O0O.o00O0O00.C2076OooOo0O.BsUTWEAMAI(r9, r3, r3)
            boolean r12 = r9.isEmpty()
            if (r12 == 0) goto L_0x00bd
            goto L_0x00c3
        L_0x00bd:
            java.lang.Object r8 = r9.get(r3)
            oOOO0O0O.o00O0O00.OooO0o r8 = (oOOO0O0O.o00O0O00.OooO0o) r8
        L_0x00c3:
            if (r8 == 0) goto L_0x00ca
            com.google.common.collect.ImmutableList r8 = com.google.common.collect.ImmutableList.of(r8)
            goto L_0x00d0
        L_0x00ca:
            r8 = r17
            com.google.common.collect.ImmutableList r8 = oOOO0O0O.o00O0O00.C2076OooOo0O.cWbN6pumKk(r8, r1, r3, r3)
        L_0x00d0:
            boolean r9 = r8.isEmpty()
            if (r9 == 0) goto L_0x00db
            int r1 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r4, r3, r3, r3)
            return r1
        L_0x00db:
            if (r5 != 0) goto L_0x00e2
            int r1 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r7, r3, r3, r3)
            return r1
        L_0x00e2:
            java.lang.Object r5 = r8.get(r3)
            oOOO0O0O.o00O0O00.OooO0o r5 = (oOOO0O0O.o00O0O00.OooO0o) r5
            boolean r7 = r5.DxDJysLV5r(r1)
            if (r7 != 0) goto L_0x0106
            r9 = r4
        L_0x00ef:
            int r12 = r8.size()
            if (r9 >= r12) goto L_0x0106
            java.lang.Object r12 = r8.get(r9)
            oOOO0O0O.o00O0O00.OooO0o r12 = (oOOO0O0O.o00O0O00.OooO0o) r12
            boolean r13 = r12.DxDJysLV5r(r1)
            if (r13 == 0) goto L_0x0103
            r5 = r3
            goto L_0x0109
        L_0x0103:
            int r9 = r9 + 1
            goto L_0x00ef
        L_0x0106:
            r12 = r5
            r5 = r4
            r4 = r7
        L_0x0109:
            if (r4 == 0) goto L_0x010c
            goto L_0x010d
        L_0x010c:
            r11 = 3
        L_0x010d:
            if (r4 == 0) goto L_0x0117
            boolean r1 = r12.BsUTWEAMAI(r1)
            if (r1 == 0) goto L_0x0117
            r10 = 16
        L_0x0117:
            boolean r1 = r12.cWbN6pumKk
            if (r1 == 0) goto L_0x011e
            r1 = 64
            goto L_0x011f
        L_0x011e:
            r1 = r3
        L_0x011f:
            if (r5 == 0) goto L_0x0123
            r3 = 128(0x80, float:1.794E-43)
        L_0x0123:
            r4 = r11 | r10
            r2 = r2 | r4
            r1 = r1 | r2
            r1 = r1 | r3
            r1 = r1 | r6
            return r1
        L_0x012a:
            int r1 = oOOO0O0O.o00O00o0.o00O0O.SJowARcXwM(r4, r3, r3, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00oO.C2051OoooO0.o0000oO(oOOO0O0O.o00O0O00.OooOOOO, androidx.media3.common.Wja3o2vx62):int");
    }

    public final boolean o0000oo(Wja3o2vx62 wja3o2vx62) {
        if (OooO0oo().HISPj7KHQ7 != 0) {
            int o0000OO = o0000OO(wja3o2vx62);
            if ((o0000OO & 512) != 0 && (OooO0oo().HISPj7KHQ7 == 2 || (o0000OO & 1024) != 0 || (wja3o2vx62.OooOo0O == 0 && wja3o2vx62.OooOo0o == 0))) {
                return true;
            }
        }
        return ((C2048Oooo0oO) this.audioSink).OooO0oo(wja3o2vx62) != 0;
    }

    public final void o000OOo() {
        ((C2048Oooo0oO) this.audioSink).OooOOO0();
    }

    public final void o00Ooo(C1930R7N8DF4OVS r7n8df4ovs) {
        Wja3o2vx62 wja3o2vx62;
        if (C1919OooOo0o.HISPj7KHQ7 >= 29 && (wja3o2vx62 = r7n8df4ovs.o0000OO0) != null && Objects.equals(wja3o2vx62.OooO0o0, MimeTypes.AUDIO_OPUS) && o00ooo()) {
            ByteBuffer byteBuffer = r7n8df4ovs.o0000Oo;
            byteBuffer.getClass();
            Wja3o2vx62 wja3o2vx622 = r7n8df4ovs.o0000OO0;
            wja3o2vx622.getClass();
            if (byteBuffer.remaining() == 8) {
                ((C2048Oooo0oO) this.audioSink).Oooo00o(wja3o2vx622.OooOo0O, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C.NANOS_PER_SECOND));
            }
        }
    }

    public final void o0OO00O(Wja3o2vx62 wja3o2vx62, MediaFormat mediaFormat) {
        int i;
        Wja3o2vx62 wja3o2vx622 = this.decryptOnlyCodecFormat;
        int[] iArr = null;
        if (wja3o2vx622 != null) {
            wja3o2vx62 = wja3o2vx622;
        } else if (OoooOoo() != null) {
            mediaFormat.getClass();
            int OooOO0o = MimeTypes.AUDIO_RAW.equals(wja3o2vx62.OooO0o0) ? wja3o2vx62.OooOo0 : (C1919OooOo0o.HISPj7KHQ7 < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey(VIVO_BITS_PER_SAMPLE_KEY) ? C1919OooOo0o.OooOO0o(mediaFormat.getInteger(VIVO_BITS_PER_SAMPLE_KEY)) : 2 : mediaFormat.getInteger("pcm-encoding");
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OooooOo(MimeTypes.AUDIO_RAW);
            oooOO0O.OoooOoO(OooOO0o);
            oooOO0O.Oooo0o(wja3o2vx62.OooOo0O);
            oooOO0O.Oooo0oO(wja3o2vx62.OooOo0o);
            oooOO0O.OoooOo0(wja3o2vx62.OooO0O0);
            oooOO0O.Oooo0OO(wja3o2vx62.OooO0OO);
            oooOO0O.OoooO0(wja3o2vx62.HISPj7KHQ7);
            oooOO0O.OoooO(wja3o2vx62.Wja3o2vx62);
            oooOO0O.OoooOO0(wja3o2vx62.eyd3OXAZgV);
            oooOO0O.o000oOoO(wja3o2vx62.DxDJysLV5r);
            oooOO0O.Oooooo(wja3o2vx62.BsUTWEAMAI);
            oooOO0O.OooooO0(wja3o2vx62.R7N8DF4OVS);
            oooOO0O.OooOooo(mediaFormat.getInteger("channel-count"));
            oooOO0O.Oooooo0(mediaFormat.getInteger("sample-rate"));
            Wja3o2vx62 wja3o2vx623 = new Wja3o2vx62(oooOO0O);
            boolean z = this.codecNeedsDiscardChannelsWorkaround;
            int i2 = wja3o2vx623.OooOOoo;
            if (z && i2 == 6 && (i = wja3o2vx62.OooOOoo) < 6) {
                iArr = new int[i];
                for (int i3 = 0; i3 < i; i3++) {
                    iArr[i3] = i3;
                }
            } else if (this.codecNeedsVorbisToAndroidChannelMappingWorkaround) {
                if (i2 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i2 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i2 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i2 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i2 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            wja3o2vx62 = wja3o2vx623;
        }
        try {
            if (C1919OooOo0o.HISPj7KHQ7 >= 29) {
                if (!o00ooo() || OooO0oo().HISPj7KHQ7 == 0) {
                    ((C2048Oooo0oO) this.audioSink).Oooo0(0);
                } else {
                    ((C2048Oooo0oO) this.audioSink).Oooo0(OooO0oo().HISPj7KHQ7);
                }
            }
            ((C2048Oooo0oO) this.audioSink).OooO00o(wja3o2vx62, iArr);
        } catch (AudioSink$ConfigurationException e) {
            throw OooO0Oo(e, e.format, false, 5001);
        }
    }

    public final void o0OOO0o(String str) {
        this.eventDispatcher.OooO(str);
    }

    public final OooO00o o0Oo0oo(Oooo0 oooo0) {
        Wja3o2vx62 wja3o2vx62 = oooo0.Wja3o2vx62;
        wja3o2vx62.getClass();
        this.inputFormat = wja3o2vx62;
        OooO00o o0Oo0oo = super.o0Oo0oo(oooo0);
        this.eventDispatcher.OooOO0o(wja3o2vx62, o0Oo0oo);
        return o0Oo0oo;
    }

    public final void o0ooOOo(Exception exc) {
        OooO.DxDJysLV5r(TAG, "Audio codec error", exc);
        this.eventDispatcher.OooO0Oo(exc);
    }

    public final void o0ooOoO(String str, long j, long j2) {
        this.eventDispatcher.OooO0oo(str, j, j2);
    }

    public final void oo0o0Oo() {
        this.audioSink.getClass();
    }
}
