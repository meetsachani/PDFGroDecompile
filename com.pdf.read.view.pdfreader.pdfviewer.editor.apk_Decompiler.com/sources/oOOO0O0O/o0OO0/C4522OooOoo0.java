package oOOO0O0O.o0Oo0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0O.o000000O;
import oOOO0O0O.o0oOoo00.OooO;

/* renamed from: oOOO0O0O.o0Oo0.OooOoo0  reason: case insensitive filesystem */
public final class C4522OooOoo0 implements C4513OooOOo0, C4511OooOOOo {
    private C4511OooOOOo callback;
    /* access modifiers changed from: private */
    public final C4513OooOOo0 mediaPeriod;
    private final long timeOffsetUs;

    public C4522OooOoo0(C4513OooOOo0 oooOOo0, long j) {
        this.mediaPeriod = oooOOo0;
        this.timeOffsetUs = j;
    }

    public final void DxDJysLV5r(C4511OooOOOo oooOOOo, long j) {
        this.callback = oooOOOo;
        this.mediaPeriod.DxDJysLV5r(this, j - this.timeOffsetUs);
    }

    public final void HISPj7KHQ7(C4542OoooOoO ooooOoO) {
        C4513OooOOo0 oooOOo0 = (C4513OooOOo0) ooooOoO;
        C4511OooOOOo oooOOOo = this.callback;
        oooOOOo.getClass();
        oooOOOo.HISPj7KHQ7(this);
    }

    public final void Wja3o2vx62(C4513OooOOo0 oooOOo0) {
        C4511OooOOOo oooOOOo = this.callback;
        oooOOOo.getClass();
        oooOOOo.Wja3o2vx62(this);
    }

    public final long cWbN6pumKk(long j, o000000O o000000o) {
        return this.mediaPeriod.cWbN6pumKk(j - this.timeOffsetUs, o000000o) + this.timeOffsetUs;
    }

    public final boolean continueLoading(long j) {
        return this.mediaPeriod.continueLoading(j - this.timeOffsetUs);
    }

    public final void discardBuffer(long j, boolean z) {
        this.mediaPeriod.discardBuffer(j - this.timeOffsetUs, z);
    }

    public final long eyd3OXAZgV(OooO[] oooOArr, boolean[] zArr, C4541OoooOo0[] ooooOo0Arr, boolean[] zArr2, long j) {
        C4541OoooOo0[] ooooOo0Arr2 = ooooOo0Arr;
        C4541OoooOo0[] ooooOo0Arr3 = new C4541OoooOo0[ooooOo0Arr2.length];
        int i = 0;
        while (true) {
            C4541OoooOo0 ooooOo0 = null;
            if (i >= ooooOo0Arr2.length) {
                break;
            }
            C4521OooOoo oooOoo = (C4521OooOoo) ooooOo0Arr2[i];
            if (oooOoo != null) {
                ooooOo0 = oooOoo.HISPj7KHQ7();
            }
            ooooOo0Arr3[i] = ooooOo0;
            i++;
        }
        long eyd3OXAZgV = this.mediaPeriod.eyd3OXAZgV(oooOArr, zArr, ooooOo0Arr3, zArr2, j - this.timeOffsetUs);
        for (int i2 = 0; i2 < ooooOo0Arr2.length; i2++) {
            C4541OoooOo0 ooooOo02 = ooooOo0Arr3[i2];
            if (ooooOo02 == null) {
                ooooOo0Arr2[i2] = null;
            } else {
                C4541OoooOo0 ooooOo03 = ooooOo0Arr2[i2];
                if (ooooOo03 == null || ((C4521OooOoo) ooooOo03).HISPj7KHQ7() != ooooOo02) {
                    ooooOo0Arr2[i2] = new C4521OooOoo(ooooOo02, this.timeOffsetUs);
                }
            }
        }
        return eyd3OXAZgV + this.timeOffsetUs;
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

    public final o0OoOo0 getTrackGroups() {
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
