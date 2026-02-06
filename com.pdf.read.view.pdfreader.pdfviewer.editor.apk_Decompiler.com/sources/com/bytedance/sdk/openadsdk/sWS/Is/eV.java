package com.bytedance.sdk.openadsdk.sWS.Is;

import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import org.json.JSONObject;

public class eV {
    public static void Is(final String str, final String str2, final int i, final String str3) {
        Eq.Is(str, false, 10, (vDE) new vDE() {
            public Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str2);
                jSONObject.put("error_code", i);
                jSONObject.put("error_msg", str3);
                return EM.vDE().Is(str).vDE(jSONObject.toString());
            }
        });
    }
}
