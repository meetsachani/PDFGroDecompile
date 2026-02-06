package oOOO0O0O.OooO;

import android.animation.ObjectAnimator;
import android.view.View;

public final class OooOOO0 extends OooO0O0 {
    public OooOOO0(int i) {
        Oooo0OO(i);
    }

    public final void OooO0OO(C0394Oooo00O oooo00O) {
        OooO0O0.Oooo0o(oooo00O);
        oooo00O.HISPj7KHQ7.put("android:fade:transitionAlpha", Float.valueOf(eyd3OXAZgV.cWbN6pumKk(oooo00O.Wja3o2vx62)));
    }

    public final ObjectAnimator Oooo0oO(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        eyd3OXAZgV.HISPj7KHQ7(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, eyd3OXAZgV.HISPj7KHQ7, new float[]{f2});
        ofFloat.addListener(new C0379OooOO0o(view));
        OooO0O0(new C0376OooO0o0(view, 1));
        return ofFloat;
    }
}
