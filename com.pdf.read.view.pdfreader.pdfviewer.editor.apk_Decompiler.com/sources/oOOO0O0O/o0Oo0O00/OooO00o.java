package oOOO0O0O.o0OO0o00;

import com.five_corp.ad.FiveAdViewEventListener;
import com.five_corp.ad.internal.ad.beacon.e;
import com.five_corp.ad.internal.f;

public final /* synthetic */ class OooO00o implements Runnable {
    public final /* synthetic */ C3981OooO0Oo o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO00o(C3981OooO0Oo oooO0Oo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0Oo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C3981OooO0Oo oooO0Oo = this.o0000OO;
                if (!oooO0Oo.OooO0Oo) {
                    C3982OooO0o0 oooO0o0 = oooO0Oo.Wja3o2vx62;
                    FiveAdViewEventListener fiveAdViewEventListener = (FiveAdViewEventListener) oooO0o0.eyd3OXAZgV.get();
                    if (fiveAdViewEventListener != null) {
                        fiveAdViewEventListener.onFiveAdClick(oooO0o0.HISPj7KHQ7);
                    }
                    f fVar = (f) oooO0o0.DxDJysLV5r.get();
                    if (fVar != null) {
                        fVar.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                C3981OooO0Oo oooO0Oo2 = this.o0000OO;
                oooO0Oo2.getClass();
                oooO0Oo2.eyd3OXAZgV(e.CLICK_BEACON);
                return;
        }
    }
}
