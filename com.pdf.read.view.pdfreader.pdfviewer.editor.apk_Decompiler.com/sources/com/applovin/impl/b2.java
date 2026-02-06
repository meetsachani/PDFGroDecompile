package com.applovin.impl;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.adview.AppLovinInterstitialAd;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class b2 {
    public final Map a = C0810OooO0o.OooOOO0();

    /* renamed from: b  reason: collision with root package name */
    protected final k f3276b;
    protected final AppLovinAdServiceImpl c;
    /* access modifiers changed from: private */
    public AppLovinAd d;
    private String e;
    private SoftReference f;
    private final Object g = new Object();
    private volatile String h;
    /* access modifiers changed from: private */
    public volatile boolean i = false;
    /* access modifiers changed from: private */
    public volatile double j;

    public class a implements AppLovinAdRewardListener {
        public a() {
        }

        public void userOverQuota(AppLovinAd appLovinAd, Map map) {
            b2.this.f3276b.O();
            if (o.a()) {
                o O = b2.this.f3276b.O();
                O.b("IncentivizedAdController", "User over quota: " + map);
            }
        }

        public void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            b2.this.f3276b.O();
            if (o.a()) {
                o O = b2.this.f3276b.O();
                O.b("IncentivizedAdController", "Reward rejected: " + map);
            }
        }

        public void userRewardVerified(AppLovinAd appLovinAd, Map map) {
            b2.this.f3276b.O();
            if (o.a()) {
                o O = b2.this.f3276b.O();
                O.a("IncentivizedAdController", "Reward validated: " + map);
            }
        }

        public void validationRequestFailed(AppLovinAd appLovinAd, int i) {
            b2.this.f3276b.O();
            if (o.a()) {
                o O = b2.this.f3276b.O();
                O.b("IncentivizedAdController", "Reward validation failed: " + i);
            }
        }
    }

    public class c implements f2, AppLovinAdVideoPlaybackListener, AppLovinAdRewardListener, AppLovinAdClickListener {
        private final AppLovinAd a;

        /* renamed from: b  reason: collision with root package name */
        private final AppLovinAdDisplayListener f3278b;
        private final AppLovinAdClickListener c;
        private final AppLovinAdVideoPlaybackListener d;
        private final AppLovinAdRewardListener e;

        public /* synthetic */ c(b2 b2Var, AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener, a aVar) {
            this(appLovinAd, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
        }

        private void a(com.applovin.impl.sdk.ad.b bVar) {
            int i;
            String str;
            b2.this.f3276b.O();
            if (o.a()) {
                b2.this.f3276b.O().a("IncentivizedAdController", "Finishing direct ad...");
            }
            String a2 = b2.this.b();
            if (!StringUtils.isValidString(a2) || !b2.this.i) {
                b2.this.f3276b.O();
                if (o.a()) {
                    o O = b2.this.f3276b.O();
                    StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Invalid reward state - result: ", a2, " and wasFullyEngaged: ");
                    OooOOO0.append(b2.this.i);
                    O.b("IncentivizedAdController", OooOOO0.toString());
                }
                b2.this.f3276b.O();
                if (o.a()) {
                    b2.this.f3276b.O().a("IncentivizedAdController", "Cancelling any incoming reward requests for this ad");
                }
                bVar.d();
                if (b2.this.i) {
                    b2.this.f3276b.O();
                    if (o.a()) {
                        b2.this.f3276b.O().b("IncentivizedAdController", "User closed the ad after fully watching but reward validation task did not return on time");
                    }
                    str = "network_timeout";
                    i = AppLovinErrorCodes.INCENTIVIZED_SERVER_TIMEOUT;
                } else {
                    str = bVar.F() != null ? bVar.F() : "unknown_early_dismissal_source";
                    b2.this.f3276b.O();
                    if (o.a()) {
                        o O2 = b2.this.f3276b.O();
                        O2.b("IncentivizedAdController", "Ad closed prematurely from source: " + str);
                    }
                    i = AppLovinErrorCodes.INCENTIVIZED_USER_CLOSED_VIDEO;
                }
                bVar.a(b4.a(str));
                b2.this.f3276b.O();
                if (o.a()) {
                    b2.this.f3276b.O().a("IncentivizedAdController", "Notifying listener of reward validation failure");
                }
                l2.a(this.e, (AppLovinAd) bVar, i);
                HashMap<String, String> hashMap = CollectionUtils.hashMap("details", String.valueOf(b2.this.j));
                CollectionUtils.putStringIfValid("source", str, hashMap);
                b2.this.f3276b.g().a(y1.w, bVar, (Map) hashMap);
            }
            if (!bVar.N0().getAndSet(true)) {
                b2.this.f3276b.O();
                if (o.a()) {
                    b2.this.f3276b.O().a("IncentivizedAdController", "Scheduling report rewarded ad...");
                }
                b2.this.f3276b.q0().a((w4) new a6(bVar, b2.this.f3276b), r5.b.OTHER);
            }
        }

        public void adClicked(AppLovinAd appLovinAd) {
            l2.a(this.c, appLovinAd);
        }

        public void adDisplayed(AppLovinAd appLovinAd) {
            l2.a(this.f3278b, appLovinAd);
        }

        public void adHidden(AppLovinAd appLovinAd) {
            String str;
            AppLovinAd f2 = appLovinAd instanceof com.applovin.impl.sdk.ad.c ? ((com.applovin.impl.sdk.ad.c) appLovinAd).f() : appLovinAd;
            if (f2 instanceof com.applovin.impl.sdk.ad.b) {
                a((com.applovin.impl.sdk.ad.b) f2);
            } else {
                if (f2 == null) {
                    str = "null/expired ad";
                } else {
                    str = "invalid ad of type: " + f2;
                }
                b2.this.f3276b.O();
                if (o.a()) {
                    b2.this.f3276b.O().b("IncentivizedAdController", "Received `adHidden` callback for " + str);
                }
            }
            b2.this.a(f2);
            b2.this.f3276b.O();
            if (o.a()) {
                b2.this.f3276b.O().a("IncentivizedAdController", "Notifying listener of rewarded ad dismissal");
            }
            l2.b(this.f3278b, appLovinAd);
        }

        public void onAdDisplayFailed(String str) {
            String str2;
            AppLovinAd appLovinAd = this.a;
            if (appLovinAd instanceof com.applovin.impl.sdk.ad.c) {
                appLovinAd = ((com.applovin.impl.sdk.ad.c) appLovinAd).f();
            }
            boolean z = this.f3278b instanceof f2;
            if (appLovinAd instanceof com.applovin.impl.sdk.ad.b) {
                a((com.applovin.impl.sdk.ad.b) appLovinAd);
            } else {
                if (appLovinAd == null) {
                    str2 = "null/expired ad";
                } else {
                    str2 = "invalid ad of type: " + appLovinAd;
                }
                b2.this.f3276b.O();
                if (o.a()) {
                    b2.this.f3276b.O().b("IncentivizedAdController", C0810OooO0o.OooOO0O(new StringBuilder("Received `"), z ? "adDisplayFailed" : "adHidden", "` callback for ", str2));
                }
            }
            b2.this.a(appLovinAd);
            if (z) {
                l2.a(this.f3278b, str);
            } else {
                l2.b(this.f3278b, this.a);
            }
        }

        public void userOverQuota(AppLovinAd appLovinAd, Map map) {
            b2.this.a("quota_exceeded");
            l2.b(this.e, appLovinAd, map);
            b2.this.f3276b.g().a(y1.v, (com.applovin.impl.sdk.ad.b) appLovinAd, (Map) CollectionUtils.hashMap("error_message", "quota_exceeded"));
        }

        public void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            b2.this.a("rejected");
            l2.a(this.e, appLovinAd, map);
            b2.this.f3276b.g().a(y1.v, (com.applovin.impl.sdk.ad.b) appLovinAd, (Map) CollectionUtils.hashMap("error_message", "rejected"));
        }

        public void userRewardVerified(AppLovinAd appLovinAd, Map map) {
            b2.this.a("accepted");
            l2.c(this.e, appLovinAd, map);
        }

        public void validationRequestFailed(AppLovinAd appLovinAd, int i) {
            b2.this.a("network_timeout");
            l2.a(this.e, appLovinAd, i);
            b2.this.f3276b.g().a(y1.v, (com.applovin.impl.sdk.ad.b) appLovinAd, (Map) CollectionUtils.hashMap("error_message", "network_timeout"));
        }

        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            l2.a(this.d, appLovinAd);
        }

        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d2, boolean z) {
            l2.a(this.d, appLovinAd, d2, z);
            double unused = b2.this.j = d2;
            boolean unused2 = b2.this.i = z;
        }

        private c(AppLovinAd appLovinAd, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
            this.a = appLovinAd;
            this.f3278b = appLovinAdDisplayListener;
            this.c = appLovinAdClickListener;
            this.d = appLovinAdVideoPlaybackListener;
            this.e = appLovinAdRewardListener;
        }
    }

    public b2(String str, AppLovinSdk appLovinSdk) {
        this.f3276b = appLovinSdk.a();
        this.c = (AppLovinAdServiceImpl) appLovinSdk.getAdService();
        this.e = str;
    }

    private void e() {
        AppLovinAdLoadListener appLovinAdLoadListener;
        SoftReference softReference = this.f;
        if (softReference != null && (appLovinAdLoadListener = (AppLovinAdLoadListener) softReference.get()) != null) {
            appLovinAdLoadListener.failedToReceiveAd(AppLovinErrorCodes.INCENTIVIZED_NO_AD_PRELOADED);
        }
    }

    public boolean d() {
        return this.d != null;
    }

    public String c() {
        return this.e;
    }

    public class b implements AppLovinAdLoadListener {
        private final AppLovinAdLoadListener a;

        public b(AppLovinAdLoadListener appLovinAdLoadListener) {
            this.a = appLovinAdLoadListener;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(AppLovinAd appLovinAd) {
            try {
                this.a.adReceived(appLovinAd);
            } catch (Throwable th) {
                o.c("AppLovinIncentivizedInterstitial", "Unable to notify ad listener about a newly loaded ad", th);
                b2.this.f3276b.E().a("IncentivizedAdController", "adLoaded", th);
            }
        }

        public void adReceived(AppLovinAd appLovinAd) {
            AppLovinAd unused = b2.this.d = appLovinAd;
            if (this.a != null) {
                AppLovinSdkUtils.runOnUiThread(new Wja3o2vx62(0, this, appLovinAd));
            }
        }

        public void failedToReceiveAd(int i) {
            if (this.a != null) {
                AppLovinSdkUtils.runOnUiThread(new HISPj7KHQ7(this, i));
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(int i) {
            try {
                this.a.failedToReceiveAd(i);
            } catch (Throwable th) {
                o.c("AppLovinIncentivizedInterstitial", "Unable to notify listener about ad load failure", th);
                b2.this.f3276b.E().a("IncentivizedAdController", "adLoadFailed", th);
            }
        }
    }

    public void b(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.f3276b.O();
        if (o.a()) {
            this.f3276b.O().a("IncentivizedAdController", "User requested preload of incentivized ad...");
        }
        this.f = new SoftReference(appLovinAdLoadListener);
        if (d()) {
            o.h("IncentivizedAdController", "Attempted to call preloadAndNotify: while an ad was already loaded or currently being played. Do not call preloadAndNotify: again until the last ad has been closed (adHidden).");
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.adReceived(this.d);
                return;
            }
            return;
        }
        a((AppLovinAdLoadListener) new b(appLovinAdLoadListener));
    }

    private void a(AppLovinAdLoadListener appLovinAdLoadListener) {
        this.c.loadNextIncentivizedAd(this.e, appLovinAdLoadListener);
    }

    private void a(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl;
        if (appLovinAd != null) {
            appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        } else {
            appLovinAdImpl = (AppLovinAdImpl) this.d;
        }
        AppLovinAdImpl appLovinAdImpl2 = appLovinAdImpl;
        if (appLovinAdImpl2 != null) {
            a(appLovinAdImpl2, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
            return;
        }
        o.h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
        e();
    }

    public void b(AppLovinAd appLovinAd, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        if (appLovinAdRewardListener == null) {
            appLovinAdRewardListener = a();
        }
        a(appLovinAd, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    public void b(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        a(appLovinAd, viewGroup, lifecycle, context, appLovinAdRewardListener == null ? a() : appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
    }

    private void a(AppLovinAd appLovinAd, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl;
        if (appLovinAd != null) {
            appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        } else {
            appLovinAdImpl = (AppLovinAdImpl) this.d;
        }
        if (appLovinAdImpl != null) {
            a(appLovinAdImpl, viewGroup, lifecycle, context, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener);
            return;
        }
        o.h("IncentivizedAdController", "Skipping incentivized video playback: user attempted to play an incentivized video before one was preloaded.");
        e();
    }

    /* access modifiers changed from: private */
    public String b() {
        String str;
        synchronized (this.g) {
            str = this.h;
        }
        return str;
    }

    private void a(com.applovin.impl.sdk.ad.b bVar, AppLovinAdRewardListener appLovinAdRewardListener) {
        this.f3276b.q0().a((w4) new g6(bVar, appLovinAdRewardListener, this.f3276b), r5.b.OTHER);
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.g) {
            this.h = str;
        }
    }

    public void a(String str, Object obj) {
        this.a.put(str, obj);
    }

    private void a(AppLovinAdImpl appLovinAdImpl, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl2 = appLovinAdImpl;
        Map a2 = a2.a(appLovinAdImpl);
        CollectionUtils.putStringIfValid("source", "showRewardedAd", a2);
        this.f3276b.g().d(y1.p, a2);
        c cVar = new c(this, appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener, (a) null);
        AppLovinAd a3 = a7.a((AppLovinAd) appLovinAdImpl, this.f3276b);
        String a4 = a(a3, (AppLovinAd) appLovinAdImpl);
        if (StringUtils.isValidString(a4)) {
            a(appLovinAdImpl, a4, cVar, cVar);
            return;
        }
        Context context2 = context;
        AppLovinInterstitialAdDialog create = AppLovinInterstitialAd.create(this.f3276b.y0(), context);
        for (String str : this.a.keySet()) {
            create.setExtraInfo(str, this.a.get(str));
        }
        create.setAdDisplayListener(cVar);
        create.setAdVideoPlaybackListener(cVar);
        create.setAdClickListener(cVar);
        create.showAndRender(a3);
        a((com.applovin.impl.sdk.ad.b) a3, (AppLovinAdRewardListener) cVar);
    }

    private void a(AppLovinAdImpl appLovinAdImpl, ViewGroup viewGroup, Lifecycle lifecycle, Context context, AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdClickListener appLovinAdClickListener) {
        AppLovinAdImpl appLovinAdImpl2 = appLovinAdImpl;
        Map a2 = a2.a(appLovinAdImpl);
        CollectionUtils.putStringIfValid("source", "showRewardedAdView", a2);
        this.f3276b.g().d(y1.p, a2);
        c cVar = new c(this, appLovinAdImpl, appLovinAdRewardListener, appLovinAdVideoPlaybackListener, appLovinAdDisplayListener, appLovinAdClickListener, (a) null);
        AppLovinAd a3 = a7.a((AppLovinAd) appLovinAdImpl, this.f3276b);
        String a4 = a(a3, (AppLovinAd) appLovinAdImpl);
        if (StringUtils.isValidString(a4)) {
            a(appLovinAdImpl, a4, cVar, cVar);
            return;
        }
        Context context2 = context;
        AppLovinInterstitialAdDialog create = AppLovinInterstitialAd.create(this.f3276b.y0(), context);
        for (String str : this.a.keySet()) {
            create.setExtraInfo(str, this.a.get(str));
        }
        create.setAdDisplayListener(cVar);
        create.setAdVideoPlaybackListener(cVar);
        create.setAdClickListener(cVar);
        ViewGroup viewGroup2 = viewGroup;
        Lifecycle lifecycle2 = lifecycle;
        create.showAndRender(a3, viewGroup, lifecycle);
        a((com.applovin.impl.sdk.ad.b) a3, (AppLovinAdRewardListener) cVar);
    }

    private String a(AppLovinAd appLovinAd, AppLovinAd appLovinAd2) {
        if (appLovinAd == null) {
            o.h("IncentivizedAdController", "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.: " + appLovinAd2);
            return "Unable to retrieve the loaded ad. This can occur when attempting to show an expired ad.";
        } else if (appLovinAd2.getType() == AppLovinAdType.INCENTIVIZED) {
            return null;
        } else {
            o.h("IncentivizedAdController", "Attempting to display ad with invalid ad type: " + appLovinAd2.getType());
            return "Attempting to display ad with invalid ad type";
        }
    }

    private void a(AppLovinAd appLovinAd, String str, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, f2 f2Var) {
        l2.a(appLovinAdVideoPlaybackListener, appLovinAd, 0.0d, false);
        l2.a((AppLovinAdDisplayListener) f2Var, str);
        Map a2 = a2.a((AppLovinAdImpl) appLovinAd);
        CollectionUtils.putStringIfValid("source", "rewardedAdShowFailed", a2);
        CollectionUtils.putStringIfValid("error_message", str, a2);
        this.f3276b.g().d(y1.s, a2);
    }

    /* access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd) {
        AppLovinAd appLovinAd2 = this.d;
        if (appLovinAd2 != null) {
            if (appLovinAd2 instanceof com.applovin.impl.sdk.ad.c) {
                com.applovin.impl.sdk.ad.c cVar = (com.applovin.impl.sdk.ad.c) appLovinAd2;
                if (cVar.f() == null || appLovinAd == cVar.f()) {
                    this.d = null;
                }
            } else if (appLovinAd == appLovinAd2) {
                this.d = null;
            }
        }
    }

    private AppLovinAdRewardListener a() {
        return new a();
    }
}
