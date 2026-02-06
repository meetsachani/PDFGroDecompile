package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import org.json.JSONObject;

public class Da extends eV<JSONObject, JSONObject> {
    private final vW Is;
    private final String vDE;

    public Da(vW vWVar, String str) {
        this.Is = vWVar;
        this.vDE = str;
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("endcardDynamicCreatives", (eV<?, ?>) new Da(vWVar, "endcardDynamicCreatives"));
        uQVar.Is("multiOpenCovert", (eV<?, ?>) new Da(vWVar, "multiOpenCovert"));
        uQVar.Is("skipToNextAd", (eV<?, ?>) new Da(vWVar, "skipToNextAd"));
        uQVar.Is("speedVideoOrTimer", (eV<?, ?>) new Da(vWVar, "speedVideoOrTimer"));
        uQVar.Is("openPlayable", (eV<?, ?>) new Da(vWVar, "openPlayable"));
    }

    public JSONObject Is(JSONObject jSONObject, rJU rju) throws Exception {
        if ("endcardDynamicCreatives".equals(this.vDE)) {
            return this.Is.VH(jSONObject);
        }
        if ("multiOpenCovert".equals(this.vDE)) {
            this.Is.nO(jSONObject);
            return null;
        } else if ("skipToNextAd".equals(this.vDE)) {
            this.Is.Is(jSONObject, this.vDE);
            return null;
        } else if ("speedVideoOrTimer".equals(this.vDE)) {
            return this.Is.Da(jSONObject);
        } else {
            if ("openPlayable".equals(this.vDE)) {
                return this.Is.bTR(jSONObject);
            }
            return null;
        }
    }
}
