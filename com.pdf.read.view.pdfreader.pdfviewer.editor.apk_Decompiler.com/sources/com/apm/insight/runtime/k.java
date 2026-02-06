package com.apm.insight.runtime;

import android.text.TextUtils;
import com.apm.insight.a;
import com.apm.insight.c;
import com.apm.insight.e;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.ironsource.d9;
import java.io.File;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class k {
    private static JSONObject a = new JSONObject();

    public static void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                String a2 = a.a(jSONObject);
                File file = new File(j.j(e.g()), "apminsight/configCrash/configNative");
                if (a2 != null) {
                    JSONObject jSONObject2 = new JSONObject(a2);
                    a = jSONObject2;
                    f.a(file, b(jSONObject2));
                    return;
                }
                a = new JSONObject();
            } catch (JSONException unused) {
            } catch (Throwable th) {
                c.a();
                j.a(th, "NPTH_CATCH");
            }
        }
    }

    private static JSONObject b(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        e eVar = new e();
        JSONObject jSONObject2 = new JSONObject();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!"configType".equals(next)) {
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject == null) {
                    c.a();
                    j.a(new IllegalArgumentException("err config with key: ".concat(String.valueOf(next))), "NPTH_CATCH");
                } else if (a(optJSONObject.optJSONArray("disable"), eVar)) {
                    a.a((Object) "match diable ".concat(String.valueOf(next)));
                } else {
                    JSONArray b2 = b(optJSONObject.optJSONArray(com.ironsource.mediationsdk.metadata.a.j), eVar);
                    if (a.a(b2)) {
                        a.a((Object) "not match ".concat(String.valueOf(next)));
                    } else {
                        try {
                            jSONObject2.put(next, new JSONObject().put(com.ironsource.mediationsdk.metadata.a.j, b2));
                        } catch (JSONException unused) {
                        }
                    }
                }
            }
        }
        return jSONObject2;
    }

    public static boolean a(String str, e eVar) {
        JSONObject optJSONObject;
        JSONObject jSONObject = a;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject(str)) == null || a(optJSONObject.optJSONArray("disable"), eVar)) {
            return false;
        }
        return a(optJSONObject.optJSONArray(com.ironsource.mediationsdk.metadata.a.j), eVar);
    }

    private static boolean a(JSONArray jSONArray, e eVar) {
        if (a.a(jSONArray)) {
            return false;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                c.a();
                j.a(new IllegalArgumentException("err config: ".concat(String.valueOf(jSONArray))), "NPTH_CATCH");
            } else if (a(optJSONObject, eVar)) {
                return true;
            }
        }
        return false;
    }

    private static JSONArray b(JSONArray jSONArray, e eVar) {
        JSONArray jSONArray2 = new JSONArray();
        if (a.a(jSONArray)) {
            return jSONArray2;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                c.a();
                j.a(new IllegalArgumentException("err config: ".concat(String.valueOf(jSONArray))), "NPTH_CATCH");
            } else if (a(optJSONObject, eVar)) {
                jSONArray2.put(optJSONObject);
            }
        }
        return jSONArray2;
    }

    private static boolean a(JSONObject jSONObject, e eVar) {
        Iterator<String> keys = jSONObject.keys();
        boolean z = false;
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                if (next.startsWith("header_")) {
                    if (!a(jSONObject.optJSONObject(next), eVar.b(next.substring(7)))) {
                        a.a((Object) "not match ".concat(next));
                        return false;
                    }
                } else if (!next.startsWith("java_")) {
                    a.a((Object) "no rules match ".concat(next));
                } else if (!a(jSONObject.optJSONObject(next), eVar.a(next.substring(5)))) {
                    a.a((Object) "not match ".concat(next));
                    return false;
                }
                z = true;
            }
        }
        return z;
    }

    private static boolean a(JSONObject jSONObject, Object obj) {
        JSONArray optJSONArray = jSONObject.optJSONArray("values");
        if (optJSONArray.length() == 0) {
            return false;
        }
        String optString = jSONObject.optString("op");
        String valueOf = String.valueOf(obj);
        if (optString.equals(d9.i.f4696b)) {
            return valueOf.equals(String.valueOf(optJSONArray.opt(0)));
        }
        if (optString.equals("in")) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                if (String.valueOf(optJSONArray.opt(i)).equals(valueOf)) {
                    return true;
                }
            }
        }
        return false;
    }
}
