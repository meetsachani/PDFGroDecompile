package com.bytedance.sdk.component.Is;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public final class sWS {
    private final Map<String, Object> Is = new ConcurrentHashMap();

    private sWS() {
    }

    public static sWS Is() {
        return new sWS();
    }

    public String vDE() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry next : this.Is.entrySet()) {
                jSONObject.put((String) next.getKey(), next.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public sWS Is(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.Is.put(str, obj);
        }
        return this;
    }
}
