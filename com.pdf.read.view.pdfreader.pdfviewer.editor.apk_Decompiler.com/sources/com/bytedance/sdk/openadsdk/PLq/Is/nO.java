package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.component.VH.rJU;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class nO extends eV<JSONObject, JSONObject> {
    private WeakReference<rJU> Is;

    public nO(rJU rju) {
        this.Is = new WeakReference<>(rju);
    }

    public static void Is(uQ uQVar, rJU rju) {
        uQVar.Is("preventTouchEvent", (eV<?, ?>) new nO(rju));
    }

    public JSONObject Is(JSONObject jSONObject, com.bytedance.sdk.component.Is.rJU rju) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean optBoolean = jSONObject.optBoolean("isPrevent", false);
            rJU rju2 = this.Is.get();
            if (rju2 != null) {
                rju2.setIsPreventTouchEvent(optBoolean);
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
