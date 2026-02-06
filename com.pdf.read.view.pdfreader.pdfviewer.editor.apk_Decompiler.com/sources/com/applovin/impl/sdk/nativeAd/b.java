package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.a7;
import com.applovin.impl.b7;
import com.applovin.impl.l4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.a;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v5;
import com.applovin.impl.w4;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public class b extends w4 implements a.C0019a, AppLovinAdLoadListener {
    private final List A = new ArrayList();
    private final List B = new ArrayList();
    private final JSONObject g;
    private final JSONObject h;
    private final AppLovinNativeAdLoadListener i;
    private String j = "";
    private String k = "";
    private String l = "";
    private Double m = null;
    private String n = "";
    private Uri o = null;
    private Uri p = null;
    private b7 q;
    private Uri r = null;
    private Uri s = null;
    private Uri t = null;
    private Uri u = null;
    private final List v = new ArrayList();
    private final List w = new ArrayList();
    private final List x = new ArrayList();
    private final List y = new ArrayList();
    private final List z = new ArrayList();

    public b(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, k kVar) {
        super("TaskRenderNativeAd", kVar);
        this.g = jSONObject;
        this.h = jSONObject2;
        this.i = appLovinNativeAdLoadListener;
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            String string = JsonUtils.getString(jSONObject, "url", (String) null);
            if (StringUtils.isValidString(string)) {
                this.t = Uri.parse(string);
                if (o.a()) {
                    this.c.a(this.f3570b, "Processed click destination URL: " + this.t);
                }
            }
            String string2 = JsonUtils.getString(jSONObject, "fallback", (String) null);
            if (StringUtils.isValidString(string2)) {
                this.u = Uri.parse(string2);
                if (o.a()) {
                    this.c.a(this.f3570b, "Processed click destination backup URL: " + this.u);
                }
            }
            JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", (JSONArray) null);
            if (jSONArray == null) {
                return;
            }
            if (JsonUtils.getBoolean(this.g, "use_requests_for_native_ad_click_postbacks", (Boolean) this.a.a(l4.I2)).booleanValue()) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i2, (Object) null);
                    if (objectAtIndex instanceof String) {
                        String str = (String) objectAtIndex;
                        if (!TextUtils.isEmpty(str)) {
                            this.x.add(new e.a(this.a).b(str).b(false).a(false).h(f()).a());
                        }
                    }
                }
                if (o.a()) {
                    this.c.a(this.f3570b, "Processed click tracking requests: " + this.x);
                    return;
                }
                return;
            }
            try {
                this.v.addAll(JsonUtils.toList(jSONArray));
                if (o.a()) {
                    this.c.a(this.f3570b, "Processed click tracking URLs: " + this.v);
                }
            } catch (Throwable th) {
                if (o.a()) {
                    this.c.a(this.f3570b, "Failed to render click tracking URLs", th);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (o.a()) {
            this.c.a(this.f3570b, "Preparing native ad view components...");
        }
        try {
            appLovinNativeAdImpl.setUpNativeAdViewComponents();
            if (o.a()) {
                this.c.a(this.f3570b, "Successfully prepared native ad view components");
            }
            appLovinNativeAdImpl.getAdEventTracker().h();
            this.i.onNativeAdLoaded(appLovinNativeAdImpl);
        } catch (Throwable th) {
            if (o.a()) {
                this.c.a(this.f3570b, "Failed to prepare native ad view components", th);
            }
            b(th.getMessage());
            this.a.E().a(this.f3570b, "prepareNativeComponents", th);
        }
    }

    private void c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread(new C3419BsUTWEAMAI(8, this, appLovinNativeAdImpl));
    }

    private void e() {
        AppLovinNativeAdImpl build = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.g), JsonUtils.shallowCopy(this.h), this.a).setTitle(this.j).setAdvertiser(this.k).setBody(this.l).setCallToAction(this.n).setStarRating(this.m).setIconUri(this.o).setMainImageUri(this.p).setPrivacyIconUri(this.r).setVastAd(this.q).setPrivacyDestinationUri(this.s).setClickDestinationUri(this.t).setClickDestinationBackupUri(this.u).setClickTrackingUrls(this.v).setJsTrackers(this.w).setClickTrackingRequests(this.x).setImpressionRequests(this.y).setViewableMRC50Requests(this.z).setViewableMRC100Requests(this.A).setViewableVideo50Requests(this.B).build();
        build.getAdEventTracker().e();
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Starting cache task for type: " + build.getType() + "...");
        }
        this.a.q0().a((w4) new a(build, this.a, this), r5.b.CORE);
    }

    private boolean f() {
        return JsonUtils.getBoolean(this.g, "fire_native_ad_postbacks_from_webview", (Boolean) this.a.a(l4.H2)).booleanValue();
    }

    public void adReceived(AppLovinAd appLovinAd) {
        if (o.a()) {
            this.c.a(this.f3570b, "VAST ad rendered successfully");
        }
        this.q = (b7) appLovinAd;
        e();
    }

    public void failedToReceiveAd(int i2) {
        if (o.a()) {
            this.c.b(this.f3570b, "VAST ad failed to render");
        }
        e();
    }

    /* JADX WARNING: type inference failed for: r3v0 */
    /* JADX WARNING: type inference failed for: r3v7, types: [org.json.JSONObject, java.lang.String] */
    /* JADX WARNING: type inference failed for: r3v8 */
    public void run() {
        ? r3 = 0;
        String string = JsonUtils.getString(this.g, "privacy_icon_url", (String) null);
        if (URLUtil.isValidUrl(string)) {
            this.r = Uri.parse(string);
        }
        String string2 = JsonUtils.getString(this.g, CampaignEx.JSON_KEY_PRIVACY_URL, (String) null);
        if (URLUtil.isValidUrl(string2)) {
            this.s = Uri.parse(string2);
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(this.g, "ortb_response", (JSONObject) null);
        if (jSONObject == null || jSONObject.length() == 0) {
            if (o.a()) {
                o oVar = this.c;
                String str = this.f3570b;
                oVar.b(str, "No oRtb response provided: " + this.g);
            }
            b("No oRtb response provided");
            return;
        }
        String string3 = JsonUtils.getString(jSONObject, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, (String) null);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "value", (JSONObject) null);
        if (o.a()) {
            C3038OoooO.OooOOO0("Rendering native ad for oRTB version: ", string3, this.c, this.f3570b);
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
        a(JsonUtils.getJSONObject(jSONObject3, "link", (JSONObject) null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, "assets", (JSONArray) null);
        if (jSONArray == null || jSONArray.length() == 0) {
            if (o.a()) {
                o oVar2 = this.c;
                String str2 = this.f3570b;
                oVar2.b(str2, "Unable to retrieve assets - failing ad load: " + this.g);
            }
            b("Unable to retrieve assets");
            return;
        }
        String str3 = "";
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) null);
            if (jSONObject4.has("title")) {
                this.j = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "title", (JSONObject) null), "text", (String) null);
                if (o.a()) {
                    o oVar3 = this.c;
                    String str4 = this.f3570b;
                    oVar3.a(str4, "Processed title: " + this.j);
                }
            } else if (jSONObject4.has("link")) {
                a(JsonUtils.getJSONObject(jSONObject4, "link", (JSONObject) null));
            } else if (jSONObject4.has("img")) {
                int i3 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "img", (JSONObject) null);
                int i4 = JsonUtils.getInt(jSONObject5, "type", -1);
                String string4 = JsonUtils.getString(jSONObject5, "url", (String) null);
                if (i4 == 1 || 3 == i3) {
                    this.o = Uri.parse(string4);
                    if (o.a()) {
                        o oVar4 = this.c;
                        String str5 = this.f3570b;
                        oVar4.a(str5, "Processed icon URL: " + this.o);
                    }
                } else if (i4 == 3 || 2 == i3) {
                    this.p = Uri.parse(string4);
                    if (o.a()) {
                        o oVar5 = this.c;
                        String str6 = this.f3570b;
                        oVar5.a(str6, "Processed main image URL: " + this.p);
                    }
                } else {
                    if (o.a()) {
                        o oVar6 = this.c;
                        String str7 = this.f3570b;
                        oVar6.k(str7, "Unrecognized image: " + jSONObject4);
                    }
                    int i5 = JsonUtils.getInt(jSONObject5, "w", -1);
                    int i6 = JsonUtils.getInt(jSONObject5, "h", -1);
                    if (i5 <= 0 || i6 <= 0) {
                        if (o.a()) {
                            this.c.k(this.f3570b, "Skipping...");
                        }
                    } else if (((double) (((float) i5) / ((float) i6))) > 1.0d) {
                        if (o.a()) {
                            this.c.a(this.f3570b, C5436HISPj7KHQ7.BsUTWEAMAI(i5, i6, "Inferring main image from ", "x", "..."));
                        }
                        this.p = Uri.parse(string4);
                    } else {
                        if (o.a()) {
                            this.c.a(this.f3570b, C5436HISPj7KHQ7.BsUTWEAMAI(i5, i6, "Inferring icon image from ", "x", "..."));
                        }
                        this.o = Uri.parse(string4);
                    }
                }
            } else if (jSONObject4.has("video")) {
                String string5 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", (JSONObject) null), "vasttag", (String) null);
                if (StringUtils.isValidString(string5)) {
                    if (o.a()) {
                        this.c.a(this.f3570b, "Processed VAST video");
                    }
                } else if (o.a()) {
                    o oVar7 = this.c;
                    String str8 = this.f3570b;
                    oVar7.k(str8, "Ignoring invalid \"vasttag\" for video: " + jSONObject4);
                }
                str3 = string5;
            } else if (jSONObject4.has("data")) {
                int i7 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", (JSONObject) null);
                int i8 = JsonUtils.getInt(jSONObject6, "type", -1);
                String string6 = JsonUtils.getString(jSONObject6, "value", (String) null);
                if (i8 == 1 || i7 == 8) {
                    this.k = string6;
                    if (o.a()) {
                        o oVar8 = this.c;
                        String str9 = this.f3570b;
                        oVar8.a(str9, "Processed advertiser: " + this.k);
                    }
                } else if (i8 == 2 || i7 == 4) {
                    this.l = string6;
                    if (o.a()) {
                        o oVar9 = this.c;
                        String str10 = this.f3570b;
                        oVar9.a(str10, "Processed body: " + this.l);
                    }
                } else if (i8 == 12 || i7 == 5) {
                    this.n = string6;
                    if (o.a()) {
                        o oVar10 = this.c;
                        String str11 = this.f3570b;
                        oVar10.a(str11, "Processed cta: " + this.n);
                    }
                } else if (i8 == 3 || i7 == 6) {
                    double a = a7.a(string6, -1.0d);
                    if (a != -1.0d) {
                        this.m = Double.valueOf(a);
                        if (o.a()) {
                            o oVar11 = this.c;
                            String str12 = this.f3570b;
                            oVar11.a(str12, "Processed star rating: " + this.m);
                        }
                    } else if (o.a()) {
                        C3038OoooO.OooOOO0("Received invalid star rating: ", string6, this.c, this.f3570b);
                    }
                } else if (o.a()) {
                    o oVar12 = this.c;
                    String str13 = this.f3570b;
                    oVar12.k(str13, "Skipping unsupported data: " + jSONObject4);
                }
            } else if (o.a()) {
                o oVar13 = this.c;
                String str14 = this.f3570b;
                oVar13.b(str14, "Unsupported asset object: " + jSONObject4);
            }
        }
        String string7 = JsonUtils.getString(jSONObject3, "jstracker", (String) null);
        if (StringUtils.isValidString(string7)) {
            this.w.add(string7);
            if (o.a()) {
                C3038OoooO.OooOOO0("Processed jstracker: ", string7, this.c, this.f3570b);
            }
        }
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", (JSONArray) null);
        if (jSONArray2 != null) {
            for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray2, i9, (Object) null);
                if (objectAtIndex instanceof String) {
                    String str15 = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str15)) {
                        this.y.add(new e.a(this.a).b(str15).b(false).a(false).h(f()).a());
                        if (o.a()) {
                            C3038OoooO.OooOOO0("Processed imptracker URL: ", str15, this.c, this.f3570b);
                        }
                    }
                }
            }
        }
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", (JSONArray) null);
        if (jSONArray3 != null) {
            int i10 = 0;
            while (i10 < jSONArray3.length()) {
                JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray3, i10, (JSONObject) r3);
                int i11 = JsonUtils.getInt(jSONObject7, NotificationCompat.CATEGORY_EVENT, -1);
                int i12 = JsonUtils.getInt(jSONObject7, "method", -1);
                String string8 = JsonUtils.getString(jSONObject7, "url", r3);
                if (!TextUtils.isEmpty(string8)) {
                    if (i12 == 1 || i12 == 2) {
                        if (i12 != 2 || !string8.startsWith("<script")) {
                            e b2 = new e.a(this.a).b(string8).b(false).a(false).h(f() || i12 == 2).a();
                            if (i11 == 1) {
                                this.y.add(b2);
                                if (o.a()) {
                                    C3038OoooO.OooOOO0("Processed impression URL: ", string8, this.c, this.f3570b);
                                }
                            } else if (i11 == 2) {
                                this.z.add(b2);
                                if (o.a()) {
                                    C3038OoooO.OooOOO0("Processed viewable MRC50 URL: ", string8, this.c, this.f3570b);
                                }
                            } else if (i11 == 3) {
                                this.A.add(b2);
                                if (o.a()) {
                                    C3038OoooO.OooOOO0("Processed viewable MRC100 URL: ", string8, this.c, this.f3570b);
                                }
                            } else {
                                if (i11 == 4) {
                                    this.B.add(b2);
                                    if (o.a()) {
                                        C3038OoooO.OooOOO0("Processed viewable video 50 URL: ", string8, this.c, this.f3570b);
                                    }
                                } else if (i11 == 555) {
                                    if (o.a()) {
                                        C3038OoooO.OooOOO0("Ignoring processing of OMID URL: ", string8, this.c, this.f3570b);
                                    }
                                } else if (o.a()) {
                                    o oVar14 = this.c;
                                    String str16 = this.f3570b;
                                    oVar14.b(str16, "Unsupported event tracker: " + jSONObject7);
                                }
                                i10++;
                                r3 = 0;
                            }
                            i10++;
                            r3 = 0;
                        } else {
                            this.w.add(string8);
                        }
                    } else if (o.a()) {
                        o oVar15 = this.c;
                        String str17 = this.f3570b;
                        oVar15.b(str17, "Unsupported method for event tracker: " + jSONObject7);
                    }
                }
                i10++;
                r3 = 0;
            }
        }
        if (StringUtils.isValidString(str3)) {
            if (o.a()) {
                this.c.a(this.f3570b, "Processing VAST video...");
            }
            this.a.q0().a((w4) v5.a(str3, JsonUtils.shallowCopy(this.g), JsonUtils.shallowCopy(this.h), this, this.a));
            return;
        }
        e();
    }

    private void b(String str) {
        this.i.onNativeAdLoadFailed(new AppLovinError(-6, str));
    }

    public void a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (o.a()) {
            this.c.a(this.f3570b, "Successfully cached and loaded ad");
        }
        c(appLovinNativeAdImpl);
    }
}
