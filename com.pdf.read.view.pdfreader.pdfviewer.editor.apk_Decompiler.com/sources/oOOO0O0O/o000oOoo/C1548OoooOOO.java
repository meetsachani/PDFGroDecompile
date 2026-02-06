package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.WindowInsetsController;

/* renamed from: oOOO0O0O.o000Oooo.OoooOOO  reason: case insensitive filesystem */
public abstract class C1548OoooOOO {
    public static CharSequence HISPj7KHQ7(View view) {
        return view.getStateDescription();
    }

    public static o00000 Wja3o2vx62(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return new o00000(windowInsetsController);
        }
        return null;
    }

    public static void eyd3OXAZgV(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
