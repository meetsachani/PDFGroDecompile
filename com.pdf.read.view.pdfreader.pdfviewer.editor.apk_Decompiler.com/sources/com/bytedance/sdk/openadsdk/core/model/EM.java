package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.component.utils.ySz;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

public class EM {
    private String EM = "";
    private String Eq = "";
    private String Is = "";
    private int bTR;
    private double eV = -1.0d;
    private int rJU = -1;
    private String vDE = "";

    public JSONObject Da() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, vDE());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, rJU());
            jSONObject.put("comment_num", eV());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, Is());
            jSONObject.put("package_name", Eq());
            jSONObject.put("score", EM());
            jSONObject.put("app_category", bTR());
        } catch (Exception e) {
            ySz.Eq(e.toString(), new Object[0]);
        }
        return jSONObject;
    }

    public double EM() {
        return this.eV;
    }

    public String Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public String bTR() {
        return this.EM;
    }

    public int eV() {
        return this.rJU;
    }

    public int rJU() {
        return this.bTR;
    }

    public String vDE() {
        return this.vDE;
    }

    public void EM(String str) {
        this.EM = str;
    }

    public void Eq(String str) {
        this.Eq = str;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(String str) {
        this.vDE = str;
    }

    public void Is(double d) {
        if (d < 1.0d || d > 5.0d) {
            this.eV = -1.0d;
        } else {
            this.eV = d;
        }
    }

    public void vDE(int i) {
        this.bTR = i;
    }

    public void Is(int i) {
        if (i <= 0) {
            this.rJU = -1;
        } else {
            this.rJU = i;
        }
    }
}
