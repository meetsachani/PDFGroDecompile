package oOOO0O0O.o0Ooo0O0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* renamed from: oOOO0O0O.o0Ooo0O0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5350Wja3o2vx62 extends AnimatorListenerAdapter {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ boolean o0000OO0;
    public final /* synthetic */ View o0000OOO;

    public C5350Wja3o2vx62(boolean z, View view, View view2) {
        this.o0000OO0 = z;
        this.o0000OO = view;
        this.o0000OOO = view2;
    }

    public final void onAnimationEnd(Animator animator) {
        if (!this.o0000OO0) {
            this.o0000OO.setVisibility(4);
            View view = this.o0000OOO;
            view.setAlpha(1.0f);
            view.setVisibility(0);
        }
    }

    public final void onAnimationStart(Animator animator) {
        if (this.o0000OO0) {
            this.o0000OO.setVisibility(0);
            View view = this.o0000OOO;
            view.setAlpha(0.0f);
            view.setVisibility(4);
        }
    }
}
