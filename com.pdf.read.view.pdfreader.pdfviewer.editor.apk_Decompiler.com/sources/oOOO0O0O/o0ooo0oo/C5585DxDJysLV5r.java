package oOOO0O0O.o0oOO0Oo;

import android.animation.ValueAnimator;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOO0Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5585DxDJysLV5r implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ TabLayout o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5585DxDJysLV5r(TabLayout tabLayout, int i) {
        this.o0000OO0 = i;
        this.o0000OO = tabLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                return;
            default:
                C8255OooO0o0.OooOOO0(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                this.o0000OO.scrollTo(((Integer) animatedValue).intValue(), 0);
                return;
        }
    }
}
