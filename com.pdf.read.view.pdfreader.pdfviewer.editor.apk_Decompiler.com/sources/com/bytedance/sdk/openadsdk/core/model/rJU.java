package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.component.utils.ySz;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class rJU {
    private int EM;
    private List<Integer> Eq;
    private int Is;
    private int bTR;
    private List<String> eV;
    private int rJU;
    private int vDE;

    public int EM() {
        return this.vDE;
    }

    public int Eq() {
        return this.Is;
    }

    public void Is(int i) {
        this.rJU = i;
    }

    public JSONObject bTR() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interceptor_x", this.Is);
            jSONObject.put("interceptor_y", this.vDE);
            if (this.Eq != null) {
                JSONArray jSONArray = new JSONArray();
                for (Integer intValue : this.Eq) {
                    jSONArray.put(intValue.intValue());
                }
                jSONObject.put("interceptor_page", jSONArray);
            }
            jSONObject.put("interceptor_interval_time", this.EM);
            if (this.eV != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String put : this.eV) {
                    jSONArray2.put(put);
                }
                jSONObject.put("url_regular", jSONArray2);
            }
            jSONObject.put("is_act", this.rJU);
            jSONObject.put("boc_index", this.bTR);
        } catch (Throwable th) {
            ySz.Eq(th.getMessage(), new Object[0]);
        }
        return jSONObject;
    }

    public List<Integer> eV() {
        return this.Eq;
    }

    public int rJU() {
        return this.EM;
    }

    public void vDE(int i) {
        this.bTR = i;
    }

    public void EM(int i) {
        this.vDE = i;
    }

    public void Eq(int i) {
        this.Is = i;
    }

    public int Is() {
        int i = this.bTR;
        if (i >= 2) {
            return i;
        }
        return 0;
    }

    public void eV(int i) {
        this.EM = i;
    }

    public List<String> vDE() {
        return this.eV;
    }

    public void Is(List<String> list) {
        this.eV = list;
    }

    public void vDE(List<Integer> list) {
        this.Eq = list;
    }
}
