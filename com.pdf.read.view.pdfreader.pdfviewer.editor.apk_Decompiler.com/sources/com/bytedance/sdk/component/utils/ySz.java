package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import oOOO0O0O.o000ooo0.OooOOO0;

public class ySz {
    private static boolean Is = false;
    private static String vDE = "";

    public static void Eq(String str, String str2) {
        if (Is && str2 != null) {
            Log.e(vDE(str), str2);
        }
    }

    public static void Is() {
        Is = true;
    }

    public static void vDE() {
        Is = false;
    }

    public static void Is(String str, String str2) {
        if (Is && str2 != null) {
            Log.d(vDE(str), str2);
        }
    }

    public static void vDE(String str, String str2) {
        if (Is && str2 != null) {
            Log.i(vDE(str), str2);
        }
    }

    public static void Eq(String str, Object... objArr) {
        if (Is && objArr != null) {
            Log.e(vDE(str), Is(objArr));
        }
    }

    public static void Is(String str, Object... objArr) {
        if (Is && objArr != null) {
            Log.d(vDE(str), Is(objArr));
        }
    }

    public static void vDE(String str, Object... objArr) {
        if (Is && objArr != null) {
            Log.i(vDE(str), Is(objArr));
        }
    }

    public static void Is(String str, String str2, Throwable th) {
        if (Is) {
            if (str2 != null || th != null) {
                Log.e(vDE(str), str2, th);
            }
        }
    }

    private static String vDE(String str) {
        if (TextUtils.isEmpty(vDE)) {
            return str;
        }
        return Is(OooOOO0.OooO0Oo(new StringBuilder(d9.i.d), vDE, "]-[", str, d9.i.e));
    }

    public static void Is(String str) {
        vDE = str;
    }

    private static String Is(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb.append(obj.toString());
            } else {
                sb.append(" null ");
            }
            sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        return sb.toString();
    }
}
