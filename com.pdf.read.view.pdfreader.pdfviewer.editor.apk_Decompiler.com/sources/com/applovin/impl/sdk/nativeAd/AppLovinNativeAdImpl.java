package com.applovin.impl.sdk.nativeAd;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.applovin.impl.a7;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.b7;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.r7;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t7;
import com.applovin.impl.v3;
import com.applovin.impl.v4;
import com.applovin.impl.x3;
import com.applovin.impl.x6;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.o00OOO.eyd3OXAZgV;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooo0O.C3435DxDJysLV5r;
import oOOO0O0O.o00ooo0o.C3439HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONObject;

public class AppLovinNativeAdImpl extends AppLovinAdBase implements AppLovinNativeAd, View.OnClickListener, AppLovinTouchToClickListener.OnClickListener {
    private static final String AD_RESPONSE_TYPE_APPLOVIN = "applovin";
    private static final String AD_RESPONSE_TYPE_ORTB = "ortb";
    private static final String AD_RESPONSE_TYPE_UNDEFINED = "undefined";
    private static final String DEFAULT_APPLOVIN_PRIVACY_URL = "https://www.applovin.com/privacy/";
    private static final float MINIMUM_STARS_TO_RENDER = 3.0f;
    private static final String TAG = "AppLovinNativeAd";
    private static final int VIEWABLE_MRC100_PERCENTAGE = 100;
    private static final int VIEWABLE_MRC50_PERCENTAGE = 50;
    private static final int VIEWABLE_MRC_REQUIRED_SECONDS = 1;
    private static final int VIEWABLE_VIDEO_MRC_REQUIRED_SECONDS = 2;
    private final v3 adEventTracker;
    private final String advertiser;
    private final String body;
    private final String callToAction;
    private final Uri clickDestinationBackupUri;
    private final Uri clickDestinationUri;
    private final List<e> clickTrackingRequests;
    private final List<String> clickTrackingUrls;
    private AppLovinNativeAdEventListener eventListener;
    private Uri iconUri;
    private final List<e> impressionRequests;
    private final AtomicBoolean impressionTracked;
    private final List<String> jsTrackers;
    private float mainImageAspectRatio;
    private Uri mainImageUri;
    private AppLovinMediaView mediaView;
    private ViewGroup nativeAdView;
    private final b onAttachStateChangeHandler;
    private AppLovinOptionsView optionsView;
    private Uri privacyDestinationUri;
    private Uri privacyIconUri;
    private final List<View> registeredViews;
    private final Double starRating;
    private final String tag;
    private final String title;
    private final b7 vastAd;
    private View videoView;
    private final c viewableMRC100Callback;
    private t7 viewableMRC100Tracker;
    private final c viewableMRC50Callback;
    private t7 viewableMRC50Tracker;
    private c viewableVideoMRC50Callback;
    private t7 viewableVideoMRC50Tracker;

    public static class Builder {
        /* access modifiers changed from: private */
        public final JSONObject adObject;
        /* access modifiers changed from: private */
        public String advertiser;
        /* access modifiers changed from: private */
        public String body;
        /* access modifiers changed from: private */
        public String callToAction;
        /* access modifiers changed from: private */
        public Uri clickDestinationBackupUri;
        /* access modifiers changed from: private */
        public Uri clickDestinationUri;
        /* access modifiers changed from: private */
        public List<e> clickTrackingRequests;
        /* access modifiers changed from: private */
        public List<String> clickTrackingUrls;
        /* access modifiers changed from: private */
        public final JSONObject fullResponse;
        /* access modifiers changed from: private */
        public Uri iconUri;
        /* access modifiers changed from: private */
        public List<e> impressionRequests;
        /* access modifiers changed from: private */
        public List<String> jsTrackers;
        /* access modifiers changed from: private */
        public float mainImageAspectRatio;
        /* access modifiers changed from: private */
        public Uri mainImageUri;
        /* access modifiers changed from: private */
        public Uri privacyDestinationUri;
        /* access modifiers changed from: private */
        public Uri privacyIconUri;
        /* access modifiers changed from: private */
        public final k sdk;
        /* access modifiers changed from: private */
        public Double starRating;
        /* access modifiers changed from: private */
        public String title;
        /* access modifiers changed from: private */
        public b7 vastAd;
        /* access modifiers changed from: private */
        public List<e> viewableMRC100Requests;
        /* access modifiers changed from: private */
        public List<e> viewableMRC50Requests;
        /* access modifiers changed from: private */
        public List<e> viewableVideo50Requests;

