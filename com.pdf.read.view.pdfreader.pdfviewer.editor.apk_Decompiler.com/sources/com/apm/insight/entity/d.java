package com.apm.insight.entity;

import android.os.Environment;
import com.apm.insight.e;
import com.apm.insight.l.f;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

public final class d {
    private static String a;

    /* renamed from: b  reason: collision with root package name */
    private static JSONObject f3180b;

    private static void a() {
        if (a == null) {
            a = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + e.g().getPackageName() + "/AutomationTestInfo.json";
        }
        if (f3180b == null) {
            try {
                f3180b = new JSONObject(f.a(a, "\n"));
            } catch (JSONException unused) {
                f3180b = new JSONObject();
            } catch (IOException unused2) {
                f3180b = new JSONObject();
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:8|(3:10|11|12)|13|14|16) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0026 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(org.json.JSONObject r3) {
        /*
            java.lang.String r0 = "filters"
            if (r3 != 0) goto L_0x0005
            return
        L_0x0005:
            a()     // Catch:{ all -> 0x0029 }
            org.json.JSONObject r1 = f3180b     // Catch:{ all -> 0x0029 }
            if (r1 == 0) goto L_0x0029
            java.lang.String r2 = "slardar_filter"
            org.json.JSONObject r1 = r1.optJSONObject(r2)     // Catch:{ all -> 0x0029 }
            boolean r2 = com.apm.insight.a.a((org.json.JSONObject) r1)     // Catch:{ all -> 0x0029 }
            if (r2 != 0) goto L_0x0029
            org.json.JSONObject r2 = r3.optJSONObject(r0)     // Catch:{ all -> 0x0029 }
            if (r2 != 0) goto L_0x0026
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x0029 }
            r2.<init>()     // Catch:{ all -> 0x0029 }
            r3.put(r0, r2)     // Catch:{ JSONException -> 0x0026 }
        L_0x0026:
            com.apm.insight.entity.a.b((org.json.JSONObject) r2, (org.json.JSONObject) r1)     // Catch:{ all -> 0x0029 }
        L_0x0029:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.entity.d.b(org.json.JSONObject):void");
    }

    public static void a(JSONObject jSONObject) {
        Object opt;
        if (jSONObject != null) {
            try {
                a();
                JSONObject jSONObject2 = f3180b;
                if (jSONObject2 != null) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!"slardar_filter".equals(next) && (opt = f3180b.opt(next)) != null) {
                            try {
                                jSONObject.put(next, opt);
                            } catch (JSONException unused) {
                            }
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }
}
