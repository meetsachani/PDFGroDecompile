package com.bytedance.adsdk.Is;

import android.net.Uri;
import android.text.TextUtils;
import org.json.JSONObject;

public class vDE implements Da {
    public Object Is(JSONObject jSONObject, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        String valueOf = String.valueOf(objArr[0]);
        if (TextUtils.isEmpty(valueOf)) {
            return null;
        }
        return Uri.decode(valueOf);
    }
}
