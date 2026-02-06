package com.bytedance.sdk.component.adexpress.dynamic.eV;

import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.vDE;
import java.util.Iterator;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class VH {
    public static void Is(String str, JSONObject jSONObject) {
        JSONObject LD = vDE.LD(str);
        if (LD != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            JSONObject optJSONObject = LD.optJSONObject("values");
            if (optJSONObject != null) {
                Is(optJSONObject, jSONObject);
            }
        }
    }

    public static String vDE(String str, String str2) {
        if (!EM.vDE()) {
            return Is.Is(str);
        }
        if (str.indexOf(46) < 0) {
            str = str.concat(".png");
        }
        return C0810OooO0o.OooO0oo(str2, "static/images/", str);
    }

    public static JSONObject Is(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject LD = vDE.LD(str);
        if (LD == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return Is(jSONObject2, LD.optJSONObject("themeValues"), jSONObject);
    }

    private static void Is(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!jSONObject2.has(next)) {
                    try {
                        jSONObject2.put(next, jSONObject.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
    }

    public static JSONObject Is(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public static String Is(String str) {
        JSONObject optJSONObject;
        JSONObject LD = vDE.LD(str);
        if (LD == null || (optJSONObject = LD.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString("data");
    }

    public static String Is(String str, String str2) {
        JSONObject optJSONObject;
        JSONObject LD = vDE.LD(str);
        if (LD == null || (optJSONObject = LD.optJSONObject("values")) == null) {
            return null;
        }
        return optJSONObject.optString(str2);
    }

    public static JSONObject Is(JSONArray jSONArray) {
        JSONObject optJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (optJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return optJSONObject.optJSONObject("values");
    }
}
