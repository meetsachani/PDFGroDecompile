package com.bytedance.sdk.openadsdk.PLq.Is;

import android.view.ViewGroup;
import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.openadsdk.core.by;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.utils.jT;
import org.json.JSONObject;

public class sWS extends eV<JSONObject, JSONObject> {
    private feP EM;
    private vW Eq;
    /* access modifiers changed from: private */
    public rJU Is;
    private String vDE;

    public sWS(rJU rju, String str, vW vWVar, feP fep) {
        this.Is = rju;
        this.vDE = str;
        this.Eq = vWVar;
        this.EM = fep;
    }

    public static void Is(uQ uQVar, rJU rju, vW vWVar, feP fep) {
        uQVar.Is("closeWebview", (eV<?, ?>) new sWS(rju, "closeWebview", vWVar, fep));
        uQVar.Is("makeVisible", (eV<?, ?>) new sWS(rju, "makeVisible", vWVar, fep));
        uQVar.Is("getCurrentVisibleState", (eV<?, ?>) new sWS(rju, "getCurrentVisibleState", vWVar, fep));
    }

    public JSONObject Is(JSONObject jSONObject, com.bytedance.sdk.component.Is.rJU rju) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        String str = this.vDE;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1516905438:
                if (str.equals("getCurrentVisibleState")) {
                    c = 0;
                    break;
                }
                break;
            case -120664351:
                if (str.equals("closeWebview")) {
                    c = 1;
                    break;
                }
                break;
            case 1756338852:
                if (str.equals("makeVisible")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                feP fep = this.EM;
                if (fep != null) {
                    jSONObject2.put("visibleState", by.Is(this.Is, 20, fep.sYD(), false) ^ true ? 1 : 0);
                    break;
                }
                break;
            case 1:
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        if (sWS.this.Is != null) {
                            sWS.this.Is.setVisibility(8);
                            ViewGroup viewGroup = (ViewGroup) sWS.this.Is.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(sWS.this.Is);
                            }
                        }
                    }
                });
                jSONObject2.put("success", true);
                break;
            case 2:
                if (this.Is == null) {
                    jSONObject2.put("success", false);
                    break;
                } else {
                    jSONObject2.put("success", true);
                    jT.Is((Runnable) new Runnable() {
                        public void run() {
                            if (sWS.this.Is != null) {
                                sWS.this.Is.setVisibility(0);
                            }
                        }
                    });
                    break;
                }
        }
        return jSONObject2;
    }
}
