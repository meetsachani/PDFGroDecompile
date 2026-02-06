package oOOO0O0O.oo0oOOo;

import android.animation.ValueAnimator;
import com.example.basemodule.utils.shimmer.AutoZoomRippleButton;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oo0oOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C4874HISPj7KHQ7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ AutoZoomRippleButton o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4874HISPj7KHQ7(AutoZoomRippleButton autoZoomRippleButton, int i) {
        this.o0000OO0 = i;
        this.o0000OO = autoZoomRippleButton;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AutoZoomRippleButton autoZoomRippleButton = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = AutoZoomRippleButton.o0000OO0;
                C8255OooO0o0.OooOOO0(valueAnimator, "animation");
                Object animatedValue = valueAnimator.getAnimatedValue();
                C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float floatValue = ((Float) animatedValue).floatValue();
                autoZoomRippleButton.setScaleX(floatValue);
                autoZoomRippleButton.setScaleY(floatValue);
                return;
            case 1:
                int i2 = AutoZoomRippleButton.o0000OO0;
                C8255OooO0o0.OooOOO0(valueAnimator, "animation");
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                C8255OooO0o0.OooOO0O(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float floatValue2 = ((Float) animatedValue2).floatValue();
                autoZoomRippleButton.setScaleX(floatValue2);
                autoZoomRippleButton.setScaleY(floatValue2);
                return;
            default:
                AutoZoomRippleButton.HISPj7KHQ7(autoZoomRippleButton, valueAnimator);
                return;
        }
    }
}