        public Builder(JSONObject jSONObject, JSONObject jSONObject2, k kVar) {
            this.adObject = jSONObject;
            this.fullResponse = jSONObject2;
            this.sdk = kVar;
        }

        public AppLovinNativeAdImpl build() {
            return new AppLovinNativeAdImpl(this, (a) null);
        }

        public Builder setAdvertiser(String str) {
            this.advertiser = str;
            return this;
        }

        public Builder setBody(String str) {
            this.body = str;
            return this;
        }

        public Builder setCallToAction(String str) {
            this.callToAction = str;
            return this;
        }

        public Builder setClickDestinationBackupUri(Uri uri) {
            this.clickDestinationBackupUri = uri;
            return this;
        }

        public Builder setClickDestinationUri(Uri uri) {
            this.clickDestinationUri = uri;
            return this;
        }

        public Builder setClickTrackingRequests(List<e> list) {
            this.clickTrackingRequests = list;
            return this;
        }

        public Builder setClickTrackingUrls(List<String> list) {
            this.clickTrackingUrls = list;
            return this;
        }

        public Builder setIconUri(Uri uri) {
            this.iconUri = uri;
            return this;
        }

        public Builder setImpressionRequests(List<e> list) {
            this.impressionRequests = list;
            return this;
        }

        public Builder setJsTrackers(List<String> list) {
            this.jsTrackers = list;
            return this;
        }

        public Builder setMainImageUri(Uri uri) {
            this.mainImageUri = uri;
            return this;
        }

        public Builder setPrivacyDestinationUri(Uri uri) {
            this.privacyDestinationUri = uri;
            return this;
        }

        public Builder setPrivacyIconUri(Uri uri) {
            this.privacyIconUri = uri;
            return this;
        }

        public Builder setStarRating(Double d) {
            this.starRating = d;
            return this;
        }

        public Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public Builder setVastAd(b7 b7Var) {
            this.vastAd = b7Var;
            return this;
        }

        public Builder setViewableMRC100Requests(List<e> list) {
            this.viewableMRC100Requests = list;
            return this;
        }

        public Builder setViewableMRC50Requests(List<e> list) {
            this.viewableMRC50Requests = list;
            return this;
        }

        public Builder setViewableVideo50Requests(List<e> list) {
            this.viewableVideo50Requests = list;
            return this;
        }
    }

    public class a implements ArrayService.DirectDownloadListener {
        final /* synthetic */ Uri a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Uri f3516b;
        final /* synthetic */ Context c;

        public a(Uri uri, Uri uri2, Context context) {
            this.a = uri;
            this.f3516b = uri2;
            this.c = context;
        }

        public void onEvent(String str, Bundle bundle) {
        }

        public void onFailure() {
            AppLovinNativeAdImpl.this.launchUri(this.a, this.f3516b, this.c);
        }
    }

    public static class b implements View.OnAttachStateChangeListener {
        private final AppLovinNativeAdImpl a;

        public b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.a = appLovinNativeAdImpl;
        }

