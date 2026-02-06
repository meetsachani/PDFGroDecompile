package com.applovin.impl;

import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

public class g6 extends i6 {
    private final b g;
    private final AppLovinAdRewardListener h;

    public g6(b bVar, AppLovinAdRewardListener appLovinAdRewardListener, k kVar) {
        super("TaskValidateAppLovinReward", kVar);
        this.g = bVar;
        this.h = appLovinAdRewardListener;
    }

    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, this.g.getAdZone().e());
        String clCode = this.g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    public String f() {
        return "2.0/vr";
    }

    public boolean h() {
        return this.g.W0();
    }

    public void a(b4 b4Var) {
        this.g.a(b4Var);
        String b2 = b4Var.b();
        Map a = b4Var.a();
        if (b2.equals("accepted")) {
            this.h.userRewardVerified(this.g, a);
        } else if (b2.equals("quota_exceeded")) {
            this.h.userOverQuota(this.g, a);
        } else if (b2.equals("rejected")) {
            this.h.userRewardRejected(this.g, a);
        } else {
            this.h.validationRequestFailed(this.g, AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR);
        }
    }

    public void a(int i) {
        String str;
        super.a(i);
        if (i < 400 || i >= 500) {
            this.h.validationRequestFailed(this.g, i);
            str = "network_timeout";
        } else {
            this.h.userRewardRejected(this.g, Collections.emptyMap());
            str = "rejected";
        }
        this.g.a(b4.a(str));
    }
}
