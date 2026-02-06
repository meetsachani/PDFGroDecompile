package com.applovin.impl.sdk.ad;

import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import com.applovin.impl.a7;
import com.applovin.impl.a8;
import com.applovin.impl.adview.e;
import com.applovin.impl.adview.m;
import com.applovin.impl.b1;
import com.applovin.impl.b4;
import com.applovin.impl.d4;
import com.applovin.impl.k0;
import com.applovin.impl.l4;
import com.applovin.impl.q7;
import com.applovin.impl.s3;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v4;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.mbridge.msdk.foundation.download.Command;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o00OOO.eyd3OXAZgV;
import oOOO0O0O.o00ooo0O.C3434BsUTWEAMAI;
import oOOO0O0O.o00ooo0O.C3435DxDJysLV5r;
import oOOO0O0O.o00ooo0O.C3436HISPj7KHQ7;
import oOOO0O0O.o00ooo0O.C3437Wja3o2vx62;
import oOOO0O0O.o00ooo0O.C3438eyd3OXAZgV;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class b extends AppLovinAdImpl implements d4 {
    private final List d = CollectionUtils.synchronizedList();
    private final AtomicBoolean e = new AtomicBoolean();
    private final AtomicBoolean f = new AtomicBoolean();
    private final AtomicReference g = new AtomicReference();
    private final Bundle h = new Bundle();
    private String i;
    private int j;
    private String k;
    private d l;

    /* renamed from: com.applovin.impl.sdk.ad.b$b  reason: collision with other inner class name */
    public enum C0017b {
        UNSPECIFIED,
        DISMISS,
        DO_NOT_DISMISS
    }

    public enum c {
        DEFAULT,
        ACTIVITY_PORTRAIT,
        ACTIVITY_LANDSCAPE
    }

    public class d {
        public final int a;

        /* renamed from: b  reason: collision with root package name */
        public final int f3493b;
        public final int c;
        public final int d;
        public final int e;

        private d() {
            this.a = AppLovinSdkUtils.dpToPx(k.o(), b.this.p());
            this.f3493b = AppLovinSdkUtils.dpToPx(k.o(), b.this.r());
            this.c = AppLovinSdkUtils.dpToPx(k.o(), b.this.n());
            this.d = AppLovinSdkUtils.dpToPx(k.o(), ((Integer) b.this.sdk.a(l4.h1)).intValue());
            this.e = AppLovinSdkUtils.dpToPx(k.o(), ((Integer) b.this.sdk.a(l4.g1)).intValue());
        }
    }

    public enum e {
        RESIZE_ASPECT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    public b(JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
        super(jSONObject, jSONObject2, kVar);
    }

    private List O() {
        return getIntegerListFromAdObject("multi_close_style", (List<Integer>) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List i(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Map m(v4 v4Var) {
        try {
            return JsonUtils.toStringMap(v4Var.a("http_headers_for_postbacks", new JSONObject()));
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ q7 p(v4 v4Var) {
        return new q7(v4Var.a("video_button_properties", (JSONObject) null), this.sdk);
    }

    private String s0() {
        String stringFromAdObject = getStringFromAdObject("video_end_url", (String) null);
        if (stringFromAdObject != null) {
            return stringFromAdObject.replace("{CLCODE}", getClCode());
        }
        return null;
    }

    public b1 A() {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (b1) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(22));
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("custom_tabs_settings", (JSONObject) null);
        if (jsonObjectFromAdObject != null) {
            return new b1(jsonObjectFromAdObject);
        }
        return null;
    }

    public List A0() {
        return CollectionUtils.explode(getStringFromAdObject("wls", ""));
    }

    public List B() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 2));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("custom_tabs_tab_hidden_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public void B0() {
        this.j++;
    }

    public List C() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 8));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public boolean C0() {
        return getBooleanFromAdObject("aocve", (Boolean) this.sdk.a(l4.Q5));
    }

    public List D() {
        return getStringListFromAdObject("custom_tabs_warmup_urls", Collections.emptyList());
    }

    public boolean D0() {
        return getBooleanFromAdObject("is_adaptive_ad", Boolean.FALSE);
    }

    public boolean E() {
        return getBooleanFromAdObject("dismiss_on_skip", Boolean.FALSE);
    }

    public boolean E0() {
        return this.j > 0;
    }

    public String F() {
        return this.i;
    }

    public boolean F0() {
        return getBooleanFromAdObject("bvde", (Boolean) this.sdk.a(l4.F5));
    }

    public int G() {
        return getIntFromAdObject("poststitial_dismiss_forward_delay_millis", -1);
    }

    public boolean G0() {
        return getBooleanFromAdObject("lhs_close_button", (Boolean) this.sdk.a(l4.J1));
    }

    public int H() {
        return getIntFromAdObject("poststitial_shown_forward_delay_millis", -1);
    }

    public boolean H0() {
        return getBooleanFromAdObject("custom_tabs_client_warmup_enabled", Boolean.FALSE);
    }

    public int I() {
        return a7.a(getIntFromAdObject("graphic_completion_percent", -1), 90);
    }

    public boolean I0() {
        return getBooleanFromAdObject("custom_tabs_enabled", Boolean.FALSE);
    }

    public List J() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 5));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("imp_urls", new JSONObject()), getClCode(), (Map) null, (String) null, T(), Z0(), this.sdk);
        }
        return a2;
    }

    public boolean J0() {
        return getBooleanFromAdObject("forward_lifecycle_events_to_webview", Boolean.FALSE);
    }

    public int K() {
        return getIntFromAdObject("mdafra", ((Integer) this.sdk.a(l4.P0)).intValue());
    }

    public boolean K0() {
        return getBooleanFromAdObject("gase", Boolean.FALSE);
    }

    public boolean L() {
        return getBooleanFromAdObject("playback_requires_user_action", Boolean.TRUE);
    }

    public boolean L0() {
        return getBooleanFromAdObject("lock_current_orientation", Boolean.FALSE);
    }

    public String M() {
        return getStringFromFullResponse("event_id", (String) null);
    }

    public abstract boolean M0();

    public List N() {
        List<Integer> O = O();
        if (O == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(O.size());
        for (Integer intValue : O) {
            arrayList.add(a(intValue.intValue()));
        }
        return arrayList;
    }

    public AtomicBoolean N0() {
        return this.e;
    }

    public boolean O0() {
        return getBooleanFromAdObject("lhs_skip_button", (Boolean) this.sdk.a(l4.W1));
    }

    public List P() {
        return getIntegerListFromAdObject("multi_close_delay_graphic", (List<Integer>) null);
    }

    public boolean P0() {
        return getBooleanFromAdObject("video_clickable", Boolean.FALSE);
    }

    public Uri Q() {
        String stringFromAdObject = getStringFromAdObject("mute_image", "https://assets.applovin.com/sound_off.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    public abstract boolean Q0();

    public List R() {
        String stringFromAdObject = getStringFromAdObject("optional_html_resources", (String) null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.emptyList();
    }

    public boolean R0() {
        return getBooleanFromAdObject("web_contents_debugging_enabled", Boolean.valueOf(a7.h(k.o()) || a7.f(k.o()) || ((Boolean) this.sdk.a(l4.V5)).booleanValue()));
    }

    public abstract String S();

    public abstract void S0();

    public Map T() {
        HashMap hashMap = new HashMap();
        try {
            v4 v4Var = this.synchronizedAdObject;
            hashMap.putAll(v4Var != null ? (Map) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(21)) : JsonUtils.toStringMap(getJsonObjectFromAdObject("http_headers_for_postbacks", new JSONObject())));
        } catch (JSONException e2) {
            this.sdk.O();
            if (o.a()) {
                this.sdk.O().a("DirectAd", "Failed to retrieve http headers for postbacks", e2);
            }
        }
        if (getBooleanFromAdObject("use_webview_ua_for_postbacks", Boolean.FALSE)) {
            hashMap.put(Command.HTTP_HEADER_USER_AGENT, a8.a());
        }
        return hashMap;
    }

    public boolean T0() {
        return getBooleanFromAdObject("should_apply_mute_setting_to_poststitial", Boolean.FALSE);
    }

    public C0017b U() {
        String stringFromAdObject = getStringFromAdObject("poststitial_dismiss_type", (String) null);
        if (StringUtils.isValidString(stringFromAdObject)) {
            if ("dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return C0017b.DISMISS;
            }
            if ("no_dismiss".equalsIgnoreCase(stringFromAdObject)) {
                return C0017b.DO_NOT_DISMISS;
            }
        }
        return C0017b.UNSPECIFIED;
    }

    public boolean U0() {
        return getBooleanFromAdObject("should_apply_web_view_settings_to_web_view_button", (Boolean) this.sdk.a(l4.Z5));
    }

    public int V() {
        return getColorFromAdObject("postitial_progress_bar_color", -922746881);
    }

    public boolean V0() {
        v4 v4Var = this.synchronizedAdObject;
        return v4Var != null ? ((Boolean) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(18))).booleanValue() : JsonUtils.getBoolean(getJsonObjectFromAdObject("video_button_properties", (JSONObject) null), "should_cache_video_button_html_assets", Boolean.FALSE).booleanValue();
    }

    public long W() {
        return getLongFromAdObject("postitial_progress_bar_total_ms", -1);
    }

    public boolean W0() {
        return this.f.get();
    }

    public List X() {
        return getStringListFromAdObject("pbpn", this.sdk.c(l4.k6));
    }

    public boolean X0() {
        return getBooleanFromAdObject("custom_tabs_should_track_events", Boolean.FALSE);
    }

    public long Y() {
        long longFromAdObject = getLongFromAdObject("report_reward_duration", -1);
        if (longFromAdObject >= 0) {
            return TimeUnit.SECONDS.toMillis(longFromAdObject);
        }
        return -1;
    }

    public boolean Y0() {
        return getBooleanFromAdObject("serfaad", (Boolean) this.sdk.a(l4.O0));
    }

    public int Z() {
        return getIntFromAdObject("report_reward_percent", -1);
    }

    public boolean Z0() {
        return getBooleanFromAdObject("fire_postbacks_from_webview", Boolean.FALSE);
    }

    public List a0() {
        String stringFromAdObject = getStringFromAdObject("required_html_resources", (String) null);
        return stringFromAdObject != null ? CollectionUtils.explode(stringFromAdObject) : Collections.emptyList();
    }

    public boolean a1() {
        return getBooleanFromAdObject("should_forward_close_button_tapped_to_poststitial", Boolean.FALSE);
    }

    public int b0() {
        return this.j;
    }

    public boolean b1() {
        return getBooleanFromAdObject("fmsstwvoar", Boolean.FALSE);
    }

    public void c(String str) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.a((C1505Wja3o2vx62) new C3436HISPj7KHQ7(str, 1));
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(getJsonObjectFromAdObject("video_button_properties", (JSONObject) null), "video_button_html", str);
        }
    }

    public List c0() {
        String stringFromAdObject = getStringFromAdObject("resource_cache_prefix", (String) null);
        ArrayList arrayList = stringFromAdObject != null ? new ArrayList(CollectionUtils.explode(stringFromAdObject)) : new ArrayList(this.sdk.c(l4.G0));
        if (a7.h(k.o())) {
            arrayList.add("https://p.applov.in/");
        }
        return arrayList;
    }

    public boolean c1() {
        return getBooleanFromAdObject("sftbpn", Boolean.FALSE);
    }

    public List d(MotionEvent motionEvent, boolean z, boolean z2) {
        List<String> stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        Map a2 = a(motionEvent, z, z2);
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        for (String replace : stringListFromAdObject) {
            arrayList.add(StringUtils.replace(replace, a2));
        }
        return arrayList;
    }

    public List d0() {
        return getStringListFromAdObject("rea", a0());
    }

    public boolean d1() {
        return getBooleanFromAdObject("fvcetwv", Boolean.FALSE);
    }

    public List e() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 1));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("ad_closed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public e.a e0() {
        int intFromAdObject = getIntFromAdObject("skip_style", -1);
        return intFromAdObject == -1 ? q() : a(intFromAdObject);
    }

    public boolean e1() {
        return getBooleanFromAdObject("avoms", Boolean.FALSE);
    }

    public long f() {
        return getLongFromAdObject("ad_dismiss_delay_on_app_launch_ms", TimeUnit.SECONDS.toMillis(3));
    }

    public List f0() {
        return getStringListFromAdObject("substrings_for_disabled_click_logic", Collections.emptyList());
    }

    public boolean f1() {
        return getBooleanFromAdObject("report_reward_percent_include_close_delay", Boolean.TRUE);
    }

    public long g() {
        return getLongFromAdObject("ad_reshow_delay_on_app_launch_ms", -1);
    }

    public c g0() {
        c cVar = c.DEFAULT;
        String upperCase = getStringFromAdObject("ad_target", cVar.toString()).toUpperCase(Locale.ENGLISH);
        return "ACTIVITY_PORTRAIT".equalsIgnoreCase(upperCase) ? c.ACTIVITY_PORTRAIT : "ACTIVITY_LANDSCAPE".equalsIgnoreCase(upperCase) ? c.ACTIVITY_LANDSCAPE : cVar;
    }

    public boolean g1() {
        return getBooleanFromAdObject("require_interaction_for_click", Boolean.FALSE);
    }

    public abstract s3 getAdEventTracker();

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", (String) null);
    }

    public Bundle getDirectDownloadParameters() {
        v4 v4Var = this.synchronizedAdObject;
        return v4Var != null ? (Bundle) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(23)) : JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", (JSONObject) null));
    }

    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", (String) null);
    }

    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", (String) null);
    }

    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    public List getOpenMeasurementVerificationScriptResources() {
        List a2;
        C3437Wja3o2vx62 wja3o2vx62 = new C3437Wja3o2vx62(this, 10);
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3435DxDJysLV5r(wja3o2vx62, 0));
        }
        synchronized (this.adObjectLock) {
            a2 = a(getJsonArrayFromAdObject("omid_verification_script_resources", (JSONArray) null));
        }
        return a2;
    }

    public List getPrivacySandboxImpressionAttributionUrls() {
        List<String> stringListFromAdObject = getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
        if (stringListFromAdObject.isEmpty()) {
            return stringListFromAdObject;
        }
        ArrayList arrayList = new ArrayList(stringListFromAdObject.size());
        String clCode = getClCode();
        for (String replace : stringListFromAdObject) {
            arrayList.add(replace.replace("{CLCODE}", clCode));
        }
        return arrayList;
    }

    public Bundle h() {
        return this.h;
    }

    public String h0() {
        return this.k;
    }

    public boolean h1() {
        return getBooleanFromAdObject("sruifwvc", Boolean.FALSE);
    }

    public String i0() {
        return getStringFromAdObject("tmas", (String) this.sdk.a(l4.k4));
    }

    public boolean i1() {
        return g() >= 0;
    }

    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    public abstract boolean isOpenMeasurementEnabled();

    public List j() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 9));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("app_killed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public Uri j0() {
        String stringFromAdObject = getStringFromAdObject("unmute_image", "https://assets.applovin.com/sound_on.png");
        if (StringUtils.isValidString(stringFromAdObject)) {
            return Uri.parse(stringFromAdObject);
        }
        return null;
    }

    public boolean j1() {
        return getBooleanFromAdObject("respect_adview_fully_watched", Boolean.FALSE);
    }

    public String k0() {
        v4 v4Var = this.synchronizedAdObject;
        return v4Var != null ? (String) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(24)) : JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", (JSONObject) null), "video_button_base_url", RemoteSettings.FORWARD_SLASH_STRING);
    }

    public boolean k1() {
        return getBooleanFromAdObject("sscomt", Boolean.FALSE);
    }

    public List l() {
        return this.d;
    }

    public String l0() {
        v4 v4Var = this.synchronizedAdObject;
        return v4Var != null ? (String) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(20)) : JsonUtils.getString(getJsonObjectFromAdObject("video_button_properties", (JSONObject) null), "video_button_html", "");
    }

    public boolean l1() {
        return getBooleanFromAdObject("sudbia", (Boolean) this.sdk.a(l4.j6));
    }

    public abstract Uri m();

    public q7 m0() {
        v4 v4Var = this.synchronizedAdObject;
        return v4Var != null ? (q7) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 0)) : new q7(getJsonObjectFromAdObject("video_button_properties", (JSONObject) null), this.sdk);
    }

    public boolean m1() {
        return getBooleanFromAdObject("upiosp", Boolean.FALSE);
    }

    public int n() {
        return getIntFromAdObject("close_button_horizontal_margin", ((Integer) this.sdk.a(l4.K1)).intValue());
    }

    public abstract Uri n0();

    public long o0() {
        return getLongFromAdObject("close_delay", 0);
    }

    public long p0() {
        return TimeUnit.SECONDS.toMillis(getLongFromAdObject("close_delay_max_buffering_time_seconds", 5));
    }

    public e.a q() {
        List O = O();
        int intFromAdObject = getIntFromAdObject("close_style", (O == null || O.size() <= 0) ? -1 : ((Integer) O.get(0)).intValue());
        return intFromAdObject == -1 ? a(hasVideoUrl()) : a(intFromAdObject);
    }

    public int q0() {
        return a7.a(getIntFromAdObject("video_completion_percent", -1));
    }

    public int r() {
        return getIntFromAdObject("close_button_top_margin", ((Integer) this.sdk.a(l4.M1)).intValue());
    }

    public List r0() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 6));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("video_end_urls", new JSONObject()), getClCode(), s0(), this.sdk);
        }
        return a2;
    }

    public long s() {
        List P = P();
        long longFromAdObject = getLongFromAdObject("close_delay_graphic", (P == null || P.size() <= 0) ? 0 : (long) ((Integer) P.get(0)).intValue());
        if (longFromAdObject == -1 || longFromAdObject == -2) {
            return 0;
        }
        return longFromAdObject;
    }

    public int t() {
        return getColorFromAdObject("countdown_color", -922746881);
    }

    public e t0() {
        String stringFromAdObject = getStringFromAdObject("video_gravity", (String) null);
        return ViewHierarchyConstants.DIMENSION_TOP_KEY.equals(stringFromAdObject) ? e.TOP : "bottom".equals(stringFromAdObject) ? e.BOTTOM : "left".equals(stringFromAdObject) ? e.LEFT : TtmlNode.RIGHT.equals(stringFromAdObject) ? e.RIGHT : e.RESIZE_ASPECT;
    }

    public int u() {
        return getIntFromAdObject("countdown_length", 0);
    }

    public int u0() {
        return getColorFromAdObject("progress_bar_color", -922746881);
    }

    public Bundle v() {
        Map map;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            map = (Map) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 12));
        } else {
            try {
                map = JsonUtils.toStringMap(getJsonObjectFromAdObject("custom_tabs_http_headers", new JSONObject()));
            } catch (JSONException e2) {
                this.sdk.O();
                if (o.a()) {
                    this.sdk.O().a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e2);
                }
                map = new HashMap();
            }
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : map.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        if (getBooleanFromAdObject("custom_tabs_should_use_webview_ua", Boolean.FALSE)) {
            bundle.putString(Command.HTTP_HEADER_USER_AGENT, a8.a());
        }
        return bundle;
    }

    public boolean v0() {
        return getBooleanFromAdObject("progress_bar_enabled", Boolean.FALSE);
    }

    public List w() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 4));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public abstract Uri w0();

    public List x() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 3));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public int x0() {
        return getIntFromAdObject("whalt", a7.a(getSize()) ? 1 : ((Boolean) this.sdk.a(l4.y5)).booleanValue() ? 0 : -1);
    }

    public List y() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 7));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public m y0() {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (m) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(19));
        }
        JSONObject jsonObjectFromAdObject = getJsonObjectFromAdObject("web_view_settings", (JSONObject) null);
        if (jsonObjectFromAdObject != null) {
            return new m(jsonObjectFromAdObject);
        }
        return null;
    }

    public List z() {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3437Wja3o2vx62(this, 11));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
        }
        return a2;
    }

    public List z0() {
        return CollectionUtils.explode(getStringFromAdObject("wlh", (String) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List f(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_finished_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List g(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_started_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ b1 h(v4 v4Var) {
        JSONObject a2 = v4Var.a("custom_tabs_settings", (JSONObject) null);
        if (a2 != null) {
            return new b1(a2);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List l(v4 v4Var) {
        return a7.a(v4Var.a("imp_urls", new JSONObject()), getClCode(), (Map) null, (String) null, T(), Z0(), this.sdk);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ m r(v4 v4Var) {
        JSONObject a2 = v4Var.a("web_view_settings", (JSONObject) null);
        if (a2 != null) {
            return new m(a2);
        }
        return null;
    }

    public void a(String str) {
        this.i = str;
    }

    public void b(String str) {
        this.k = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            try {
                URL url = new URL(JsonUtils.getString(jSONObject, "url", (String) null));
                String string = JsonUtils.getString(jSONObject, "vendor_key", (String) null);
                String string2 = JsonUtils.getString(jSONObject, "parameters", (String) null);
                if (!StringUtils.isValidString(string) || !StringUtils.isValidString(string2)) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                    i2++;
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                    i2++;
                }
            } catch (Throwable th) {
                this.sdk.O();
                if (o.a()) {
                    this.sdk.O().a("DirectAd", "Failed to parse OMID verification script resource", th);
                }
            }
        }
        return arrayList;
    }

    public void b(boolean z) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.a("html_resources_cached", z);
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putBoolean(this.adObject, "html_resources_cached", z);
        }
    }

    public b4 i() {
        return (b4) this.g.getAndSet((Object) null);
    }

    public String k() {
        String stringFromAdObject = getStringFromAdObject("base_url", RemoteSettings.FORWARD_SLASH_STRING);
        if ("null".equalsIgnoreCase(stringFromAdObject)) {
            return null;
        }
        return stringFromAdObject;
    }

    public d o() {
        if (this.l == null) {
            this.l = new d();
        }
        return this.l;
    }

    public int p() {
        return getIntFromAdObject("close_button_size", ((Integer) this.sdk.a(l4.L1)).intValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List q(v4 v4Var) {
        return a7.a(v4Var.a("video_end_urls", new JSONObject()), getClCode(), s0(), this.sdk);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List d(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_aborted_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List e(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_navigation_failed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List j(v4 v4Var) {
        return a7.a(v4Var.a("custom_tabs_tab_shown_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    public long c() {
        return getLongFromAdObject("batfort", TimeUnit.SECONDS.toMillis(1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List b(v4 v4Var) {
        return a7.a(v4Var.a("app_killed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    private String c(MotionEvent motionEvent, boolean z, boolean z2) {
        String stringFromAdObject = getStringFromAdObject("click_tracking_url", (String) null);
        Map a2 = a(motionEvent, z, z2);
        if (stringFromAdObject != null) {
            return StringUtils.replace(stringFromAdObject, a2);
        }
        return null;
    }

    public void d() {
        this.f.set(true);
    }

    private List b(MotionEvent motionEvent, boolean z, boolean z2) {
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3438eyd3OXAZgV(this, motionEvent, z, z2));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), a(motionEvent, z, z2), c(motionEvent, z, z2), T(), Z0(), this.sdk);
        }
        return a2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Map c(v4 v4Var) {
        try {
            return JsonUtils.toStringMap(v4Var.a("custom_tabs_http_headers", new JSONObject()));
        } catch (JSONException e2) {
            this.sdk.O();
            if (o.a()) {
                this.sdk.O().a("DirectAd", "Failed to retrieve http headers for Custom Tabs", e2);
            }
            return new HashMap();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List a(C0761HISPj7KHQ7 hISPj7KHQ7, v4 v4Var) {
        return (List) hISPj7KHQ7.apply(v4Var.a("omid_verification_script_resources", (JSONArray) null));
    }

    public void c(Uri uri) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("unmute_image", uri.toString());
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "unmute_image", uri.toString());
        }
    }

    public void a(Uri uri) {
        this.d.add(uri);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List a(v4 v4Var) {
        return a7.a(v4Var.a("ad_closed_urls", new JSONObject()), getClCode(), (String) null, this.sdk);
    }

    public List b(MotionEvent motionEvent, boolean z) {
        List list;
        List a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            list = (List) v4Var.a((C0761HISPj7KHQ7) new C3434BsUTWEAMAI((Object) this, (Object) motionEvent, z));
        } else {
            synchronized (this.adObjectLock) {
                a2 = a7.a(getJsonObjectFromAdObject("video_click_tracking_urls", new JSONObject()), a(motionEvent, true, z), (String) null, T(), Z0(), this.sdk);
            }
            list = a2;
        }
        return list.isEmpty() ? b(motionEvent, true, z) : list;
    }

    public List a(MotionEvent motionEvent, boolean z) {
        return b(motionEvent, false, z);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List a(MotionEvent motionEvent, boolean z, boolean z2, v4 v4Var) {
        return a7.a(v4Var.a("click_tracking_urls", new JSONObject()), a(motionEvent, z, z2), c(motionEvent, z, z2), T(), Z0(), this.sdk);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List a(MotionEvent motionEvent, boolean z, v4 v4Var) {
        return a7.a(v4Var.a("video_click_tracking_urls", new JSONObject()), a(motionEvent, true, z), (String) null, T(), Z0(), this.sdk);
    }

    public void b(Uri uri) {
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            v4Var.b("mute_image", uri.toString());
            return;
        }
        synchronized (this.adObjectLock) {
            JsonUtils.putString(this.adObject, "mute_image", uri.toString());
        }
    }

    private Map a(MotionEvent motionEvent, boolean z, boolean z2) {
        Point b2 = k0.b(k.o());
        HashMap hashMap = new HashMap(7);
        hashMap.put("{CLCODE}", getClCode());
        float f2 = -1.0f;
        hashMap.put("{CLICK_X}", String.valueOf(motionEvent != null ? motionEvent.getRawX() : -1.0f));
        if (motionEvent != null) {
            f2 = motionEvent.getRawY();
        }
        hashMap.put("{CLICK_Y}", String.valueOf(f2));
        hashMap.put("{SCREEN_WIDTH}", String.valueOf(b2.x));
        hashMap.put("{SCREEN_HEIGHT}", String.valueOf(b2.y));
        hashMap.put("{IS_VIDEO_CLICK}", String.valueOf(z));
        hashMap.put("{IS_INSTALL}", String.valueOf(z2));
        return hashMap;
    }

    public void a(b4 b4Var) {
        this.g.set(b4Var);
    }

    private e.a a(boolean z) {
        return z ? e.a.WHITE_ON_TRANSPARENT : e.a.WHITE_ON_BLACK;
    }

    public e.a a(int i2) {
        if (i2 == 1) {
            return e.a.WHITE_ON_TRANSPARENT;
        }
        if (i2 == 2) {
            return e.a.INVISIBLE;
        }
        if (i2 == 3) {
            return e.a.TRANSPARENT_SKIP;
        }
        return e.a.WHITE_ON_BLACK;
    }
}
