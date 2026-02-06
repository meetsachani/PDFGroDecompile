package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

public class ySz {
    private int Da = 5000;
    private int EM = 0;
    private int Eq = 1;
    private String Is = "horizontal";
    private int VH = 500;
    private int bTR = 0;
    private int eV = 0;
    private int nO = 0;
    private int rJU = 0;
    private int vDE = 1;

    public int Da() {
        return this.Da;
    }

    public int EM() {
        return this.EM;
    }

    public int Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public JSONObject PLq() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("direction", this.Is);
            jSONObject.put("auto_loop", this.vDE);
            jSONObject.put("allow_manual_loop", this.Eq);
            jSONObject.put("unlimited_loop", this.EM);
            jSONObject.put("left_margin", this.eV);
            jSONObject.put("right_margin", this.rJU);
            jSONObject.put("ad_margin", this.bTR);
            jSONObject.put("loop_interval_time", this.Da);
            jSONObject.put("flip_speed", this.VH);
            jSONObject.put("stop_auto_loop", this.nO);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public int VH() {
        return this.VH;
    }

    public int bTR() {
        return this.bTR;
    }

    public int eV() {
        return this.eV;
    }

    public int nO() {
        return this.nO;
    }

    public int rJU() {
        return this.rJU;
    }

    public int vDE() {
        return this.vDE;
    }

    public static ySz Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new ySz();
        }
        ySz ysz = new ySz();
        ysz.Is = jSONObject.optString("direction", "horizontal");
        ysz.vDE = jSONObject.optInt("auto_loop", 1);
        ysz.Eq = jSONObject.optInt("allow_manual_loop", 1);
        ysz.EM = jSONObject.optInt("unlimited_loop", 0);
        ysz.eV = jSONObject.optInt("left_margin", 0);
        ysz.rJU = jSONObject.optInt("right_margin", 0);
        ysz.bTR = jSONObject.optInt("ad_margin", 0);
        ysz.Da = jSONObject.optInt("loop_interval_time", 5000);
        ysz.VH = jSONObject.optInt("flip_speed", 500);
        ysz.nO = jSONObject.optInt("stop_auto_loop", 0);
        return ysz;
    }
}
