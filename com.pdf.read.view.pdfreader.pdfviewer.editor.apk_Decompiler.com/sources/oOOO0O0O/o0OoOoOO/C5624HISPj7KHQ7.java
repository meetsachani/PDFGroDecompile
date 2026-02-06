package oOOO0O0O.o0oOoOoo;

import android.animation.ValueAnimator;
import com.google.android.material.internal.CheckableImageButton;

/* renamed from: oOOO0O0O.o0oOoOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C5624HISPj7KHQ7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C5647eyd3OXAZgV o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5624HISPj7KHQ7(C5647eyd3OXAZgV eyd3oxazgv, int i) {
        this.o0000OO0 = i;
        this.o0000OO = eyd3oxazgv;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.o0000OO0) {
            case 0:
                C5647eyd3OXAZgV eyd3oxazgv = this.o0000OO;
                eyd3oxazgv.getClass();
                eyd3oxazgv.DxDJysLV5r.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                C5647eyd3OXAZgV eyd3oxazgv2 = this.o0000OO;
                eyd3oxazgv2.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = eyd3oxazgv2.DxDJysLV5r;
                checkableImageButton.setScaleX(floatValue);
                checkableImageButton.setScaleY(floatValue);
                return;
        }
    }
}
