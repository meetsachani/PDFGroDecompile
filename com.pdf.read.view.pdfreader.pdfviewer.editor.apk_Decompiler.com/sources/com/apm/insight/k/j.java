package com.apm.insight.k;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.apm.insight.e;
import com.apm.insight.entity.b;
import com.apm.insight.l.f;
import com.apm.insight.runtime.a;
import com.apm.insight.runtime.d;
import com.apm.insight.runtime.m;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

public final class j {
    private static File a = null;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f3210b = false;
    private static boolean c = false;
    private static Map<String, String> d;

    public static boolean a() {
        return f3210b;
    }

    public static boolean b() {
        return c;
    }

    public static void c() {
        if (!f3210b) {
            c = true;
            File file = new File(com.apm.insight.l.j.j(e.g()), "apminsight/configCrash/configFile");
            if (file.exists()) {
                try {
                    a.a(new JSONArray(f.a(file, "\n")), false);
                    f3210b = true;
                } catch (Throwable unused) {
                    a.a((JSONArray) null, false);
                }
            }
        }
    }

    public static void d() {
        c();
        if (g()) {
            a.a();
        }
    }

    public static void e() {
        m.a().a((Runnable) new Runnable() {
            public final void run() {
                if (j.g()) {
                    a.a();
                }
            }
        });
    }

    public static void f() {
        Map<String, String> map = d;
        if (map != null) {
            map.clear();
        }
    }

    public static boolean g() {
        File h = h();
        try {
            Map<String, String> map = d;
            if (map == null) {
                map = f.c(h);
            }
            d = map;
            if (map == null) {
                d = new HashMap();
                return true;
            } else if (map.size() < b.c()) {
                return true;
            } else {
                for (String containsKey : b.d()) {
                    if (!d.containsKey(containsKey)) {
                        return true;
                    }
                }
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                for (Map.Entry next : d.entrySet()) {
                    if (currentTimeMillis - Long.decode((String) next.getValue()).longValue() > d.d((String) next.getKey())) {
                        z = true;
                    }
                }
                if (z) {
                    com.apm.insight.a.a((Object) "config should be updated");
                } else {
                    com.apm.insight.a.a((Object) "config should not be updated");
                }
                return z;
            }
        } catch (Throwable th) {
            Log.e("npth", NotificationCompat.CATEGORY_ERROR, th);
            return true;
        }
    }

    private static File h() {
        if (a == null) {
            a = new File(com.apm.insight.l.j.j(e.g()), "apminsight/configCrash/configInvalid");
        }
        return a;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:2:0x0012 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(org.json.JSONArray r3) {
        /*
            java.io.File r0 = new java.io.File     // Catch:{ IOException -> 0x0012 }
            android.content.Context r1 = com.apm.insight.e.g()     // Catch:{ IOException -> 0x0012 }
            java.lang.String r1 = com.apm.insight.l.j.j((android.content.Context) r1)     // Catch:{ IOException -> 0x0012 }
            java.lang.String r2 = "apminsight/configCrash/configFile"
            r0.<init>(r1, r2)     // Catch:{ IOException -> 0x0012 }
            com.apm.insight.l.f.a((java.io.File) r0, (org.json.JSONArray) r3)     // Catch:{ IOException -> 0x0012 }
        L_0x0012:
            java.io.File r3 = h()     // Catch:{ all -> 0x001b }
            java.util.Map<java.lang.String, java.lang.String> r0 = d     // Catch:{ all -> 0x001b }
            com.apm.insight.l.f.a((java.io.File) r3, (java.util.Map<java.lang.String, java.lang.String>) r0)     // Catch:{ all -> 0x001b }
        L_0x001b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.j.a(org.json.JSONArray):void");
    }

    public static void a(String str) {
        if (d == null) {
            d = new HashMap();
        }
        d.put(str, String.valueOf(System.currentTimeMillis()));
    }
}
