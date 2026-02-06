package com.bytedance.sdk.component.adexpress.EM;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;

public class Eq {
    public static Drawable Is(Context context, bTR btr) {
        if (context == null || btr == null) {
            return null;
        }
        return Is(context, (int) bTR.Is(context, btr.uQ()), btr.YWK(), btr.zN());
    }

    public static Drawable Is(Context context, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i, i2);
        }
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }
}
