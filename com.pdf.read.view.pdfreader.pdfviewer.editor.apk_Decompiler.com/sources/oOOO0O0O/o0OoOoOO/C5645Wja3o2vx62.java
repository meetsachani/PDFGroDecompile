package oOOO0O0O.o0oOoOoo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: oOOO0O0O.o0oOoOoo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5645Wja3o2vx62 extends AnimatorListenerAdapter {
    public final /* synthetic */ C5647eyd3OXAZgV o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5645Wja3o2vx62(C5647eyd3OXAZgV eyd3oxazgv, int i) {
        this.o0000OO0 = i;
        this.o0000OO = eyd3oxazgv;
    }

    public void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 1:
                this.o0000OO.Wja3o2vx62.Oooo00O(false);
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.Wja3o2vx62.Oooo00O(true);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
