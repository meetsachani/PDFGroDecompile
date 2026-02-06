package oOOO0O0O.o0OoOo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: oOOO0O0O.o0OoOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C5095SJowARcXwM extends AnimatorListenerAdapter {
    public final /* synthetic */ C5093OyIbF7L6XB o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5095SJowARcXwM(C5093OyIbF7L6XB oyIbF7L6XB, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oyIbF7L6XB;
    }

    public void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 1:
                super.onAnimationEnd(animator);
                C5093OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
                C5095SJowARcXwM.super.setVisible(false, false);
                C5093OyIbF7L6XB.eyd3OXAZgV(oyIbF7L6XB);
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                super.onAnimationStart(animator);
                C5093OyIbF7L6XB.HISPj7KHQ7(this.o0000OO);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
