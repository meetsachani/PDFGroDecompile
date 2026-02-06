package oOOO0O0O.o0OoOOo0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* renamed from: oOOO0O0O.o0OoOOo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5060cWbN6pumKk extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;
    public final /* synthetic */ Object o0000OOO;

    public C5060cWbN6pumKk(View view, boolean z) {
        this.o0000OO = z;
        this.o0000OOO = view;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                C5054OooO0o0 oooO0o0 = (C5054OooO0o0) this.o0000OOO;
                oooO0o0.animState = 0;
                oooO0o0.currentAnimator = null;
                return;
            default:
                if (!this.o0000OO) {
                    ((View) this.o0000OOO).setVisibility(4);
                    return;
                }
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                C5054OooO0o0 oooO0o0 = (C5054OooO0o0) this.o0000OOO;
                oooO0o0.OooO0OO.HISPj7KHQ7(0, this.o0000OO);
                oooO0o0.animState = 2;
                oooO0o0.currentAnimator = animator;
                return;
            default:
                if (this.o0000OO) {
                    ((View) this.o0000OOO).setVisibility(0);
                    return;
                }
                return;
        }
    }

    public C5060cWbN6pumKk(C5054OooO0o0 oooO0o0) {
        this.o0000OOO = oooO0o0;
        this.o0000OO = false;
    }
}
