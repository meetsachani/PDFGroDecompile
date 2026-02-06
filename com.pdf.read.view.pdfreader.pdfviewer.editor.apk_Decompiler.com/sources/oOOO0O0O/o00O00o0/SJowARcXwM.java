package oOOO0O0O.o00O00o0;

import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00O0OO0.C2117Ooooo0o;
import oOOO0O0O.o00O0OOo.OooO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public abstract class SJowARcXwM implements o0OoOo0, o00O0O {
    private Wja3o2vx62 clock;
    private o00Oo0 configuration;
    private final Oooo0 formatHolder;
    private int index;
    private long lastResetPositionUs;
    private final Object lock = new Object();
    private C1953OooOOOo playerId;
    private long readingPositionUs;
    private C2009ooOO rendererCapabilitiesListener;
    private int state;
    private C2117Ooooo0o stream;
    private androidx.media3.common.Wja3o2vx62[] streamFormats;
    private boolean streamIsFinal;
    private long streamOffsetUs;
    private boolean throwRendererExceptionIsExecuting;
    private C1898OoooOO0 timeline;
    private final int trackType;

    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Object, oOOO0O0O.o00O00o0.Oooo0] */
    public SJowARcXwM(int i) {
        this.trackType = i;
        this.formatHolder = new Object();
        this.readingPositionUs = Long.MIN_VALUE;
        this.timeline = C1898OoooOO0.HISPj7KHQ7;
    }

    public final Oooo0 OooO() {
        Oooo0 oooo0 = this.formatHolder;
        oooo0.HISPj7KHQ7 = null;
        oooo0.Wja3o2vx62 = null;
        return oooo0;
    }

    public final void OooO0O0() {
        synchronized (this.lock) {
            this.rendererCapabilitiesListener = null;
        }
    }

    public final ExoPlaybackException OooO0OO(MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, androidx.media3.common.Wja3o2vx62 wja3o2vx62) {
        return OooO0Oo(mediaCodecUtil$DecoderQueryException, wja3o2vx62, false, 4002);
    }

    public final ExoPlaybackException OooO0Oo(Exception exc, androidx.media3.common.Wja3o2vx62 wja3o2vx62, boolean z, int i) {
        int i2;
        if (wja3o2vx62 != null && !this.throwRendererExceptionIsExecuting) {
            this.throwRendererExceptionIsExecuting = true;
            try {
                i2 = BsUTWEAMAI(wja3o2vx62) & 7;
            } catch (ExoPlaybackException unused) {
            } finally {
                this.throwRendererExceptionIsExecuting = false;
            }
            return ExoPlaybackException.createForRenderer(exc, getName(), this.index, wja3o2vx62, i2, z, i);
        }
        i2 = 4;
        return ExoPlaybackException.createForRenderer(exc, getName(), this.index, wja3o2vx62, i2, z, i);
    }

    public final void OooO0o(o00Oo0 o00oo0, androidx.media3.common.Wja3o2vx62[] wja3o2vx62Arr, C2117Ooooo0o ooooo0o, boolean z, boolean z2, long j, long j2, C2091OooOoO0 oooOoO0) {
        boolean z3 = z;
        C8253OooO0Oo.OooOOO0(this.state == 0);
        this.configuration = o00oo0;
        this.state = 1;
        boolean z4 = z2;
        OooOo0o(z, z2);
        Oooo00O(wja3o2vx62Arr, ooooo0o, j, j2, oooOoO0);
        Oooo0(j, z);
    }

    public final void OooO0o0() {
        boolean z = true;
        if (this.state != 1) {
            z = false;
        }
        C8253OooO0Oo.OooOOO0(z);
        Oooo0 oooo0 = this.formatHolder;
        oooo0.HISPj7KHQ7 = null;
        oooo0.Wja3o2vx62 = null;
        this.state = 0;
        this.stream = null;
        this.streamFormats = null;
        this.streamIsFinal = false;
        OooOo0O();
    }

    public final Wja3o2vx62 OooO0oO() {
        Wja3o2vx62 wja3o2vx62 = this.clock;
        wja3o2vx62.getClass();
        return wja3o2vx62;
    }

    public final o00Oo0 OooO0oo() {
        o00Oo0 o00oo0 = this.configuration;
        o00oo0.getClass();
        return o00oo0;
    }

    public final long OooOO0() {
        return this.lastResetPositionUs;
    }

    public final C1953OooOOOo OooOO0O() {
        C1953OooOOOo oooOOOo = this.playerId;
        oooOOOo.getClass();
        return oooOOOo;
    }

    public final long OooOO0o() {
        return this.readingPositionUs;
    }

    public final C2117Ooooo0o OooOOO() {
        return this.stream;
    }

    public final int OooOOO0() {
        return this.state;
    }

    public final androidx.media3.common.Wja3o2vx62[] OooOOOO() {
        androidx.media3.common.Wja3o2vx62[] wja3o2vx62Arr = this.streamFormats;
        wja3o2vx62Arr.getClass();
        return wja3o2vx62Arr;
    }

    public final int OooOOOo() {
        return this.trackType;
    }

    public final void OooOOo(int i, C1953OooOOOo oooOOOo, C1914OooOOo oooOOo) {
        this.index = i;
        this.playerId = oooOOOo;
        this.clock = oooOOo;
    }

    public final boolean OooOOo0() {
        return this.readingPositionUs == Long.MIN_VALUE;
    }

    public final boolean OooOOoo() {
        return this.streamIsFinal;
    }

    public abstract void OooOo(long j, boolean z);

    public final void OooOo0() {
        C2117Ooooo0o ooooo0o = this.stream;
        ooooo0o.getClass();
        ooooo0o.maybeThrowError();
    }

    public final boolean OooOo00() {
        if (OooOOo0()) {
            return this.streamIsFinal;
        }
        C2117Ooooo0o ooooo0o = this.stream;
        ooooo0o.getClass();
        return ooooo0o.isReady();
    }

    public abstract void OooOo0O();

    public void OooOo0o(boolean z, boolean z2) {
    }

    public final void OooOoO() {
        C2009ooOO oooo;
        synchronized (this.lock) {
            oooo = this.rendererCapabilitiesListener;
        }
        if (oooo != null) {
            ((OooO) oooo).OooO0o(this);
        }
    }

    public void OooOoO0() {
    }

    public void OooOoOO() {
    }

    public void OooOoo() {
    }

    public void OooOoo0() {
    }

    public abstract void OooOooO(androidx.media3.common.Wja3o2vx62[] wja3o2vx62Arr, long j, long j2);

    public final int OooOooo(Oooo0 oooo0, C1930R7N8DF4OVS r7n8df4ovs, int i) {
        C2117Ooooo0o ooooo0o = this.stream;
        ooooo0o.getClass();
        int OooO00o = ooooo0o.OooO00o(oooo0, r7n8df4ovs, i);
        if (OooO00o == -4) {
            if (r7n8df4ovs.eyd3OXAZgV(4)) {
                this.readingPositionUs = Long.MIN_VALUE;
                return this.streamIsFinal ? -4 : -3;
            }
            long j = r7n8df4ovs.o0000Oo0 + this.streamOffsetUs;
            r7n8df4ovs.o0000Oo0 = j;
            this.readingPositionUs = Math.max(this.readingPositionUs, j);
        } else if (OooO00o == -5) {
            androidx.media3.common.Wja3o2vx62 wja3o2vx62 = oooo0.Wja3o2vx62;
            wja3o2vx62.getClass();
            long j2 = wja3o2vx62.OooOO0;
            if (j2 != Long.MAX_VALUE) {
                OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
                oooOO0O.Ooooooo(j2 + this.streamOffsetUs);
                oooo0.Wja3o2vx62 = new androidx.media3.common.Wja3o2vx62(oooOO0O);
            }
        }
        return OooO00o;
    }

    public final void Oooo0(long j, boolean z) {
        this.streamIsFinal = false;
        this.lastResetPositionUs = j;
        this.readingPositionUs = j;
        OooOo(j, z);
    }

    public final void Oooo000() {
        C8253OooO0Oo.OooOOO0(this.state == 0);
        OooOoO0();
    }

    public final void Oooo00O(androidx.media3.common.Wja3o2vx62[] wja3o2vx62Arr, C2117Ooooo0o ooooo0o, long j, long j2, C2091OooOoO0 oooOoO0) {
        C8253OooO0Oo.OooOOO0(!this.streamIsFinal);
        this.stream = ooooo0o;
        if (this.readingPositionUs == Long.MIN_VALUE) {
            this.readingPositionUs = j;
        }
        this.streamFormats = wja3o2vx62Arr;
        this.streamOffsetUs = j2;
        OooOooO(wja3o2vx62Arr, j, j2);
    }

    public final void Oooo00o() {
        C8253OooO0Oo.OooOOO0(this.state == 0);
        Oooo0 oooo0 = this.formatHolder;
        oooo0.HISPj7KHQ7 = null;
        oooo0.Wja3o2vx62 = null;
        OooOoOO();
    }

    public final void Oooo0O0() {
        this.streamIsFinal = true;
    }

    public final void Oooo0OO(C2009ooOO oooo) {
        synchronized (this.lock) {
            this.rendererCapabilitiesListener = oooo;
        }
    }

    public final int Oooo0o(long j) {
        C2117Ooooo0o ooooo0o = this.stream;
        ooooo0o.getClass();
        return ooooo0o.skipData(j - this.streamOffsetUs);
    }

    public final void Oooo0o0(C1898OoooOO0 ooooOO0) {
        if (!C1919OooOo0o.HISPj7KHQ7(this.timeline, ooooOO0)) {
            this.timeline = ooooOO0;
        }
    }

    public final void Oooo0oO() {
        boolean z = true;
        if (this.state != 1) {
            z = false;
        }
        C8253OooO0Oo.OooOOO0(z);
        this.state = 2;
        OooOoo0();
    }

    public final void Oooo0oo() {
        C8253OooO0Oo.OooOOO0(this.state == 2);
        this.state = 1;
        OooOoo();
    }

    public C1987Oooo0oo getMediaClock() {
        return null;
    }

    public void handleMessage(int i, Object obj) {
    }

    public boolean isEnded() {
        return OooOOo0();
    }

    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }
}
