package oOOO0O0O.o0Ooo00;

import android.animation.ValueAnimator;

/* renamed from: oOOO0O0O.o0Ooo00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5316Wja3o2vx62 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C5308OooO0OO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5316Wja3o2vx62(C5308OooO0OO oooO0OO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0OO;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.HISPj7KHQ7.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C5308OooO0OO oooO0OO = this.o0000OO;
                oooO0OO.HISPj7KHQ7.setScaleX(floatValue);
                oooO0OO.HISPj7KHQ7.setScaleY(floatValue);
                return;
        }
    }
}
