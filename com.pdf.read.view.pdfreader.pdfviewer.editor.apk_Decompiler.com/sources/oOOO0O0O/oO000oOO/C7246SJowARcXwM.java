package oOOO0O0O.oO000oOo;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO000oOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C7246SJowARcXwM implements ValueAnimator.AnimatorUpdateListener {
    private boolean hasMadeVisible;
    @NotNull
    private final View view;

    public C7246SJowARcXwM(View view2) {
        C8255OooO0o0.OooOOO0(view2, "view");
        this.view = view2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C8255OooO0o0.OooOOO0(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        layoutParams.height = intValue;
        this.view.setLayoutParams(layoutParams);
        if (intValue > 0 && !this.hasMadeVisible) {
            this.view.setVisibility(0);
            this.hasMadeVisible = true;
        }
    }
}
