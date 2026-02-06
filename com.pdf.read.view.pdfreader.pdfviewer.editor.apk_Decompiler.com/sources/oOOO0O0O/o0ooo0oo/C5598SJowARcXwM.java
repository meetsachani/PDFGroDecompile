package oOOO0O0O.o0oOO0Oo;

import android.animation.ValueAnimator;
import android.view.View;

/* renamed from: oOOO0O0O.o0oOO0Oo.SJowARcXwM  reason: case insensitive filesystem */
public final class C5598SJowARcXwM implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ View o0000OO0;
    public final /* synthetic */ C5596OyIbF7L6XB o0000OOO;

    public C5598SJowARcXwM(C5596OyIbF7L6XB oyIbF7L6XB, View view, View view2) {
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OO0 = view;
        this.o0000OO = view2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.o0000OOO.eyd3OXAZgV(this.o0000OO0, this.o0000OO, valueAnimator.getAnimatedFraction());
    }
}
