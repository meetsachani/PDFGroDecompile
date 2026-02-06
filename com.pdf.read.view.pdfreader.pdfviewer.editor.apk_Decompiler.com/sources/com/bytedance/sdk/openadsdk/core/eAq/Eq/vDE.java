package com.bytedance.sdk.openadsdk.core.eAq.Eq;

import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    public static void Is(feP fep) {
        if (SSI.vDE(fep)) {
            Eq.vDE(fep, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void Is(feP fep, long j, long j2) {
        if (fep == null) {
            return;
        }
        if (SSI.Eq(fep) || SSI.vDE(fep)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("loadzip_success_time", j);
                jSONObject.put("unzip_success_time", j2);
            } catch (JSONException e) {
                ySz.Is("PlayableEvent", "onSuccess json error", e);
            }
            Eq.vDE(fep, "playable_preload", "preload_success", jSONObject);
        }
    }

    public static void Is(feP fep, int i, String str) {
        if (fep == null) {
            return;
        }
        if (SSI.Eq(fep) || SSI.vDE(fep)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", i);
                jSONObject.put("error_reason", str);
            } catch (JSONException e) {
                ySz.Is("PlayableEvent", "onFail json error", e);
            }
            Eq.vDE(fep, "playable_preload", "preload_fail", jSONObject);
        }
    }
}
