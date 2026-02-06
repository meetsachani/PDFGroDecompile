package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;

public final class R7N8DF4OVS extends C4553ooOO {
    private final boolean allowDynamicClippingUpdates;
    @Nullable
    private ClippingMediaSource$IllegalClippingException clippingError;
    @Nullable
    private BsUTWEAMAI clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;
    private final ArrayList<DxDJysLV5r> mediaPeriods;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final o0000Ooo window;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(C4516OooOo0O oooOo0O, long j, long j2, boolean z, boolean z2, boolean z3) {
        super(oooOo0O);
        oooOo0O.getClass();
        C3607eyd3OXAZgV.OooO00o(j >= 0);
        this.startUs = j;
        this.endUs = j2;
        this.enableInitialDiscontinuity = z;
        this.allowDynamicClippingUpdates = z2;
        this.relativeToDefaultPosition = z3;
        this.mediaPeriods = new ArrayList<>();
        this.window = new o0000Ooo();
    }

    public final C4513OooOOo0 BsUTWEAMAI(OooOo00 oooOo00, C4678Wja3o2vx62 wja3o2vx62, long j) {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this.HISPj7KHQ7.BsUTWEAMAI(oooOo00, wja3o2vx62, j), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs);
        this.mediaPeriods.add(dxDJysLV5r);
        return dxDJysLV5r;
    }

    public final void DxDJysLV5r(C4513OooOOo0 oooOOo0) {
        C3607eyd3OXAZgV.OooO0Oo(this.mediaPeriods.remove(oooOOo0));
        this.HISPj7KHQ7.DxDJysLV5r(((DxDJysLV5r) oooOOo0).o0000OO0);
        if (this.mediaPeriods.isEmpty() && !this.allowDynamicClippingUpdates) {
            BsUTWEAMAI bsUTWEAMAI = this.clippingTimeline;
            bsUTWEAMAI.getClass();
            OooOoO0(bsUTWEAMAI.o0000OO);
        }
    }

    public final void OooOOO0() {
        super.OooOOO0();
        this.clippingError = null;
        this.clippingTimeline = null;
    }

    public final void OooOo0O(C4204o00000oO o00000oo) {
        if (this.clippingError == null) {
            OooOoO0(o00000oo);
        }
    }

    public final void OooOoO0(C4204o00000oO o00000oo) {
        long j;
        long j2;
        o00000oo.OooO0o(0, this.window);
        long j3 = this.window.o000;
        long j4 = Long.MIN_VALUE;
        if (this.clippingTimeline == null || this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            long j5 = this.startUs;
            long j6 = this.endUs;
            if (this.relativeToDefaultPosition) {
                long j7 = this.window.o0000oOO;
                j5 += j7;
                j2 = j7 + j6;
            } else {
                j2 = j6;
            }
            this.periodStartUs = j3 + j5;
            if (j6 != Long.MIN_VALUE) {
                j4 = j3 + j2;
            }
            this.periodEndUs = j4;
            int size = this.mediaPeriods.size();
            for (int i = 0; i < size; i++) {
                DxDJysLV5r dxDJysLV5r = this.mediaPeriods.get(i);
                long j8 = this.periodStartUs;
                long j9 = this.periodEndUs;
                dxDJysLV5r.o0000OO = j8;
                dxDJysLV5r.o0000OOO = j9;
            }
            j = j5;
            j4 = j2;
        } else {
            long j10 = this.periodStartUs - j3;
            if (this.endUs != Long.MIN_VALUE) {
                j4 = this.periodEndUs - j3;
            }
            j = j10;
        }
        try {
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(o00000oo, j, j4);
            this.clippingTimeline = bsUTWEAMAI;
            OooOO0O(bsUTWEAMAI);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.clippingError = e;
            for (int i2 = 0; i2 < this.mediaPeriods.size(); i2++) {
                this.mediaPeriods.get(i2).R7N8DF4OVS(this.clippingError);
            }
        }
    }

    public final void maybeThrowSourceInfoRefreshError() {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.clippingError;
        if (clippingMediaSource$IllegalClippingException == null) {
            super.maybeThrowSourceInfoRefreshError();
            return;
        }
        throw clippingMediaSource$IllegalClippingException;
    }
}
