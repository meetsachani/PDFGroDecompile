package com.apm.insight.d;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.b.h;
import com.apm.insight.e;
import com.apm.insight.k.d;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.m;
import java.util.Map;
import org.json.JSONObject;

public final class a {
    public String a;

    /* renamed from: b  reason: collision with root package name */
    public long f3173b;

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, h.a aVar) {
        a(str, map, map2, (Map<String, String>) null, aVar);
    }

    public static a b(String str) {
        a aVar = new a();
        aVar.a = str;
        aVar.f3173b = System.currentTimeMillis();
        return aVar;
    }

    public static void a(String str, Map<? extends String, ? extends String> map, Map<String, String> map2, Map<String, String> map3, h.a aVar) {
        final long currentTimeMillis = System.currentTimeMillis();
        try {
            final String str2 = str;
            final Map<? extends String, ? extends String> map4 = map;
            final Map<String, String> map5 = map2;
            final Map<String, String> map6 = map3;
            final h.a aVar2 = aVar;
            m.a().a((Runnable) new Runnable() {
                public final void run() {
                    try {
                        Context g = e.g();
                        long j = currentTimeMillis;
                        String str = str2;
                        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                        aVar.a("is_dart", (Object) 1);
                        aVar.a("crash_time", (Object) Long.valueOf(j));
                        aVar.a("process_name", (Object) com.apm.insight.l.a.b());
                        aVar.a("data", (Object) str);
                        com.apm.insight.l.a.a(g, aVar.c());
                        com.apm.insight.entity.a a2 = f.a().a(CrashType.DART, aVar);
                        if (map4 != null) {
                            JSONObject optJSONObject = a2.c().optJSONObject("custom");
                            if (optJSONObject == null) {
                                optJSONObject = new JSONObject();
                            }
                            com.apm.insight.entity.a.a(optJSONObject, (Map<? extends String, ? extends String>) map4);
                            a2.a("custom", (Object) optJSONObject);
                        }
                        if (map5 != null) {
                            JSONObject optJSONObject2 = a2.c().optJSONObject("custom_long");
                            if (optJSONObject2 == null) {
                                optJSONObject2 = new JSONObject();
                            }
                            com.apm.insight.entity.a.a(optJSONObject2, (Map<? extends String, ? extends String>) map5);
                            a2.a("custom_long", (Object) optJSONObject2);
                        }
                        if (map6 != null) {
                            JSONObject optJSONObject3 = a2.c().optJSONObject("filters");
                            if (optJSONObject3 == null) {
                                optJSONObject3 = new JSONObject();
                                a2.a("filters", (Object) optJSONObject3);
                            }
                            com.apm.insight.entity.a.a(optJSONObject3, (Map<? extends String, ? extends String>) map6);
                        }
                        d.a().a(a2.c());
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void a(String str) {
        a(str, (Map<? extends String, ? extends String>) null, (Map<String, String>) null, (h.a) null);
    }
}