        public boolean a(Object obj) {
            return obj instanceof b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!bVar.a(this)) {
                return false;
            }
            AppLovinNativeAdImpl a2 = a();
            AppLovinNativeAdImpl a3 = bVar.a();
            return a2 != null ? a2.equals(a3) : a3 == null;
        }

        public int hashCode() {
            AppLovinNativeAdImpl a2 = a();
            return (a2 == null ? 43 : a2.hashCode()) + 59;
        }

        public void onViewAttachedToWindow(View view) {
            this.a.maybeHandleOnAttachedToWindow(view);
        }

        public void onViewDetachedFromWindow(View view) {
        }

        public String toString() {
            return "AppLovinNativeAdImpl.OnAttachStateChangeHandler(ad=" + a() + ")";
        }

        public AppLovinNativeAdImpl a() {
            return this.a;
        }
    }

    public class c implements t7.a {
        private final List a;

        public c(List list) {
            this.a = list;
        }

        public boolean a(Object obj) {
            return obj instanceof c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!cVar.a(this)) {
                return false;
            }
            List a2 = a();
            List a3 = cVar.a();
            return a2 != null ? a2.equals(a3) : a3 == null;
        }

        public int hashCode() {
            List a2 = a();
            return (a2 == null ? 43 : a2.hashCode()) + 59;
        }

        public void onLogVisibilityImpression() {
            for (e dispatchPostbackRequest : this.a) {
                AppLovinNativeAdImpl.this.sdk.f0().dispatchPostbackRequest(dispatchPostbackRequest, (AppLovinPostbackListener) null);
            }
        }

        public String toString() {
            return "AppLovinNativeAdImpl.VisibilityCallback(requests=" + a() + ")";
        }

        public List a() {
            return this.a;
        }
    }

    public /* synthetic */ AppLovinNativeAdImpl(Builder builder, a aVar) {
        this(builder);
    }

    private List<com.applovin.impl.e> getDirectClickTrackingPostbacks() {
        List<com.applovin.impl.e> a2;
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3439HISPj7KHQ7(this, 0));
        }
        synchronized (this.adObjectLock) {
            a2 = a7.a(getJsonObjectFromAdObject("click_tracking_urls", new JSONObject()), getClCode(), getStringFromAdObject("click_tracking_url", (String) null), this.sdk);
        }
        return a2;
    }

    private List<String> getPrivacySandboxClickAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_click_attribution_urls", Collections.emptyList());
    }

    private List<String> getPrivacySandboxImpressionAttributionUrls() {
        return getStringListFromAdObject("privacy_sandbox_impression_attribution_urls", Collections.emptyList());
    }

    private boolean isDspAd() {
        return AD_RESPONSE_TYPE_ORTB.equalsIgnoreCase(getType());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List lambda$getDirectClickTrackingPostbacks$1(v4 v4Var) {
        return a7.a(v4Var.a("click_tracking_urls", new JSONObject()), getClCode(), v4Var.a("click_tracking_url", (String) null), this.sdk);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$2(JSONArray jSONArray) {
        if (jSONArray == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jSONArray.length()) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            try {
                URL url = new URL(JsonUtils.getString(jSONObject, "url", (String) null));
                String string = JsonUtils.getString(jSONObject, "vendor_key", (String) null);
                String string2 = JsonUtils.getString(jSONObject, "parameters", (String) null);
                if (!StringUtils.isValidString(string) || !StringUtils.isValidString(string2)) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                    i++;
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(string, url, string2));
                    i++;
                }
            } catch (Throwable th) {
                this.sdk.O();
                if (o.a()) {
                    this.sdk.O().a(this.tag, "Failed to parse OMID verification script resource", th);
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List lambda$getOpenMeasurementVerificationScriptResources$3(C0761HISPj7KHQ7 hISPj7KHQ7, v4 v4Var) {
        return (List) hISPj7KHQ7.apply(v4Var.a("omid_verification_script_resources", (JSONArray) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$unregisterViewsForInteraction$0() {
        for (View next : this.registeredViews) {
            next.setOnTouchListener((View.OnTouchListener) null);
            next.setOnClickListener((View.OnClickListener) null);
        }
        this.sdk.O();
        if (o.a()) {
            o O = this.sdk.O();
            String str = this.tag;
            O.a(str, "Unregistered views: " + this.registeredViews);
        }
        this.registeredViews.clear();
        t7 t7Var = this.viewableMRC50Tracker;
        if (t7Var != null) {
            t7Var.b();
        }
        t7 t7Var2 = this.viewableMRC100Tracker;
        if (t7Var2 != null) {
            t7Var2.b();
        }
        t7 t7Var3 = this.viewableVideoMRC50Tracker;
        if (t7Var3 != null) {
            t7Var3.b();
        }
        ViewGroup viewGroup = this.nativeAdView;
        if (viewGroup != null) {
            viewGroup.removeOnAttachStateChangeListener(this.onAttachStateChangeHandler);
            this.nativeAdView = null;
        }
        AppLovinMediaView appLovinMediaView = this.mediaView;
        if (appLovinMediaView != null) {
            appLovinMediaView.destroy();
        }
        AppLovinOptionsView appLovinOptionsView = this.optionsView;
        if (appLovinOptionsView != null) {
            appLovinOptionsView.destroy();
        }
    }

    /* access modifiers changed from: private */
    public void launchUri(Uri uri, Uri uri2, Context context) {
        if (x6.a(uri, context, this.sdk)) {
            this.sdk.O();
            if (o.a()) {
                o O = this.sdk.O();
                String str = this.tag;
                O.a(str, "Opening URL: " + uri);
            }
        } else if (x6.a(uri2, context, this.sdk)) {
            this.sdk.O();
            if (o.a()) {
                o O2 = this.sdk.O();
                String str2 = this.tag;
                O2.a(str2, "Opening backup URL: " + uri2);
            }
        }
    }

    /* access modifiers changed from: private */
    public void maybeHandleOnAttachedToWindow(View view) {
        if (this.impressionTracked.compareAndSet(false, true)) {
            t7 t7Var = new t7(this.nativeAdView, this.sdk, this.viewableMRC50Callback);
            this.viewableMRC50Tracker = t7Var;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            t7Var.a(0, 50.0f, 50.0f, timeUnit.toMillis(1), this.nativeAdView);
            t7 t7Var2 = new t7(this.nativeAdView, this.sdk, this.viewableMRC100Callback);
            this.viewableMRC100Tracker = t7Var2;
            t7Var2.a(0, 100.0f, 100.0f, timeUnit.toMillis(1), this.nativeAdView);
            b7 b7Var = this.vastAd;
            if (b7Var != null && b7Var.hasVideoUrl()) {
                t7 t7Var3 = new t7(this.nativeAdView, this.sdk, this.viewableVideoMRC50Callback);
                this.viewableVideoMRC50Tracker = t7Var3;
                t7Var3.a(0, 50.0f, 50.0f, timeUnit.toMillis(2), this.videoView);
            }
            List<String> list = this.jsTrackers;
            if (list != null) {
                for (String b2 : list) {
                    this.sdk.x0().b(b2);
                }
            }
            for (e dispatchPostbackRequest : this.impressionRequests) {
                this.sdk.f0().dispatchPostbackRequest(dispatchPostbackRequest, (AppLovinPostbackListener) null);
            }
            this.adEventTracker.a(view);
            this.adEventTracker.g();
            if (this.sdk.g0() != null) {
                this.sdk.g0().b((List) getPrivacySandboxImpressionAttributionUrls());
            }
        }
    }

    public void destroy() {
        unregisterViewsForInteraction();
        this.eventListener = null;
        this.adEventTracker.f();
    }

    public long getAdIdNumber() {
        return getLongFromAdObject("ad_id", -1);
    }

    public String getAdvertiser() {
        return this.advertiser;
    }

    public String getBody() {
        return this.body;
    }

    public String getCachePrefix() {
        return getStringFromAdObject("cache_prefix", (String) null);
    }

    public String getCallToAction() {
        return this.callToAction;
    }

    public Bundle getDirectDownloadParameters() {
        v4 v4Var = this.synchronizedAdObject;
        return v4Var != null ? (Bundle) v4Var.a((C0761HISPj7KHQ7) new eyd3OXAZgV(25)) : JsonUtils.toBundle(getJsonObjectFromAdObject("ah_parameters", (JSONObject) null));
    }

    public String getDirectDownloadToken() {
        return getStringFromAdObject("ah_dd_token", (String) null);
    }

    public Uri getIconUri() {
        return this.iconUri;
    }

    public float getMainImageAspectRatio() {
        return this.mainImageAspectRatio;
    }

    public Uri getMainImageUri() {
        return this.mainImageUri;
    }

    public AppLovinMediaView getMediaView() {
        return this.mediaView;
    }

    public String getOpenMeasurementContentUrl() {
        return getStringFromAdObject("omid_content_url", (String) null);
    }

    public String getOpenMeasurementCustomReferenceData() {
        return getStringFromAdObject("omid_custom_ref_data", "");
    }

    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        List<VerificationScriptResource> lambda$getOpenMeasurementVerificationScriptResources$2;
        if (this.sdk.d0().e()) {
            return Collections.singletonList(VerificationScriptResource.createVerificationScriptResourceWithParameters(x3.c(), x3.b(), x3.a()));
        }
        C3439HISPj7KHQ7 hISPj7KHQ7 = new C3439HISPj7KHQ7(this, 1);
        v4 v4Var = this.synchronizedAdObject;
        if (v4Var != null) {
            return (List) v4Var.a((C0761HISPj7KHQ7) new C3435DxDJysLV5r(hISPj7KHQ7, 1));
        }
        synchronized (this.adObjectLock) {
            lambda$getOpenMeasurementVerificationScriptResources$2 = lambda$getOpenMeasurementVerificationScriptResources$2(getJsonArrayFromAdObject("omid_verification_script_resources", (JSONArray) null));
        }
        return lambda$getOpenMeasurementVerificationScriptResources$2;
    }

    public AppLovinOptionsView getOptionsView() {
        return this.optionsView;
    }

    public Uri getPrivacyDestinationUri() {
        return this.privacyDestinationUri;
    }

    public Uri getPrivacyIconUri() {
        return this.privacyIconUri;
    }

    public Double getStarRating() {
        return this.starRating;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return getStringFromAdObject("type", "undefined");
    }

    public b7 getVastAd() {
        return this.vastAd;
    }

    public void handleNativeAdClick(Uri uri, Uri uri2, MotionEvent motionEvent, Context context) {
        if (this.sdk.g0() != null) {
            this.sdk.g0().b((List) getPrivacySandboxClickAttributionUrls(), (InputEvent) motionEvent);
        }
        handleNativeAdClick(uri, uri2, context);
    }

    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(getDirectDownloadToken());
    }

    public boolean isOpenMeasurementEnabled() {
        if (this.sdk.d0().e()) {
            return true;
        }
        return getBooleanFromAdObject("omsdk_enabled", Boolean.FALSE);
    }

    public void onClick(View view) {
        Context context;
        this.sdk.O();
        if (o.a()) {
            this.sdk.O().a(this.tag, "Handle view clicked");
        }
        this.sdk.k().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (((Boolean) this.sdk.a(l4.x)).booleanValue()) {
            context = r7.b(this.nativeAdView, this.sdk);
            if (context == null) {
                context = view.getContext();
            }
        } else {
            context = view.getContext();
        }
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, context);
    }

    public void registerViewsForInteraction(List<View> list, ViewGroup viewGroup) {
        this.nativeAdView = viewGroup;
        if (viewGroup.isAttachedToWindow()) {
            maybeHandleOnAttachedToWindow(this.nativeAdView);
        } else {
            this.nativeAdView.addOnAttachStateChangeListener(this.onAttachStateChangeHandler);
        }
        this.sdk.O();
        if (o.a()) {
            o O = this.sdk.O();
            String str = this.tag;
            O.a(str, "Registered ad view for impressions: " + this.nativeAdView);
        }
        if (this.clickDestinationUri == null && this.clickDestinationBackupUri == null) {
            this.sdk.O();
            if (o.a()) {
                this.sdk.O().a(this.tag, "Skipping click registration - no click URLs provided");
                return;
            }
            return;
        }
        for (View next : list) {
            if (next.hasOnClickListeners()) {
                this.sdk.O();
                if (o.a()) {
                    o O2 = this.sdk.O();
                    String str2 = this.tag;
                    O2.k(str2, "View has an onClickListener already - " + next);
                }
            }
            if (!next.isClickable()) {
                this.sdk.O();
                if (o.a()) {
                    o O3 = this.sdk.O();
                    String str3 = this.tag;
                    O3.k(str3, "View is not clickable - " + next);
                }
            }
            if (!next.isEnabled()) {
                this.sdk.O();
                if (o.a()) {
                    o O4 = this.sdk.O();
                    String str4 = this.tag;
                    O4.b(str4, "View is not enabled - " + next);
                }
            }
            if (next instanceof Button) {
                this.sdk.O();
                if (o.a()) {
                    o O5 = this.sdk.O();
                    String str5 = this.tag;
                    O5.a(str5, "Registering click for button: " + next);
                }
            } else {
                this.sdk.O();
                if (o.a()) {
                    o O6 = this.sdk.O();
                    String str6 = this.tag;
                    O6.a(str6, "Registering click for view: " + next);
                }
            }
            if (((Boolean) this.sdk.a(l4.z2)).booleanValue()) {
                next.setOnTouchListener(new AppLovinTouchToClickListener(this.sdk, l4.k0, viewGroup.getContext(), this));
            } else {
                next.setOnClickListener(this);
            }
            this.registeredViews.add(next);
        }
        this.sdk.O();
        if (o.a()) {
            o O7 = this.sdk.O();
            String str7 = this.tag;
            O7.a(str7, "Registered views: " + this.registeredViews);
        }
    }

    public void setEventListener(AppLovinNativeAdEventListener appLovinNativeAdEventListener) {
        this.eventListener = appLovinNativeAdEventListener;
    }

    public void setIconUri(Uri uri) {
        this.iconUri = uri;
    }

    public void setMainImageAspectRatio(float f) {
        this.mainImageAspectRatio = f;
    }

    public void setMainImageUri(Uri uri) {
        this.mainImageUri = uri;
    }

    public void setPrivacyIconUri(Uri uri) {
        this.privacyIconUri = uri;
    }

    public void setUpNativeAdViewComponents() {
        b7 b7Var = this.vastAd;
        if (b7Var == null || !b7Var.hasVideoUrl()) {
            this.mediaView = new AppLovinMediaView(this, this.sdk, k.o());
        } else {
            try {
                this.mediaView = new AppLovinVastMediaView(this, this.sdk, k.o());
            } catch (Throwable th) {
                this.sdk.O();
                if (o.a()) {
                    this.sdk.O().d(this.tag, "Failed to create MediaPlayer VAST media view. Falling back to static image for media view.", th);
                }
                this.sdk.E().a(TAG, "createMediaPlayerVASTMediaView", th);
                this.mediaView = new AppLovinMediaView(this, this.sdk, k.o());
            }
        }
        if (this.privacyDestinationUri != null) {
            this.optionsView = new AppLovinOptionsView(this, this.sdk, k.o());
            return;
        }
        this.sdk.O();
        if (o.a()) {
            this.sdk.O().a(this.tag, "Privacy icon will not render because no native ad privacy URL is provided.");
        }
    }

    public void setVideoView(View view) {
        this.videoView = view;
    }

    public String toString() {
        return "AppLovinNativeAd{adIdNumber=" + getAdIdNumber() + " - " + getTitle() + "}";
    }

    public void unregisterViewsForInteraction() {
        AppLovinSdkUtils.runOnUiThread(new C3381OooO0Oo(this, 17));
    }

    private AppLovinNativeAdImpl(Builder builder) {
        super(builder.adObject, builder.fullResponse, builder.sdk);
        this.impressionTracked = new AtomicBoolean();
        this.registeredViews = new ArrayList();
        this.onAttachStateChangeHandler = new b(this);
        this.adEventTracker = new v3(this);
        this.title = builder.title;
        this.advertiser = builder.advertiser;
        this.body = builder.body;
        this.callToAction = builder.callToAction;
        this.iconUri = builder.iconUri;
        this.mainImageUri = builder.mainImageUri;
        this.mainImageAspectRatio = builder.mainImageAspectRatio;
        this.privacyIconUri = builder.privacyIconUri;
        b7 access$1100 = builder.vastAd;
        this.vastAd = access$1100;
        this.clickDestinationUri = builder.clickDestinationUri;
        this.clickDestinationBackupUri = builder.clickDestinationBackupUri;
        this.clickTrackingUrls = builder.clickTrackingUrls;
        this.jsTrackers = builder.jsTrackers;
        this.clickTrackingRequests = builder.clickTrackingRequests;
        this.impressionRequests = builder.impressionRequests;
        Double access$1800 = builder.starRating;
        this.starRating = (access$1800 == null || access$1800.doubleValue() < 3.0d) ? null : access$1800;
        if (builder.privacyDestinationUri != null) {
            this.privacyDestinationUri = builder.privacyDestinationUri;
        } else if (!isDspAd() || getSdk().s0().c()) {
            this.privacyDestinationUri = Uri.parse(DEFAULT_APPLOVIN_PRIVACY_URL);
        }
        this.viewableMRC50Callback = new c(builder.viewableMRC50Requests);
        this.viewableMRC100Callback = new c(builder.viewableMRC100Requests);
        if (access$1100 != null && access$1100.hasVideoUrl()) {
            this.viewableVideoMRC50Callback = new c(builder.viewableVideo50Requests);
        }
        this.tag = "AppLovinNativeAd:" + getAdIdNumber();
    }

    public v3 getAdEventTracker() {
        return this.adEventTracker;
    }

    private void handleNativeAdClick(Uri uri, Uri uri2, Context context) {
        if (this.clickTrackingRequests.size() > 0) {
            for (e dispatchPostbackRequest : this.clickTrackingRequests) {
                this.sdk.f0().dispatchPostbackRequest(dispatchPostbackRequest, (AppLovinPostbackListener) null);
            }
        } else {
            for (String dispatchPostbackAsync : this.clickTrackingUrls) {
                this.sdk.f0().dispatchPostbackAsync(dispatchPostbackAsync, (AppLovinPostbackListener) null);
            }
        }
        l2.b(this.eventListener, (AppLovinNativeAd) this);
        if (isDirectDownloadEnabled()) {
            this.sdk.p().startDirectInstallOrDownloadProcess(this, (Bundle) null, new a(uri, uri2, context));
        } else {
            launchUri(uri, uri2, context);
        }
    }

    public void onClick(View view, MotionEvent motionEvent) {
        Context context;
        this.sdk.O();
        if (o.a()) {
            this.sdk.O().a(this.tag, "Handle view clicked");
        }
        this.sdk.k().maybeSubmitPersistentPostbacks(getDirectClickTrackingPostbacks());
        if (((Boolean) this.sdk.a(l4.x)).booleanValue()) {
            context = r7.b(this.nativeAdView, this.sdk);
            if (context == null) {
                context = view.getContext();
            }
        } else {
            context = view.getContext();
        }
        handleNativeAdClick(this.clickDestinationUri, this.clickDestinationBackupUri, motionEvent, context);
    }
}
