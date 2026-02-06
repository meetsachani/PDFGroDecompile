package com.applovin.impl.privacy.cmp;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.a7;
import com.applovin.impl.g0;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.login.cWbN6pumKk;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooo00.C3432HISPj7KHQ7;
import oOOO0O0O.o00ooo00.C3433Wja3o2vx62;

public class a {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3437b;
    private ConsentForm c;
    private int d;

    /* renamed from: com.applovin.impl.privacy.cmp.a$a  reason: collision with other inner class name */
    public interface C0015a {
        void onFlowHidden(Bundle bundle);

        void onFlowLoadFailed(CmpErrorImpl cmpErrorImpl);

        void onFlowLoaded(Bundle bundle);

        void onFlowShowFailed(CmpErrorImpl cmpErrorImpl);
    }

    public a(k kVar) {
        this.a = kVar;
        this.f3437b = kVar.O();
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(k.o());
        a("Initializing with SDK Version: " + b() + ", consentStatus: " + consentInformation.getConsentStatus() + ", consentFormAvailable: " + consentInformation.isConsentFormAvailable());
    }

    public void a() {
        if (this.c != null) {
            this.c = null;
        }
        this.d = 0;
    }

    public String b() {
        return null;
    }

    public void c() {
        a("Resetting consent information");
        UserMessagingPlatform.getConsentInformation(k.o()).reset();
    }

    public boolean d() {
        return true;
    }

