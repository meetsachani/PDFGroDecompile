package com.bytedance.adsdk.ugeno.rJU.Is;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

public class Eq extends Is {
    public Eq(Context context) {
        super(context);
    }

    public Drawable vDE(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }
}
