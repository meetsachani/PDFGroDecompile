package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.Da.Is.vDE;
import org.json.JSONObject;

public class eV extends com.bytedance.sdk.component.Is.eV<JSONObject, JSONObject> {
    private JSONObject Is;

    public eV(JSONObject jSONObject) {
        this.Is = jSONObject;
    }

    public static void Is(uQ uQVar, JSONObject jSONObject) {
        uQVar.Is("getData", (com.bytedance.sdk.component.Is.eV<?, ?>) new eV(jSONObject));
    }

    public JSONObject Is(JSONObject jSONObject, rJU rju) throws Exception {
        return vDE.Is(this.Is, jSONObject);
    }
}
