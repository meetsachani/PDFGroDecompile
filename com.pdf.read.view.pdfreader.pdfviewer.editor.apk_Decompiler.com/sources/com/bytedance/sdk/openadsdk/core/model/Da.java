package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class Da {
    private String Is = "";
    private List<String> vDE = new ArrayList();

    public Da(String str) {
        HashMap<String, Object> hashMap = TextUtils.isEmpty(str) ? new HashMap<>() : Is(str);
        try {
            this.Is = (String) hashMap.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) hashMap.get("auto_test_hosts"));
            this.vDE = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.vDE.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            ySz.Eq("AutoTestModel", e.getMessage());
        }
    }

    public String Is() {
        return this.Is;
    }

    public List<String> vDE() {
        return this.vDE;
    }

    private static final HashMap<String, Object> Is(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                hashMap.put(optJSONObject.optString("name"), optJSONObject.optString("value"));
            }
            return hashMap;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }
}
