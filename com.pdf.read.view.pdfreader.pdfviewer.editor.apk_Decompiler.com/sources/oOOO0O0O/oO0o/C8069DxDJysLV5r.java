package oOOO0O0O.oO0o;

import android.animation.ValueAnimator;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;

/* renamed from: oOOO0O0O.oO0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8069DxDJysLV5r implements ValueAnimator.AnimatorUpdateListener {
    public float o0000OO = 0.0f;
    public float o0000OO0 = 0.0f;
    public final /* synthetic */ ValueAnimator o0000OOO;
    public final /* synthetic */ ValueAnimator o0000OOo;
    public final /* synthetic */ OyIbF7L6XB o0000Oo0;

    public C8069DxDJysLV5r(ImageViewTouch imageViewTouch, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        this.o0000Oo0 = imageViewTouch;
        this.o0000OOO = valueAnimator;
        this.o0000OOo = valueAnimator2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) this.o0000OOO.getAnimatedValue()).floatValue();
        float floatValue2 = ((Float) this.o0000OOo.getAnimatedValue()).floatValue();
        OyIbF7L6XB oyIbF7L6XB = this.o0000Oo0;
        oyIbF7L6XB.R7N8DF4OVS((double) (floatValue - this.o0000OO0), (double) (floatValue2 - this.o0000OO));
        this.o0000OO0 = floatValue;
        this.o0000OO = floatValue2;
        oyIbF7L6XB.postInvalidateOnAnimation();
    }
}
