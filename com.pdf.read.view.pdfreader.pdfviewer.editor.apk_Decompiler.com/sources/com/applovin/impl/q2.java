package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.applovin.impl.mediation.h;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.gamingservices.Wja3o2vx62;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OOO.eyd3OXAZgV;
import org.json.JSONObject;

public abstract class q2 extends a3 implements MaxAd {
    private final AtomicBoolean k = new AtomicBoolean();
    private final AtomicBoolean l = new AtomicBoolean();
    protected h m;
    private final String n;
    private MaxAdWaterfallInfo o;
    private long p;
    private String q;
    private String r;
    private Bundle s;

    public q2(Map map, JSONObject jSONObject, JSONObject jSONObject2, h hVar, k kVar) {
        super(map, jSONObject, jSONObject2, kVar);
        this.m = hVar;
        this.n = hVar != null ? hVar.b() : null;
    }

    private long I() {
        return a("load_started_time_ms", 0);
    }

    public static q2 a(Map map, JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        String string = JsonUtils.getString(jSONObject2, FirebaseAnalytics.Param.AD_FORMAT, (String) null);
        MaxAdFormat formatFromString = MaxAdFormat.formatFromString(string);
        Objects.requireNonNull(formatFromString, "Invalid ad format for string: " + string);
        if (formatFromString.isAdViewAd()) {
            return new s2(map, jSONObject, jSONObject2, kVar);
        }
        if (formatFromString == MaxAdFormat.NATIVE) {
            return new u2(map, jSONObject, jSONObject2, kVar);
        }
        if (formatFromString.isFullscreenAd()) {
            return new t2(map, jSONObject, jSONObject2, kVar);
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Unsupported ad format: ", string));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Bundle c(v4 v4Var) {
        JSONObject jSONObject;
        if (v4Var.a("credentials")) {
            jSONObject = v4Var.a("credentials", new JSONObject());
        } else {
            jSONObject = v4Var.a("server_parameters", new JSONObject());
            JsonUtils.putString(jSONObject, "placement_id", P());
        }
        return JsonUtils.toBundle(jSONObject);
    }

    public h A() {
        return this.m;
    }

    public Bundle B() {
        return this.s;
    }

    public String C() {
        return a("bcode", "");
    }

    public long D() {
        return a("bid_expiration_ms", BundleUtils.getLong("bid_expiration_ms", -1, l()));
    }

    public String E() {
        return a("bid_response", (String) null);
    }

    public Bundle F() {
        JSONObject jSONObject;
        v4 v4Var = this.h;
        if (v4Var != null) {
            return (Bundle) v4Var.a((C0761HISPj7KHQ7) new Wja3o2vx62(this, 26));
        }
        if (c("credentials")) {
            jSONObject = a("credentials", new JSONObject());
        } else {
            jSONObject = a("server_parameters", new JSONObject());
            JsonUtils.putString(jSONObject, "placement_id", P());
        }
        return JsonUtils.toBundle(jSONObject);
    }

    public long G() {
        if (I() > 0) {
            return H() - I();
        }
        return -1;
    }

    public long H() {
        return a("load_completed_time_ms", 0);
    }

    public String J() {
        return this.q;
    }

    public int K() {
        return a("mspc", ((Integer) this.a.a(g3.D7)).intValue());
    }

    public JSONObject L() {
        v4 v4Var = this.h;
        return v4Var != null ? (JSONObject) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(16)) : a("publisher_extra_info", new JSONObject());
    }

    public String M() {
        return JsonUtils.getString(N(), "revenue_event", "");
    }

