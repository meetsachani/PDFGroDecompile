package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.nO.Is.vDE;
import org.json.JSONException;
import org.json.JSONObject;

public class HO {
    private int Bm;
    private int Da = 1;
    private int EM;
    private int Eq;
    private aW ID;
    private int Is;
    private boolean PLq;
    private String VH;
    private String YWK = "Next Ad";
    private JSONObject bTR;
    private JSONObject eAq;
    private int eV;
    private Is nO = new Is();
    private int rJU;
    private int sWS = 1;
    private String uQ = "Next ad in %1$ds";
    private int vDE = 10;
    private int vZ;

    public static HO Is(String str) {
        HO ho = new HO();
        if (str == null) {
            return ho;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            ho.Is = jSONObject.optInt("auto_switch");
            ho.vDE = jSONObject.optInt("playable_preload_count");
            ho.Eq = jSONObject.optInt("disable_on_interaction");
            ho.EM = jSONObject.optInt("ceiling_type");
            ho.eV = jSONObject.optInt("can_loop");
            ho.rJU = jSONObject.optInt("multi_skip_time", -1);
            ho.Da = jSONObject.optInt("load_more_strategy");
            ho.sWS = jSONObject.optInt("report_show_by_percent", 1);
            JSONObject optJSONObject = jSONObject.optJSONObject("gesture_tpl_info");
            ho.bTR = optJSONObject;
            if (optJSONObject != null) {
                aW Is2 = aW.Is(optJSONObject);
                ho.ID = Is2;
                if (Is2 != null && !TextUtils.isEmpty(Is2.Eq())) {
                    vDE.Is().Is(new com.bytedance.sdk.openadsdk.core.nO.Da.Is().Is(ho.ID.Is()).vDE(ho.ID.vDE()).Eq(ho.ID.Eq()).EM(ho.ID.EM()), "guide");
                }
                int optInt = ho.bTR.optInt("delay_show_time", 5);
                ho.vZ = optInt;
                if (optInt < 0) {
                    ho.vZ = 5;
                }
                int optInt2 = ho.bTR.optInt("dismiss_after_idle_time", 3);
                ho.Bm = optInt2;
                if (optInt2 <= 0) {
                    ho.Bm = 3;
                }
            }
            ho.VH = jSONObject.optString("agg_endcard_url");
            ho.PLq = jSONObject.optBoolean("has_more");
            ho.eAq = jSONObject.optJSONObject("session_params");
            ho.nO = Is.Is(jSONObject.optJSONObject("layout_config"));
        } catch (JSONException unused) {
        }
        return ho;
    }

    public boolean Bm() {
        return this.Eq == 1;
    }

    public int Da() {
        return this.Da;
    }

    public int EM() {
        return this.vZ;
    }

    public JSONObject Eq() {
        aW aWVar = this.ID;
        if (aWVar == null) {
            return null;
        }
        return aWVar.eV();
    }

    public boolean PLq() {
        return this.EM == 1;
    }

    public int VH() {
        return this.rJU;
    }

    public int YWK() {
        return this.vDE;
    }

    public String bTR() {
        return this.VH;
    }

    public JSONObject eAq() {
        return this.eAq;
    }

    public int eV() {
        return this.Bm;
    }

    public boolean nO() {
        return this.eV == 1;
    }

    public Is rJU() {
        return this.nO;
    }

    public boolean sWS() {
        return this.Is == 1;
    }

    public JSONObject uQ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("auto_switch", this.Is);
            jSONObject.put("playable_preload_count", this.vDE);
            jSONObject.put("disable_on_interaction", this.Eq);
            jSONObject.put("ceiling_type", this.EM);
            jSONObject.put("can_loop", this.eV);
            jSONObject.put("multi_skip_time", this.rJU);
            jSONObject.put("load_more_strategy", this.Da);
            jSONObject.put("report_show_by_percent", this.sWS);
            jSONObject.put("gesture_tpl_info", this.bTR);
            jSONObject.put("agg_endcard_url", this.VH);
            jSONObject.put("layoutConfig", this.nO.rJU());
            jSONObject.put("has_more", this.PLq);
            jSONObject.put("session_params", this.eAq);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public JSONObject vDE() {
        aW aWVar = this.ID;
        if (aWVar == null) {
            return null;
        }
        try {
            String EM2 = aWVar.EM();
            if (!TextUtils.isEmpty(EM2)) {
                return new JSONObject(EM2);
            }
            String Is2 = vDE.Is().Is("guide", this.ID.Is(), this.ID.vDE());
            if (TextUtils.isEmpty(Is2)) {
                return null;
            }
            return new JSONObject(Is2);
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean vZ() {
        return this.PLq;
    }

    public static class Is {
        private int EM;
        private int Eq;
        private int Is;
        private int eV;
        private int vDE;

        public static Is Is(JSONObject jSONObject) {
            Is is = new Is();
            if (jSONObject == null) {
                return is;
            }
            is.Is = Math.max(0, jSONObject.optInt("padding_left", 0));
            is.vDE = Math.max(0, jSONObject.optInt("padding_right", 0));
            is.Eq = Math.max(0, jSONObject.optInt("padding_top", 0));
            is.EM = Math.max(0, jSONObject.optInt("padding_bottom", 0));
            is.eV = Math.max(0, jSONObject.optInt("card_spacing", 0));
            return is;
        }

        public int EM() {
            return this.vDE;
        }

        public int Eq() {
            return this.Is;
        }

        public int eV() {
            return this.eV;
        }

        public JSONObject rJU() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("padding_left", this.Is);
                jSONObject.put("padding_right", this.vDE);
                jSONObject.put("padding_top", this.Eq);
                jSONObject.put("padding_bottom", this.EM);
                jSONObject.put("card_spacing", this.eV);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public int vDE() {
            return this.Eq;
        }

        public int Is() {
            return this.EM;
        }
    }

    public boolean Is() {
        return this.sWS == 1;
    }
}
