package oOOO0O0O.o00o0000;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: oOOO0O0O.o00o0000.OooOoo0  reason: case insensitive filesystem */
public abstract class C2682OooOoo0 {
    private static final String TAG = "ViewUtilsApi19";
    private static final int VISIBILITY_MASK = 12;
    private static boolean sSetFrameFetched = false;
    private static Method sSetFrameMethod = null;
    private static boolean sTryHiddenTransitionAlpha = true;
    private static Field sViewFlagsField;
    private static boolean sViewFlagsFieldFetched;
    private float[] mMatrixValues;

    public abstract void BsUTWEAMAI(View view, Matrix matrix);

    public void DxDJysLV5r(View view, int i) {
        if (!sViewFlagsFieldFetched) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                sViewFlagsField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i(TAG, "fetchViewFlagsField: ");
            }
            sViewFlagsFieldFetched = true;
        }
        Field field = sViewFlagsField;
        if (field != null) {
            try {
                sViewFlagsField.setInt(view, i | (field.getInt(view) & -13));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public float HISPj7KHQ7(View view) {
        if (sTryHiddenTransitionAlpha) {
            try {
                return C2680OooOoOO.HISPj7KHQ7(view);
            } catch (NoSuchMethodError unused) {
                sTryHiddenTransitionAlpha = false;
            }
        }
        return view.getAlpha();
    }

    public abstract void R7N8DF4OVS(View view, Matrix matrix);

    public abstract void Wja3o2vx62(View view, int i, int i2, int i3, int i4);

    public void eyd3OXAZgV(View view, float f) {
        if (sTryHiddenTransitionAlpha) {
            try {
                C2680OooOoOO.Wja3o2vx62(view, f);
                return;
            } catch (NoSuchMethodError unused) {
                sTryHiddenTransitionAlpha = false;
            }
        }
        view.setAlpha(f);
    }
}
