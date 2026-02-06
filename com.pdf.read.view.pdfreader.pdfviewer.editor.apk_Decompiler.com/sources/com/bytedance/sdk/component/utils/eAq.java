package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;

public class eAq {
    private static Context Is;

    public static void Is(Context context, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        try {
            Is = context.createConfigurationContext(vDE(context, str, str2));
        } catch (Throwable th) {
            th.getMessage();
        }
        iEF.Is(Is);
    }

    private static Configuration vDE(Context context, String str, String str2) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(str, str2));
        return configuration;
    }
}
