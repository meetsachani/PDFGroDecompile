package oOOO0O0O.o00O0OO0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;
import oOOO0O0O.o00O00o0.o00Ooo;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OO0.OooOOo0  reason: case insensitive filesystem */
public final class C2085OooOOo0 implements C2089OooOo0o, C2088OooOo0O {
    private final C2164Wja3o2vx62 allocator;
    private C2088OooOo0O callback;
    private C2083OooOOOo listener;
    private C2089OooOo0o mediaPeriod;
    private C2092OooOoOO mediaSource;
    private boolean notifiedPrepareError;
    public final C2091OooOoO0 o0000OO0;
    private long preparePositionOverrideUs = C.TIME_UNSET;
    private final long preparePositionUs;

    public C2085OooOOo0(C2091OooOoO0 oooOoO0, C2164Wja3o2vx62 wja3o2vx62, long j) {
        this.o0000OO0 = oooOoO0;
        this.allocator = wja3o2vx62;
        this.preparePositionUs = j;
    }

    public final long BsUTWEAMAI(C2135OooOO0o[] oooOO0oArr, boolean[] zArr, C2117Ooooo0o[] ooooo0oArr, boolean[] zArr2, long j) {
        long j2 = this.preparePositionOverrideUs;
        long j3 = (j2 == C.TIME_UNSET || j != this.preparePositionUs) ? j : j2;
        this.preparePositionOverrideUs = C.TIME_UNSET;
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return oooOo0o.BsUTWEAMAI(oooOO0oArr, zArr, ooooo0oArr, zArr2, j3);
    }

    public final void DxDJysLV5r(C2118OooooO0 oooooO0) {
        C2089OooOo0o oooOo0o = (C2089OooOo0o) oooooO0;
        C2088OooOo0O oooOo0O = this.callback;
        int i = C1919OooOo0o.HISPj7KHQ7;
        oooOo0O.DxDJysLV5r(this);
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        return oooOo0o != null && oooOo0o.HISPj7KHQ7(oooo0oO);
    }

    public final void OooO00o(long j) {
        this.preparePositionOverrideUs = j;
    }

    public final void OooO0O0() {
        if (this.mediaPeriod != null) {
            C2092OooOoOO oooOoOO = this.mediaSource;
            oooOoOO.getClass();
            oooOoOO.DxDJysLV5r(this.mediaPeriod);
        }
    }

    public final void OooO0OO(C2092OooOoOO oooOoOO) {
        C8253OooO0Oo.OooOOO0(this.mediaSource == null);
        this.mediaSource = oooOoOO;
    }

    public final long OyIbF7L6XB() {
        return this.preparePositionUs;
    }

    public final long R7N8DF4OVS(long j, o00Ooo o00ooo) {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return oooOo0o.R7N8DF4OVS(j, o00ooo);
    }

    public final long SJowARcXwM() {
        return this.preparePositionOverrideUs;
    }

    public final void Wja3o2vx62(C2088OooOo0O oooOo0O, long j) {
        this.callback = oooOo0O;
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        if (oooOo0o != null) {
            long j2 = this.preparePositionUs;
            long j3 = this.preparePositionOverrideUs;
            if (j3 != C.TIME_UNSET) {
                j2 = j3;
            }
            oooOo0o.Wja3o2vx62(this, j2);
        }
    }

    public final void cWbN6pumKk(C2091OooOoO0 oooOoO0) {
        long j = this.preparePositionUs;
        long j2 = this.preparePositionOverrideUs;
        if (j2 != C.TIME_UNSET) {
            j = j2;
        }
        C2092OooOoOO oooOoOO = this.mediaSource;
        oooOoOO.getClass();
        C2089OooOo0o BsUTWEAMAI = oooOoOO.BsUTWEAMAI(oooOoO0, this.allocator, j);
        this.mediaPeriod = BsUTWEAMAI;
        if (this.callback != null) {
            BsUTWEAMAI.Wja3o2vx62(this, j);
        }
    }

    public final void discardBuffer(long j, boolean z) {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        oooOo0o.discardBuffer(j, z);
    }

    public final void eyd3OXAZgV(C2089OooOo0o oooOo0o) {
        C2088OooOo0O oooOo0O = this.callback;
        int i = C1919OooOo0o.HISPj7KHQ7;
        oooOo0O.eyd3OXAZgV(this);
        if (this.listener != null) {
            throw null;
        }
    }

    public final long getBufferedPositionUs() {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return oooOo0o.getBufferedPositionUs();
    }

    public final long getNextLoadPositionUs() {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return oooOo0o.getNextLoadPositionUs();
    }

    public final C2126o00ooo getTrackGroups() {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return oooOo0o.getTrackGroups();
    }

    public final boolean isLoading() {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        return oooOo0o != null && oooOo0o.isLoading();
    }

    public final void maybeThrowPrepareError() {
        try {
            C2089OooOo0o oooOo0o = this.mediaPeriod;
            if (oooOo0o != null) {
                oooOo0o.maybeThrowPrepareError();
                return;
            }
            C2092OooOoOO oooOoOO = this.mediaSource;
            if (oooOoOO != null) {
                oooOoOO.maybeThrowSourceInfoRefreshError();
            }
        } catch (IOException e) {
            C2083OooOOOo oooOOOo = this.listener;
            if (oooOOOo == null) {
                throw e;
            } else if (!this.notifiedPrepareError) {
                this.notifiedPrepareError = true;
                ((C8253OooO0Oo) oooOOOo).OooOoo0(this.o0000OO0, e);
            }
        }
    }

    public final long readDiscontinuity() {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return oooOo0o.readDiscontinuity();
    }

    public final void reevaluateBuffer(long j) {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        oooOo0o.reevaluateBuffer(j);
    }

    public final long seekToUs(long j) {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        int i = C1919OooOo0o.HISPj7KHQ7;
        return oooOo0o.seekToUs(j);
    }
}
