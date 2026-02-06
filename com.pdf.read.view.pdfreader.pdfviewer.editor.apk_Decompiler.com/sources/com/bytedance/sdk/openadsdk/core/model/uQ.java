package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class uQ {
    public static int Is = 1;
    public static int vDE = 2;
    private int Da = 0;
    private int EM = 30;
    private int Eq = 5;
    private int VH = 0;
    private int bTR = Is;
    private int eV = 70;
    private int nO = 3;
    private int rJU = 1;

    public int Da() {
        return this.bTR;
    }

    public int EM() {
        return this.Eq;
    }

    public int Eq() {
        return this.Da;
    }

    public int Is() {
        return this.nO;
    }

    public int bTR() {
        return this.rJU;
    }

    public int eV() {
        return this.EM;
    }

    public int rJU() {
        return this.eV;
    }

    public int vDE() {
        return this.VH;
    }

    public void Da(int i) {
        this.bTR = i;
    }

    public void EM(int i) {
        this.Eq = i;
    }

    public void Eq(int i) {
        this.Da = i;
    }

    public void Is(int i) {
        this.nO = i;
    }

    public void bTR(int i) {
        this.rJU = i;
    }

    public void eV(int i) {
        this.EM = i;
    }

    public void rJU(int i) {
        this.eV = i;
    }

    public void vDE(int i) {
        this.VH = i;
    }

    public boolean Is(boolean z) {
        if (z) {
            int i = this.Da;
            return i == 1 || i == 3;
        }
        int i2 = this.Da;
        return i2 == 3 || i2 == 2;
    }

    public JSONObject Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("ceiling_time", this.Eq);
            jSONObject.put("ceiling_ratio", this.EM);
            jSONObject.put("expand_ratio", this.eV);
            jSONObject.put("back_type", this.rJU);
            jSONObject.put("boc_return_type", this.bTR);
            jSONObject.put("pre_render_status", this.Da);
            jSONObject.put("pre_render_use_gecko", this.VH);
            jSONObject.put("pre_render_add_type", this.nO);
        } catch (Throwable th) {
            ySz.Eq("InteractionParams", th.getMessage());
        }
        return jSONObject;
    }
}
