package oOOO0O0O.o00o0000;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import oOOO0O0O.OooO.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o0000.OooOoO  reason: case insensitive filesystem */
public abstract class C2678OooOoO {
    public static final Wja3o2vx62 HISPj7KHQ7 = new Wja3o2vx62("translationAlpha", 13, Float.class);
    private static final C2682OooOoo0 IMPL;
    private static final String TAG = "ViewUtils";

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, oOOO0O0O.o00o0000.OooOoo0] */
    /* JADX WARNING: type inference failed for: r0v4, types: [java.lang.Object, oOOO0O0O.o00o0000.OooOoo0] */
    static {
        if (Build.VERSION.SDK_INT >= 29) {
            IMPL = new Object();
        } else {
            IMPL = new Object();
        }
        new Wja3o2vx62("clipBounds", 14, Rect.class);
    }

    public static void BsUTWEAMAI(View view, float f) {
        IMPL.eyd3OXAZgV(view, f);
    }

    public static void DxDJysLV5r(View view, int i, int i2, int i3, int i4) {
        IMPL.Wja3o2vx62(view, i, i2, i3, i4);
    }

    public static void HISPj7KHQ7() {
        IMPL.getClass();
    }

    public static void R7N8DF4OVS(View view, int i) {
        IMPL.DxDJysLV5r(view, i);
    }

    public static void SJowARcXwM(View view, Matrix matrix) {
        IMPL.R7N8DF4OVS(view, matrix);
    }

    public static float Wja3o2vx62(View view) {
        return IMPL.HISPj7KHQ7(view);
    }

    public static void cWbN6pumKk(View view, Matrix matrix) {
        IMPL.BsUTWEAMAI(view, matrix);
    }

    public static void eyd3OXAZgV() {
        IMPL.getClass();
    }
}
