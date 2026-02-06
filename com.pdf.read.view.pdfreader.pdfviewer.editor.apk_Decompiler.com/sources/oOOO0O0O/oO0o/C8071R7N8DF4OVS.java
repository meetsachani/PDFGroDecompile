package oOOO0O0O.oO0o;

import android.animation.ValueAnimator;

/* renamed from: oOOO0O0O.oO0o.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8071R7N8DF4OVS implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float o0000OO;
    public final /* synthetic */ float o0000OO0;
    public final /* synthetic */ OyIbF7L6XB o0000OOO;

    public C8071R7N8DF4OVS(OyIbF7L6XB oyIbF7L6XB, float f, float f2) {
        this.o0000OOO = oyIbF7L6XB;
        this.o0000OO0 = f;
        this.o0000OO = f2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = this.o0000OO0;
        float f2 = this.o0000OO;
        OyIbF7L6XB oyIbF7L6XB = this.o0000OOO;
        oyIbF7L6XB.OooO0OO(floatValue, f, f2);
        oyIbF7L6XB.postInvalidateOnAnimation();
    }
}
