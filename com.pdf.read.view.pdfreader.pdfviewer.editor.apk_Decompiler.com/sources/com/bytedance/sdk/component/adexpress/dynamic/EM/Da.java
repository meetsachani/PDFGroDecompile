package com.bytedance.sdk.component.adexpress.dynamic.EM;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class Da {
    private boolean Bm;
    private float Da;
    private float EM;
    private float Eq;
    private String Is;
    private Da PLq;
    private eV VH;
    private Map<Integer, String> YWK = new HashMap();
    private float bTR;
    private List<List<Da>> eAq;
    private float eV;
    private List<Da> nO;
    private float rJU;
    private Map<String, String> sWS = new HashMap();
    private float vDE;
    private String vZ;

    public int Bm() {
        rJU eV2 = this.VH.eV();
        return eV2.sO() + eV2.UYW();
    }

    public float Da() {
        return this.rJU;
    }

    public boolean Dv() {
        return this.Bm;
    }

    public float EM() {
        return this.EM;
    }

    public String Eq() {
        return this.Is;
    }

    public boolean HO() {
        return TextUtils.equals(this.VH.eV().zN(), "flex");
    }

    public boolean ID() {
        List<Da> list = this.nO;
        return list == null || list.size() <= 0;
    }

    public String Is() {
        return this.vZ;
    }

    public List<Da> PLq() {
        return this.nO;
    }

    public float VH() {
        return this.bTR;
    }

    public boolean Xfp() {
        return this.VH.eV().sY() < 0 || this.VH.eV().yy() < 0 || this.VH.eV().Jx() < 0 || this.VH.eV().Pal() < 0;
    }

    public float YWK() {
        rJU eV2 = this.VH.eV();
        float uQ = eV2.uQ() + ((float) Bm());
        return (eV2.eAq() * 2.0f) + eV2.Bm() + uQ;
    }

    public float bTR() {
        return this.Eq;
    }

    public Da eAq() {
        return this.PLq;
    }

    public float eV() {
        return this.eV;
    }

    public void feP() {
        List<List<Da>> list = this.eAq;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (List next : this.eAq) {
                if (next != null && next.size() > 0) {
                    arrayList.add(next);
                }
            }
            this.eAq = arrayList;
        }
    }

    public String iEF() {
        return this.VH.eV().iEF();
    }

    public eV nO() {
        return this.VH;
    }

    public float rJU() {
        return this.vDE;
    }

    public float sWS() {
        rJU eV2 = this.VH.eV();
        float sWS2 = eV2.sWS() + ((float) vZ());
        return (eV2.eAq() * 2.0f) + eV2.YWK() + sWS2;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.Is + "', x=" + this.vDE + ", y=" + this.Eq + ", width=" + this.rJU + ", height=" + this.bTR + ", remainWidth=" + this.Da + ", rootBrick=" + this.VH + ", childrenBrickUnits=" + this.nO + '}';
    }

    public List<List<Da>> uQ() {
        return this.eAq;
    }

    public Map<Integer, String> vDE() {
        return this.YWK;
    }

    public int vZ() {
        rJU eV2 = this.VH.eV();
        return eV2.qeX() + eV2.vNj();
    }

    public Map<String, String> ySz() {
        return this.sWS;
    }

    public void EM(float f) {
        this.Eq = f;
    }

    public void Eq(float f) {
        this.vDE = f;
    }

    public void Is(String str) {
        this.vZ = str;
    }

    public void bTR(float f) {
        this.Da = f;
    }

    public void eV(float f) {
        this.rJU = f;
    }

    public void rJU(float f) {
        this.bTR = f;
    }

    public void vDE(String str) {
        this.Is = str;
    }

    public void Eq(String str) {
        this.VH.eV().rJU(str);
    }

    public void Is(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject optJSONObject = jSONArray.optJSONObject(i);
                        this.YWK.put(Integer.valueOf(optJSONObject.optInt("id")), optJSONObject.optString("value"));
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void vDE(float f) {
        this.eV = f;
    }

    public void vDE(List<List<Da>> list) {
        this.eAq = list;
    }

    public void Is(float f) {
        this.EM = f;
    }

    public void Is(eV eVVar) {
        this.VH = eVVar;
    }

    public void Is(List<Da> list) {
        this.nO = list;
    }

    public void Is(Da da) {
        this.PLq = da;
    }

    public void Is(boolean z) {
        this.Bm = z;
    }

    public void Is(String str, String str2) {
        this.sWS.put(str, str2);
    }

    public String Is(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.VH.vDE());
        sb.append(":");
        sb.append(this.Is);
        if (this.VH.eV() != null) {
            sb.append(":");
            sb.append(this.VH.eV().eC());
        }
        sb.append(":");
        sb.append(i);
        return sb.toString();
    }
}
