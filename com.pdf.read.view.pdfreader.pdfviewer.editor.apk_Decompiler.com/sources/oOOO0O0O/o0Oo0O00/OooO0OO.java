package oOOO0O0O.o0OO0o00;

import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.internal.q;

public final /* synthetic */ class OooO0OO implements Runnable {
    public final /* synthetic */ C3982OooO0o0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO0OO(C3982OooO0o0 oooO0o0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0o0;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                q qVar = (q) this.o0000OO.BsUTWEAMAI.get();
                if (qVar != null) {
                    qVar.c();
                    return;
                }
                return;
            case 1:
                q qVar2 = (q) this.o0000OO.BsUTWEAMAI.get();
                if (qVar2 != null) {
                    qVar2.b();
                    return;
                }
                return;
            default:
                C3982OooO0o0 oooO0o0 = this.o0000OO;
                FiveAdLoadListener fiveAdLoadListener = (FiveAdLoadListener) oooO0o0.Wja3o2vx62.get();
                if (fiveAdLoadListener != null) {
                    fiveAdLoadListener.onFiveAdLoad(oooO0o0.HISPj7KHQ7);
                    return;
                }
                return;
        }
    }
}
