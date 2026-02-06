package com.bytedance.adsdk.Is;

import org.json.JSONArray;
import org.json.JSONObject;

public class VH implements Da {
    public Object Is(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        JSONArray jSONArray = objArr[0];
        Integer num = objArr[1];
        if (!(jSONArray instanceof JSONArray) || !(num instanceof Integer)) {
            return null;
        }
        JSONArray jSONArray2 = jSONArray;
        if (jSONArray2.length() > 0) {
            return jSONArray2.opt(num.intValue() % jSONArray2.length());
        }
        return null;
    }
}
