package oOOO0O0O.oO0o;

import android.animation.Animator;
import android.graphics.RectF;
import it.sephiroth.android.library.imagezoom.ImageViewTouch;

/* renamed from: oOOO0O0O.oO0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8068BsUTWEAMAI implements Animator.AnimatorListener {
    public final /* synthetic */ OyIbF7L6XB o0000OO0;

    public C8068BsUTWEAMAI(ImageViewTouch imageViewTouch) {
        this.o0000OO0 = imageViewTouch;
    }

    public final void onAnimationCancel(Animator animator) {
    }

    public final void onAnimationEnd(Animator animator) {
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        RectF Wja3o2vx62 = oyIbF7L6XB.Wja3o2vx62(oyIbF7L6XB.o0000OO);
        float f = Wja3o2vx62.left;
        if (f != 0.0f || Wja3o2vx62.top != 0.0f) {
            oyIbF7L6XB.R7N8DF4OVS((double) f, (double) Wja3o2vx62.top);
        }
    }

    public final void onAnimationRepeat(Animator animator) {
    }

    public final void onAnimationStart(Animator animator) {
    }
}
