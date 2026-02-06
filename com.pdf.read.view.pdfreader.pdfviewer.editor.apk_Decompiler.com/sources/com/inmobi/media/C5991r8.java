package com.inmobi.media;

import android.animation.ValueAnimator;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r8  reason: case insensitive filesystem */
public final class C5991r8 implements ValueAnimator.AnimatorUpdateListener {
    public final WeakReference a;

    public C5991r8(C6019t8 t8Var) {
        C8255OooO0o0.OooOOO0(t8Var, "view");
        this.a = new WeakReference(t8Var);
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C8255OooO0o0.OooOOO0(valueAnimator, "animation");
        C6019t8 t8Var = (C6019t8) this.a.get();
        if (t8Var != null) {
            int visibility = t8Var.getVisibility();
            if (visibility == 4 || visibility == 8) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                if (((double) ((Float) animatedValue).floatValue()) >= 1.0d) {
                    t8Var.a();
                    return;
                }
                return;
            }
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            C8255OooO0o0.OooOO0O(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            t8Var.l = ((float) 360) * ((Float) animatedValue2).floatValue();
            t8Var.invalidate();
        }
    }
}
