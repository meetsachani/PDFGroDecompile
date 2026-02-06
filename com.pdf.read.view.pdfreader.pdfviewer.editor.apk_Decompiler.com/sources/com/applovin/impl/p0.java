package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.privacy.consentFlow.TermsAndPrivacyPolicyFlowSettingsImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.gamingservices.Wja3o2vx62;
import com.facebook.login.BsUTWEAMAI;
import com.facebook.login.eyd3OXAZgV;
import com.google.android.gms.ads.AdError;
import com.inmobi.sdk.InMobiSdk;
import java.util.Map;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import oOOO0O0O.o00ooOO.OooOOO;
import org.json.JSONObject;

public class p0 implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final u0 f3422b;

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.applovin.sdk.AppLovinSdkConfiguration$ConsentFlowUserGeography[] r0 = com.applovin.sdk.AppLovinSdkConfiguration.ConsentFlowUserGeography.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.applovin.sdk.AppLovinSdkConfiguration$ConsentFlowUserGeography r1 = com.applovin.sdk.AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.applovin.sdk.AppLovinSdkConfiguration$ConsentFlowUserGeography r1 = com.applovin.sdk.AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.applovin.sdk.AppLovinSdkConfiguration$ConsentFlowUserGeography r1 = com.applovin.sdk.AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.p0.a.<clinit>():void");
        }
    }

    public static class b {
        private boolean a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f3423b;
        private boolean c;
        private AppLovinCmpError d;
        /* access modifiers changed from: private */
        public o0 e;

        public b() {
        }

        public boolean b() {
            return this.a;
        }

        public void c() {
            this.c = true;
            this.a = true;
        }

        public void d() {
            this.f3423b = true;
            this.a = true;
        }

        public b(o0 o0Var) {
            this.e = o0Var;
        }

        public boolean a() {
            return this.c;
        }

        public void a(AppLovinCmpError appLovinCmpError) {
            this.d = appLovinCmpError;
        }

        public void a(o0 o0Var) {
            this.e = o0Var;
        }
    }

    public interface c {
        void a(b bVar);
    }

    public p0(k kVar) {
        this.a = kVar;
        this.f3422b = new u0(kVar);
        if (a7.i(k.o())) {
            AppLovinCommunicator.getInstance(k.o()).subscribe((AppLovinCommunicatorSubscriber) this, "start_sdk_consent_flow");
        }
    }

    public static TermsAndPrivacyPolicyFlowSettingsImpl a(Context context) {
        if (context == null) {
            o.h("ConsentFlowManager", "Failed to get default Terms and Privacy Policy flow settings.");
            return new TermsAndPrivacyPolicyFlowSettingsImpl(false, false, AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN, (Uri) null, (Uri) null);
        }
        Uri uri = null;
        String a2 = a7.a(context.getResources().getIdentifier("applovin_settings", "raw", context.getPackageName()), context, (k) null);
        JSONObject jSONObject = JsonUtils.getJSONObject(StringUtils.isValidString(a2) ? JsonUtils.jsonObjectFromJsonString(a2, new JSONObject()) : new JSONObject(), "consent_flow_settings", new JSONObject());
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = JsonUtils.getBoolean(jSONObject, "consent_flow_enabled", bool);
        Boolean bool3 = JsonUtils.getBoolean(jSONObject, "consent_flow_show_terms_and_privacy_policy_alert_in_gdpr", bool);
        String string = JsonUtils.getString(jSONObject, "consent_flow_debug_user_geography", "");
        String string2 = JsonUtils.getString(jSONObject, "consent_flow_terms_of_service", (String) null);
        Uri parse = URLUtil.isValidUrl(string2) ? Uri.parse(string2) : null;
        String string3 = JsonUtils.getString(jSONObject, "consent_flow_privacy_policy", (String) null);
        if (URLUtil.isValidUrl(string3)) {
            uri = Uri.parse(string3);
        }
        return new TermsAndPrivacyPolicyFlowSettingsImpl(bool2.booleanValue(), bool3.booleanValue(), a(string), uri, parse);
    }

    private TermsAndPrivacyPolicyFlowSettingsImpl c() {
        return (TermsAndPrivacyPolicyFlowSettingsImpl) this.a.n0().getTermsAndPrivacyPolicyFlowSettings();
    }

    public JSONObject b() {
        TermsAndPrivacyPolicyFlowSettingsImpl c2 = c();
        Uri privacyPolicyUri = c2.getPrivacyPolicyUri();
        Uri termsOfServiceUri = c2.getTermsOfServiceUri();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "enabled", String.valueOf(j()));
        String str = "";
        JsonUtils.putString(jSONObject, "privacy_policy_url", privacyPolicyUri != null ? privacyPolicyUri.toString() : str);
        if (termsOfServiceUri != null) {
            str = termsOfServiceUri.toString();
        }
        JsonUtils.putString(jSONObject, "terms_of_service_url", str);
        return jSONObject;
    }

    public AppLovinSdkConfiguration.ConsentFlowUserGeography d() {
        return c().getDebugUserGeography();
    }

    public String e() {
        Uri f = f();
        Uri h = h();
        StringBuilder sb = new StringBuilder("\nConsent Flow Enabled - ");
        sb.append(j());
        sb.append("\nTerms of Service - ");
        if (h == null) {
            h = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(h);
        sb.append("\nPrivacy Policy - ");
        if (f == null) {
            f = AdError.UNDEFINED_DOMAIN;
        }
        sb.append(f);
        return sb.toString();
    }

    public Uri f() {
        return c().getPrivacyPolicyUri();
    }

    public String g() {
        return "Migrate to the new Terms and Privacy Policy Flow by following these steps:\n\t1. Delete the 'terms_flow_settings' entry from your 'applovin_settings.xml' file.\n\t2. Follow the integration instructions in our documentation: " + a();
    }

    public String getCommunicatorId() {
        return "consent_flow_manager";
    }

    public Uri h() {
        return c().getTermsOfServiceUri();
    }

    public boolean i() {
        return this.f3422b.a();
    }

    public boolean j() {
        Map<String, String> extraParameters = this.a.n0().getExtraParameters();
        return extraParameters.containsKey("consent_flow_enabled") ? Boolean.parseBoolean(extraParameters.get("consent_flow_enabled")) : c().isEnabled();
    }

    public boolean k() {
        if (a7.c(this.a)) {
            int i = a.a[d().ordinal()];
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
        }
        return this.a.w().getConsentFlowUserGeography() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
    }

    public boolean l() {
        return this.a.n0().getExtraParameters().containsKey("terms_flow_settings");
    }

    public boolean m() {
        return c().shouldShowTermsAndPrivacyPolicyAlertInGdpr();
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.f3422b.a(this.a.u0(), (c) new Wja3o2vx62(this, 25));
    }

    private void b(Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new C3406SJowARcXwM(12, this, activity));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b(Uri uri, DialogInterface dialogInterface, int i) {
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    public void a(Activity activity, c cVar) {
        if (!j()) {
            cVar.a(new b(new o0(o0.c, "Failed to start consent flow. Please make sure that the consent flow is enabled.")));
        } else if (c().getPrivacyPolicyUri() == null) {
            b(activity);
        } else {
            this.f3422b.a(activity, (c) new BsUTWEAMAI(10, this, cVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(c cVar, b bVar) {
        if (bVar.e == null) {
            this.a.b(n4.r, (Object) Boolean.FALSE);
        }
        cVar.a(bVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(b bVar) {
        if (bVar.e == null) {
            this.a.b(n4.r, (Object) Boolean.FALSE);
        }
        AppLovinCommunicator.getInstance(k.o()).getMessagingService().publish(new AppLovinCommunicatorMessage(new Bundle(), "sdk_consent_flow_finished", this));
    }

    private static AppLovinSdkConfiguration.ConsentFlowUserGeography a(String str) {
        if (InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES.equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
        }
        if ("other".equalsIgnoreCase(str)) {
            return AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER;
        }
        return AppLovinSdkConfiguration.ConsentFlowUserGeography.UNKNOWN;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity) {
        Uri a2 = a();
        new AlertDialog.Builder(activity).setTitle("Missing Privacy Policy URL").setMessage("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL").setNeutralButton("Go To Documentation", new OooOOO(0, this, a2)).setNegativeButton("DISMISS", new eyd3OXAZgV(a2, 2)).create().show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Uri uri, DialogInterface dialogInterface, int i) {
        x6.a(uri, k.o(), this.a);
        throw new IllegalStateException("You cannot use the AppLovin SDK's consent flow without defining a Privacy Policy URL Please refer to " + uri.toString());
    }

    private Uri a() {
        return Uri.parse((String) this.a.a(this.a.H0() ? l4.s6 : l4.r6));
    }
}
