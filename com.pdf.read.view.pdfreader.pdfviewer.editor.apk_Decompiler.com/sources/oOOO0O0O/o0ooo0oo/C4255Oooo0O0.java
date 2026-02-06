package oOOO0O0O.o0OOo0Oo;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioSink$ConfigurationException;
import com.google.android.exoplayer2.audio.AudioSink$InitializationException;
import com.google.android.exoplayer2.audio.AudioSink$WriteException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O0O00.C2071OooOOOo;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.OooOo00;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o00Ooo;
import oOOO0O0O.o0OOo0O.oo0o0Oo;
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
import oOOO0O0O.o0Oo0Oo.C4633OooOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo.o00O0O;

/* renamed from: oOOO0O0O.o0OOo0Oo.Oooo0O0  reason: case insensitive filesystem */
public final class C4255Oooo0O0 extends C4478OooO0oO implements C4633OooOOo {
    private static final String TAG = "MediaCodecAudioRenderer";
    private static final String VIVO_BITS_PER_SAMPLE_KEY = "v-bits-per-sample";
    private boolean allowFirstBufferPositionDiscontinuity;
    private boolean allowPositionDiscontinuity;
    private final OooOO0O audioSink;
    private boolean audioSinkNeedsReset;
    private int codecMaxInputSize;
    private boolean codecNeedsDiscardChannelsWorkaround;
    private final Context context;
    private long currentPositionUs;
    @Nullable
    private Oooo000 decryptOnlyCodecFormat;
    /* access modifiers changed from: private */
    public final C4236OooO0oo eventDispatcher;
    private boolean experimentalKeepAudioTrackOnSeek;
    /* access modifiers changed from: private */
    @Nullable
    public oo0o0Oo wakeupListener;

    public C4255Oooo0O0(Context context2, OooO0O0 oooO0O0, C4479OooO0oo oooO0oo, boolean z, Handler handler, OooOo00 oooOo00, C4250OooOooO oooOooO) {
        super(1, oooO0O0, oooO0oo, z, 44100.0f);
        this.context = context2.getApplicationContext();
        this.audioSink = oooOooO;
        this.eventDispatcher = new C4236OooO0oo(handler, oooOo00);
        oooOooO.OooOooO(new SJowARcXwM(this, 10));
    }

    public static ImmutableList o000000O(C4479OooO0oo oooO0oo, Oooo000 oooo000, boolean z, OooOO0O oooOO0O) {
        String str = oooo000.o0000oO0;
        if (str == null) {
            return ImmutableList.of();
        }
        if (((C4250OooOooO) oooOO0O).OooO0oO(oooo000) != 0) {
            List BsUTWEAMAI = OooOOOO.BsUTWEAMAI(MimeTypes.AUDIO_RAW, false, false);
            C4477OooO0o0 oooO0o0 = BsUTWEAMAI.isEmpty() ? null : (C4477OooO0o0) BsUTWEAMAI.get(0);
            if (oooO0o0 != null) {
                return ImmutableList.of(oooO0o0);
            }
        }
        ((C4430OooOo0) oooO0oo).getClass();
        List BsUTWEAMAI2 = OooOOOO.BsUTWEAMAI(str, z, false);
        String Wja3o2vx62 = OooOOOO.Wja3o2vx62(oooo000);
        if (Wja3o2vx62 == null) {
            return ImmutableList.copyOf(BsUTWEAMAI2);
        }
        List BsUTWEAMAI3 = OooOOOO.BsUTWEAMAI(Wja3o2vx62, z, false);
        o00O0O builder = ImmutableList.builder();
        builder.OooooOo(BsUTWEAMAI2);
        builder.OooooOo(BsUTWEAMAI3);
        return builder.OoooooO();
    }

