package androidx.test.espresso.matcher;

import android.view.View;
import oOOO0O0O.o000ooo0.OooOOO0;

public enum ViewMatchers$Visibility {
    VISIBLE(0),
    INVISIBLE(4),
    GONE(8);
    
    private final int value;

    private ViewMatchers$Visibility(int i) {
        this.value = i;
    }

    public static ViewMatchers$Visibility forViewVisibility(View view) {
        return forViewVisibility(view.getVisibility());
    }

    public int getValue() {
        return this.value;
    }

    public static ViewMatchers$Visibility forViewVisibility(int i) {
        if (i == 0) {
            return VISIBLE;
        }
        if (i == 4) {
            return INVISIBLE;
        }
        if (i == 8) {
            return GONE;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Invalid visibility value <", i, ">"));
    }
}
