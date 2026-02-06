package com.bytedance.adsdk.ugeno.bTR;

import android.content.Context;
import android.content.res.Resources;

public final class EM {
    private static Context Eq;
    private static String Is;
    private static Resources vDE;

    public static void Is(String str) {
        Is = str;
    }

    public static int vDE(Context context, String str) {
        return Is(context, str, "drawable");
    }

    private static String Is(Context context) {
        if (Is == null) {
            Is = context.getPackageName();
        }
        return Is;
    }

    private static int Is(Context context, String str, String str2) {
        if (vDE == null) {
            vDE = context.getResources();
        }
        return vDE.getIdentifier(str, str2, Is(context));
    }

    public static int Is(Context context, String str) {
        return Is(context, str, "raw");
    }
}
