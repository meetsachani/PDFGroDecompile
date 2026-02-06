package oOOO0O0O.o000ooo0;

import android.view.View;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Oooo000 {
    public static SpecialEffectsController$Operation$State HISPj7KHQ7(View view) {
        C8255OooO0o0.OooOOO0(view, "<this>");
        return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? SpecialEffectsController$Operation$State.INVISIBLE : Wja3o2vx62(view.getVisibility());
    }

    public static SpecialEffectsController$Operation$State Wja3o2vx62(int i) {
        if (i == 0) {
            return SpecialEffectsController$Operation$State.VISIBLE;
        }
        if (i == 4) {
            return SpecialEffectsController$Operation$State.INVISIBLE;
        }
        if (i == 8) {
            return SpecialEffectsController$Operation$State.GONE;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unknown visibility "));
    }
}
