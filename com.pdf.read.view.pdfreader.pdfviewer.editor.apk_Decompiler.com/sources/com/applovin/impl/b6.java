package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

public class b6 extends c6 {
    private final t2 g;

    public b6(t2 t2Var, k kVar) {
        super("TaskReportMaxReward", kVar);
        this.g = t2Var;
    }

    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.g.e());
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

    public void b(JSONObject jSONObject) {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Reported reward successfully for mediated ad: " + this.g);
        }
    }

    public String f() {
        return "2.0/mcr";
    }

    public b4 h() {
        return this.g.h0();
    }

    public void i() {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.b(str, "No reward result was found for mediated ad: " + this.g);
        }
    }

    public void a(int i) {
        super.a(i);
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Failed to report reward for mediated ad: " + this.g + " - error code: " + i);
        }
        this.a.P().a(y1.f0, this.g);
    }
}
