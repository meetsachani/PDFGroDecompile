package com.bytedance.sdk.openadsdk.core.model;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import java.util.Iterator;
import org.json.JSONObject;

public class DaZ {
    private int Da;
    private int EM;
    private int Eq;
    private String Is;
    private int PLq;
    private String VH;
    private String bTR;
    private String eV;
    private String nO;
    private String rJU;
    private String vDE;

    public boolean Da() {
        return this.PLq == 1;
    }

    public String EM() {
        return this.eV;
    }

    public String Eq() {
        return this.VH;
    }

    public String Is() {
        return this.bTR;
    }

    public String VH() {
        return this.Eq == 2 ? this.vDE : this.Is;
    }

    public void bTR(String str) {
        this.vDE = str;
    }

    public String eV() {
        return this.rJU;
    }

    public JSONObject nO() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.Is)) {
                jSONObject.put("market_dpl", this.Is);
            }
            if (!TextUtils.isEmpty(this.vDE)) {
                jSONObject.put("market_dpl_auto", this.vDE);
            }
            if (!TextUtils.isEmpty(this.eV)) {
                jSONObject.put("market_pkg", this.eV);
            }
            if (!TextUtils.isEmpty(this.bTR)) {
                jSONObject.put("app_pkg", this.bTR);
            }
            if (!TextUtils.isEmpty(this.rJU)) {
                jSONObject.put("regex", this.rJU);
            }
            jSONObject.put("exec_type", this.Eq);
            jSONObject.put("oem_vendor_type", this.EM);
            jSONObject.put("overlay", this.Da);
            jSONObject.put("gp_card", this.PLq);
            if (!TextUtils.isEmpty(this.VH)) {
                jSONObject.put("caller_id", this.VH);
            }
            if (!TextUtils.isEmpty(this.nO)) {
                jSONObject.put("ext_map", this.nO);
            }
            return jSONObject;
        } catch (Throwable th) {
            ySz.Eq("OemModel", th.getMessage());
            return null;
        }
    }

    public void rJU(String str) {
        this.Is = str;
    }

    public int vDE() {
        return this.Da;
    }

    public void EM(String str) {
        this.eV = str;
    }

    public void Eq(String str) {
        this.nO = str;
    }

    public void Is(String str) {
        this.bTR = str;
    }

    public boolean bTR() {
        return this.EM == 1;
    }

    public void eV(String str) {
        this.rJU = str;
    }

    public int rJU() {
        return this.EM;
    }

    public void vDE(int i) {
        this.Da = i;
    }

    public void EM(int i) {
        this.EM = i;
    }

    public void Eq(int i) {
        this.Eq = i;
    }

    public void Is(int i) {
        this.PLq = i;
    }

    public void vDE(String str) {
        this.VH = str;
    }

    public static DaZ Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        DaZ daZ = new DaZ();
        try {
            daZ.rJU(jSONObject.optString("market_dpl", ""));
            daZ.bTR(jSONObject.optString("market_dpl_auto", ""));
            daZ.Eq(jSONObject.optInt("exec_type", 0));
            daZ.EM(jSONObject.optInt("oem_vendor_type", 0));
            daZ.EM(jSONObject.optString("market_pkg", ""));
            daZ.eV(jSONObject.optString("regex", ""));
            daZ.vDE(jSONObject.optInt("overlay", 1));
            daZ.vDE(jSONObject.optString("caller_id", ""));
            daZ.Eq(jSONObject.optString("ext_map", (String) null));
            daZ.Is(jSONObject.optInt("gp_card", 0));
            daZ.Is(jSONObject.optString("app_pkg", ""));
        } catch (Throwable th) {
            ySz.Eq("OemModel", th.getMessage());
        }
        return daZ;
    }

    public void Is(Intent intent) {
        if (!TextUtils.isEmpty(this.nO)) {
            try {
                JSONObject jSONObject = new JSONObject(this.nO);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof String) {
                        intent.putExtra(next, (String) obj);
                    } else if (obj instanceof Integer) {
                        intent.putExtra(next, (Integer) obj);
                    } else if (obj instanceof Boolean) {
                        intent.putExtra(next, (Boolean) obj);
                    } else if (obj instanceof Long) {
                        intent.putExtra(next, (Long) obj);
                    } else if (obj instanceof Double) {
                        intent.putExtra(next, (Double) obj);
                    } else if (obj instanceof Float) {
                        intent.putExtra(next, (Float) obj);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
