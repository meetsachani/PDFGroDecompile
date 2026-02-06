package oOOO0O0O.oO0OoOoO;

import android.animation.ValueAnimator;

/* renamed from: oOOO0O0O.oO0OoOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7982Wja3o2vx62 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C7983eyd3OXAZgV o0000OO;
    public final byte o0000OO0;

    public C7982Wja3o2vx62(C7983eyd3OXAZgV eyd3oxazgv, byte b2) {
        this.o0000OO = eyd3oxazgv;
        this.o0000OO0 = b2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b2 = this.o0000OO0;
        C7983eyd3OXAZgV eyd3oxazgv = this.o0000OO;
        if (b2 == 0) {
            eyd3oxazgv.o000Oo0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (1 == b2) {
            if (eyd3oxazgv.o0000o0) {
                valueAnimator.cancel();
                return;
            }
            eyd3oxazgv.o0000oOO = ((Integer) valueAnimator.getAnimatedValue()).intValue() / 2;
        } else if (2 == b2) {
            eyd3oxazgv.o0000ooO = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (3 == b2) {
            eyd3oxazgv.o000OoO = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else if (4 == b2) {
            eyd3oxazgv.o000O0o = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        eyd3oxazgv.invalidate();
    }
}