    public JSONObject N() {
        v4 v4Var = this.h;
        return v4Var != null ? (JSONObject) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(13)) : a("revenue_parameters", new JSONObject());
    }

    public String O() {
        return b("event_id", "");
    }

    public String P() {
        return a("third_party_ad_placement_id", (String) null);
    }

    public List Q() {
        return b("mwf_info_urls");
    }

    public String R() {
        return b("waterfall_name", "");
    }

    public String S() {
        return b("waterfall_test_name", "");
    }

    public boolean T() {
        return StringUtils.isValidString(E());
    }

    public boolean U() {
        h hVar = this.m;
        return hVar != null && hVar.k() && this.m.j();
    }

    public boolean V() {
        return a("only_load_when_initialized", Boolean.FALSE).booleanValue();
    }

    public boolean W() {
        return a("prefer_load_when_initialized", Boolean.TRUE).booleanValue();
    }

    public void X() {
        c("load_completed_time_ms", SystemClock.elapsedRealtime());
    }

    public void Y() {
        c("load_started_time_ms", SystemClock.elapsedRealtime());
    }

    public Boolean Z() {
        return a("destroy_on_ui_thread", (Boolean) null);
    }

    public abstract q2 a(h hVar);

    public Boolean a0() {
        return a("load_on_ui_thread", (Boolean) null);
    }

    public Boolean b0() {
        return a("show_on_ui_thread", (Boolean) null);
    }

    public String getAdReviewCreativeId() {
        return this.r;
    }

    public String getAdValue(String str) {
        return getAdValue(str, (String) null);
    }

    public String getCreativeId() {
        return a(CampaignEx.JSON_KEY_CREATIVE_ID, (String) null);
    }

    public String getDspId() {
        return a("dsp_id", (String) null);
    }

    public String getDspName() {
        return a("dsp_name", (String) null);
    }

    public MaxAdFormat getFormat() {
        return MaxAdFormat.formatFromString(a(FirebaseAnalytics.Param.AD_FORMAT, b(FirebaseAnalytics.Param.AD_FORMAT, (String) null)));
    }

    public MaxNativeAd getNativeAd() {
        h hVar = this.m;
        if (hVar != null) {
            return hVar.e();
        }
        return null;
    }

    public String getNetworkName() {
        return a("network_name", "");
    }

    public String getNetworkPlacement() {
        return StringUtils.emptyIfNull(P());
    }

    public long getRequestLatencyMillis() {
        return this.p;
    }

    public double getRevenue() {
        if (!((Boolean) this.a.a(g3.I7)).booleanValue() || !getFormat().isFullscreenAd() || u().get()) {
            v4 v4Var = this.h;
            return v4Var != null ? ((Double) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(17))).doubleValue() : JsonUtils.getDouble(a("revenue_parameters", (JSONObject) null), "revenue", -1.0d);
        }
        this.a.O();
        if (!o.a()) {
            return 0.0d;
        }
        this.a.O().b("MediatedAd", "Attempting to retrieve revenue when not available yet");
        return 0.0d;
    }

    public String getRevenuePrecision() {
        v4 v4Var = this.h;
        return v4Var != null ? (String) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(15)) : JsonUtils.getString(a("revenue_parameters", (JSONObject) null), "precision", "");
    }

    public AppLovinSdkUtils.Size getSize() {
        int a = a("ad_width", -3);
        int a2 = a("ad_height", -3);
        return (a == -3 || a2 == -3) ? getFormat().getSize() : new AppLovinSdkUtils.Size(a, a2);
    }

    public MaxAdWaterfallInfo getWaterfall() {
        return this.o;
    }

    public void h(String str) {
        this.r = str;
    }

    public void i(String str) {
        this.q = str;
    }

    public void t() {
        this.m = null;
        this.o = null;
    }

    public String toString() {
        return "MediatedAd{thirdPartyAdPlacementId=" + P() + ", adUnitId=" + getAdUnitId() + ", format=" + getFormat().getLabel() + ", networkName='" + getNetworkName() + "'}";
    }

    public AtomicBoolean u() {
        return this.k;
    }

    public String v() {
        return a("adomain", (String) null);
    }

    public AtomicBoolean w() {
        return this.l;
    }

    public JSONObject x() {
        v4 v4Var = this.h;
        return v4Var != null ? (JSONObject) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(14)) : a("ad_values", new JSONObject());
    }

    public View y() {
        h hVar;
        if (!U() || (hVar = this.m) == null) {
            return null;
        }
        return hVar.d();
    }

    public String z() {
        return this.n;
    }

    public String getAdValue(String str, String str2) {
        JSONObject x = x();
        if (x.has(str)) {
            return JsonUtils.getString(x, str, str2);
        }
        Bundle l2 = l();
        if (l2.containsKey(str)) {
            return l2.getString(str);
        }
        JSONObject L = L();
        if (L.has(str)) {
            return JsonUtils.getString(L, str, str2);
        }
        return a(str, str2);
    }

    public void a(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        this.o = maxAdWaterfallInfo;
    }

    public void a(long j) {
        this.p = j;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            JSONObject L = L();
            JsonUtils.putAll(L, jSONObject);
            a("publisher_extra_info", (Object) L);
        }
    }

    public void a(Bundle bundle) {
        if (bundle != null) {
            if (bundle.containsKey(CampaignEx.JSON_KEY_CREATIVE_ID) && !c(CampaignEx.JSON_KEY_CREATIVE_ID)) {
                c(CampaignEx.JSON_KEY_CREATIVE_ID, BundleUtils.getString(CampaignEx.JSON_KEY_CREATIVE_ID, bundle));
            }
            if (bundle.containsKey("ad_width") && !c("ad_width") && bundle.containsKey("ad_height") && !c("ad_height")) {
                int i = BundleUtils.getInt("ad_width", bundle);
                int i2 = BundleUtils.getInt("ad_height", bundle);
                c("ad_width", i);
                c("ad_height", i2);
            }
            if (bundle.containsKey("publisher_extra_info")) {
                a(BundleUtils.toJSONObject(bundle.getBundle("publisher_extra_info")));
            }
            if (bundle.containsKey("array_parameters")) {
                this.s = bundle.getBundle("array_parameters");
            }
        }
    }
}
