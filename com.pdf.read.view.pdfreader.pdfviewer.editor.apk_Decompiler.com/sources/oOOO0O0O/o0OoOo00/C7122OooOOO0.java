package oOOO0O0O.o0oooo00;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Animation;
import oOOO0O0O.o00oOoo0.C3185OooOO0;

/* renamed from: oOOO0O0O.o0oooo00.OooOOO0  reason: case insensitive filesystem */
public final class C7122OooOOO0 implements Animation.AnimationListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ int o0000OO0;

    public C7122OooOOO0(int i, View view) {
        this.o0000OO0 = i;
        this.o0000OO = view;
    }

    public final void onAnimationEnd(Animation animation) {
        ValueAnimator ofArgb = ValueAnimator.ofArgb(new int[]{this.o0000OO0, 0});
        ofArgb.setDuration(800);
        ofArgb.addUpdateListener(new C3185OooOO0(this.o0000OO, 5));
        ofArgb.start();
    }

    public final void onAnimationRepeat(Animation animation) {
    }

    public final void onAnimationStart(Animation animation) {
    }
}
