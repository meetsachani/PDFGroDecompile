package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import oOOO0O0O.Oooo0OO.C0615HISPj7KHQ7;
import oOOO0O0O.o000Oo00.Wja3o2vx62;

public abstract class o00000O {
    public static final int[] BsUTWEAMAI = new int[0];
    public static final int[] DxDJysLV5r = {16842912};
    public static final int[] HISPj7KHQ7 = {-16842910};
    private static final String TAG = "ThemeUtils";
    private static final int[] TEMP_ARRAY = new int[1];
    private static final ThreadLocal<TypedValue> TL_TYPED_VALUE = new ThreadLocal<>();
    public static final int[] Wja3o2vx62 = {16842908};
    public static final int[] eyd3OXAZgV = {16842919};

    public static ColorStateList DxDJysLV5r(int i, Context context) {
        int[] iArr = TEMP_ARRAY;
        iArr[0] = i;
        C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes((AttributeSet) null, iArr));
        try {
            return o0000ooo.eyd3OXAZgV(0);
        } finally {
            o0000ooo.OooOOO0();
        }
    }

    public static void HISPj7KHQ7(View view, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(C0615HISPj7KHQ7.OooO00o);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                Log.e(TAG, "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int Wja3o2vx62(int i, Context context) {
        ColorStateList DxDJysLV5r2 = DxDJysLV5r(i, context);
        if (DxDJysLV5r2 != null && DxDJysLV5r2.isStateful()) {
            return DxDJysLV5r2.getColorForState(HISPj7KHQ7, DxDJysLV5r2.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = TL_TYPED_VALUE;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f = typedValue.getFloat();
        int eyd3OXAZgV2 = eyd3OXAZgV(i, context);
        return Wja3o2vx62.BsUTWEAMAI(eyd3OXAZgV2, Math.round(((float) Color.alpha(eyd3OXAZgV2)) * f));
    }

    public static int eyd3OXAZgV(int i, Context context) {
        int[] iArr = TEMP_ARRAY;
        iArr[0] = i;
        C0734o0000Ooo o0000ooo = new C0734o0000Ooo(context, context.obtainStyledAttributes((AttributeSet) null, iArr));
        try {
            return o0000ooo.Wja3o2vx62(0);
        } finally {
            o0000ooo.OooOOO0();
        }
    }
}
