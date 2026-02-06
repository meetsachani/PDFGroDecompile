package com.bytedance.sdk.openadsdk.core.PLq;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private boolean Bm = false;
    private double Da;
    private String EM;
    Eq Eq;
    EM Is = new EM(this);
    private String PLq;
    private int VH;
    private String bTR;
    private final Set<nO> eAq = new HashSet();
    private String eV;
    private int nO;
    private String rJU;
    private String sWS;
    vDE vDE;
    private String vZ = "VAST_ACTION_BUTTON";

    private JSONArray YWK() {
        JSONArray jSONArray = new JSONArray();
        for (nO next : this.eAq) {
            if (next != null) {
                jSONArray.put(next.EM());
            }
        }
        return jSONArray;
    }

    public Set<nO> Bm() {
        return this.eAq;
    }

    public double Da() {
        return this.Da;
    }

    public String EM() {
        return this.EM;
    }

    public Eq Eq() {
        return this.Eq;
    }

    public EM Is() {
        return this.Is;
    }

    public String PLq() {
        return this.PLq;
    }

    public String VH() {
        Eq eq;
        String str = this.rJU;
        if (!TextUtils.isEmpty(this.sWS)) {
            String str2 = this.sWS;
            this.sWS = null;
            return str2;
        }
        String str3 = this.vZ;
        str3.getClass();
        if (str3.equals("VAST_ICON")) {
            vDE vde = this.vDE;
            if (vde != null && !TextUtils.isEmpty(vde.Da)) {
                str = this.vDE.Da;
            }
        } else if (str3.equals("VAST_END_CARD") && (eq = this.Eq) != null && !TextUtils.isEmpty(eq.Da)) {
            str = this.Eq.Da;
        }
        this.vZ = "VAST_ACTION_BUTTON";
        return str;
    }

    public String bTR() {
        return this.bTR;
    }

    public int eAq() {
        return this.VH;
    }

    public String eV() {
        return this.eV;
    }

    public JSONObject nO() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoTrackers", this.Is.Is());
        vDE vde = this.vDE;
        if (vde != null) {
            jSONObject.put("vastIcon", vde.Is());
        }
        Eq eq = this.Eq;
        if (eq != null) {
            jSONObject.put("endCard", eq.Is());
        }
        jSONObject.put("title", this.EM);
        jSONObject.put("description", this.eV);
        jSONObject.put("clickThroughUrl", this.rJU);
        jSONObject.put("videoUrl", this.bTR);
        jSONObject.put("videDuration", this.Da);
        jSONObject.put("tag", this.PLq);
        jSONObject.put("videoWidth", this.VH);
        jSONObject.put("videoHeight", this.nO);
        jSONObject.put("viewabilityVendor", YWK());
        return jSONObject;
    }

    public String rJU() {
        return this.rJU;
    }

    public void sWS() {
        this.Bm = true;
    }

    public vDE vDE() {
        return this.vDE;
    }

    public int vZ() {
        return this.nO;
    }

    public void EM(String str) {
        this.bTR = str;
    }

    public void Eq(String str) {
        this.rJU = str;
    }

    public void Is(vDE vde) {
        if (vde != null) {
            vde.Is(this.bTR);
        }
        this.vDE = vde;
    }

    public void bTR(String str) {
        this.sWS = str;
    }

    public void eV(String str) {
        this.vZ = str;
    }

    public void rJU(String str) {
        this.PLq = str;
        this.Is.Is(str);
    }

    public void vDE(String str) {
        this.eV = str;
    }

    public void vDE(int i) {
        this.nO = i;
    }

    public void Is(Eq eq) {
        if (eq != null) {
            eq.Is(this.bTR);
        }
        this.Eq = eq;
    }

    public void Is(String str) {
        this.EM = str;
    }

    public void Is(double d) {
        this.Da = d;
    }

    public static Is Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Is is = new Is();
        is.Is.Is(jSONObject.optJSONObject("videoTrackers"));
        is.vDE = vDE.Is(jSONObject.optJSONObject("vastIcon"));
        is.Eq = Eq.vDE(jSONObject.optJSONObject("endCard"));
        is.EM = jSONObject.optString("title");
        is.eV = jSONObject.optString("description");
        is.rJU = jSONObject.optString("clickThroughUrl");
        is.bTR = jSONObject.optString("videoUrl");
        is.Da = jSONObject.optDouble("videDuration");
        is.PLq = jSONObject.optString("tag");
        is.VH = jSONObject.optInt("videoWidth");
        is.VH = jSONObject.optInt("videoHeight");
        is.eAq.addAll(nO.Is(jSONObject.optJSONArray("viewabilityVendor")));
        return is;
    }

    public void Is(feP fep) {
        this.Is.Is(fep);
        vDE vde = this.vDE;
        if (vde != null) {
            vde.Is(fep);
        }
        Eq eq = this.Eq;
        if (eq != null) {
            eq.Is(fep);
        }
    }

    public void Is(int i) {
        this.VH = i;
    }

    public void Is(Set<nO> set) {
        if (set != null && set.size() > 0) {
            this.eAq.addAll(set);
        }
    }
}
