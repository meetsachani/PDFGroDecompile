package com.applovin.impl;

public class n4 {
    public static final n4 A;
    public static final n4 B;
    public static final n4 C;
    public static final n4 D;
    public static final n4 E;
    public static final n4 F;
    public static final n4 G;
    public static final n4 H;
    public static final n4 I;
    public static final n4 J;
    public static final n4 K;
    public static final n4 L;
    public static final n4 M;
    public static final n4 N;
    public static final n4 c;
    public static final n4 d;
    public static final n4 e;
    public static final n4 f;
    public static final n4 g;
    public static final n4 h;
    public static final n4 i;
    public static final n4 j;
    public static final n4 k;
    public static final n4 l;
    public static final n4 m;
    public static final n4 n;
    public static final n4 o;
    public static final n4 p;
    public static final n4 q;
    public static final n4 r;
    public static final n4 s;
    public static final n4 t;
    public static final n4 u;
    public static final n4 v;
    public static final n4 w;
    public static final n4 x;
    public static final n4 y;
    public static final n4 z;
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final Class f3410b;

    static {
        Class<String> cls = String.class;
        c = new n4("com.applovin.sdk.impl.isFirstRun", cls);
        Class<Boolean> cls2 = Boolean.class;
        d = new n4("com.applovin.sdk.launched_before", cls2);
        Class<Long> cls3 = Long.class;
        e = new n4("com.applovin.sdk.launch_count", cls3);
        f = new n4("com.applovin.sdk.last_launch_timestamp", cls3);
        g = new n4("com.applovin.sdk.latest_installed_version", cls);
        h = new n4("com.applovin.sdk.install_date", cls3);
        i = new n4("com.applovin.sdk.user_id", cls);
        j = new n4("com.applovin.sdk.compass_random_token", cls);
        k = new n4("com.applovin.sdk.applovin_random_token", cls);
        l = new n4("com.applovin.sdk.alart", cls);
        m = new n4("com.applovin.sdk.aleid", cls);
        n = new n4("com.applovin.sdk.device_test_group", cls);
        o = new n4("com.applovin.sdk.compliance.has_user_consent", cls2);
        p = new n4("com.applovin.sdk.compliance.is_age_restricted_user", cls2);
        q = new n4("com.applovin.sdk.compliance.is_do_not_sell", cls2);
        r = new n4("com.applovin.sdk.has_seen_but_not_accepted_privacy_policy", cls2);
        Class<Object> cls4 = Object.class;
        s = new n4("IABTCF_CmpSdkID", cls4);
        t = new n4("IABTCF_CmpSdkVersion", cls4);
        u = new n4("IABTCF_gdprApplies", cls4);
        v = new n4("IABTCF_TCString", cls);
        w = new n4("IABTCF_AddtlConsent", cls);
        x = new n4("IABTCF_VendorConsents", cls);
        y = new n4("IABTCF_VendorLegitimateInterests", cls);
        z = new n4("IABTCF_PurposeConsents", cls);
        A = new n4("IABTCF_PurposeLegitimateInterests", cls);
        B = new n4("IABTCF_SpecialFeaturesOptIns", cls);
        C = new n4("com.applovin.sdk.impl.ad.persistence.queue", cls);
        D = new n4("com.applovin.sdk.mediation.signal_providers", cls);
        E = new n4("com.applovin.sdk.mediation.auto_init_adapters", cls);
        F = new n4("com.applovin.sdk.persisted_data", cls);
        G = new n4("com.applovin.sdk.mediation.test_mode_enabled", cls2);
        H = new n4("com.applovin.sdk.mediation.should_use_applovin_adaptive_sizing_formula", cls2);
        I = new n4("com.applovin.sdk.user_agent", cls);
        J = new n4("com.applovin.sdk.last_fullscreen_ad_timestamp_ms", cls3);
        K = new n4("com.applovin.sdk.last_fullscreen_ad_duration_ms", cls3);
        L = new n4("com.applovin.sdk.app_killed_urls_from_last_ad", cls);
        M = new n4("com.applovin.sdk.app_killed_last_ad_data", cls);
        N = new n4("com.applovin.sdk.template_browser_package_name", cls);
    }

    public n4(String str, Class cls) {
        this.a = str;
        this.f3410b = cls;
    }

    public String a() {
        return this.a;
    }

    public Class b() {
        return this.f3410b;
    }

    public String toString() {
        return "Key{name='" + this.a + "', type=" + this.f3410b + '}';
    }
}
