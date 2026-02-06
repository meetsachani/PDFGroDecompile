package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

public class Eq {
    public ArrayList<Integer> EM;
    public int Eq = 1;
    public String Is;
    public AdSlot eV;
    public int vDE;

    public AdSlot EM() {
        return this.eV;
    }

    public int Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public ArrayList<Integer> eV() {
        return this.EM;
    }

    public int vDE() {
        return this.vDE;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(int i) {
        this.Eq = i;
    }

    public void Is(int i) {
        this.vDE = i;
    }

    public void Is(AdSlot adSlot) {
        this.eV = adSlot;
    }

    public void Is(ArrayList<Integer> arrayList) {
        this.EM = arrayList;
    }

    public static void Is(Eq eq) {
        int vDE2;
        if (eq != null && eq.EM() != null && (vDE2 = eq.vDE()) < 0 && vDE2 != -8) {
            com.bytedance.sdk.openadsdk.sWS.Eq.Is();
            com.bytedance.sdk.openadsdk.sWS.Eq.Is("rd_client_custom_error", false, (vDE) new vDE(eq) {
                final /* synthetic */ Eq Is;

                {
                    this.Is = r1;
                }

                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(Constants.MessagePayloadKeys.FROM, this.Is.Eq());
                    jSONObject.put("err_code", this.Is.vDE());
                    jSONObject.put("server_res_str", this.Is.Is());
                    if (this.Is.eV() != null && this.Is.eV().size() > 0) {
                        jSONObject.put("mate_unavailable_code_list", new JSONArray(this.Is.eV()).toString());
                    }
                    return EM.vDE().Is("rd_client_custom_error").Is(this.Is.EM().getDurationSlotType()).vDE(jSONObject.toString());
                }
            });
        }
    }
}