    public boolean e() {
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(C0015a aVar, FormError formError) {
        b("Failed to request consent info with error: " + formError.getMessage());
        aVar.onFlowLoadFailed(a(formError, "Consent info update failed"));
    }

    private boolean c(String str) {
        if (!this.a.c(l4.v6).contains(str)) {
            return false;
        }
        Integer num = (Integer) this.a.a(l4.u6);
        if (num.intValue() < 0 || this.d < num.intValue()) {
            return true;
        }
        return false;
    }

    public void a(Activity activity, g0 g0Var, C0015a aVar) {
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder();
        if (a7.c(this.a) && g0Var.a() == AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) {
            builder.setConsentDebugSettings(new ConsentDebugSettings.Builder(activity).setForceTesting(true).setDebugGeography(1).addTestDeviceHashedId(StringUtils.emptyIfNull(this.a.n0().getExtraParameters().get("google_test_device_hashed_id"))).build());
        }
        UserMessagingPlatform.getConsentInformation(activity).requestConsentInfoUpdate(activity, builder.build(), new OyIbF7L6XB(this, 5, activity, aVar), new C3432HISPj7KHQ7(this, aVar));
    }

    public void b(Activity activity, g0 g0Var, C0015a aVar) {
        if (this.c == null) {
            b("Failed to show - not ready yet");
            aVar.onFlowShowFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form not ready"));
            return;
        }
        a("Showing consent form...");
        this.c.show(activity, new C3433Wja3o2vx62(this, g0Var, aVar));
    }

    /* access modifiers changed from: private */
    /* renamed from: b */
    public void a(FormError formError, g0 g0Var, C0015a aVar) {
        a("Retrying to load and show consent form...");
        this.d++;
        UserMessagingPlatform.loadConsentForm(k.o(), new cWbN6pumKk((Object) this, (Object) aVar, (Object) formError, (Object) g0Var), new OyIbF7L6XB(this, 6, aVar, formError));
    }

    private void b(String str) {
        if (o.a()) {
            this.f3437b.b("GoogleCmpAdapter", str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity, C0015a aVar) {
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(activity);
        boolean isConsentFormAvailable = consentInformation.isConsentFormAvailable();
        int consentStatus = consentInformation.getConsentStatus();
        a("Loaded parameters consentStatus: " + consentStatus + ", consentFormAvailable: " + isConsentFormAvailable);
        if (!isConsentFormAvailable) {
            b("Failed to load form.");
            aVar.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_UNAVAILABLE, "Consent form unavailable"));
        } else if (consentStatus != 2) {
            b(C2371HISPj7KHQ7.cWbN6pumKk(consentStatus, "Failed to load with consent status: "));
            aVar.onFlowLoadFailed(new CmpErrorImpl(AppLovinCmpError.Code.FORM_NOT_REQUIRED, C2371HISPj7KHQ7.cWbN6pumKk(consentStatus, "Consent form not required for consent status: ")));
        } else {
            a("Successfully requested consent info");
            a("Loading consent form...");
            UserMessagingPlatform.loadConsentForm(activity, new C3432HISPj7KHQ7(this, aVar), new C3432HISPj7KHQ7(this, aVar));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(C0015a aVar, ConsentForm consentForm) {
        a("Successfully loaded consent form");
        this.c = consentForm;
        aVar.onFlowLoaded((Bundle) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(C0015a aVar, FormError formError) {
        b("Failed to load with error: " + formError.getMessage());
        aVar.onFlowLoadFailed(a(formError, "Consent form load failed"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(g0 g0Var, C0015a aVar, FormError formError) {
        if (formError != null) {
            String valueOf = String.valueOf(formError.getErrorCode());
            String message = formError.getMessage();
            HashMap hashMap = new HashMap(2);
            hashMap.put("error_code", valueOf);
            hashMap.put("error_message", message);
            this.a.E().a(y1.t0, "googleConsentFormDismissed", (Map) hashMap);
            if (c(valueOf)) {
                a(C0810OooO0o.OooO0o("Consent form was dismissed due to error: ", message));
                AppLovinSdkUtils.runOnUiThread(new C3377HISPj7KHQ7((Object) this, (Object) formError, (Object) g0Var, (Object) aVar, 12));
                return;
            }
            b(C0810OooO0o.OooO0o("Failed to show with error: ", message));
            aVar.onFlowShowFailed(a(formError, "Consent form show failed"));
            return;
        }
        a("Consent form finished showing");
        aVar.onFlowHidden((Bundle) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(C0015a aVar, FormError formError, g0 g0Var, ConsentForm consentForm) {
        a("Successfully re-loaded consent form");
        this.c = consentForm;
        Activity u0 = this.a.u0();
        if (u0 == null) {
            aVar.onFlowShowFailed(a(formError, "Consent form show failed"));
        } else {
            b(u0, g0Var, aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(C0015a aVar, FormError formError, FormError formError2) {
        b("Retry to load failed with error: " + formError2.getMessage());
        aVar.onFlowShowFailed(a(formError, "Consent form show failed"));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0010, code lost:
        if (r1 != 4) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.applovin.impl.privacy.cmp.CmpErrorImpl a(com.google.android.ump.FormError r4, java.lang.String r5) {
        /*
            r3 = this;
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.UNSPECIFIED
            int r1 = r4.getErrorCode()
            r2 = 1
            if (r1 == r2) goto L_0x0016
            r2 = 2
            if (r1 == r2) goto L_0x0016
            r2 = 3
            if (r1 == r2) goto L_0x0013
            r2 = 4
            if (r1 == r2) goto L_0x0016
            goto L_0x0018
        L_0x0013:
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.INTEGRATION_ERROR
            goto L_0x0018
        L_0x0016:
            com.applovin.sdk.AppLovinCmpError$Code r0 = com.applovin.sdk.AppLovinCmpError.Code.FORM_UNAVAILABLE
        L_0x0018:
            com.applovin.impl.privacy.cmp.CmpErrorImpl r1 = new com.applovin.impl.privacy.cmp.CmpErrorImpl
            int r2 = r4.getErrorCode()
            java.lang.String r4 = r4.getMessage()
            r1.<init>(r0, r5, r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.privacy.cmp.a.a(com.google.android.ump.FormError, java.lang.String):com.applovin.impl.privacy.cmp.CmpErrorImpl");
    }

    private void a(String str) {
        if (o.a()) {
            this.f3437b.a("GoogleCmpAdapter", str);
        }
    }
}
