package com.apm.insight.runtime;

import com.apm.insight.a;
import java.util.HashMap;
import org.json.JSONObject;

public final class d {
    private static HashMap<String, d> a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f3236b = null;
    private JSONObject c = null;
    private boolean d = false;
    private String e;

    private d(JSONObject jSONObject, String str) {
        this.e = str;
        a(jSONObject);
        a.put(this.e, this);
        a.a((Object) "after update aid ".concat(String.valueOf(str)));
    }

    private void a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        this.f3236b = jSONObject;
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject("error_module")) != null) {
            int optInt = optJSONObject.optInt("switcher");
            int optInt2 = optJSONObject.optInt("err_sampling_rate");
            boolean z = true;
            if (!(optInt == 1 && optInt2 == 1)) {
                z = false;
            }
            this.d = z;
        }
    }

    public static JSONObject b(String str) {
        d dVar = a.get(str);
        if (dVar != null) {
            return dVar.f3236b;
        }
        return null;
    }

    public static d c(String str) {
        return a.get(str);
    }

    public static long d(String str) {
        d dVar = a.get(str);
        if (dVar == null) {
            return 3600000;
        }
        try {
            return Long.decode(a.a(dVar.f3236b, "over_all", "get_settings_interval")).longValue() * 1000;
        } catch (Throwable unused) {
            return 3600000;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r3 = r3.f3236b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(java.lang.String r3) {
        /*
            java.util.HashMap<java.lang.String, com.apm.insight.runtime.d> r0 = a
            java.lang.Object r3 = r0.get(r3)
            com.apm.insight.runtime.d r3 = (com.apm.insight.runtime.d) r3
            r0 = 0
            if (r3 == 0) goto L_0x001f
            org.json.JSONObject r3 = r3.f3236b
            if (r3 == 0) goto L_0x001f
            java.lang.String r1 = "crash_module"
            java.lang.String r2 = "switcher"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            int r3 = com.apm.insight.a.a((org.json.JSONObject) r3, (int) r0, (java.lang.String[]) r1)
            r1 = 1
            if (r1 != r3) goto L_0x001f
            return r1
        L_0x001f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.d.e(java.lang.String):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r3 = r3.f3236b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean f(java.lang.String r3) {
        /*
            java.util.HashMap<java.lang.String, com.apm.insight.runtime.d> r0 = a
            java.lang.Object r3 = r0.get(r3)
            com.apm.insight.runtime.d r3 = (com.apm.insight.runtime.d) r3
            r0 = 0
            if (r3 == 0) goto L_0x001f
            org.json.JSONObject r3 = r3.f3236b
            if (r3 == 0) goto L_0x001f
            java.lang.String r1 = "crash_module"
            java.lang.String r2 = "switcher"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            int r3 = com.apm.insight.a.a((org.json.JSONObject) r3, (int) r0, (java.lang.String[]) r1)
            r1 = 1
            if (r1 != r3) goto L_0x001f
            return r1
        L_0x001f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.d.f(java.lang.String):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r3 = r3.f3236b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean g(java.lang.String r3) {
        /*
            java.util.HashMap<java.lang.String, com.apm.insight.runtime.d> r0 = a
            java.lang.Object r3 = r0.get(r3)
            com.apm.insight.runtime.d r3 = (com.apm.insight.runtime.d) r3
            r0 = 0
            if (r3 == 0) goto L_0x001f
            org.json.JSONObject r3 = r3.f3236b
            if (r3 == 0) goto L_0x001f
            java.lang.String r1 = "crash_module"
            java.lang.String r2 = "switcher"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            int r3 = com.apm.insight.a.a((org.json.JSONObject) r3, (int) r0, (java.lang.String[]) r1)
            r1 = 1
            if (r1 != r3) goto L_0x001f
            return r1
        L_0x001f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.d.g(java.lang.String):boolean");
    }

    public final boolean a() {
        if (this.f3236b == null) {
            return false;
        }
        return this.d;
    }

    public static boolean a(String str) {
        return a.get(str) != null;
    }

    public static void a(String str, JSONObject jSONObject) {
        d dVar = a.get(str);
        if (dVar != null) {
            dVar.a(jSONObject);
        } else {
            new d(jSONObject, str);
        }
    }
}
