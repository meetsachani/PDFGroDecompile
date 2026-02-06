package oOOO0O0O.o00O0OO0;

import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class R7N8DF4OVS extends oo000o {
    private final boolean allowDynamicClippingUpdates;
    private ClippingMediaSource$IllegalClippingException clippingError;
    private BsUTWEAMAI clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;
    private final ArrayList<DxDJysLV5r> mediaPeriods;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final C1894OoooO window;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(C2092OooOoOO oooOoOO, long j, long j2, boolean z, boolean z2, boolean z3) {
        super(oooOoOO);
        oooOoOO.getClass();
        C8253OooO0Oo.OooO0oo(j >= 0);
        this.startUs = j;
        this.endUs = j2;
        this.enableInitialDiscontinuity = z;
        this.allowDynamicClippingUpdates = z2;
        this.relativeToDefaultPosition = z3;
        this.mediaPeriods = new ArrayList<>();
        this.window = new C1894OoooO();
    }

    public final C2089OooOo0o BsUTWEAMAI(C2091OooOoO0 oooOoO0, C2164Wja3o2vx62 wja3o2vx62, long j) {
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this.HISPj7KHQ7.BsUTWEAMAI(oooOoO0, wja3o2vx62, j), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs);
        this.mediaPeriods.add(dxDJysLV5r);
        return dxDJysLV5r;
    }

    public final void DxDJysLV5r(C2089OooOo0o oooOo0o) {
        C8253OooO0Oo.OooOOO0(this.mediaPeriods.remove(oooOo0o));
        this.HISPj7KHQ7.DxDJysLV5r(((DxDJysLV5r) oooOo0o).o0000OO0);
        if (this.mediaPeriods.isEmpty() && !this.allowDynamicClippingUpdates) {
            BsUTWEAMAI bsUTWEAMAI = this.clippingTimeline;
            bsUTWEAMAI.getClass();
            OooOoO(bsUTWEAMAI.Wja3o2vx62);
        }
    }

    public final void OooOOO() {
        super.OooOOO();
        this.clippingError = null;
        this.clippingTimeline = null;
    }

    public final void OooOo0o(C1898OoooOO0 ooooOO0) {
        if (this.clippingError == null) {
            OooOoO(ooooOO0);
        }
    }

    public final void OooOoO(C1898OoooOO0 ooooOO0) {
        long j;
        long j2;
        ooooOO0.OooO0o(0, this.window);
        long j3 = this.window.OooO0oO;
        long j4 = Long.MIN_VALUE;
        if (this.clippingTimeline == null || this.mediaPeriods.isEmpty() || this.allowDynamicClippingUpdates) {
            long j5 = this.startUs;
            long j6 = this.endUs;
            if (this.relativeToDefaultPosition) {
                long j7 = this.window.OooO0OO;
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
            BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(ooooOO0, j, j4);
            this.clippingTimeline = bsUTWEAMAI;
            OooOO0o(bsUTWEAMAI);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.clippingError = e;
            for (int i2 = 0; i2 < this.mediaPeriods.size(); i2++) {
                this.mediaPeriods.get(i2).SJowARcXwM(this.clippingError);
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
