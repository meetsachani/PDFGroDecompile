package com.bytedance.sdk.component.adexpress.EM;

import android.graphics.drawable.GradientDrawable;

public class Da {
    public static GradientDrawable Is(int i, Integer num, int[] iArr, int[] iArr2, Integer num2, Integer num3) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i);
        if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        int length = iArr3 != null ? iArr3.length : 0;
        if (length == 1) {
            gradientDrawable.setCornerRadius((float) iArr3[0]);
        } else if (length == 4) {
            int i2 = iArr3[0];
            int i3 = iArr3[1];
            int i4 = iArr3[2];
            int i5 = iArr3[3];
            gradientDrawable.setCornerRadii(new float[]{(float) i2, (float) i2, (float) i3, (float) i3, (float) i4, (float) i4, (float) i5, (float) i5});
        }
        if (iArr4 != null && iArr4.length == 2) {
            gradientDrawable.setSize(iArr4[0], iArr4[1]);
        }
        if (!(num2 == null || num3 == null)) {
            gradientDrawable.setStroke(num2.intValue(), num3.intValue());
        }
        return gradientDrawable;
    }
}
