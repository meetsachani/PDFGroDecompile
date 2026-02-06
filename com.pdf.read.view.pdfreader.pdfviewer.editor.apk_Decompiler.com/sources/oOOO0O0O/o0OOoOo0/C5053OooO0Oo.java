package oOOO0O0O.o0OoOOo0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOOo0.OooO0Oo  reason: case insensitive filesystem */
public abstract class C5053OooO0Oo extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C5054OooO0o0 o0000OO0;
    private float shadowSizeEnd;
    private float shadowSizeStart;
    private boolean validValues;

    public C5053OooO0Oo(C5055OooO0oO oooO0oO) {
        this.o0000OO0 = oooO0oO;
    }

    public abstract float HISPj7KHQ7();

    public final void onAnimationEnd(Animator animator) {
        float f = (float) ((int) this.shadowSizeEnd);
        C5165SJowARcXwM sJowARcXwM = this.o0000OO0.Wja3o2vx62;
        if (sJowARcXwM != null) {
            sJowARcXwM.OooOo00(f);
        }
        this.validValues = false;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z = this.validValues;
        C5054OooO0o0 oooO0o0 = this.o0000OO0;
        if (!z) {
            C5165SJowARcXwM sJowARcXwM = oooO0o0.Wja3o2vx62;
            this.shadowSizeStart = sJowARcXwM == null ? 0.0f : sJowARcXwM.OooO0oo();
            this.shadowSizeEnd = HISPj7KHQ7();
            this.validValues = true;
        }
        float f = this.shadowSizeStart;
        float animatedFraction = (float) ((int) ((valueAnimator.getAnimatedFraction() * (this.shadowSizeEnd - f)) + f));
        C5165SJowARcXwM sJowARcXwM2 = oooO0o0.Wja3o2vx62;
        if (sJowARcXwM2 != null) {
            sJowARcXwM2.OooOo00(animatedFraction);
        }
    }
}
