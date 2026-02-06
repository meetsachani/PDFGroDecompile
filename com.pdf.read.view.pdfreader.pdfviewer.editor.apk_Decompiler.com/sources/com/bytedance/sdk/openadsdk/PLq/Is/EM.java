package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import org.json.JSONObject;

public class EM extends eV<JSONObject, JSONObject> {
    private final vW Is;

    public EM(vW vWVar) {
        this.Is = vWVar;
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("expressAdViewStartZoom", (eV<?, ?>) new EM(vWVar));
    }

    public JSONObject Is(JSONObject jSONObject, rJU rju) throws Exception {
        this.Is.EM(jSONObject);
        return null;
    }
}
