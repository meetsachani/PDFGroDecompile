package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;

public class Eq {
    public static int Is = -1;

    public static int Is(Context context, int i, int i2) {
        int Is2 = Is(context, i2);
        if (Is2 == -1) {
            return Is;
        }
        return Math.max(Math.min(i > 655 ? Math.round((((float) i) / 728.0f) * 90.0f) : i > 632 ? 81 : i > 526 ? Math.round((((float) i) / 468.0f) * 60.0f) : i > 432 ? 68 : Math.round((((float) i) / 320.0f) * 50.0f), Math.min(90, Math.round(((float) Is2) * 0.15f))), 50);
    }

    public static int Is(Context context, int i) {
        DisplayMetrics displayMetrics;
        Configuration configuration;
        if (context != null) {
            try {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (!(resources == null || (displayMetrics = resources.getDisplayMetrics()) == null || (configuration = resources.getConfiguration()) == null)) {
                    int i2 = configuration.orientation;
                    if (i == 0) {
                        i = i2;
                    }
                    if (i == i2) {
                        return Math.round(((float) displayMetrics.heightPixels) / displayMetrics.density);
                    }
                    return Math.round(((float) displayMetrics.widthPixels) / displayMetrics.density);
                }
            } catch (Throwable unused) {
                return Is;
            }
        }
        return Is;
    }
}
