package com.bytedance.adsdk.Is;

import android.text.TextUtils;
import com.bytedance.adsdk.Is.vDE.Is;
import org.json.JSONException;
import org.json.JSONObject;

public class rJU implements Da {
    /* renamed from: vDE */
    public String Is(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length < 2) {
            return null;
        }
        String valueOf = String.valueOf(objArr[0]);
        if (TextUtils.isEmpty(valueOf)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(valueOf);
            String valueOf2 = String.valueOf(objArr[1]);
            if (TextUtils.isEmpty(valueOf2)) {
                return null;
            }
            Object Is = Is.Is(valueOf2).Is(jSONObject2);
            if (!TextUtils.isEmpty(String.valueOf(Is))) {
                return String.valueOf(Is);
            }
            if (objArr.length >= 3) {
                return String.valueOf(objArr[2]);
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }
}
