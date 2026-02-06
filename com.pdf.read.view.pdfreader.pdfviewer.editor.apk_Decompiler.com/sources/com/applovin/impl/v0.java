package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class v0 {
    public static List a(k kVar) {
        kVar.O();
        if (o.a()) {
            kVar.O().a("ConsentFlowStateProvider", "Generating consent flow states...");
        }
        String a = a7.a(R.raw.applovin_consent_flow_unified_cmp, k.o(), kVar);
        if (!TextUtils.isEmpty(a)) {
            JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(a, (JSONObject) null);
            if (jsonObjectFromJsonString != null) {
                JSONArray OooO = C3038OoooO.OooO(jsonObjectFromJsonString, "states");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < OooO.length(); i++) {
                    arrayList.add(q0.a(JsonUtils.getJSONObject(OooO, i, new JSONObject()), kVar));
                }
                return arrayList;
            }
            throw new IllegalStateException("Unable to parse consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        throw new IllegalStateException("Unable to retrieve consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
    }
}
