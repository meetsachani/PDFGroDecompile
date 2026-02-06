package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.r1;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.itextpdf.text.pdf.PdfFormField;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public class h2 implements AppLovinInterstitialAdDialog {
    protected final k a;

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference f3316b;
    private final Map c = C0810OooO0o.OooOOO0();
    private volatile AppLovinAdLoadListener d;
    /* access modifiers changed from: private */
    public volatile AppLovinAdDisplayListener e;
    private volatile AppLovinAdVideoPlaybackListener f;
    private volatile AppLovinAdClickListener g;
    /* access modifiers changed from: private */
    public volatile com.applovin.impl.sdk.ad.b h;

    public class a implements AppLovinAdLoadListener {
        public a() {
        }

        public void adReceived(AppLovinAd appLovinAd) {
            h2.this.b(appLovinAd);
            h2.this.showAndRender(appLovinAd);
        }

        public void failedToReceiveAd(int i) {
            h2.this.b(i);
        }
    }

    public h2(AppLovinSdk appLovinSdk, Context context) {
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        } else if (context != null) {
            this.a = appLovinSdk.a();
            this.f3316b = new WeakReference(context);
        } else {
            throw new IllegalArgumentException("No context specified");
        }
    }

    private Context e() {
        return (Context) this.f3316b.get();
    }

    private long g() {
        String str = this.a.n0().getExtraParameters().get("fullscreen_ad_display_delay_enabled");
        if (str == null || Boolean.parseBoolean(str)) {
            return Math.max(0, ((Long) this.a.a(l4.T1)).longValue());
        }
        return 0;
    }

    public AppLovinAdDisplayListener c() {
        return this.e;
    }

    public AppLovinAdVideoPlaybackListener d() {
        return this.f;
    }

    public com.applovin.impl.sdk.ad.b f() {
        return this.h;
    }

    public Map h() {
        return this.c;
    }

    public boolean i() {
        com.applovin.impl.sdk.ad.b bVar = this.h;
        if (bVar == null) {
            return false;
        }
        bVar.B0();
        AppLovinSdkUtils.runOnUiThread(true, new C3406SJowARcXwM(4, this, bVar));
        return true;
    }

    public void setAdClickListener(AppLovinAdClickListener appLovinAdClickListener) {
        this.g = appLovinAdClickListener;
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.e = appLovinAdDisplayListener;
    }

    public void setAdLoadListener(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.d = appLovinAdLoadListener;
    }

    public void setAdVideoPlaybackListener(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        this.f = appLovinAdVideoPlaybackListener;
    }

    public void setExtraInfo(String str, Object obj) {
        if (str != null) {
            this.c.put(str, obj);
            return;
        }
        throw new IllegalArgumentException("No key specified");
    }

    public void show() {
        a((AppLovinAdLoadListener) new a());
    }

    public void showAndRender(AppLovinAd appLovinAd) {
        if (appLovinAd.getType() != AppLovinAdType.INCENTIVIZED) {
            Map a2 = a2.a((AppLovinAdImpl) appLovinAd);
            CollectionUtils.putStringIfValid("source", "showInterstitialAd", a2);
            this.a.g().d(y1.p, a2);
        }
        AppLovinAd a3 = a7.a(appLovinAd, this.a);
        Context e2 = e();
        String a4 = a(a3, appLovinAd, e2);
        if (StringUtils.isValidString(a4)) {
            a(appLovinAd, a4);
        } else {
            a((com.applovin.impl.sdk.ad.b) a3, e2);
        }
    }

    public String toString() {
        return "AppLovinInterstitialAdDialog{}";
    }

    public AppLovinAdClickListener b() {
        return this.g;
    }

    /* access modifiers changed from: private */
    public static void b(com.applovin.impl.sdk.ad.b bVar, AppLovinAdDisplayListener appLovinAdDisplayListener, String str, Throwable th, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver) {
        appLovinFullscreenAdViewObserver.onDestroy();
        a(bVar, appLovinAdDisplayListener, str, th, (AppLovinFullscreenActivity) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Lifecycle lifecycle, AppLovinAd appLovinAd, ViewGroup viewGroup, Activity activity) {
        a((com.applovin.impl.sdk.ad.b) appLovinAd, viewGroup, new AppLovinFullscreenAdViewObserver(lifecycle, this), activity);
    }

    /* access modifiers changed from: private */
    /* renamed from: b */
    public void a(Context context) {
        Intent intent = new Intent(context, AppLovinFullscreenActivity.class);
        intent.putExtra("com.applovin.interstitial.sdk_key", this.a.i0());
        AppLovinFullscreenActivity.parentInterstitialWrapper = this;
        if (this.a.e().a() == null && ((Boolean) this.a.a(l4.s2)).booleanValue()) {
            intent.addFlags(PdfFormField.FF_DONOTSCROLL);
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        if (context instanceof Activity) {
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(0, 0);
        } else {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    public static void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdDisplayListener appLovinAdDisplayListener, String str, Throwable th, AppLovinFullscreenActivity appLovinFullscreenActivity) {
        o.c("InterstitialAdDialogWrapper", str, th);
        if (appLovinAdDisplayListener instanceof f2) {
            l2.a(appLovinAdDisplayListener, str);
        } else {
            l2.b(appLovinAdDisplayListener, (AppLovinAd) bVar);
        }
        if (appLovinFullscreenActivity != null) {
            appLovinFullscreenActivity.dismiss("failed_to_display_ad");
        }
    }

    public void showAndRender(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle) {
        if (appLovinAd.getType() != AppLovinAdType.INCENTIVIZED) {
            Map a2 = a2.a((AppLovinAdImpl) appLovinAd);
            CollectionUtils.putStringIfValid("source", "showInterstitialAdView", a2);
            this.a.g().d(y1.p, a2);
        }
        if (viewGroup == null || lifecycle == null) {
            o.h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
            a(appLovinAd, "Failed to show interstitial: attempting to show ad with null container view or lifecycle object");
            return;
        }
        AppLovinAd a3 = a7.a(appLovinAd, this.a);
        Activity u0 = this.a.u0();
        String a4 = a(a3, appLovinAd, (Context) u0);
        if (StringUtils.isValidString(a4)) {
            a(appLovinAd, a4);
        } else {
            AppLovinSdkUtils.runOnUiThread(new OooOo(this, lifecycle, a3, viewGroup, u0, 1));
        }
    }

    public void a() {
        this.g = null;
        this.d = null;
        this.f = null;
        this.e = null;
    }

    public class b implements r1.f {
        final /* synthetic */ Activity a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AppLovinFullscreenAdViewObserver f3317b;
        final /* synthetic */ ViewGroup c;

        public b(Activity activity, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, ViewGroup viewGroup) {
            this.a = activity;
            this.f3317b = appLovinFullscreenAdViewObserver;
            this.c = viewGroup;
        }

        public void a(r1 r1Var) {
            if (d.a(this.a)) {
                o.h("InterstitialAdDialogWrapper", "Failed to show interstitial: attempting to show ad when parent activity is finishing");
                h2.b(h2.this.h, h2.this.e, "Failed to show interstitial: attempting to show ad when parent activity is finishing", (Throwable) null, this.f3317b);
                HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "invalidActivity");
                CollectionUtils.putStringIfValid("error_message", "Failed to show interstitial: attempting to show ad when parent activity is finishing", hashMap);
                h2.this.a.g().a(y1.s, h2.this.h, (Map) hashMap);
                return;
            }
            this.f3317b.setPresenter(r1Var);
            try {
                r1Var.a(this.c);
            } catch (Throwable th) {
                String str = "Failed to show interstitial: presenter threw exception " + th;
                o.h("InterstitialAdDialogWrapper", str);
                h2.b(h2.this.h, h2.this.e, str, th, this.f3317b);
                HashMap<String, String> hashMap2 = CollectionUtils.hashMap("source", "presentContainerView");
                CollectionUtils.putStringIfValid("error_message", str, hashMap2);
                CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap2);
                h2.this.a.g().a(y1.s, h2.this.h, (Map) hashMap2);
            }
        }

        public void a(String str, Throwable th) {
            h2.b(h2.this.h, h2.this.e, str, th, this.f3317b);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "renderInterstitialAdView");
            CollectionUtils.putStringIfValid("error_message", str, hashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
            h2.this.a.g().a(y1.s, h2.this.h, (Map) hashMap);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.ad.b bVar) {
        this.a.O();
        if (o.a()) {
            this.a.O().a("InterstitialAdDialogWrapper", "Re-showing the current ad after app launch.");
        }
        showAndRender(bVar);
    }

    /* access modifiers changed from: private */
    public void b(AppLovinAd appLovinAd) {
        AppLovinSdkUtils.runOnUiThread(new C3406SJowARcXwM(3, this, appLovinAd));
    }

    private void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.a.k().loadNextAd(AppLovinAdSize.INTERSTITIAL, appLovinAdLoadListener);
    }

    /* access modifiers changed from: private */
    public void b(int i) {
        AppLovinSdkUtils.runOnUiThread(new OooO0OO(this, i, 2));
    }

    private String a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2, Context context) {
        if (context == null) {
            o.h("InterstitialAdDialogWrapper", "Failed to show interstitial: stale activity reference provided");
            return "Failed to show interstitial: stale activity reference provided";
        } else if (appLovinAd == null) {
            o.h("InterstitialAdDialogWrapper", "Unable to retrieve the loaded ad: " + appLovinAd2);
            return "Unable to retrieve the loaded ad";
        } else if (!((AppLovinAdImpl) appLovinAd).hasShown() || !((Boolean) this.a.a(l4.G1)).booleanValue()) {
            return null;
        } else {
            o.h("InterstitialAdDialogWrapper", "Attempting to show ad again: " + appLovinAd);
            return "Attempting to show ad again";
        }
    }

    private void a(com.applovin.impl.sdk.ad.b bVar, Context context) {
        this.a.f().a((o1) bVar);
        this.h = bVar;
        long g2 = g();
        this.a.O();
        if (o.a()) {
            this.a.O().a("InterstitialAdDialogWrapper", C0810OooO0o.OooO0oO("Presenting ad with delay ", "ms...", g2));
        }
        if (((Boolean) this.a.a(l4.T0)).booleanValue()) {
            this.a.h().a(this.h);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new C3406SJowARcXwM(5, this, context), g2);
    }

    private void a(com.applovin.impl.sdk.ad.b bVar, ViewGroup viewGroup, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, Activity activity) {
        this.a.f().a((o1) bVar);
        this.h = bVar;
        long g2 = g();
        this.a.O();
        if (o.a()) {
            this.a.O().a("InterstitialAdDialogWrapper", C0810OooO0o.OooO0oO("Presenting ad with delay ", "ms...", g2));
        }
        if (((Boolean) this.a.a(l4.T0)).booleanValue()) {
            this.a.h().a(this.h);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new C3377HISPj7KHQ7((Object) this, (Object) viewGroup, (Object) activity, (Object) appLovinFullscreenAdViewObserver, 1), g2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(ViewGroup viewGroup, Activity activity, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver) {
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("InterstitialAdDialogWrapper", "Presenting ad in a containerView(" + viewGroup + ")");
        }
        viewGroup.setBackgroundColor(-16777216);
        r1.a(this.h, this.g, this.e, this.f, this.c, this.a, activity, new b(activity, appLovinFullscreenAdViewObserver, viewGroup));
    }

    private void a(AppLovinAd appLovinAd, String str) {
        if (this.e != null) {
            if (this.e instanceof f2) {
                ((f2) this.e).onAdDisplayFailed(str);
            } else {
                this.e.adHidden(appLovinAd);
            }
        }
        Map a2 = a2.a((AppLovinAdImpl) appLovinAd);
        CollectionUtils.putStringIfValid("source", "interstitialAdShowFailed", a2);
        CollectionUtils.putStringIfValid("error_message", str, a2);
        this.a.g().d(y1.s, a2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinAd appLovinAd) {
        if (this.d != null) {
            this.d.adReceived(appLovinAd);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(int i) {
        if (this.d != null) {
            this.d.failedToReceiveAd(i);
        }
    }
}
