package com.bytedance.adsdk.Is;

import org.json.JSONObject;

public class bTR implements Da {
    /* renamed from: vDE */
    public Boolean Is(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return Boolean.FALSE;
        }
        try {
            Double.parseDouble(String.valueOf(objArr[0]));
            return Boolean.TRUE;
        } catch (NumberFormatException unused) {
            return Boolean.FALSE;
        }
    }
}
