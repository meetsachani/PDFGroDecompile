package oOOO0O0O.o0Oo0OOo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

public final class OooOo00 extends AnimatorListenerAdapter {
    public final /* synthetic */ C4603OooOOOo o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C4607OooOo0 o0000OOO;

    public /* synthetic */ OooOo00(C4607OooOo0 oooOo0, C4603OooOOOo oooOOOo, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = oooOo0;
        this.o0000OO = oooOOOo;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                C4607OooOo0 oooOo0 = this.o0000OOO;
                oooOo0.OooOoO(1);
                if (oooOo0.needToShowBars) {
                    this.o0000OO.post(oooOo0.showAllBarsRunnable);
                    oooOo0.needToShowBars = false;
                    return;
                }
                return;
            case 1:
                C4607OooOo0 oooOo02 = this.o0000OOO;
                oooOo02.OooOoO(2);
                if (oooOo02.needToShowBars) {
                    this.o0000OO.post(oooOo02.showAllBarsRunnable);
                    oooOo02.needToShowBars = false;
                    return;
                }
                return;
            default:
                C4607OooOo0 oooOo03 = this.o0000OOO;
                oooOo03.OooOoO(2);
                if (oooOo03.needToShowBars) {
                    this.o0000OO.post(oooOo03.showAllBarsRunnable);
                    oooOo03.needToShowBars = false;
                    return;
                }
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.OooOoO(3);
                return;
            case 1:
                this.o0000OOO.OooOoO(3);
                return;
            default:
                this.o0000OOO.OooOoO(3);
                return;
        }
    }
}
