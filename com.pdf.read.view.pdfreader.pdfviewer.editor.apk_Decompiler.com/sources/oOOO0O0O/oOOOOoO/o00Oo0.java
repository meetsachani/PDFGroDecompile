package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import oOOO0O0O.OooOOO0.HISPj7KHQ7;

public abstract class o00Oo0 {
    public static final int[] BsUTWEAMAI = {16842919};
    public static final int[] DxDJysLV5r = {16842908};
    public static final int[] HISPj7KHQ7 = {16842912};
    private static final int[] TEMP_ARRAY = new int[1];
    private static final ThreadLocal<TypedValue> TL_TYPED_VALUE = new ThreadLocal<>();
    public static final int[] Wja3o2vx62 = {-16842910};
    public static final int[] eyd3OXAZgV = new int[0];

    public static int HISPj7KHQ7(int i, Context context) {
        ColorStateList eyd3OXAZgV2 = eyd3OXAZgV(i, context);
        if (eyd3OXAZgV2 != null && eyd3OXAZgV2.isStateful()) {
            return eyd3OXAZgV2.getColorForState(Wja3o2vx62, eyd3OXAZgV2.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = TL_TYPED_VALUE;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(16842803, typedValue, true);
        float f = typedValue.getFloat();
        int Wja3o2vx622 = Wja3o2vx62(i, context);
        int round = Math.round(((float) Color.alpha(Wja3o2vx622)) * f);
        int i2 = HISPj7KHQ7.HISPj7KHQ7;
        if (round >= 0 && round <= 255) {
            return (Wja3o2vx622 & 16777215) | (round << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    public static int Wja3o2vx62(int i, Context context) {
        int[] iArr = TEMP_ARRAY;
        iArr[0] = i;
        oo000o OooO0o = oo000o.OooO0o(context, (AttributeSet) null, iArr);
        try {
            return OooO0o.Wja3o2vx62();
        } finally {
            OooO0o.OooO0oo();
        }
    }

    public static ColorStateList eyd3OXAZgV(int i, Context context) {
        int[] iArr = TEMP_ARRAY;
        iArr[0] = i;
        oo000o OooO0o = oo000o.OooO0o(context, (AttributeSet) null, iArr);
        try {
            return OooO0o.eyd3OXAZgV(0);
        } finally {
            OooO0o.OooO0oo();
        }
    }
}
