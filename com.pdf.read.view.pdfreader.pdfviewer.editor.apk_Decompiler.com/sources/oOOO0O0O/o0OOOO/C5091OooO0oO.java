package oOOO0O0O.o0OoOo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OoOo.OooO0oO  reason: case insensitive filesystem */
public final class C5091OooO0oO extends AnimatorListenerAdapter {
    public final /* synthetic */ C5092OooO0oo o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5091OooO0oO(C5092OooO0oo oooO0oo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0oo;
    }

    public void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 1:
                super.onAnimationEnd(animator);
                C5092OooO0oo oooO0oo = this.o0000OO;
                oooO0oo.HISPj7KHQ7();
                C2663eyd3OXAZgV eyd3oxazgv = oooO0oo.eyd3OXAZgV;
                if (eyd3oxazgv != null) {
                    eyd3oxazgv.HISPj7KHQ7(oooO0oo.HISPj7KHQ7);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public void onAnimationRepeat(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                super.onAnimationRepeat(animator);
                C5092OooO0oo oooO0oo = this.o0000OO;
                oooO0oo.indicatorColorIndex = (oooO0oo.indicatorColorIndex + 1) % oooO0oo.baseSpec.eyd3OXAZgV.length;
                oooO0oo.dirtyColors = true;
                return;
            default:
                super.onAnimationRepeat(animator);
                return;
        }
    }
}
