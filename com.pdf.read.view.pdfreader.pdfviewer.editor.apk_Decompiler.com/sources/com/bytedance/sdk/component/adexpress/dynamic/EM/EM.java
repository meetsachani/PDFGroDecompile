package com.bytedance.sdk.component.adexpress.dynamic.EM;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EM {
    public String EM;
    public String Eq;
    public List<Is> Is;
    public String vDE;

    public static class Is {
        public int Is;
        public JSONObject vDE;
    }

    public static EM Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        EM em = new EM();
        String optString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(optString);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    Is is = new Is();
                    is.Is = optJSONObject.optInt("id");
                    is.vDE = new JSONObject(optJSONObject.optString("componentLayout"));
                    arrayList.add(is);
                }
            }
        } catch (JSONException unused) {
        }
        em.Is = arrayList;
        em.vDE = jSONObject.optString("diff_data");
        em.Eq = jSONObject.optString("style_diff");
        em.EM = jSONObject.optString("tag_diff");
        return em;
    }
}
