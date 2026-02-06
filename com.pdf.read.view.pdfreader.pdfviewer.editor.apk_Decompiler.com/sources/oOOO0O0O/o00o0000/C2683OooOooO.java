package oOOO0O0O.o00o0000;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: oOOO0O0O.o00o0000.OooOooO  reason: case insensitive filesystem */
public abstract class C2683OooOooO extends C2682OooOoo0 {
    private static boolean sTryHiddenSetAnimationMatrix = true;
    private static boolean sTryHiddenTransformMatrixToGlobal = true;
    private static boolean sTryHiddenTransformMatrixToLocal = true;

    public void BsUTWEAMAI(View view, Matrix matrix) {
        if (sTryHiddenTransformMatrixToGlobal) {
            try {
                C2681OooOoo.Wja3o2vx62(view, matrix);
            } catch (NoSuchMethodError unused) {
                sTryHiddenTransformMatrixToGlobal = false;
            }
        }
    }

    public void R7N8DF4OVS(View view, Matrix matrix) {
        if (sTryHiddenTransformMatrixToLocal) {
            try {
                C2681OooOoo.eyd3OXAZgV(view, matrix);
            } catch (NoSuchMethodError unused) {
                sTryHiddenTransformMatrixToLocal = false;
            }
        }
    }
}
