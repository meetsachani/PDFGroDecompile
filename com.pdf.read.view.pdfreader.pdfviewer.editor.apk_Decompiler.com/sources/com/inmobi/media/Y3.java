package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.b;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class Y3 extends V1 implements Aa {

    /* renamed from: b  reason: collision with root package name */
    public long f4443b;
    public final String c;
    public final String d;
    public final String e;
    public final C5810f5 f;
    public final U3 g;
    public final String h = "Y3";
    public final AdConfig.RenderingConfig i;
    public final C8218SJowARcXwM j;
    public C6017t6 k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Y3(Context context, long j2, String str, String str2, String str3, C5810f5 f5Var) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "placementType");
        C8255OooO0o0.OooOOO0(str2, "impressionId");
        C8255OooO0o0.OooOOO0(str3, "creativeId");
        this.f4443b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = f5Var;
        LinkedHashMap linkedHashMap = K2.a;
        this.i = ((AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null)).getRendering();
        this.j = HISPj7KHQ7.Wja3o2vx62(V3.a);
        setImportantForAccessibility(2);
        getSettings().setJavaScriptEnabled(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        U3 u3 = new U3("IN_CUSTOM_EXPAND", new W3(this), new X3(this), f5Var);
        setWebViewClient(u3);
        this.g = u3;
        if (getAdConfig().getEnableCookiesOnInAppBrowser()) {
            CookieManager instance = CookieManager.getInstance();
            instance.setAcceptCookie(true);
            instance.setAcceptThirdPartyCookies(this, true);
        }
    }

    private final AdConfig getAdConfig() {
        return (AdConfig) this.j.getValue();
    }

    public final void a(String str) {
        C8255OooO0o0.OooOOO0(str, "triggerApi");
        HashMap hashMap = new HashMap();
        hashMap.put("creativeId", this.e);
        hashMap.put("trigger", str);
        hashMap.put("impressionId", this.d);
        hashMap.put("adType", this.c);
        C5862ic icVar = C5862ic.a;
        C5862ic.b("BlockAutoRedirection", hashMap, C5922mc.SDK);
    }

    public final boolean d() {
        C8255OooO0o0.OooOO0o(this.h, "TAG");
        return !this.i.getAutoRedirectionEnforcement() || ((getViewTouchTimestamp() > -1 ? 1 : (getViewTouchTimestamp() == -1 ? 0 : -1)) != 0 && ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) > this.i.getUserTouchResetTime() ? 1 : ((SystemClock.elapsedRealtime() - getViewTouchTimestamp()) == this.i.getUserTouchResetTime() ? 0 : -1)) < 0);
    }

    public final C5946o6 f() {
        C5961p6 p6Var = new C5961p6(true, "DEFAULT", getAdConfig().isCCTEnabled(), false);
        Context context = getContext();
        C5810f5 f5Var = this.f;
        C8255OooO0o0.OooOO0(context);
        return new C5946o6(context, p6Var, (C5762c2) null, (Ra) null, this, (C6031u6) null, f5Var);
    }

    @Nullable
    public final C6017t6 getLandingPageTelemetryControlInfo() {
        return this.k;
    }

    public long getViewTouchTimestamp() {
        return this.f4443b;
    }

    public final void loadData(String str, String str2, String str3) {
        C8255OooO0o0.OooOOO0(str, "data");
        super.loadData(str, str2, str3);
        U3 u3 = this.g;
        if (u3 != null) {
            u3.d = true;
        }
    }

    public final void loadUrl(String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        super.loadUrl(str);
        U3 u3 = this.g;
        if (u3 != null) {
            u3.d = true;
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return super.onTouchEvent(motionEvent);
    }

    public final void setLandingPageTelemetryControlInfo(@Nullable C6017t6 t6Var) {
        this.k = t6Var;
        U3 u3 = this.g;
        if (u3 != null) {
            u3.i = t6Var;
            u3.j = new C5976q6(t6Var, u3);
        }
    }

    public void setViewTouchTimestamp(long j2) {
        this.f4443b = j2;
    }
}
