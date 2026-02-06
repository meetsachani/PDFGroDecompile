package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import org.json.JSONObject;

public class vZ extends eV<JSONObject, JSONObject> {
    private vW Is;

    public vZ(vW vWVar) {
        this.Is = vWVar;
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("sendLogV3", (eV<?, ?>) new vZ(vWVar));
    }

    public JSONObject Is(JSONObject jSONObject, rJU rju) throws Exception {
        this.Is.PLq(jSONObject);
        return null;
    }
}
