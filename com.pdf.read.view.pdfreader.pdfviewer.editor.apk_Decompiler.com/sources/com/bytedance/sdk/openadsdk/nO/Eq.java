package com.bytedance.sdk.openadsdk.nO;

import android.content.Context;
import org.json.JSONObject;

public interface Eq {
    void Is();

    void Is(Context context, JSONObject jSONObject, String str);

    void Is(Context context, JSONObject jSONObject, String str, int i, boolean z);

    void Is(JSONObject jSONObject);
}
