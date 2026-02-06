package com.bytedance.sdk.openadsdk.core.Da;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.Da;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import org.json.JSONObject;

public class PLq {
    public static void Is(String str, int i, String str2, String str3, String str4, feP fep) {
        if (TextUtils.isEmpty(str2)) {
            str2 = Da.Is(i);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            feP.Is RP = fep.RP();
            if (RP != null) {
                jSONObject.put("tpl_id", RP.rJU());
                if ("Web".equals(str)) {
                    if (RP.Bm()) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (fep.YOp() != null) {
                jSONObject.put("tpl_id", fep.YOp().Is());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", "v3");
                }
            }
        } catch (Exception unused) {
        }
        Eq.Is().Is(EM.vDE().Is(Is(str3)).Eq(str4).eV(fep != null ? fep.EX() : "").vDE(i).vDE(jSONObject.toString()).rJU(str2));
    }

    private static int Is(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c = 3;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 7;
            case 2:
                return 3;
            case 3:
                return 8;
            case 4:
                return 2;
            default:
                return 5;
        }
    }
}
