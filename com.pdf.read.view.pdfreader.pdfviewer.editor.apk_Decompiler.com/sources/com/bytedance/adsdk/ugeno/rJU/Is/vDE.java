package com.bytedance.adsdk.ugeno.rJU.Is;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

public class vDE extends Is {
    public vDE(Context context) {
        super(context);
    }

    public Drawable vDE(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }
}
