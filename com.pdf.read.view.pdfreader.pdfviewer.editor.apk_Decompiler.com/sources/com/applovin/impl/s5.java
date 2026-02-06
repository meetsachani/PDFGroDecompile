package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.android.gms.ads.AdError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class s5 extends w4 implements g2 {
    private final JSONObject g;
    private final t h;
    private final AppLovinAdLoadListener i;
    private final boolean j;

    public s5(JSONObject jSONObject, t tVar, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        this(jSONObject, tVar, false, appLovinAdLoadListener, kVar);
    }

    private void a(JSONObject jSONObject) {
        String string = JsonUtils.getString(jSONObject, "type", AdError.UNDEFINED_DOMAIN);
        if ("applovin".equalsIgnoreCase(string)) {
            if (o.a()) {
                this.c.a(this.f3570b, "Starting task for AppLovin ad...");
            }
            this.a.q0().a((w4) new x5(jSONObject, this.g, this, this.a));
        } else if ("vast".equalsIgnoreCase(string)) {
            if (o.a()) {
                this.c.a(this.f3570b, "Starting task for VAST ad...");
            }
            this.a.q0().a((w4) v5.a(jSONObject, this.g, (AppLovinAdLoadListener) this, this.a));
        } else {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.b(str, "Unable to process ad of unknown type: " + string);
            }
            failedToReceiveAdV2(new AppLovinError(AppLovinErrorCodes.INVALID_RESPONSE, C0810OooO0o.OooO0o("Unknown ad type: ", string)));
        }
    }

    public void adReceived(AppLovinAd appLovinAd) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.i;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(appLovinAd);
        }
        if (!this.j && (appLovinAd instanceof b)) {
            this.a.g().a(y1.n, (b) appLovinAd);
        }
    }

    public void failedToReceiveAd(int i2) {
        failedToReceiveAdV2(new AppLovinError(i2, ""));
    }

    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.i;
        if (appLovinAdLoadListener != null) {
            if (appLovinAdLoadListener instanceof g2) {
                ((g2) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
            } else {
                appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
            }
            if (!this.j) {
                this.a.g().a(y1.o, this.h, appLovinError);
            }
        }
    }

    public void run() {
        JSONArray OooO = C3038OoooO.OooO(this.g, com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS);
        if (OooO.length() > 0) {
            if (o.a()) {
                this.c.a(this.f3570b, "Processing ad...");
            }
            a(JsonUtils.getJSONObject(OooO, 0, new JSONObject()));
            return;
        }
        if (o.a()) {
            this.c.k(this.f3570b, "No ads were returned from the server");
        }
        a7.a(this.h.e(), this.h.d(), this.g, this.a);
        failedToReceiveAdV2(AppLovinError.NO_FILL);
    }

    public s5(JSONObject jSONObject, t tVar, boolean z, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        super("TaskProcessAdResponse", kVar);
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        } else if (tVar != null) {
            this.g = jSONObject;
            this.h = tVar;
            this.i = appLovinAdLoadListener;
            this.j = z;
        } else {
            throw new IllegalArgumentException("No zone specified");
        }
    }
}
