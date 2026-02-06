package com.bytedance.sdk.component.rJU.Is.EM.Is;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;

public class Is implements com.bytedance.sdk.component.rJU.Is.EM.Is {
    private String Da;
    private byte EM;
    private byte Eq;
    protected JSONObject Is;
    private String PLq;
    private String VH;
    private long bTR;
    private int eAq;
    private long eV;
    private byte nO;
    private long rJU;
    private vDE vDE;

    public Is(String str, JSONObject jSONObject) {
        this.VH = str;
        this.Is = jSONObject;
    }

    public static com.bytedance.sdk.component.rJU.Is.EM.Is Eq(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("type");
            int optInt2 = jSONObject.optInt("priority");
            Is is = new Is();
            is.Is((byte) optInt);
            is.vDE((byte) optInt2);
            is.Is(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
            is.Is(jSONObject.optString("localId"));
            is.vDE(jSONObject.optString("genTime"));
            is.Is(jSONObject.optInt("channel"));
            return is;
        } catch (JSONException unused) {
            return null;
        }
    }

    public long Da() {
        return this.eV;
    }

    public byte EM() {
        return this.Eq;
    }

    public vDE Is() {
        return this.vDE;
    }

    public String PLq() {
        return this.PLq;
    }

    public long VH() {
        return this.rJU;
    }

    public synchronized JSONObject bTR() {
        vDE vde;
        try {
            if (this.Is == null && (vde = this.vDE) != null) {
                this.Is = vde.Is(PLq());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.Is;
    }

    public String eAq() {
        return this.Da;
    }

    public byte eV() {
        return this.EM;
    }

    public int nO() {
        return this.eAq;
    }

    public String rJU() {
        if (TextUtils.isEmpty(this.VH)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.VH);
            jSONObject.put(NotificationCompat.CATEGORY_EVENT, bTR());
            jSONObject.put("genTime", eAq());
            jSONObject.put("priority", this.EM);
            jSONObject.put("type", this.Eq);
            jSONObject.put("channel", this.eAq);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public byte vDE() {
        return this.nO;
    }

    public void Is(JSONObject jSONObject) {
        this.Is = jSONObject;
    }

    public void vDE(String str) {
        this.Da = str;
    }

    public void Is(byte b2) {
        this.Eq = b2;
    }

    public void vDE(long j) {
        this.rJU = j;
    }

    public Is(String str, vDE vde) {
        this.VH = str;
        this.vDE = vde;
    }

    public void Is(String str) {
        this.VH = str;
    }

    public void vDE(byte b2) {
        this.EM = b2;
    }

    public void Is(long j) {
        this.eV = j;
    }

    public void Is(int i) {
        this.eAq = i;
    }

    private Is() {
    }

    public void Eq(byte b2) {
        this.nO = b2;
    }

    public String Eq() {
        return this.VH;
    }

    public void Eq(long j) {
        this.bTR = j;
    }
}
