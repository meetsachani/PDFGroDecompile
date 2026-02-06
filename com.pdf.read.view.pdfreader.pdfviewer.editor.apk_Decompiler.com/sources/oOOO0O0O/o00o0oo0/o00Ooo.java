package oOOO0O0O.o00O0OO0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00o0.C1984Oooo0o;
import oOOO0O0O.o00O00o0.C1986Oooo0oO;
import oOOO0O0O.o00O0OOo.C2135OooOO0o;

public final class o00Ooo implements C2089OooOo0o, C2088OooOo0O {
    private C2088OooOo0O callback;
    private final C2089OooOo0o mediaPeriod;
    private final long timeOffsetUs;

    public o00Ooo(C2089OooOo0o oooOo0o, long j) {
        this.mediaPeriod = oooOo0o;
        this.timeOffsetUs = j;
    }

    public final long BsUTWEAMAI(C2135OooOO0o[] oooOO0oArr, boolean[] zArr, C2117Ooooo0o[] ooooo0oArr, boolean[] zArr2, long j) {
        C2117Ooooo0o[] ooooo0oArr2 = ooooo0oArr;
        C2117Ooooo0o[] ooooo0oArr3 = new C2117Ooooo0o[ooooo0oArr2.length];
        int i = 0;
        while (true) {
            C2117Ooooo0o ooooo0o = null;
            if (i >= ooooo0oArr2.length) {
                break;
            }
            o00Oo0 o00oo0 = (o00Oo0) ooooo0oArr2[i];
            if (o00oo0 != null) {
                ooooo0o = o00oo0.HISPj7KHQ7();
            }
            ooooo0oArr3[i] = ooooo0o;
            i++;
        }
        long BsUTWEAMAI = this.mediaPeriod.BsUTWEAMAI(oooOO0oArr, zArr, ooooo0oArr3, zArr2, j - this.timeOffsetUs);
        for (int i2 = 0; i2 < ooooo0oArr2.length; i2++) {
            C2117Ooooo0o ooooo0o2 = ooooo0oArr3[i2];
            if (ooooo0o2 == null) {
                ooooo0oArr2[i2] = null;
            } else {
                C2117Ooooo0o ooooo0o3 = ooooo0oArr2[i2];
                if (ooooo0o3 == null || ((o00Oo0) ooooo0o3).HISPj7KHQ7() != ooooo0o2) {
                    ooooo0oArr2[i2] = new o00Oo0(ooooo0o2, this.timeOffsetUs);
                }
            }
        }
        return BsUTWEAMAI + this.timeOffsetUs;
    }

    public final void DxDJysLV5r(C2118OooooO0 oooooO0) {
        C2089OooOo0o oooOo0o = (C2089OooOo0o) oooooO0;
        C2088OooOo0O oooOo0O = this.callback;
        oooOo0O.getClass();
        oooOo0O.DxDJysLV5r(this);
    }

    public final boolean HISPj7KHQ7(C1986Oooo0oO oooo0oO) {
        C2089OooOo0o oooOo0o = this.mediaPeriod;
        C1984Oooo0o oooo0o = new C1984Oooo0o(oooo0oO);
        oooo0o.BsUTWEAMAI(oooo0oO.HISPj7KHQ7 - this.timeOffsetUs);
        return oooOo0o.HISPj7KHQ7(new C1986Oooo0oO(oooo0o));
    }

    public final long R7N8DF4OVS(long j, oOOO0O0O.o00O00o0.o00Ooo o00ooo) {
        return this.mediaPeriod.R7N8DF4OVS(j - this.timeOffsetUs, o00ooo) + this.timeOffsetUs;
    }

    public final void Wja3o2vx62(C2088OooOo0O oooOo0O, long j) {
        this.callback = oooOo0O;
        this.mediaPeriod.Wja3o2vx62(this, j - this.timeOffsetUs);
    }

    public final C2089OooOo0o cWbN6pumKk() {
        return this.mediaPeriod;
    }

    public final void discardBuffer(long j, boolean z) {
        this.mediaPeriod.discardBuffer(j - this.timeOffsetUs, z);
    }

    public final void eyd3OXAZgV(C2089OooOo0o oooOo0o) {
        C2088OooOo0O oooOo0O = this.callback;
        oooOo0O.getClass();
        oooOo0O.eyd3OXAZgV(this);
    }

    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.mediaPeriod.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.timeOffsetUs + bufferedPositionUs;
    }

    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.mediaPeriod.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return this.timeOffsetUs + nextLoadPositionUs;
    }

    public final C2126o00ooo getTrackGroups() {
        return this.mediaPeriod.getTrackGroups();
    }

    public final boolean isLoading() {
        return this.mediaPeriod.isLoading();
    }

    public final void maybeThrowPrepareError() {
        this.mediaPeriod.maybeThrowPrepareError();
    }

    public final long readDiscontinuity() {
        long readDiscontinuity = this.mediaPeriod.readDiscontinuity();
        return readDiscontinuity == C.TIME_UNSET ? C.TIME_UNSET : this.timeOffsetUs + readDiscontinuity;
    }

    public final void reevaluateBuffer(long j) {
        this.mediaPeriod.reevaluateBuffer(j - this.timeOffsetUs);
    }

    public final long seekToUs(long j) {
        return this.mediaPeriod.seekToUs(j - this.timeOffsetUs) + this.timeOffsetUs;
    }
}
