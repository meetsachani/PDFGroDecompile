package com.bytedance.sdk.openadsdk.core.bTR;

import com.bytedance.sdk.component.bTR.Is.Is;
import com.bytedance.sdk.component.bTR.vDE.EM;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.utils.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class Eq {
    public static void Is(String str, long j) {
        JSONObject vDE = vDE(str, j);
        EM vDE2 = vDE.Is().vDE().vDE();
        vDE2.vDE(sp.EM("/api/ad/union/sdk/stats/"));
        vDE2.EM(vDE.toString());
        vDE2.Is(6);
        vDE2.Is("uploadFrequentEvent");
        vDE2.Is((Is) new Is() {
            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
            }

            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                iOException.getMessage();
                if (eq != null) {
                    feP.Is(eq.EM());
                }
            }
        });
    }

    private static JSONObject vDE(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("timestamp", j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
