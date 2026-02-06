package com.facebook.login;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.DxDJysLV5r;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.R7N8DF4OVS;
import com.applovin.impl.d;
import com.applovin.impl.d2;
import com.applovin.impl.g0;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.l;
import com.applovin.impl.m;
import com.applovin.impl.n;
import com.applovin.impl.privacy.cmp.a;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.c;
import com.applovin.impl.sdk.d;
import com.applovin.impl.sdk.k;
import com.applovin.impl.t;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.LoginStatusCallback;
import com.facebook.Profile;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.PlatformServiceClient;
import com.facebook.internal.Utility;
import com.facebook.login.LoginManager;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.context.q;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.grow.common.utilities.subscription_module.helper.ProductPurchaseFoundListener;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.o000OoOO.C1462Wja3o2vx62;
import oOOO0O0O.o000ooo0.Oooo0;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o00ooO0O.C3336OooO0o0;
import oOOO0O0O.o00ooO0O.OooOOOO;
import oOOO0O0O.o0OO.OooO0OO;
import oOOO0O0O.o0OOOO0o.HISPj7KHQ7;
import oOOO0O0O.o0OOoooO.C4501DxDJysLV5r;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0oOoO.C6366BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONObject;

public final /* synthetic */ class cWbN6pumKk implements PlatformServiceClient.CompletedListener, C1462Wja3o2vx62, d.b, k2.a, d.a, c.C0018c, UserMessagingPlatform.OnConsentFormLoadSuccessListener, q, OnPaidEventListener, OooOOOO {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ Object o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ cWbN6pumKk(Object obj, Object obj2, Object obj3, Object obj4) {
        this.o0000OO0 = obj;
        this.o0000OO = obj2;
        this.o0000OOO = obj3;
        this.o0000OOo = obj4;
    }

    public void HISPj7KHQ7(C3336OooO0o0 oooO0o0, List list) {
        C6366BsUTWEAMAI.HISPj7KHQ7((C6366BsUTWEAMAI) this.o0000OO, (ProductPurchaseFoundListener) this.o0000OOO, (String) this.o0000OO0, (Function0) this.o0000OOo, oooO0o0, list);
    }

    public void a(Activity activity) {
        ((MaxDebuggerAdUnitDetailActivity) activity).initialize((m) this.o0000OO, (n) this.o0000OOO, ((l.b) ((j2) this.o0000OO0)).v(), (k) this.o0000OOo);
    }

    public void completed(Bundle bundle) {
        Bundle bundle2 = bundle;
        LoginManager.Companion companion = LoginManager.Companion;
        String str = (String) this.o0000OO0;
        C8255OooO0o0.OooOOO0(str, "$loggerRef");
        LoginLogger loginLogger = (LoginLogger) this.o0000OOO;
        C8255OooO0o0.OooOOO0(loginLogger, "$logger");
        LoginStatusCallback loginStatusCallback = (LoginStatusCallback) this.o0000OOo;
        C8255OooO0o0.OooOOO0(loginStatusCallback, "$responseCallback");
        String str2 = (String) this.o0000OO;
        C8255OooO0o0.OooOOO0(str2, "$applicationId");
        if (bundle2 != null) {
            String string = bundle2.getString(NativeProtocol.STATUS_ERROR_TYPE);
            String string2 = bundle2.getString(NativeProtocol.STATUS_ERROR_DESCRIPTION);
            if (string != null) {
                LoginManager.Companion.access$handleLoginStatusError(LoginManager.Companion, string, string2, str, loginLogger, loginStatusCallback);
                return;
            }
            String string3 = bundle2.getString(NativeProtocol.EXTRA_ACCESS_TOKEN);
            Date bundleLongAsDate = Utility.getBundleLongAsDate(bundle2, NativeProtocol.EXTRA_EXPIRES_SECONDS_SINCE_EPOCH, new Date(0));
            ArrayList<String> stringArrayList = bundle2.getStringArrayList(NativeProtocol.EXTRA_PERMISSIONS);
            String string4 = bundle2.getString(NativeProtocol.RESULT_ARGS_SIGNED_REQUEST);
            String string5 = bundle2.getString("graph_domain");
            Date bundleLongAsDate2 = Utility.getBundleLongAsDate(bundle2, NativeProtocol.EXTRA_DATA_ACCESS_EXPIRATION_TIME, new Date(0));
            String userIDFromSignedRequest = (string4 == null || string4.length() == 0) ? null : LoginMethodHandler.Companion.getUserIDFromSignedRequest(string4);
            if (string3 == null || string3.length() == 0 || stringArrayList == null || stringArrayList.isEmpty() || userIDFromSignedRequest == null || userIDFromSignedRequest.length() == 0) {
                loginLogger.logLoginStatusFailure(str);
                loginStatusCallback.onFailure();
                return;
            }
            AccessToken accessToken = new AccessToken(string3, str2, userIDFromSignedRequest, stringArrayList, (Collection<String>) null, (Collection<String>) null, (AccessTokenSource) null, bundleLongAsDate, (Date) null, bundleLongAsDate2, string5);
            AccessToken.Companion.setCurrentAccessToken(accessToken);
            Profile.Companion.fetchProfileForCurrentAccessToken();
            loginLogger.logLoginStatusSuccess(str);
            loginStatusCallback.onCompleted(accessToken);
            return;
        }
        loginLogger.logLoginStatusFailure(str);
        loginStatusCallback.onFailure();
    }

    public void onCancel() {
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) this.o0000OO;
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "this$0");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.o0000OOO;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$animationInfo");
        Oooo0 oooo0 = (Oooo0) this.o0000OOo;
        C8255OooO0o0.OooOOO0(oooo0, "$operation");
        View view = (View) this.o0000OO0;
        view.clearAnimation();
        r7n8df4ovs.OooO0o0().endViewTransition(view);
        dxDJysLV5r.HISPj7KHQ7();
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "Animation from operation " + oooo0 + " has been cancelled.");
        }
    }

    public void onConsentFormLoadSuccess(ConsentForm consentForm) {
        ((a) this.o0000OO0).a((a.C0015a) this.o0000OO, (FormError) this.o0000OOO, (g0) this.o0000OOo, consentForm);
    }

    public void onPaidEvent(AdValue adValue) {
        C8255OooO0o0.OooOOO0(adValue, "adValue");
        Function6 eyd3OXAZgV = C6287DxDJysLV5r.eyd3OXAZgV();
        String string = ((Context) this.o0000OO).getResources().getString(R.string.ADLIB_CONST_PAID_AD_IMPRESSION);
        C8255OooO0o0.OooOO0o(string, "getString(...)");
        Long valueOf = Long.valueOf(adValue.getValueMicros());
        String currencyCode = adValue.getCurrencyCode();
        C8255OooO0o0.OooOO0o(currencyCode, "getCurrencyCode(...)");
        Integer valueOf2 = Integer.valueOf(adValue.getPrecisionType());
        String adUnitId = ((AdView) this.o0000OOO).getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
        eyd3OXAZgV.invoke((String) this.o0000OO0, string, valueOf, currencyCode, valueOf2, adUnitId);
        C6287DxDJysLV5r.R7N8DF4OVS().invoke(Long.valueOf(adValue.getValueMicros()));
        Function2 BsUTWEAMAI = C6287DxDJysLV5r.BsUTWEAMAI();
        String currencyCode2 = adValue.getCurrencyCode();
        C8255OooO0o0.OooOO0o(currencyCode2, "getCurrencyCode(...)");
        BsUTWEAMAI.invoke(currencyCode2, Long.valueOf(adValue.getValueMicros()));
        ((Function0) this.o0000OOo).invoke();
    }

    public /* synthetic */ cWbN6pumKk(String str, LoginLogger loginLogger, LoginStatusCallback loginStatusCallback, String str2) {
        this.o0000OO0 = str;
        this.o0000OOO = loginLogger;
        this.o0000OOo = loginStatusCallback;
        this.o0000OO = str2;
    }

    public void a(d2 d2Var, j2 j2Var) {
        ((com.applovin.impl.k) this.o0000OO0).a((k) this.o0000OO, (m) this.o0000OOO, (n) this.o0000OOo, d2Var, j2Var);
    }

    public /* synthetic */ cWbN6pumKk(C6366BsUTWEAMAI bsUTWEAMAI, ProductPurchaseFoundListener productPurchaseFoundListener, String str, Function0 function0) {
        this.o0000OO = bsUTWEAMAI;
        this.o0000OOO = productPurchaseFoundListener;
        this.o0000OO0 = str;
        this.o0000OOo = function0;
    }

    public void a(b bVar) {
        ((AppLovinAdServiceImpl) this.o0000OO0).a((AppLovinAdLoadListener) this.o0000OO, (JSONObject) this.o0000OOO, (t) this.o0000OOo, bVar);
    }

    public void a(b bVar, String str) {
        ((com.applovin.impl.sdk.d) this.o0000OO0).a((d.a) this.o0000OO, (c.a) this.o0000OOO, (t) this.o0000OOo, bVar, str);
    }

    public void a(OooO0OO oooO0OO) {
        C4501DxDJysLV5r dxDJysLV5r = (C4501DxDJysLV5r) this.o0000OO0;
        dxDJysLV5r.DxDJysLV5r.post(new OooOo(dxDJysLV5r, (g) this.o0000OO, oooO0OO, (com.five_corp.ad.internal.adselector.b) this.o0000OOo, (HISPj7KHQ7) this.o0000OOO, 6));
    }
}
