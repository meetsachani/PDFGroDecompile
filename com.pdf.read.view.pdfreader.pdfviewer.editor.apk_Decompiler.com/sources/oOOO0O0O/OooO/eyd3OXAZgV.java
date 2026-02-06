package oOOO0O0O.OooO;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

public abstract class eyd3OXAZgV {
    public static final Wja3o2vx62 HISPj7KHQ7 = new Wja3o2vx62("translationAlpha", 0, Float.class);
    private static final cWbN6pumKk c = new Object();
    private static Field d;
    private static boolean e;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.OooO.cWbN6pumKk] */
    static {
        new Wja3o2vx62("clipBounds", 1, Rect.class);
    }

    public static OooO0OO BsUTWEAMAI(View view) {
        return new OooO0OO(view);
    }

    public static void DxDJysLV5r(View view, Matrix matrix) {
        c.DxDJysLV5r(view, matrix);
    }

    public static void HISPj7KHQ7(View view, float f) {
        c.Wja3o2vx62(view, f);
    }

    public static void OyIbF7L6XB(View view) {
        c.cWbN6pumKk(view);
    }

    public static void R7N8DF4OVS(View view, Matrix matrix) {
        c.R7N8DF4OVS(view, matrix);
    }

    public static void SJowARcXwM(View view) {
        c.BsUTWEAMAI(view);
    }

    public static void Wja3o2vx62(View view, int i) {
        if (!e) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtils", "fetchViewFlagsField: ");
            }
            e = true;
        }
        Field field = d;
        if (field != null) {
            try {
                d.setInt(view, i | (field.getInt(view) & -13));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static float cWbN6pumKk(View view) {
        return c.HISPj7KHQ7(view);
    }

    public static void eyd3OXAZgV(View view, int i, int i2, int i3, int i4) {
        c.eyd3OXAZgV(view, i, i2, i3, i4);
    }
}
