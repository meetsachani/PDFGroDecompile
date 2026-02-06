package oOOO0O0O.OooOooo;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import oOOO0O0O.OooOOO.Wja3o2vx62;
import oOOO0O0O.OooOOO.eyd3OXAZgV;
import oOOO0O0O.OooOoOO.C0478HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooo.Oooo00o  reason: case insensitive filesystem */
public abstract class C0533Oooo00o {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = "DrawableUtils";
    private static final String VECTOR_DRAWABLE_CLAZZ_NAME = "android.graphics.drawable.VectorDrawable";
    private static Class<?> sInsetsClazz;

    static {
        new Rect();
        try {
            sInsetsClazz = Class.forName("android.graphics.Insets");
        } catch (ClassNotFoundException unused) {
        }
    }

    public static boolean HISPj7KHQ7(Drawable drawable) {
        Drawable drawable2;
        if (drawable instanceof DrawableContainer) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
                return true;
            }
            for (Drawable HISPj7KHQ72 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
                if (!HISPj7KHQ7(HISPj7KHQ72)) {
                    return false;
                }
            }
            return true;
        }
        if (drawable instanceof Wja3o2vx62) {
            drawable2 = null;
            ((eyd3OXAZgV) ((Wja3o2vx62) drawable)).getClass();
        } else if (drawable instanceof C0478HISPj7KHQ7) {
            drawable2 = ((C0478HISPj7KHQ7) drawable).HISPj7KHQ7();
        } else if (!(drawable instanceof ScaleDrawable)) {
            return true;
        } else {
            drawable2 = ((ScaleDrawable) drawable).getDrawable();
        }
        return HISPj7KHQ7(drawable2);
    }

    public static PorterDuff.Mode Wja3o2vx62(int i, PorterDuff.Mode mode) {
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
