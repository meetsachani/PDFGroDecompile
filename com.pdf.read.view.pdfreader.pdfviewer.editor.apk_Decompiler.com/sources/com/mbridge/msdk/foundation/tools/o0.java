package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class o0 {
    public static boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f5641b = false;
    public static boolean c = false;
    public static boolean d = false;
    public static boolean e = false;
    public static boolean f = false;
    public static boolean g = false;
    public static boolean h = false;

    static {
        if (!MBridgeConstans.DEBUG) {
        }
    }

    public static void a(String str, String str2) {
        if (a && !TextUtils.isEmpty(str2)) {
            Log.d(a(str), str2);
        }
    }

    public static void b(String str, String str2) {
        if (f5641b && str2 != null) {
            Log.e(a(str), str2);
        }
    }

    public static void c(String str, String str2) {
        if (c && !TextUtils.isEmpty(str2)) {
            Log.i(a(str), str2);
        }
    }

    public static void d(String str, String str2) {
        if (h && !TextUtils.isEmpty(str2)) {
            Log.w(a(str), str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        if (f5641b && str2 != null && th != null) {
            Log.e(a(str), str2, th);
        }
    }

    private static String a(String str) {
        return !TextUtils.isEmpty(str) ? C0810OooO0o.OooO0o("MBRIDGE_", str) : str;
    }

    public static void c(String str, String str2, Throwable th) {
        if (h && !TextUtils.isEmpty(str2)) {
            Log.w(a(str), str2, th);
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (a && !TextUtils.isEmpty(str2)) {
            Log.d(a(str), str2, th);
        }
    }

    public static void a(String str, Throwable th) {
        if (h && th != null) {
            Log.w(a(str), th);
        }
    }
}
