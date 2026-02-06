package com.bytedance.sdk.openadsdk.PLq.Is;

import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vW;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

public class rJU extends eV<JSONObject, JSONObject> {
    private final WeakReference<vW> Is;

    public rJU(vW vWVar) {
        this.Is = new WeakReference<>(vWVar);
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("interactiveFinish", (eV<?, ?>) new rJU(vWVar));
    }

    public JSONObject Is(JSONObject jSONObject, com.bytedance.sdk.component.Is.rJU rju) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<vW> weakReference = this.Is;
        if (!(weakReference == null || weakReference.get() == null)) {
            vW vWVar = this.Is.get();
            feP EM = vWVar.EM();
            boolean z = true;
            try {
                int i = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z = false;
                }
                int optInt = jSONObject.optInt("reduce_duration", -1);
                int ioX = EM != null ? EM.ioX() : 0;
                if (optInt >= 0 && ioX >= 0) {
                    optInt = Math.min(optInt, ioX);
                } else if (optInt < 0) {
                    optInt = ioX >= 0 ? ioX : 0;
                }
                if (z) {
                    vWVar.Eq(optInt);
                } else {
                    i = -1;
                }
                jSONObject2.put("code", i);
                jSONObject2.put("reduce_duration", optInt);
            } catch (JSONException e) {
                ySz.Eq("InteractiveFinishMethod", e.getMessage());
            }
        }
        return jSONObject2;
    }
}
