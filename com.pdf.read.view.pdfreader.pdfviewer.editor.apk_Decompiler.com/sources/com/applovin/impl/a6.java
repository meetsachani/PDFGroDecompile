package com.applovin.impl;

import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import org.json.JSONObject;

public class a6 extends c6 {
    private final b g;

    public a6(b bVar, k kVar) {
        super("TaskReportAppLovinReward", kVar);
        this.g = bVar;
    }

    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, this.g.getAdZone().e());
        JsonUtils.putInt(jSONObject, "fire_percent", this.g.Z());
        String clCode = this.g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    public void b(JSONObject jSONObject) {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Reported reward successfully for ad: " + this.g);
        }
    }

    public String f() {
        return "2.0/cr";
    }

    public b4 h() {
        return this.g.i();
    }

    public void i() {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.b(str, "No reward result was found for ad: " + this.g);
        }
    }

    public void a(int i) {
        super.a(i);
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.b(str, "Failed to report reward for ad: " + this.g + " - error code: " + i);
        }
        this.a.g().a(y1.u, this.g);
    }
}