    public final void OooOOOO() {
        this.audioSinkNeedsReset = true;
        try {
            ((C4250OooOooO) this.audioSink).OooO0Oo();
            try {
                super.OooOOOO();
            } finally {
                this.eventDispatcher.OooO0o(this.o0000OO0);
            }
        } catch (Throwable th) {
            super.OooOOOO();
            throw th;
        } finally {
            this.eventDispatcher.OooO0o(this.o0000OO0);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0OOo0o0.R7N8DF4OVS, java.lang.Object] */
    public final void OooOOOo(boolean z, boolean z2) {
        ? obj = new Object();
        this.o0000OO0 = obj;
        this.eventDispatcher.OooO0oO(obj);
        if (OooO0O0().HISPj7KHQ7) {
            ((C4250OooOooO) this.audioSink).OooO0O0();
        } else {
            ((C4250OooOooO) this.audioSink).OyIbF7L6XB();
        }
        ((C4250OooOooO) this.audioSink).Oooo000(OooO0Oo());
    }

    public final void OooOOo() {
        try {
            super.OooOOo();
        } finally {
            if (this.audioSinkNeedsReset) {
                this.audioSinkNeedsReset = false;
                ((C4250OooOooO) this.audioSink).OooOo0o();
            }
        }
    }

    public final void OooOOo0(long j, boolean z) {
        super.OooOOo0(j, z);
        if (this.experimentalKeepAudioTrackOnSeek) {
            ((C4250OooOooO) this.audioSink).OooO0OO();
        } else {
            ((C4250OooOooO) this.audioSink).OooO0Oo();
        }
        this.currentPositionUs = j;
        this.allowFirstBufferPositionDiscontinuity = true;
        this.allowPositionDiscontinuity = true;
    }

    public final void OooOOoo() {
        ((C4250OooOooO) this.audioSink).OooOo00();
    }

    public final void OooOo00() {
        o00000();
        ((C4250OooOooO) this.audioSink).OooOOoo();
    }

    public final OooO00o OooOooo(C4477OooO0o0 oooO0o0, Oooo000 oooo000, Oooo000 oooo0002) {
        OooO00o Wja3o2vx62 = oooO0o0.Wja3o2vx62(oooo000, oooo0002);
        int o000000 = o000000(oooO0o0, oooo0002);
        int i = this.codecMaxInputSize;
        int i2 = Wja3o2vx62.BsUTWEAMAI;
        if (o000000 > i) {
            i2 |= 64;
        }
        int i3 = i2;
        return new OooO00o(oooO0o0.HISPj7KHQ7, oooo000, oooo0002, i3 != 0 ? 0 : Wja3o2vx62.DxDJysLV5r, i3);
    }

    public final float OoooO00(float f, Oooo000[] oooo000Arr) {
        int i = -1;
        for (Oooo000 oooo000 : oooo000Arr) {
            int i2 = oooo000.o000O0;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return f * ((float) i);
    }

    public final ArrayList OoooO0O(C4479OooO0oo oooO0oo, Oooo000 oooo000, boolean z) {
        ImmutableList o000000O = o000000O(oooO0oo, oooo000, z, this.audioSink);
        int i = OooOOOO.HISPj7KHQ7;
        ArrayList arrayList = new ArrayList(o000000O);
        Collections.sort(arrayList, new C2071OooOOOo(new OooO(oooo000), 2));
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a9, code lost:
        if ("AXON 7 mini".equals(r2) == false) goto L_0x00ac;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x010a  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOoo0O.OooO00o OoooOO0(oOOO0O0O.o0OOoo0O.C4477OooO0o0 r12, oOOO0O0O.o0OOo0O.Oooo000 r13, android.media.MediaCrypto r14, float r15) {
        /*
            r11 = this;
            oOOO0O0O.o0OOo0O.Oooo000[] r0 = r11.OooO0oo()
            int r1 = r11.o000000(r12, r13)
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
            oOOO0O0O.o0OOo0o0.OooO00o r7 = r12.Wja3o2vx62(r13, r6)
            int r7 = r7.DxDJysLV5r
            if (r7 == 0) goto L_0x0024
            int r6 = r11.o000000(r12, r6)
            int r1 = java.lang.Math.max(r1, r6)
        L_0x0024:
            int r5 = r5 + 1
            goto L_0x0010
        L_0x0027:
            r11.codecMaxInputSize = r1
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r1 = 24
            if (r0 >= r1) goto L_0x005f
            java.lang.String r2 = "OMX.SEC.aac.dec"
            java.lang.String r5 = r12.HISPj7KHQ7
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x005f
            java.lang.String r2 = "samsung"
            java.lang.String r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.eyd3OXAZgV
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x005f
            java.lang.String r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.Wja3o2vx62
            java.lang.String r5 = "zeroflte"
            boolean r5 = r2.startsWith(r5)
            if (r5 != 0) goto L_0x005d
            java.lang.String r5 = "herolte"
            boolean r5 = r2.startsWith(r5)
            if (r5 != 0) goto L_0x005d
            java.lang.String r5 = "heroqlte"
            boolean r2 = r2.startsWith(r5)
            if (r2 == 0) goto L_0x005f
        L_0x005d:
            r2 = r3
            goto L_0x0060
        L_0x005f:
            r2 = r4
        L_0x0060:
            r11.codecNeedsDiscardChannelsWorkaround = r2
            int r2 = r11.codecMaxInputSize
            android.media.MediaFormat r7 = new android.media.MediaFormat
            r7.<init>()
            java.lang.String r5 = "mime"
            java.lang.String r6 = r12.eyd3OXAZgV
            r7.setString(r5, r6)
            int r5 = r13.o000O00O
            java.lang.String r6 = "channel-count"
            r7.setInteger(r6, r5)
            java.lang.String r5 = "sample-rate"
            int r6 = r13.o000O0
            r7.setInteger(r5, r6)
            java.util.List r5 = r13.o0000oOo
            oOOO0O0O.o0Oo0Oo.C4635OooOOoo.Wja3o2vx62(r7, r5)
            java.lang.String r5 = "max-input-size"
            oOOO0O0O.o0Oo0Oo.C4635OooOOoo.HISPj7KHQ7(r7, r5, r2)
            r2 = 23
            if (r0 < r2) goto L_0x00b1
            java.lang.String r5 = "priority"
            r7.setInteger(r5, r4)
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r4 == 0) goto L_0x00b1
            if (r0 != r2) goto L_0x00ac
            java.lang.String r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            java.lang.String r4 = "ZTE B2017G"
            boolean r4 = r4.equals(r2)
            if (r4 != 0) goto L_0x00b1
            java.lang.String r4 = "AXON 7 mini"
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x00ac
            goto L_0x00b1
        L_0x00ac:
            java.lang.String r2 = "operating-rate"
            r7.setFloat(r2, r15)
        L_0x00b1:
            r15 = 28
            java.lang.String r2 = r13.o0000oO0
            if (r0 > r15) goto L_0x00c4
            java.lang.String r15 = "audio/ac4"
            boolean r15 = r15.equals(r2)
            if (r15 == 0) goto L_0x00c4
            java.lang.String r15 = "ac4-is-sync"
            r7.setInteger(r15, r3)
        L_0x00c4:
            java.lang.String r15 = "audio/raw"
            if (r0 < r1) goto L_0x00f1
            oOOO0O0O.o0OOo0Oo.OooOO0O r1 = r11.audioSink
            oOOO0O0O.o0OOo0O.OooOooo r3 = new oOOO0O0O.o0OOo0O.OooOooo
            r3.<init>()
            r3.OoooOO0(r15)
            int r4 = r13.o000O00O
            r3.OooOo(r4)
            r3.o000oOoO(r6)
            r4 = 4
            r3.Oooo0oo(r4)
            oOOO0O0O.o0OOo0O.Oooo000 r5 = new oOOO0O0O.o0OOo0O.Oooo000
            r5.<init>(r3)
            oOOO0O0O.o0OOo0Oo.OooOooO r1 = (oOOO0O0O.o0OOo0Oo.C4250OooOooO) r1
            int r1 = r1.OooO0oO(r5)
            r3 = 2
            if (r1 != r3) goto L_0x00f1
            java.lang.String r1 = "pcm-encoding"
            r7.setInteger(r1, r4)
        L_0x00f1:
            r1 = 32
            if (r0 < r1) goto L_0x00fc
            java.lang.String r0 = "max-output-channel-count"
            r1 = 99
            r7.setInteger(r0, r1)
        L_0x00fc:
            java.lang.String r0 = r12.Wja3o2vx62
            boolean r0 = r15.equals(r0)
            if (r0 == 0) goto L_0x010c
            boolean r15 = r15.equals(r2)
            if (r15 != 0) goto L_0x010c
            r15 = r13
            goto L_0x010d
        L_0x010c:
            r15 = 0
        L_0x010d:
            r11.decryptOnlyCodecFormat = r15
            oOOO0O0O.o0OOoo0O.OooO00o r15 = new oOOO0O0O.o0OOoo0O.OooO00o
            r9 = 0
            r5 = r15
            r6 = r12
            r8 = r13
            r10 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4255Oooo0O0.OoooOO0(oOOO0O0O.o0OOoo0O.OooO0o0, oOOO0O0O.o0OOo0O.Oooo000, android.media.MediaCrypto, float):oOOO0O0O.o0OOoo0O.OooO00o");
    }

    public final void Ooooo00(Exception exc) {
        C4632OooOOOo.DxDJysLV5r(TAG, "Audio codec error", exc);
        this.eventDispatcher.OooO0O0(exc);
    }

    public final void Ooooo0o(String str, long j, long j2) {
        this.eventDispatcher.OooO0Oo(str, j, j2);
    }

    public final void OooooO0(String str) {
        this.eventDispatcher.OooO0o0(str);
    }

    public final OooO00o OooooOO(C4168Oooo00O oooo00O) {
        OooO00o OooooOO = super.OooooOO(oooo00O);
        this.eventDispatcher.OooO0oo(oooo00O.Wja3o2vx62, OooooOO);
        return OooooOO;
    }

    public final void OooooOo(Oooo000 oooo000, MediaFormat mediaFormat) {
        int i;
        Oooo000 oooo0002 = this.decryptOnlyCodecFormat;
        int[] iArr = null;
        if (oooo0002 != null) {
            oooo000 = oooo0002;
        } else if (Oooo0oO() != null) {
            int OooO = MimeTypes.AUDIO_RAW.equals(oooo000.o0000oO0) ? oooo000.o000O0Oo : (C4650Oooo0o0.HISPj7KHQ7 < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey(VIVO_BITS_PER_SAMPLE_KEY) ? C4650Oooo0o0.OooO(mediaFormat.getInteger(VIVO_BITS_PER_SAMPLE_KEY)) : 2 : mediaFormat.getInteger("pcm-encoding");
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.OoooOO0(MimeTypes.AUDIO_RAW);
            oooOooo.Oooo0oo(OooO);
            oooOooo.OooOooO(oooo000.o000OO0O);
            oooOooo.OooOooo(oooo000.o000O0O0);
            oooOooo.OooOo(mediaFormat.getInteger("channel-count"));
            oooOooo.o000oOoO(mediaFormat.getInteger("sample-rate"));
            Oooo000 oooo0003 = new Oooo000(oooOooo);
            if (this.codecNeedsDiscardChannelsWorkaround && oooo0003.o000O00O == 6 && (i = oooo000.o000O00O) < 6) {
                iArr = new int[i];
                for (int i2 = 0; i2 < i; i2++) {
                    iArr[i2] = i2;
                }
            }
            oooo000 = oooo0003;
        }
        try {
            ((C4250OooOooO) this.audioSink).SJowARcXwM(oooo000, iArr);
        } catch (AudioSink$ConfigurationException e) {
            throw SJowARcXwM(e, e.format, false, 5001);
        }
    }

    public final void Oooooo0() {
        this.audioSink.getClass();
    }

    public final void OoooooO() {
        ((C4250OooOooO) this.audioSink).OooOOO0();
    }

    public final void Ooooooo(C4306cWbN6pumKk cwbn6pumkk) {
        if (this.allowFirstBufferPositionDiscontinuity && !cwbn6pumkk.DxDJysLV5r(Integer.MIN_VALUE)) {
            if (Math.abs(cwbn6pumkk.o0000OOo - this.currentPositionUs) > 500000) {
                this.currentPositionUs = cwbn6pumkk.o0000OOo;
            }
            this.allowFirstBufferPositionDiscontinuity = false;
        }
    }

    public final void eyd3OXAZgV(o00Ooo o00ooo) {
        ((C4250OooOooO) this.audioSink).OooOooo(o00ooo);
    }

    public final C4633OooOOo getMediaClock() {
        return this;
    }

    public final String getName() {
        return TAG;
    }

    public final o00Ooo getPlaybackParameters() {
        return ((C4250OooOooO) this.audioSink).OooO();
    }

    public final long getPositionUs() {
        if (OooO0o() == 2) {
            o00000();
        }
        return this.currentPositionUs;
    }

    public final void handleMessage(int i, Object obj) {
        if (i == 2) {
            ((C4250OooOooO) this.audioSink).Oooo00o(((Float) obj).floatValue());
        } else if (i == 3) {
            ((C4250OooOooO) this.audioSink).OooOoO0((C4263OyIbF7L6XB) obj);
        } else if (i != 6) {
            switch (i) {
                case 9:
                    OooOO0O oooOO0O = this.audioSink;
                    C4250OooOooO oooOooO = (C4250OooOooO) oooOO0O;
                    oooOooO.OooOoO(oooOooO.OooO0oo().HISPj7KHQ7, ((Boolean) obj).booleanValue());
                    return;
                case 10:
                    ((C4250OooOooO) this.audioSink).OooOoOO(((Integer) obj).intValue());
                    return;
                case 11:
                    this.wakeupListener = (oo0o0Oo) obj;
                    return;
                case 12:
                    if (C4650Oooo0o0.HISPj7KHQ7 >= 23) {
                        Oooo0.HISPj7KHQ7(this.audioSink, obj);
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            ((C4250OooOooO) this.audioSink).OooOoo((C4238OooOOOo) obj);
        }
    }

    public final boolean isEnded() {
        return super.isEnded() && ((C4250OooOooO) this.audioSink).OooOOo0();
    }

    public final boolean isReady() {
        return ((C4250OooOooO) this.audioSink).OooOOO() || super.isReady();
    }

    public final void o00000() {
        long OooO0o = ((C4250OooOooO) this.audioSink).OooO0o(isEnded());
        if (OooO0o != Long.MIN_VALUE) {
            if (!this.allowPositionDiscontinuity) {
                OooO0o = Math.max(this.currentPositionUs, OooO0o);
            }
            this.currentPositionUs = OooO0o;
            this.allowPositionDiscontinuity = false;
        }
    }

    public final int o000000(C4477OooO0o0 oooO0o0, Oooo000 oooo000) {
        int i;
        if (!"OMX.google.raw.decoder".equals(oooO0o0.HISPj7KHQ7) || (i = C4650Oooo0o0.HISPj7KHQ7) >= 24 || (i == 23 && C4650Oooo0o0.OooOOoo(this.context))) {
            return oooo000.o0000oOO;
        }
        return -1;
    }

    public final void o000000o() {
        this.allowPositionDiscontinuity = true;
    }

    public final void o00Ooo() {
        try {
            ((C4250OooOooO) this.audioSink).OooOo0();
        } catch (AudioSink$WriteException e) {
            throw SJowARcXwM(e, e.format, e.isRecoverable, 5002);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004e, code lost:
        if ((r4.isEmpty() ? null : (oOOO0O0O.o0OOoo0O.C4477OooO0o0) r4.get(0)) != null) goto L_0x0050;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int o0OOO0o(oOOO0O0O.o0OOoo0O.C4479OooO0oo r11, oOOO0O0O.o0OOo0O.Oooo000 r12) {
        /*
            r10 = this;
            java.lang.String r0 = r12.o0000oO0
            boolean r0 = oOOO0O0O.o0Oo0Oo.OooOo00.cWbN6pumKk(r0)
            r1 = 0
            if (r0 != 0) goto L_0x000e
            int r11 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r1, r1, r1)
            return r11
        L_0x000e:
            int r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r2 = 21
            if (r0 < r2) goto L_0x0017
            r0 = 32
            goto L_0x0018
        L_0x0017:
            r0 = r1
        L_0x0018:
            r2 = 1
            int r3 = r12.o000O0oO
            if (r3 == 0) goto L_0x001f
            r4 = r2
            goto L_0x0020
        L_0x001f:
            r4 = r1
        L_0x0020:
            r5 = 2
            if (r3 == 0) goto L_0x0028
            if (r3 != r5) goto L_0x0026
            goto L_0x0028
        L_0x0026:
            r3 = r1
            goto L_0x0029
        L_0x0028:
            r3 = r2
        L_0x0029:
            java.lang.String r6 = "audio/raw"
            r7 = 8
            r8 = 4
            if (r3 == 0) goto L_0x0055
            oOOO0O0O.o0OOo0Oo.OooOO0O r9 = r10.audioSink
            oOOO0O0O.o0OOo0Oo.OooOooO r9 = (oOOO0O0O.o0OOo0Oo.C4250OooOooO) r9
            int r9 = r9.OooO0oO(r12)
            if (r9 == 0) goto L_0x0055
            if (r4 == 0) goto L_0x0050
            java.util.List r4 = oOOO0O0O.o0OOoo0O.OooOOOO.BsUTWEAMAI(r6, r1, r1)
            boolean r9 = r4.isEmpty()
            if (r9 == 0) goto L_0x0048
            r4 = 0
            goto L_0x004e
        L_0x0048:
            java.lang.Object r4 = r4.get(r1)
            oOOO0O0O.o0OOoo0O.OooO0o0 r4 = (oOOO0O0O.o0OOoo0O.C4477OooO0o0) r4
        L_0x004e:
            if (r4 == 0) goto L_0x0055
        L_0x0050:
            int r11 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r8, r7, r0)
            return r11
        L_0x0055:
            java.lang.String r4 = r12.o0000oO0
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L_0x006d
            oOOO0O0O.o0OOo0Oo.OooOO0O r4 = r10.audioSink
            oOOO0O0O.o0OOo0Oo.OooOooO r4 = (oOOO0O0O.o0OOo0Oo.C4250OooOooO) r4
            int r4 = r4.OooO0oO(r12)
            if (r4 == 0) goto L_0x0068
            goto L_0x006d
        L_0x0068:
            int r11 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r2, r1, r1)
            return r11
        L_0x006d:
            oOOO0O0O.o0OOo0Oo.OooOO0O r4 = r10.audioSink
            oOOO0O0O.o0OOo0O.OooOooo r9 = new oOOO0O0O.o0OOo0O.OooOooo
            r9.<init>()
            r9.OoooOO0(r6)
            int r6 = r12.o000O00O
            r9.OooOo(r6)
            int r6 = r12.o000O0
            r9.o000oOoO(r6)
            r9.Oooo0oo(r5)
            oOOO0O0O.o0OOo0O.Oooo000 r6 = new oOOO0O0O.o0OOo0O.Oooo000
            r6.<init>(r9)
            oOOO0O0O.o0OOo0Oo.OooOooO r4 = (oOOO0O0O.o0OOo0Oo.C4250OooOooO) r4
            int r4 = r4.OooO0oO(r6)
            if (r4 == 0) goto L_0x00f0
            oOOO0O0O.o0OOo0Oo.OooOO0O r4 = r10.audioSink
            com.google.common.collect.ImmutableList r11 = o000000O(r11, r12, r1, r4)
            boolean r4 = r11.isEmpty()
            if (r4 == 0) goto L_0x00a2
            int r11 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r2, r1, r1)
            return r11
        L_0x00a2:
            if (r3 != 0) goto L_0x00a9
            int r11 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r5, r1, r1)
            return r11
        L_0x00a9:
            java.lang.Object r3 = r11.get(r1)
            oOOO0O0O.o0OOoo0O.OooO0o0 r3 = (oOOO0O0O.o0OOoo0O.C4477OooO0o0) r3
            boolean r4 = r3.eyd3OXAZgV(r12)
            if (r4 != 0) goto L_0x00ce
            r5 = r2
        L_0x00b6:
            int r6 = r11.size()
            if (r5 >= r6) goto L_0x00ce
            java.lang.Object r6 = r11.get(r5)
            oOOO0O0O.o0OOoo0O.OooO0o0 r6 = (oOOO0O0O.o0OOoo0O.C4477OooO0o0) r6
            boolean r9 = r6.eyd3OXAZgV(r12)
            if (r9 == 0) goto L_0x00cb
            r11 = r1
            r3 = r6
            goto L_0x00d0
        L_0x00cb:
            int r5 = r5 + 1
            goto L_0x00b6
        L_0x00ce:
            r11 = r2
            r2 = r4
        L_0x00d0:
            if (r2 == 0) goto L_0x00d3
            goto L_0x00d4
        L_0x00d3:
            r8 = 3
        L_0x00d4:
            if (r2 == 0) goto L_0x00de
            boolean r12 = r3.DxDJysLV5r(r12)
            if (r12 == 0) goto L_0x00de
            r7 = 16
        L_0x00de:
            boolean r12 = r3.cWbN6pumKk
            if (r12 == 0) goto L_0x00e5
            r12 = 64
            goto L_0x00e6
        L_0x00e5:
            r12 = r1
        L_0x00e6:
            if (r11 == 0) goto L_0x00ea
            r1 = 128(0x80, float:1.794E-43)
        L_0x00ea:
            r11 = r8 | r7
            r11 = r11 | r0
            r11 = r11 | r12
            r11 = r11 | r1
            return r11
        L_0x00f0:
            int r11 = oOOO0O0O.o0OOo0O.o000OOo.BsUTWEAMAI(r2, r1, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0Oo.C4255Oooo0O0.o0OOO0o(oOOO0O0O.o0OOoo0O.OooO0oo, oOOO0O0O.o0OOo0O.Oooo000):int");
    }

    public final boolean o0ooOoO(Oooo000 oooo000) {
        return ((C4250OooOooO) this.audioSink).OooO0oO(oooo000) != 0;
    }

    public final boolean ooOO(long j, long j2, OooO0OO oooO0OO, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Oooo000 oooo000) {
        byteBuffer.getClass();
        if (this.decryptOnlyCodecFormat != null && (i2 & 2) != 0) {
            oooO0OO.getClass();
            oooO0OO.OooO00o(i, false);
            return true;
        } else if (z) {
            if (oooO0OO != null) {
                oooO0OO.OooO00o(i, false);
            }
            this.o0000OO0.R7N8DF4OVS += i3;
            ((C4250OooOooO) this.audioSink).OooOOO0();
            return true;
        } else {
            try {
                if (!((C4250OooOooO) this.audioSink).OooOO0o(byteBuffer, j3, i3)) {
                    return false;
                }
                if (oooO0OO != null) {
                    oooO0OO.OooO00o(i, false);
                }
                this.o0000OO0.BsUTWEAMAI += i3;
                return true;
            } catch (AudioSink$InitializationException e) {
                throw SJowARcXwM(e, e.format, e.isRecoverable, 5001);
            } catch (AudioSink$WriteException e2) {
                throw SJowARcXwM(e2, oooo000, e2.isRecoverable, 5002);
            }
        }
    }
}
