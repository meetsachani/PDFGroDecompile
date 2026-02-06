package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;

public class n0 {
    public static int a = -1;

    /* renamed from: b  reason: collision with root package name */
    public static String f6837b = null;
    private static String c = "api16-access-ttp.tiktokpangle.us";
    public static final String[] d = {"api16-access-ttp.tiktokpangle.us", "api16-access-ttp-b.tiktokpangle.us", "api16-access-ttp.tiktokpangle-b.us", "api16-access-ttp-b.tiktokpangle-b.us"};
    private static int e = Integer.MIN_VALUE;
    public static String f = "";

    public static String a() {
        return a == 1 ? "VA" : "SG";
    }

    public static String b() {
        return f;
    }

    public static void a(int i) {
        a = i;
    }

    public static void b(String str) {
        f = str;
    }

    public static void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            f6837b = str;
        }
    }

    public static void b(Context context) {
        if (TextUtils.isEmpty(f6837b)) {
            u0.a("updateIndex");
            int i = e;
            if (i < Integer.MAX_VALUE) {
                int i2 = i + 1;
                e = i2;
                x0.b(context, "domain_index", i2);
                return;
            }
            e = 0;
        }
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(f6837b)) {
            return f6837b;
        }
        try {
            if (e == Integer.MIN_VALUE) {
                e = x0.a(context, "domain_index", 0);
            }
            String[] strArr = d;
            return strArr[e % strArr.length];
        } catch (Throwable unused) {
            return c;
        }
    }
}
