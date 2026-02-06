package com.bytedance.sdk.openadsdk.core.PLq;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class nO {
    private final String EM;
    private final String Eq;
    private final String Is;
    private final URL vDE;

    private nO(String str, String str2, String str3, String str4) throws MalformedURLException {
        this.Is = str2;
        this.vDE = new URL(str);
        this.Eq = str3;
        this.EM = str4;
    }

    public JSONObject EM() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", CampaignEx.KEY_OMID);
            jSONObject.put("javascriptResourceUrl", this.vDE.toString());
            if (!TextUtils.isEmpty(this.Is)) {
                jSONObject.put("vendorKey", this.Is);
            }
            if (!TextUtils.isEmpty(this.Eq)) {
                jSONObject.put("verificationParameters", this.Eq);
            }
            if (!TextUtils.isEmpty(this.EM)) {
                jSONObject.put("verificationNotExecuted", this.EM);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public URL Eq() {
        return this.vDE;
    }

    public String Is() {
        return this.Is;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nO)) {
            return false;
        }
        nO nOVar = (nO) obj;
        if (Is(this.Is, nOVar.Is) && Is(this.vDE, nOVar.vDE) && Is(this.Eq, nOVar.Eq)) {
            return Is(this.EM, nOVar.EM);
        }
        return false;
    }

    public int hashCode() {
        String str = this.Is;
        int i = 0;
        int hashCode = (this.vDE.hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        String str2 = this.Eq;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.EM;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    public String vDE() {
        return this.Eq;
    }

    private boolean Is(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static nO Is(String str, String str2, String str3, String str4, String str5) {
        if (CampaignEx.KEY_OMID.equalsIgnoreCase(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new nO(str2, str3, str4, str5);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static nO Is(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("apiFramework");
            String optString2 = jSONObject.optString("javascriptResourceUrl");
            if (CampaignEx.KEY_OMID.equalsIgnoreCase(optString)) {
                if (!TextUtils.isEmpty(optString2)) {
                    return new nO(optString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Set<nO> Is(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray == null) {
            return hashSet;
        }
        int i = 0;
        while (i < jSONArray.length()) {
            try {
                hashSet.add(Is(jSONArray.getJSONObject(i)));
                i++;
            } catch (Throwable unused) {
            }
        }
        return hashSet;
    }
}
