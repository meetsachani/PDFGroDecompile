package oOOO0O0O.o0Ooo00;

import android.animation.ValueAnimator;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o0Ooo00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5304DxDJysLV5r implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C5308OooO0OO o0000OO0;
    private int previousAnimatedIntValue = 0;

    public C5304DxDJysLV5r(C5308OooO0OO oooO0OO) {
        this.o0000OO0 = oooO0OO;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        boolean cWbN6pumKk = C5308OooO0OO.USE_OFFSET_API;
        C5308OooO0OO oooO0OO = this.o0000OO0;
        if (cWbN6pumKk) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            oooO0OO.HISPj7KHQ7.offsetTopAndBottom(intValue - this.previousAnimatedIntValue);
        } else {
            oooO0OO.HISPj7KHQ7.setTranslationY((float) intValue);
        }
        this.previousAnimatedIntValue = intValue;
    }
}
