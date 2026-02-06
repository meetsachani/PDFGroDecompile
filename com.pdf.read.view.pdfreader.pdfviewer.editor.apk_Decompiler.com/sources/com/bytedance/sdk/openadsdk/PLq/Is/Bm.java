package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import org.json.JSONObject;

public class Bm extends eV<JSONObject, JSONObject> {
    vW Is;

    public Bm(vW vWVar) {
        this.Is = vWVar;
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("stayDynamic", (eV<?, ?>) new Bm(vWVar));
    }

    public JSONObject Is(JSONObject jSONObject, rJU rju) throws Exception {
        this.Is.sWS();
        return null;
    }
}
