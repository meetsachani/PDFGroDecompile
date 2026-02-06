package oOOO0O0O.OoooO0;

import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import oOOO0O0O.o000Oo0O.Wja3o2vx62;
import oOOO0O0O.o000Oo0O.eyd3OXAZgV;

/* renamed from: oOOO0O0O.OoooO0.Ooooo00  reason: case insensitive filesystem */
public abstract class C0713Ooooo00 {
    private static final int[] CHECKED_STATE_SET = {16842912};
    private static final int[] EMPTY_STATE_SET = new int[0];
    public static final Rect HISPj7KHQ7 = new Rect();

    public static void HISPj7KHQ7(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && i < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state == null || state.length == 0) {
                drawable.setState(CHECKED_STATE_SET);
            } else {
                drawable.setState(EMPTY_STATE_SET);
            }
            drawable.setState(state);
        }
    }

    public static Rect Wja3o2vx62(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29) {
            Insets HISPj7KHQ72 = C0712OoooOoo.HISPj7KHQ7(drawable);
            return new Rect(HISPj7KHQ72.left, HISPj7KHQ72.top, HISPj7KHQ72.right, HISPj7KHQ72.bottom);
        }
        if (drawable instanceof Wja3o2vx62) {
            ((eyd3OXAZgV) ((Wja3o2vx62) drawable)).getClass();
            drawable = null;
        }
        return C0711OoooOoO.HISPj7KHQ7(drawable);
    }

    public static PorterDuff.Mode eyd3OXAZgV(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
