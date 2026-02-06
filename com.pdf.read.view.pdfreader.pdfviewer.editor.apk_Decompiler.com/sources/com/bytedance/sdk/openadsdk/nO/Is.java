package com.bytedance.sdk.openadsdk.nO;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.core.model.EM;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class Is implements Eq {
    private final Map<String, rJU> Eq = new HashMap();
    private final feP Is;
    private final vDE vDE;

    private Is(vDE vde, feP fep) {
        this.vDE = vde;
        this.Is = fep;
    }

    public static Is Is(vDE vde, feP fep) {
        return new Is(vde, fep);
    }

    public void Is() {
        this.Eq.clear();
    }

    private feP Is(JSONObject jSONObject, String str) {
        String str2;
        String str3 = null;
        if (jSONObject == null) {
            return null;
        }
        feP fep = new feP();
        fep.eV(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            fep.DaZ(str);
        }
        if (this.Is == null) {
            return fep;
        }
        if (fep.Ucx() != null) {
            str3 = fep.Ucx().Is();
        }
        if (TextUtils.isEmpty(str3)) {
            return this.Is;
        }
        EM Ucx = this.Is.Ucx();
        if (Ucx != null && str3.equals(Ucx.Is())) {
            return this.Is;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (Ucx != null) {
            try {
                str2 = Ucx.Is();
            } catch (JSONException unused) {
            }
        } else {
            str2 = "null";
        }
        jSONObject2.put("lu", str2);
        jSONObject2.put("ju", str3);
        feP fep2 = this.Is;
        com.bytedance.sdk.openadsdk.core.EM.Is(fep2, sp.Is(fep2), -5, jSONObject2);
        if (Ucx != null && str3.contains("play.google.com/store") && !str3.contains("referrer")) {
            fep.Ucx().Is(Ucx.Is());
        }
        return fep;
    }

    public void Is(Context context, JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject optJSONObject;
        if (context != null && jSONObject != null && (optJSONObject = jSONObject.optJSONObject("data")) != null) {
            Is(context, Is(optJSONObject, str), optJSONObject, i, z);
        }
    }

    private void Is(Context context, feP fep, JSONObject jSONObject, int i, boolean z) {
        if (context != null && fep != null && fep.Ucx() != null && jSONObject != null && this.vDE != null && this.Eq.get(fep.Ucx().Is()) == null) {
            String vDE2 = sp.vDE(i);
            if (!TextUtils.isEmpty(vDE2)) {
                this.Eq.put(fep.Ucx().Is(), Is(context, vDE2));
            }
        }
    }

    public void Is(Context context, JSONObject jSONObject, String str) {
        if (context != null && this.Is != null) {
            bTR.Is(context, str).Eq(this.Is);
        }
    }

    public void Is(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject("data")) != null) {
            Is(Is(optJSONObject, (String) null), optJSONObject);
        }
    }

    private void Is(feP fep, JSONObject jSONObject) {
        if (this.vDE != null && fep != null && fep.Ucx() != null) {
            String Is2 = fep.Ucx().Is();
            if (this.Eq.containsKey(Is2)) {
                this.Eq.remove(Is2);
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("message", "success");
                    jSONObject2.put("status", "unsubscribed");
                    jSONObject2.put("appad", jSONObject);
                    this.vDE.Is("app_ad_event", jSONObject2);
                } catch (JSONException e) {
                    ySz.Eq("JsAppAdDownloadManager", e.getMessage());
                }
            }
        }
    }

    private rJU Is(@NonNull Context context, @NonNull String str) {
        rJU Is2 = bTR.Is(context, str);
        Is2.Is(true);
        return Is2;
    }
}
