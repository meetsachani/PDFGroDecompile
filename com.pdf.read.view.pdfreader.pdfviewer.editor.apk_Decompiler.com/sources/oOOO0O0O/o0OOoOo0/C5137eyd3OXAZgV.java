package oOOO0O0O.o0OoOoO0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;

/* renamed from: oOOO0O0O.o0OoOoO0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C5137eyd3OXAZgV {
    private static final float FONT_SCALE_1_3 = 1.3f;
    private static final float FONT_SCALE_2_0 = 2.0f;

    public static boolean BsUTWEAMAI(Context context) {
        return context.getResources().getConfiguration().fontScale >= FONT_SCALE_1_3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        r1 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r1, (r0 = r2.getResourceId(r3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.drawable.Drawable DxDJysLV5r(android.content.Context r1, android.content.res.TypedArray r2, int r3) {
        /*
            boolean r0 = r2.hasValue(r3)
            if (r0 == 0) goto L_0x0014
            r0 = 0
            int r0 = r2.getResourceId(r3, r0)
            if (r0 == 0) goto L_0x0014
            android.graphics.drawable.Drawable r1 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoo0(r1, r0)
            if (r1 == 0) goto L_0x0014
            return r1
        L_0x0014:
            android.graphics.drawable.Drawable r1 = r2.getDrawable(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.DxDJysLV5r(android.content.Context, android.content.res.TypedArray, int):android.graphics.drawable.Drawable");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(r1, (r0 = r2.getResourceId(r3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList HISPj7KHQ7(android.content.Context r1, android.content.res.TypedArray r2, int r3) {
        /*
            boolean r0 = r2.hasValue(r3)
            if (r0 == 0) goto L_0x0014
            r0 = 0
            int r0 = r2.getResourceId(r3, r0)
            if (r0 == 0) goto L_0x0014
            android.content.res.ColorStateList r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(r1, r0)
            if (r1 == 0) goto L_0x0014
            return r1
        L_0x0014:
            android.content.res.ColorStateList r1 = r2.getColorStateList(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(android.content.Context, android.content.res.TypedArray, int):android.content.res.ColorStateList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(r1, (r0 = r2.OooO0o0(r3, 0)));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.content.res.ColorStateList Wja3o2vx62(android.content.Context r1, oOOO0O0O.OoooO0.C0734o0000Ooo r2, int r3) {
        /*
            boolean r0 = r2.OooOO0(r3)
            if (r0 == 0) goto L_0x0014
            r0 = 0
            int r0 = r2.OooO0o0(r3, r0)
            if (r0 == 0) goto L_0x0014
            android.content.res.ColorStateList r1 = oOOO0O0O.o000OOo0.Wja3o2vx62.getColorStateList(r1, r0)
            if (r1 == 0) goto L_0x0014
            return r1
        L_0x0014:
            android.content.res.ColorStateList r1 = r2.eyd3OXAZgV(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.Wja3o2vx62(android.content.Context, oOOO0O0O.OoooO0.o0000Ooo, int):android.content.res.ColorStateList");
    }

    public static int eyd3OXAZgV(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i2);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }
}
