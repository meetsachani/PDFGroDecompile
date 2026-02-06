package com.apm.insight;

import android.app.Application;
import android.content.Context;
import com.apm.insight.nativecrash.b;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.g;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public final class e {
    private static Context a = null;

    /* renamed from: b  reason: collision with root package name */
    private static Application f3175b = null;
    private static long c = 0;
    private static String d = "default";
    private static boolean e = false;
    private static b f;
    private static ConfigManager g = new ConfigManager();
    private static a h = new a();
    private static volatile ConcurrentHashMap<Integer, String> i;
    private static g j = null;
    private static volatile String k = null;
    private static Object l = new Object();
    private static volatile int m = 0;
    private static volatile String n;
    private static int o = 0;
    private static boolean p = true;
    private static boolean q = true;
    private static boolean r = false;
    private static boolean s = true;
    private static boolean t = true;
    private static boolean u = true;

    public static b a() {
        if (f == null) {
            f = g.a(a);
        }
        return f;
    }

    public static a b() {
        return h;
    }

    public static g c() {
        if (j == null) {
            synchronized (e.class) {
                j = new g();
            }
        }
        return j;
    }

    public static void d(boolean z) {
        s = z;
    }

    public static String e() {
        return f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    public static String f() {
        if (k == null) {
            synchronized (l) {
                try {
                    if (k == null) {
                        k = Long.toHexString(new Random().nextLong()) + "U";
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return k;
    }

    public static Context g() {
        return a;
    }

    public static Application h() {
        return f3175b;
    }

    public static ConfigManager i() {
        return g;
    }

    public static long j() {
        return c;
    }

    public static String k() {
        return d;
    }

    public static void l() {
        o = 1;
    }

    public static int m() {
        return o;
    }

    public static boolean n() {
        return e;
    }

    public static void o() {
        e = true;
    }

    public static ConcurrentHashMap<Integer, String> p() {
        return i;
    }

    public static int q() {
        return m;
    }

    public static String r() {
        return n;
    }

    public static boolean s() {
        return p;
    }

    public static boolean t() {
        return q;
    }

    public static boolean u() {
        return r;
    }

    public static boolean v() {
        return s;
    }

    public static boolean w() {
        return u;
    }

    public static boolean x() {
        return t;
    }

    public static void b(int i2, String str) {
        m = i2;
        n = str;
    }

    public static boolean d() {
        String str;
        if (!g.isDebugMode()) {
            return false;
        }
        Object obj = a().a().get("channel");
        if (obj == null) {
            str = "unknown";
        } else {
            str = String.valueOf(obj);
        }
        return str.contains("local_test");
    }

    public static void e(boolean z) {
        u = z;
    }

    public static void a(b bVar) {
        f = bVar;
    }

    public static void b(boolean z) {
        q = z;
    }

    public static void a(Application application) {
        if (application != null) {
            f3175b = application;
        }
    }

    public static void a(Application application, Context context) {
        if (f3175b == null) {
            c = System.currentTimeMillis();
            a = context;
            f3175b = application;
            k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        }
    }

    public static void c(boolean z) {
        r = z;
    }

    public static void f(boolean z) {
        t = z;
    }

    public static void a(Application application, Context context, ICommonParams iCommonParams) {
        a(application, context);
        f = new b(a, iCommonParams, a());
    }

    public static String a(long j2, CrashType crashType, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        sb.append(j2);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(f());
        sb.append('_');
        String str = "normal_";
        sb.append(z ? "oom_" : str);
        sb.append(c);
        sb.append('_');
        if (z2) {
            str = "ignore_";
        }
        sb.append(str);
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return sb.toString();
    }

    public static void a(String str) {
        d = str;
    }

    public static void a(int i2, String str) {
        if (i == null) {
            synchronized (e.class) {
                try {
                    if (i == null) {
                        i = new ConcurrentHashMap<>();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        i.put(Integer.valueOf(i2), str);
    }

    public static void a(boolean z) {
        p = z;
    }
}
