package com.mbridge.msdk.setting;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.buffer.sharedperference.a;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.e0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.w0;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONArray;
import org.json.JSONObject;

public class h {
    public static final String a = "h";

    /* renamed from: b  reason: collision with root package name */
    private static volatile h f5839b;
    private static volatile g c;
    private static HashMap<String, l> d = new HashMap<>();

    private h() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022 A[SYNTHETIC, Splitter:B:8:0x0022] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r5, java.lang.String r6) {
        /*
            com.mbridge.msdk.foundation.controller.d r0 = com.mbridge.msdk.foundation.controller.d.a()
            boolean r0 = r0.e()
            java.lang.String r1 = "mbridge"
            r2 = 0
            if (r0 == 0) goto L_0x001d
            com.mbridge.msdk.foundation.tools.FastKV$Builder r0 = new com.mbridge.msdk.foundation.tools.FastKV$Builder     // Catch:{ Exception -> 0x001d }
            com.mbridge.msdk.foundation.same.directory.c r3 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG     // Catch:{ Exception -> 0x001d }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.directory.e.b(r3)     // Catch:{ Exception -> 0x001d }
            r0.<init>(r3, r1)     // Catch:{ Exception -> 0x001d }
            com.mbridge.msdk.foundation.tools.FastKV r0 = r0.build()     // Catch:{ Exception -> 0x001d }
            goto L_0x001e
        L_0x001d:
            r0 = r2
        L_0x001e:
            java.lang.String r3 = "_"
            if (r0 == 0) goto L_0x0066
            java.util.Map r2 = r0.getAll()     // Catch:{ Exception -> 0x0026 }
        L_0x0026:
            if (r2 == 0) goto L_0x00ac
            java.util.Set r5 = r2.keySet()     // Catch:{ Exception -> 0x0061 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ Exception -> 0x0061 }
        L_0x0030:
            boolean r0 = r5.hasNext()     // Catch:{ Exception -> 0x0061 }
            if (r0 == 0) goto L_0x00ac
            java.lang.Object r0 = r5.next()     // Catch:{ Exception -> 0x0061 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ Exception -> 0x0061 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0061 }
            r1.<init>()     // Catch:{ Exception -> 0x0061 }
            r1.append(r6)     // Catch:{ Exception -> 0x0061 }
            r1.append(r3)     // Catch:{ Exception -> 0x0061 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0061 }
            boolean r1 = r0.startsWith(r1)     // Catch:{ Exception -> 0x0061 }
            if (r1 == 0) goto L_0x0030
            java.util.HashMap<java.lang.String, com.mbridge.msdk.setting.l> r1 = d     // Catch:{ Exception -> 0x0061 }
            java.lang.Object r4 = r2.get(r0)     // Catch:{ Exception -> 0x0061 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x0061 }
            com.mbridge.msdk.setting.l r4 = com.mbridge.msdk.setting.l.l(r4)     // Catch:{ Exception -> 0x0061 }
            r1.put(r0, r4)     // Catch:{ Exception -> 0x0061 }
            goto L_0x0030
        L_0x0061:
            r5 = move-exception
            r5.printStackTrace()
            goto L_0x00ac
        L_0x0066:
            r0 = 0
            android.content.SharedPreferences r5 = r5.getSharedPreferences(r1, r0)     // Catch:{ Exception -> 0x00a8 }
            java.util.Map r5 = r5.getAll()     // Catch:{ Exception -> 0x00a8 }
            java.util.Set r0 = r5.keySet()     // Catch:{ Exception -> 0x00a8 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ Exception -> 0x00a8 }
        L_0x0077:
            boolean r1 = r0.hasNext()     // Catch:{ Exception -> 0x00a8 }
            if (r1 == 0) goto L_0x00ac
            java.lang.Object r1 = r0.next()     // Catch:{ Exception -> 0x00a8 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x00a8 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a8 }
            r2.<init>()     // Catch:{ Exception -> 0x00a8 }
            r2.append(r6)     // Catch:{ Exception -> 0x00a8 }
            r2.append(r3)     // Catch:{ Exception -> 0x00a8 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x00a8 }
            boolean r2 = r1.startsWith(r2)     // Catch:{ Exception -> 0x00a8 }
            if (r2 == 0) goto L_0x0077
            java.util.HashMap<java.lang.String, com.mbridge.msdk.setting.l> r2 = d     // Catch:{ Exception -> 0x00a8 }
            java.lang.Object r4 = r5.get(r1)     // Catch:{ Exception -> 0x00a8 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ Exception -> 0x00a8 }
            com.mbridge.msdk.setting.l r4 = com.mbridge.msdk.setting.l.l(r4)     // Catch:{ Exception -> 0x00a8 }
            r2.put(r1, r4)     // Catch:{ Exception -> 0x00a8 }
            goto L_0x0077
        L_0x00a8:
            r5 = move-exception
            r5.printStackTrace()
        L_0x00ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.setting.h.a(android.content.Context, java.lang.String):void");
    }

    public static h b() {
        if (f5839b == null) {
            synchronized (h.class) {
                try {
                    if (f5839b == null) {
                        f5839b = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5839b;
    }

    public g c() {
        if (c != null) {
            return c;
        }
        return a();
    }

    public g d(String str) {
        if (c == null) {
            try {
                String a2 = a.b().a(str);
                if (!TextUtils.isEmpty(a2)) {
                    JSONObject jSONObject = new JSONObject(a2);
                    if (jSONObject.has(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                        jSONObject.remove(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                    }
                    if (jSONObject.has(com.mbridge.msdk.foundation.controller.a.q)) {
                        jSONObject.remove(com.mbridge.msdk.foundation.controller.a.q);
                    }
                    c = g.C(jSONObject.toString());
                    if (c != null) {
                        c.K0();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return c;
    }

    public l e(String str, String str2) {
        l b2 = b(str, str2);
        if (b2 != null && b2.L() == 0) {
            b2.d(1);
        }
        return b2;
    }

    public String f(String str, String str2) {
        return a.b().a(C0810OooO0o.OooO0oo(str, "_", str2));
    }

    public boolean g(String str, String str2) {
        g d2 = d(str2);
        if (f(str2) && a(str2, 1, str)) {
            new j().b(c.m().d(), str2, c.m().c());
        }
        l e = e(str2, str);
        if (!(d2 == null || e == null)) {
            long currentTimeMillis = System.currentTimeMillis();
            long o = e.o() + (d2.q0() * 1000);
            if (o > currentTimeMillis) {
                String str3 = a;
                StringBuilder OooOO0o = C0810OooO0o.OooOO0o("unit setting  nexttime is not ready  [settingNextRequestTime= ", " currentTime = ", o);
                OooOO0o.append(currentTimeMillis);
                OooOO0o.append(d9.i.e);
                o0.c(str3, OooOO0o.toString());
                return false;
            }
        }
        o0.c(a, "unit setting timeout or not exists");
        return true;
    }

    public void h(String str) {
        try {
            String e = e(str);
            if (!TextUtils.isEmpty(e)) {
                JSONObject jSONObject = new JSONObject(e);
                jSONObject.put("current_time", System.currentTimeMillis());
                h(str, jSONObject.toString());
            }
        } catch (Throwable th) {
            o0.b(a, th.getMessage());
        }
    }

    public void i(String str, String str2) {
        a b2 = a.b();
        b2.a("ivreward_" + str, str2);
    }

    public void j(String str, String str2) {
        try {
            a b2 = a.b();
            String a2 = b2.a(str + "_" + str2);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2);
                jSONObject.put("current_time", System.currentTimeMillis());
                a(str, str2, jSONObject.toString());
            }
        } catch (Throwable th) {
            o0.b(a, th.getMessage());
        }
    }

    public String c(String str) {
        a b2 = a.b();
        return b2.a("ivreward_" + str);
    }

    public String e(String str) {
        if (str == null) {
            return "";
        }
        try {
            String a2 = a.b().a(str);
            return a2 == null ? "" : a2;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return "";
        }
    }

    public l c(String str, String str2) {
        l a2 = a(str, str2);
        return a2 == null ? l.N() : a2;
    }

    public g b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return a();
            }
            g d2 = d(str);
            if (d2 == null) {
                return a();
            }
            return d2;
        } catch (Exception unused) {
            return a();
        }
    }

    public void h(String str, String str2) {
        a.b().a(str, str2);
        c = g.C(str2);
        if (c != null) {
            c.K0();
        }
        i.a(c);
        e0.a().a(c.Q());
    }

    public boolean f(String str) {
        g d2 = d(str);
        if (d2 != null) {
            long currentTimeMillis = System.currentTimeMillis();
            long w = d2.w() + (d2.A() * 1000);
            if (w > currentTimeMillis) {
                String str2 = a;
                StringBuilder OooOO0o = C0810OooO0o.OooOO0o("app setting nexttime is not ready  [settingNextRequestTime= ", " currentTime = ", w);
                OooOO0o.append(currentTimeMillis);
                OooOO0o.append(d9.i.e);
                o0.c(str2, OooOO0o.toString());
                return false;
            }
        }
        o0.c(a, "app setting timeout or not exists");
        return true;
    }

    private l b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = c.m().b();
        }
        String OooO0oo = C0810OooO0o.OooO0oo(str, "_", str2);
        if (d.containsKey(OooO0oo)) {
            return d.get(OooO0oo);
        }
        l lVar = null;
        try {
            lVar = l.l(a.b().a(OooO0oo));
            d.put(OooO0oo, lVar);
            return lVar;
        } catch (Exception e) {
            l lVar2 = lVar;
            Exception exc = e;
            l lVar3 = lVar2;
            exc.printStackTrace();
            return lVar3;
        }
    }

    public l d(String str, String str2) {
        l e = e(str, str2);
        return e == null ? l.N() : e;
    }

    public void g(String str) {
        a b2 = a.b();
        b2.c("ivreward_" + str);
    }

    public void a(String str) {
        i.a(str, this);
    }

    public g a() {
        return i.a();
    }

    public l a(String str, String str2) {
        return b(str, str2);
    }

    public boolean a(String str, int i, String str2) {
        try {
            Context d2 = c.m().d();
            String str3 = str + "_" + i + "_" + str2;
            long currentTimeMillis = System.currentTimeMillis();
            long j = 0;
            long longValue = ((Long) w0.a(d2, str3, 0L)).longValue();
            g d3 = d(str);
            if (d3 == null) {
                d3 = b().a();
            } else {
                j = longValue;
            }
            if ((d3.l0() * 1000) + j > currentTimeMillis) {
                return false;
            }
            w0.b(d2, str3, Long.valueOf(currentTimeMillis));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return jSONObject2;
        }
        if (!(jSONObject2 == null || jSONObject2.length() == 0)) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    if (!"unitSetting".equals(next) || !jSONObject.has("unitSetting")) {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } else {
                        JSONArray jSONArray = jSONObject.getJSONArray("unitSetting");
                        jSONArray.put(0, a((JSONObject) jSONArray.get(0), (JSONObject) jSONObject2.getJSONArray("unitSetting").get(0)));
                        jSONObject.put(next, jSONArray);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return jSONObject;
    }

    public void a(String str, String str2, String str3) {
        String OooO0oo = C0810OooO0o.OooO0oo(str, "_", str2);
        a.b().a(OooO0oo, str3);
        d.put(OooO0oo, l.l(str3));
    }
}
