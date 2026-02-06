package com.bytedance.adsdk.Is;

import android.text.TextUtils;
import org.json.JSONObject;

public class eV implements Da {
    public Object Is(JSONObject jSONObject, Object[] objArr) {
        if (objArr != null && objArr.length > 0) {
            for (Object valueOf : objArr) {
                String valueOf2 = String.valueOf(valueOf);
                if (!TextUtils.isEmpty(valueOf2) && !TextUtils.equals(valueOf2, "null")) {
                    return valueOf2;
                }
            }
        }
        return null;
    }
}
