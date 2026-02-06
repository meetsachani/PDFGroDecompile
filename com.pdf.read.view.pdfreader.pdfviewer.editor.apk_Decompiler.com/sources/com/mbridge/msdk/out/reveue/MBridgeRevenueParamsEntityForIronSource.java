package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONObject;

public class MBridgeRevenueParamsEntityForIronSource extends MBridgeRevenueParamsEntity {
    public MBridgeRevenueParamsEntityForIronSource(String str, String str2) {
        super(str, str2);
        setMediationName("IronSource");
    }

    public void setDspInfo(String str, String str2) {
        super.setDspInfo(str, str2);
    }

    public void setIronSourceImpressionDataString(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            setMediationUnitId(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            String OooO00o = OooOOO0.OooO00o("{", str2, "}");
            try {
                setSourceData(OooO00o, OooO00o);
                JSONObject jSONObject = new JSONObject(OooO00o);
                setNetworkName(jSONObject.optString("adNetwork", ""));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("instanceName", jSONObject.optString("instanceName", ""));
                jSONObject2.put("instanceId", jSONObject.optString("instanceId", ""));
                setNetworkInfo(jSONObject2);
                setAdType(jSONObject.optString("adUnit", ""));
                setRevenue(jSONObject.optString("revenue", ""));
                setPrecision(jSONObject.optString("precision", ""));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
