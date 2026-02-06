package com.bytedance.adsdk.Is.vDE.vDE.Is;

import android.text.TextUtils;
import com.bytedance.adsdk.Is.vDE.EM.eV;
import com.bytedance.adsdk.Is.vDE.EM.rJU;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.ironsource.d9;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class HO implements Is {
    private final String Is;

    public HO(String str) {
        this.Is = str;
    }

    public Object Is(Map<String, JSONObject> map) {
        Object Is2;
        if (map == null || map.size() <= 0 || (Is2 = Is(this.Is, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return Is2;
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("VariableNode [literals="), this.Is, d9.i.e);
    }

    public String vDE() {
        return this.Is;
    }

    public eV Is() {
        return rJU.VARIABLE;
    }

    public Object Is(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Is(str.split("\\."), 0, jSONObject);
    }

    private Object Is(String[] strArr, int i, JSONObject jSONObject) {
        Object obj;
        if (strArr != null && strArr.length > 0 && i < strArr.length && jSONObject != null) {
            String str = strArr[i];
            int indexOf = str.indexOf(d9.i.d);
            int indexOf2 = str.indexOf(d9.i.e);
            if (indexOf < 0 || indexOf2 < 0 || indexOf > indexOf2) {
                obj = jSONObject.opt(str);
            } else {
                String substring = str.substring(0, indexOf);
                try {
                    int parseInt = Integer.parseInt(str.substring(indexOf + 1, indexOf2));
                    Object opt = jSONObject.opt(substring);
                    obj = opt instanceof JSONArray ? ((JSONArray) opt).opt(parseInt) : null;
                } catch (NumberFormatException unused) {
                    return null;
                }
            }
            if (i == strArr.length - 1) {
                return obj;
            }
            if (obj instanceof String) {
                try {
                    return Is(strArr, i + 1, new JSONObject((String) obj));
                } catch (JSONException unused2) {
                    return obj;
                }
            } else if (obj instanceof JSONObject) {
                return Is(strArr, i + 1, (JSONObject) obj);
            }
        }
        return null;
    }
}
