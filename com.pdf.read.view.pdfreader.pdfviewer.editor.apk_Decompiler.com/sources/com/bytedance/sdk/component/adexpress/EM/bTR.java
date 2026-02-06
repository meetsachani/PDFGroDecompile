package com.bytedance.sdk.component.adexpress.EM;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;
import com.bytedance.sdk.component.utils.iEF;
import java.lang.reflect.Method;
import java.util.Locale;

public class bTR {
    private static boolean Is;

    private static float EM(Context context) {
        try {
            if (Is) {
                Class<?> loadClass = context.getClassLoader().loadClass("android.util.DisplayMetrics");
                Method declaredMethod = loadClass.getDeclaredMethod("getDeviceDensity", (Class[]) null);
                declaredMethod.setAccessible(true);
                return ((float) ((Integer) declaredMethod.invoke(loadClass, (Object[]) null)).intValue()) / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static float Eq(Context context, float f) {
        if (context == null) {
            context = Is.Is().Eq().vDE();
        }
        return f * EM(context);
    }

    public static int Is(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }

    public static int vDE(Context context, float f) {
        if (context == null) {
            context = Is.Is().Eq().vDE();
        }
        float EM = EM(context);
        if (EM <= 0.0f) {
            EM = 1.0f;
        }
        return (int) ((f / EM) + 0.5f);
    }

    public static float Is(Context context, float f) {
        if (context == null) {
            context = Is.Is().Eq().vDE();
        }
        return (f * EM(context)) + 0.5f;
    }

    public static String Eq(@NonNull Context context) {
        String str;
        try {
            Locale locale = iEF.vDE(context).getConfiguration().getLocales().get(0);
            str = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    str = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = "";
        }
        return Is(str);
    }

    public static int vDE(Context context) {
        if (context == null) {
            context = Is.Is().Eq().vDE();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int Is(Context context) {
        if (context == null) {
            context = Is.Is().Eq().vDE();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    private static String Is(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 3121:
                if (str.equals("ar")) {
                    c = 0;
                    break;
                }
                break;
            case 3383:
                if (str.equals("ja")) {
                    c = 1;
                    break;
                }
                break;
            case 3428:
                if (str.equals("ko")) {
                    c = 2;
                    break;
                }
                break;
            case 3494:
                if (str.equals("ms")) {
                    c = 3;
                    break;
                }
                break;
            case 3886:
                if (str.equals("zh")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "aa";
            case 1:
                return "japan";
            case 2:
                return "korea";
            case 3:
                return "my";
            case 4:
                return "cn";
            default:
                return str;
        }
    }
}
