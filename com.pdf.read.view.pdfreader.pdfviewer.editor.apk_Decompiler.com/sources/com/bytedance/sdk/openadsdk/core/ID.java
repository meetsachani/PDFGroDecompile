package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.bytedance.sdk.openadsdk.sWS.Is.vDE;
import com.bytedance.sdk.openadsdk.utils.HO;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class ID {
    public static void Is(Context context, boolean z, JSONObject jSONObject, feP fep, String str, int i, WebView webView, eV eVVar) {
        Context context2 = context;
        JSONObject jSONObject2 = jSONObject;
        feP fep2 = fep;
        String str2 = str;
        WebView webView2 = webView;
        int optInt = jSONObject2.optInt("landingStyle");
        String optString = jSONObject2.optString("url");
        String optString2 = jSONObject2.optString("fallback_url");
        String optString3 = jSONObject2.optString("title", "");
        boolean z2 = false;
        boolean z3 = jSONObject2.optInt("only_loading", 0) == 1;
        try {
            jSONObject2.put("is_activity", z);
        } catch (JSONException unused) {
        }
        Eq.Is(fep2, str2, 1, jSONObject2);
        if (!TextUtils.isEmpty(optString)) {
            if (optInt == 0) {
                if (webView2 != null) {
                    webView2.loadUrl(optString);
                    Eq.Is(fep2, str2, 2, (JSONObject) null);
                } else {
                    Eq.Is(fep2, str2, -1, (JSONObject) null);
                }
            } else if (optInt == 1 || optInt == 8) {
                vDE vde = new vDE();
                vde.Is(vDE.Is.vDE);
                vde.Is(fep2);
                vde.vDE(str2);
                vde.Is(-1);
                vde.Is(false);
                vde.vDE(fep.tm());
                Eq.Is(vde);
                HO.Is(context, optString, fep2, vDE.Is.vDE);
            } else if (optInt != 2) {
                if (optInt == 3) {
                    Dv dv = new Dv(fep2);
                    dv.Is(optString3);
                    dv.Is(z3);
                    Tf.Is(context, optString, fep, i, str, false, dv);
                }
                if (eVVar != null && z2) {
                    eVVar.Is();
                    return;
                }
            } else if (!HO.vDE(context, optString, fep2, str2)) {
                com.bytedance.sdk.openadsdk.sWS.Is.vDE vde2 = new com.bytedance.sdk.openadsdk.sWS.Is.vDE();
                vde2.Is(vDE.Is.vDE);
                vde2.Is(fep2);
                vde2.vDE(str2);
                vde2.Is(-1);
                vde2.Is(false);
                vde2.vDE(fep.tm());
                Eq.Is(vde2);
                HashMap hashMap = new HashMap();
                hashMap.put("deeplink_url", optString);
                hashMap.put("fallback_url", optString2);
                hashMap.put("jsb_deeplink", 1);
                Eq.Is(fep2, str2, "open_fallback_url", (Map<String, Object>) hashMap);
                HO.Is(context, optString2, fep2, vDE.Is.vDE);
            }
            z2 = true;
            if (eVVar != null) {
            }
        }
    }
}
