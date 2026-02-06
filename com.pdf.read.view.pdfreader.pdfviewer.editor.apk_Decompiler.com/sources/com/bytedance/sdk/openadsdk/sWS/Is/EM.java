package com.bytedance.sdk.openadsdk.sWS.Is;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

public class EM<T extends EM> implements Eq {
    private int Da = 0;
    private final String EM = BuildConfig.VERSION_NAME;
    private String Eq;
    private String Is;
    private String PLq;
    private String VH;
    private String bTR;
    private String eAq;
    private long eV = (System.currentTimeMillis() / 1000);
    private String nO;
    private int rJU = 0;
    private String vDE;

    private T YWK() {
        return this;
    }

    private JSONObject sWS() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ne.E, 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", sp.rJU());
            jSONObject.put(ne.c0, sp.EM());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static EM<EM> vDE() {
        return new EM<>();
    }

    public String Bm() {
        return this.eAq;
    }

    public long Da() {
        return this.eV;
    }

    public String EM() {
        return this.PLq;
    }

    public String Eq() {
        return this.Is;
    }

    public JSONObject Is() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", bTR());
            jSONObject2.put("app_version", sp.Da());
            jSONObject2.put("timestamp", Da());
            jSONObject2.put("conn_type", ID.vDE(uQ.Is()));
            jSONObject2.put("appid", TextUtils.isEmpty(VH.vDE().EM()) ? "" : VH.vDE().EM());
            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_PARAM, sWS());
            if (!TextUtils.isEmpty(Eq())) {
                jSONObject2.put("type", Eq());
            }
            jSONObject2.put("error_code", PLq());
            if (!TextUtils.isEmpty(eAq())) {
                jSONObject2.put("error_msg", eAq());
            }
            if (!TextUtils.isEmpty(eV())) {
                jSONObject2.put("rit", eV());
            }
            if (!TextUtils.isEmpty(rJU())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, rJU());
            }
            if (VH() > 0) {
                jSONObject2.put("adtype", VH());
            }
            if (!TextUtils.isEmpty(nO())) {
                jSONObject2.put("req_id", nO());
            }
            if (!TextUtils.isEmpty(vZ())) {
                jSONObject2.put("extra", vZ());
            }
            String EM2 = EM();
            if (TextUtils.isEmpty(EM2)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(EM2);
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(EM2)) {
                jSONObject2.put("event_extra", EM2);
            }
            if (!TextUtils.isEmpty(Bm())) {
                jSONObject2.put(IronSourceConstants.EVENTS_DURATION, Bm());
            }
        } catch (Throwable th) {
            ySz.Eq("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    public int PLq() {
        return this.Da;
    }

    public int VH() {
        return this.rJU;
    }

    public String bTR() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public String eAq() {
        return this.VH;
    }

    public String eV() {
        return this.vDE;
    }

    public String nO() {
        return this.bTR;
    }

    public String rJU() {
        return this.Eq;
    }

    public String vZ() {
        return this.nO;
    }

    public T Da(String str) {
        this.eAq = str;
        return YWK();
    }

    public T EM(String str) {
        this.Eq = str;
        return YWK();
    }

    public T Eq(String str) {
        this.vDE = str;
        return YWK();
    }

    public T bTR(String str) {
        this.nO = str;
        return YWK();
    }

    public T eV(String str) {
        this.bTR = str;
        return YWK();
    }

    public T rJU(String str) {
        this.VH = str;
        return YWK();
    }

    public T vDE(String str) {
        this.PLq = str;
        return YWK();
    }

    public T vDE(int i) {
        this.Da = i;
        return YWK();
    }

    public T Is(String str) {
        this.Is = str;
        return YWK();
    }

    public T Is(int i) {
        this.rJU = i;
        return YWK();
    }
}
