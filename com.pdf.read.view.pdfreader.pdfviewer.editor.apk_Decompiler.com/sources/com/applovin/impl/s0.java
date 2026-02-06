package com.applovin.impl;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class s0 {
    private final JSONObject a;

    public enum a {
        NEUTRAL,
        POSITIVE,
        NEGATIVE
    }

    private s0(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public static s0 a(JSONObject jSONObject, k kVar) {
        String string = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, "title", (JSONObject) null), "key", (String) null);
        if ("TOS".equalsIgnoreCase(string) && kVar.y().h() == null) {
            return null;
        }
        if (!"PP".equalsIgnoreCase(string) || kVar.y().f() != null) {
            return new s0(jSONObject);
        }
        return null;
    }

    public String b() {
        return JsonUtils.getString(this.a, NotificationCompat.CATEGORY_EVENT, (String) null);
    }

    public a c() {
        String string = JsonUtils.getString(this.a, "style", (String) null);
        return "default".equalsIgnoreCase(string) ? a.POSITIVE : ("destructive".equalsIgnoreCase(string) || "cancel".equalsIgnoreCase(string)) ? a.NEGATIVE : a.NEUTRAL;
    }

    public String d() {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.a, "title", (JSONObject) null);
        return k.a(JsonUtils.getString(jSONObject, "key", ""), JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "replacements", (JSONArray) null), (List) null));
    }

    public String toString() {
        return "ConsentFlowStateAlertAction{title=" + d() + ", destinationStateId=" + a() + ", event=" + b() + "}";
    }

    public int a() {
        return JsonUtils.getInt(this.a, "destination_state_id", -1);
    }
}
