package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import org.json.JSONObject;

public class eAq extends eV<JSONObject, JSONObject> {
    private final vW Is;

    public eAq(vW vWVar) {
        this.Is = vWVar;
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("commonConvert", (eV<?, ?>) new eAq(vWVar));
    }

    public JSONObject Is(JSONObject jSONObject, rJU rju) throws Exception {
        this.Is.rJU(jSONObject);
        return null;
    }
}
