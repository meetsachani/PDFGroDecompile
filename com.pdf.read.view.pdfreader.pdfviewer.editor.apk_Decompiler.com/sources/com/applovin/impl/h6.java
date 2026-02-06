package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import org.json.JSONObject;

public class h6 extends i6 {
    private final t2 g;

    public h6(t2 t2Var, k kVar) {
        super("TaskValidateMaxReward", kVar);
        this.g = t2Var;
    }

    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.g.e());
        JsonUtils.putString(jSONObject, FirebaseAnalytics.Param.AD_FORMAT, this.g.getFormat().getLabel());
        String l0 = this.g.l0();
        if (!StringUtils.isValidString(l0)) {
            l0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", l0);
        String C = this.g.C();
        if (!StringUtils.isValidString(C)) {
            C = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", C);
    }

    public String f() {
        return "2.0/mvr";
    }

    public boolean h() {
        return this.g.n0();
    }

    public void a(b4 b4Var) {
        this.g.a(b4Var);
    }

    public void a(int i) {
        String str;
        super.a(i);
        if (i < 400 || i >= 500) {
            str = "network_timeout";
        } else {
            str = "rejected";
        }
        this.g.a(b4.a(str));
        this.a.P().a(y1.g0, (q2) this.g, (Map) CollectionUtils.hashMap("error_message", str));
    }
}
