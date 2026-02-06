package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.a3;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.g4;
import com.applovin.impl.l4;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.q2;
import com.applovin.impl.r4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.t2;
import com.applovin.impl.w4;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxAppOpenAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdViewAdapter;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdViewAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxNativeAdAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import oOOO0O0O.o00ooOo.C3412BsUTWEAMAI;
import oOOO0O0O.o00ooOo.C3415R7N8DF4OVS;
import oOOO0O0O.o00ooOo.C3416Wja3o2vx62;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public class h {
    /* access modifiers changed from: private */
    public final Handler a = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final k f3403b;
    /* access modifiers changed from: private */
    public final o c;
    private final String d;
    /* access modifiers changed from: private */
    public final a3 e;
    /* access modifiers changed from: private */
    public final String f;
    private MaxAdapter g;
    /* access modifiers changed from: private */
    public String h;
    /* access modifiers changed from: private */
    public q2 i;
    /* access modifiers changed from: private */
    public View j;
    /* access modifiers changed from: private */
    public MaxNativeAd k;
    private MaxNativeAdView l;
    private ViewGroup m;
    /* access modifiers changed from: private */
    public final b n = new b(this, (a) null);
    private MaxAdapterResponseParameters o;
    private final AtomicBoolean p = new AtomicBoolean(true);
    /* access modifiers changed from: private */
    public final AtomicBoolean q = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final AtomicBoolean r = new AtomicBoolean(false);
    private final boolean s;

    public class a implements MaxSignalCollectionListener {
        final /* synthetic */ r4 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g4 f3404b;

        public a(r4 r4Var, g4 g4Var) {
            this.a = r4Var;
            this.f3404b = g4Var;
        }

        public void onSignalCollected(String str) {
            if (!this.a.x() || !TextUtils.isEmpty(str)) {
                this.f3404b.b(str);
            } else {
                this.f3404b.a((Object) new MaxErrorImpl("Signal is not a valid string"));
            }
        }

        public void onSignalCollectionFailed(String str) {
            this.f3404b.a((Object) new MaxErrorImpl(str));
        }
    }

    public class b implements MaxInterstitialAdapterListener, MaxAppOpenAdapterListener, MaxRewardedAdapterListener, MaxAdViewAdapterListener, MaxNativeAdAdapterListener {
        /* access modifiers changed from: private */
        public MediationServiceImpl.b a;

        private b() {
        }

        private void b(String str, Bundle bundle) {
            if (h.this.i.w().compareAndSet(false, true)) {
                a(str, (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 2));
            }
        }

        private void c(String str, Bundle bundle) {
            if (h.this.i.w().get()) {
                o unused = h.this.c;
                if (o.a()) {
                    o a2 = h.this.c;
                    a2.b("MediationAdapterWrapper", h.this.f + ": blocking ad loaded callback for " + h.this.i + " since onAdHidden() has been called");
                }
                h.this.f3403b.u().a(h.this.i, str);
                return;
            }
            h.this.r.set(true);
            a(str, (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 0));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(Bundle bundle) {
            this.a.a(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(Bundle bundle) {
            this.a.a(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void f(Bundle bundle) {
            this.a.a(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(Bundle bundle) {
            this.a.c(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void h(Bundle bundle) {
            this.a.c(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void i(Bundle bundle) {
            this.a.e(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void j(Bundle bundle) {
            if (h.this.q.compareAndSet(false, true)) {
                this.a.f(h.this.i, bundle);
            }
        }

        public void onAdViewAdClicked() {
            onAdViewAdClicked((Bundle) null);
        }

        public void onAdViewAdCollapsed() {
            onAdViewAdCollapsed((Bundle) null);
        }

        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAdViewAdDisplayFailed(maxAdapterError, (Bundle) null);
        }

        public void onAdViewAdDisplayed() {
            onAdViewAdDisplayed((Bundle) null);
        }

        public void onAdViewAdExpanded() {
            onAdViewAdExpanded((Bundle) null);
        }

        public void onAdViewAdHidden() {
            onAdViewAdHidden((Bundle) null);
        }

        public void onAdViewAdLoadFailed(MaxAdapterError maxAdapterError) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": adview ad ad failed to load with error: " + maxAdapterError);
            }
            a("onAdViewAdLoadFailed", (MaxError) maxAdapterError);
        }

        public void onAdViewAdLoaded(View view) {
            onAdViewAdLoaded(view, (Bundle) null);
        }

        public void onAppOpenAdClicked() {
            onAppOpenAdClicked((Bundle) null);
        }

        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onAppOpenAdDisplayFailed(maxAdapterError, (Bundle) null);
        }

        public void onAppOpenAdDisplayed() {
            onAppOpenAdDisplayed((Bundle) null);
        }

        public void onAppOpenAdHidden() {
            onAppOpenAdHidden((Bundle) null);
        }

        public void onAppOpenAdLoadFailed(MaxAdapterError maxAdapterError) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": app open ad failed to load with error: " + maxAdapterError);
            }
            a("onAppOpenAdLoadFailed", (MaxError) maxAdapterError);
        }

        public void onAppOpenAdLoaded() {
            onAppOpenAdLoaded((Bundle) null);
        }

        public void onInterstitialAdClicked() {
            onInterstitialAdClicked((Bundle) null);
        }

        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onInterstitialAdDisplayFailed(maxAdapterError, (Bundle) null);
        }

        public void onInterstitialAdDisplayed() {
            onInterstitialAdDisplayed((Bundle) null);
        }

        public void onInterstitialAdHidden() {
            onInterstitialAdHidden((Bundle) null);
        }

        public void onInterstitialAdLoadFailed(MaxAdapterError maxAdapterError) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": interstitial ad failed to load with error " + maxAdapterError);
            }
            a("onInterstitialAdLoadFailed", (MaxError) maxAdapterError);
        }

        public void onInterstitialAdLoaded() {
            onInterstitialAdLoaded((Bundle) null);
        }

        public void onNativeAdClicked() {
            onNativeAdClicked((Bundle) null);
        }

        public void onNativeAdDisplayed(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": native ad displayed with extra info: " + bundle);
            }
            a("onNativeAdDisplayed", bundle);
        }

        public void onNativeAdLoadFailed(MaxAdapterError maxAdapterError) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": native ad ad failed to load with error: " + maxAdapterError);
            }
            a("onNativeAdLoadFailed", (MaxError) maxAdapterError);
        }

        public void onNativeAdLoaded(MaxNativeAd maxNativeAd, Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": native ad loaded with extra info: " + bundle);
            }
            MaxNativeAd unused2 = h.this.k = maxNativeAd;
            c("onNativeAdLoaded", bundle);
        }

        public void onRewardedAdClicked() {
            onRewardedAdClicked((Bundle) null);
        }

        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError) {
            onRewardedAdDisplayFailed(maxAdapterError, (Bundle) null);
        }

        public void onRewardedAdDisplayed() {
            onRewardedAdDisplayed((Bundle) null);
        }

        public void onRewardedAdHidden() {
            onRewardedAdHidden((Bundle) null);
        }

        public void onRewardedAdLoadFailed(MaxAdapterError maxAdapterError) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": rewarded ad failed to load with error: " + maxAdapterError);
            }
            a("onRewardedAdLoadFailed", (MaxError) maxAdapterError);
        }

        public void onRewardedAdLoaded() {
            onRewardedAdLoaded((Bundle) null);
        }

        public void onUserRewarded(MaxReward maxReward) {
            onUserRewarded(maxReward, (Bundle) null);
        }

        public /* synthetic */ b(h hVar, a aVar) {
            this();
        }

        public void onAdViewAdClicked(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": adview ad clicked with extra info: " + bundle);
            }
            a("onAdViewAdClicked", (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 3));
        }

        public void onAdViewAdCollapsed(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": adview ad collapsed");
            }
            a("onAdViewAdCollapsed", (MaxAdListener) this.a, (Runnable) new DxDJysLV5r(this));
        }

        public void onAdViewAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": adview ad failed to display with error: " + maxAdapterError);
            }
            a("onAdViewAdDisplayFailed", (MaxError) maxAdapterError, bundle);
        }

        public void onAdViewAdDisplayed(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": adview ad displayed with extra info: " + bundle);
            }
            a("onAdViewAdDisplayed", bundle);
        }

        public void onAdViewAdExpanded(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": adview ad expanded");
            }
            a("onAdViewAdExpanded", (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 9));
        }

        public void onAdViewAdHidden(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": adview ad hidden with extra info: " + bundle);
            }
            b("onAdViewAdHidden", bundle);
        }

        public void onAdViewAdLoaded(View view, Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": adview ad loaded with extra info: " + bundle);
            }
            View unused2 = h.this.j = view;
            c("onAdViewAdLoaded", bundle);
        }

        public void onAppOpenAdClicked(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": app open ad clicked with extra info: " + bundle);
            }
            a("onAppOpenAdClicked", (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 8));
        }

        public void onAppOpenAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": app open ad display failed with error: " + maxAdapterError);
            }
            a("onAppOpenAdDisplayFailed", (MaxError) maxAdapterError, bundle);
        }

        public void onAppOpenAdDisplayed(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": app open ad displayed with extra info: " + bundle);
            }
            a("onAppOpenAdDisplayed", bundle);
        }

        public void onAppOpenAdHidden(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": app open ad hidden with extra info: " + bundle);
            }
            b("onAppOpenAdHidden", bundle);
        }

        public void onAppOpenAdLoaded(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": app open ad loaded with extra info: " + bundle);
            }
            c("onAppOpenAdLoaded", bundle);
        }

        public void onInterstitialAdClicked(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": interstitial ad clicked with extra info: " + bundle);
            }
            a("onInterstitialAdClicked", (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 7));
        }

        public void onInterstitialAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": interstitial ad failed to display with error " + maxAdapterError);
            }
            a("onInterstitialAdDisplayFailed", (MaxError) maxAdapterError, bundle);
        }

        public void onInterstitialAdDisplayed(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": interstitial ad displayed with extra info: " + bundle);
            }
            a("onInterstitialAdDisplayed", bundle);
        }

        public void onInterstitialAdHidden(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": interstitial ad hidden with extra info " + bundle);
            }
            b("onInterstitialAdHidden", bundle);
        }

        public void onInterstitialAdLoaded(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": interstitial ad loaded with extra info: " + bundle);
            }
            c("onInterstitialAdLoaded", bundle);
        }

        public void onNativeAdClicked(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": native ad clicked");
            }
            a("onNativeAdClicked", (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 1));
        }

        public void onRewardedAdClicked(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": rewarded ad clicked with extra info: " + bundle);
            }
            a("onRewardedAdClicked", (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 4));
        }

        public void onRewardedAdDisplayFailed(MaxAdapterError maxAdapterError, Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.k("MediationAdapterWrapper", h.this.f + ": rewarded ad display failed with error: " + maxAdapterError);
            }
            a("onRewardedAdDisplayFailed", (MaxError) maxAdapterError, bundle);
        }

        public void onRewardedAdDisplayed(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": rewarded ad displayed with extra info: " + bundle);
            }
            a("onRewardedAdDisplayed", bundle);
        }

        public void onRewardedAdHidden(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": rewarded ad hidden with extra info: " + bundle);
            }
            b("onRewardedAdHidden", bundle);
        }

        public void onRewardedAdLoaded(Bundle bundle) {
            o unused = h.this.c;
            if (o.a()) {
                o a2 = h.this.c;
                a2.d("MediationAdapterWrapper", h.this.f + ": rewarded ad loaded with extra info: " + bundle);
            }
            c("onRewardedAdLoaded", bundle);
        }

        public void onUserRewarded(MaxReward maxReward, Bundle bundle) {
            if (h.this.i instanceof t2) {
                t2 t2Var = (t2) h.this.i;
                if (t2Var.m0().compareAndSet(false, true)) {
                    o unused = h.this.c;
                    if (o.a()) {
                        o a2 = h.this.c;
                        a2.d("MediationAdapterWrapper", h.this.f + ": user was rewarded: " + maxReward);
                    }
                    a("onUserRewarded", (MaxAdListener) this.a, (Runnable) new BsUTWEAMAI(this, t2Var, maxReward, bundle, 0));
                }
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(Bundle bundle) {
            this.a.d(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public void a(MediationServiceImpl.b bVar) {
            if (bVar != null) {
                this.a = bVar;
                return;
            }
            throw new IllegalArgumentException("No listener specified");
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(Bundle bundle) {
            this.a.a(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public void a(String str, MaxError maxError) {
            if (h.this.i.w().get()) {
                o unused = h.this.c;
                if (o.a()) {
                    o a2 = h.this.c;
                    a2.b("MediationAdapterWrapper", h.this.f + ": blocking ad load failed callback for " + h.this.i + " since onAdHidden() has been called");
                }
                h.this.f3403b.u().a(h.this.i, str);
                return;
            }
            a(str, (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, maxError, 10));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(MaxError maxError) {
            if (h.this.q.compareAndSet(false, true)) {
                this.a.onAdLoadFailed(h.this.h, maxError);
            }
        }

        private void a(String str, Bundle bundle) {
            if (h.this.i.w().get()) {
                o unused = h.this.c;
                if (o.a()) {
                    o a2 = h.this.c;
                    a2.b("MediationAdapterWrapper", h.this.f + ": blocking ad displayed callback for " + h.this.i + " since onAdHidden() has been called");
                }
                h.this.f3403b.u().a(h.this.i, str);
            } else if (((Boolean) h.this.f3403b.a(g3.P7)).booleanValue()) {
                a(str, (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 5));
            } else if (h.this.i.u().compareAndSet(false, true)) {
                a(str, (MaxAdListener) this.a, (Runnable) new Wja3o2vx62(this, bundle, 6));
            }
        }

        /* access modifiers changed from: private */
        public void a(String str, MaxError maxError, Bundle bundle) {
            if (h.this.i.w().get()) {
                o unused = h.this.c;
                if (o.a()) {
                    o a2 = h.this.c;
                    a2.b("MediationAdapterWrapper", h.this.f + ": blocking ad display failed callback for " + h.this.i + " since onAdHidden() has been called");
                }
                h.this.f3403b.u().a(h.this.i, str);
                return;
            }
            a(str, (MaxAdListener) this.a, (Runnable) new eyd3OXAZgV(this, 0, maxError, bundle));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(MaxError maxError, Bundle bundle) {
            this.a.a((MaxAd) h.this.i, maxError, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(t2 t2Var, MaxReward maxReward, Bundle bundle) {
            this.a.a((MaxAd) t2Var, maxReward, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(Bundle bundle) {
            this.a.a(h.this.i, bundle);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a() {
            this.a.onAdCollapsed(h.this.i);
        }

        private void a(String str, MaxAdListener maxAdListener, Runnable runnable) {
            h.this.a.post(new BsUTWEAMAI(this, runnable, maxAdListener, str, 1));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(Runnable runnable, MaxAdListener maxAdListener, String str) {
            try {
                runnable.run();
            } catch (Throwable th) {
                o.c("MediationAdapterWrapper", OooOOO0.OooO0O0("Failed to forward call (", str, ") to ", maxAdListener != null ? maxAdListener.getClass().getName() : null), th);
                h.this.f3403b.E().a("MediationAdapterWrapper", str, th, (Map) CollectionUtils.hashMap("adapter_class", h.this.e.b()));
            }
        }
    }

    public static class c implements MaxAdapter.OnCompletionListener {
        private final k a;

        /* renamed from: b  reason: collision with root package name */
        private final a3 f3406b;
        private final long c;
        private final MaxAdapter.OnCompletionListener d;

        public c(k kVar, a3 a3Var, long j, MaxAdapter.OnCompletionListener onCompletionListener) {
            this.a = kVar;
            this.f3406b = a3Var;
            this.c = j;
            this.d = onCompletionListener;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(MaxAdapter.InitializationStatus initializationStatus, String str) {
            this.a.S().a(this.f3406b, SystemClock.elapsedRealtime() - this.c, initializationStatus, str);
            MaxAdapter.OnCompletionListener onCompletionListener = this.d;
            if (onCompletionListener != null) {
                onCompletionListener.onCompletion(initializationStatus, str);
            }
        }

        public void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new eyd3OXAZgV(this, 1, initializationStatus, str), this.f3406b.h());
        }
    }

    public class d extends w4 {
        private final WeakReference g;

        public /* synthetic */ d(h hVar, a aVar) {
            this();
        }

        private void b(q2 q2Var) {
            if (q2Var != null) {
                this.a.Z().a(q2Var);
            }
        }

        public void run() {
            if (!h.this.q.get()) {
                if (o.a()) {
                    o oVar = this.c;
                    String str = this.f3570b;
                    oVar.b(str, h.this.f + " is timing out " + h.this.i + "...");
                }
                b(h.this.i);
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-5101, "Adapter timed out");
                b bVar = (b) this.g.get();
                if (bVar != null) {
                    bVar.a(this.f3570b, (MaxError) maxErrorImpl);
                }
            }
        }

        private d() {
            super("TaskTimeoutMediatedAd", h.this.f3403b);
            this.g = new WeakReference(h.this.n);
        }
    }

    public h(a3 a3Var, MaxAdapter maxAdapter, boolean z, k kVar) {
        if (a3Var == null) {
            throw new IllegalArgumentException("No adapter name specified");
        } else if (maxAdapter == null) {
            throw new IllegalArgumentException("No adapter specified");
        } else if (kVar != null) {
            this.d = a3Var.c();
            this.g = maxAdapter;
            this.f3403b = kVar;
            this.c = kVar.O();
            this.e = a3Var;
            this.f = maxAdapter.getClass().getSimpleName();
            this.s = z;
        } else {
            throw new IllegalArgumentException("No sdk specified");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() {
        a("destroy");
        MaxAdapter maxAdapter = this.g;
        if (maxAdapter != null) {
            this.g = null;
            maxAdapter.onDestroy();
        } else if (o.a()) {
            o oVar = this.c;
            oVar.k("MediationAdapterWrapper", "Mediation adapter '" + this.f + "' is already destroyed");
        }
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
    }

    public boolean k() {
        return this.p.get();
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("MediationAdapterWrapper{adapterTag='"), this.f, "'}");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxAppOpenAdapter) this.g).loadAppOpenAd(maxAdapterResponseParameters, activity, this.n);
    }

    public MediationServiceImpl.b c() {
        return this.n.a;
    }

    public View d() {
        return this.j;
    }

    public MaxNativeAd e() {
        return this.k;
    }

    public MaxNativeAdView f() {
        return this.l;
    }

    public String g() {
        return this.d;
    }

    public ViewGroup h() {
        return this.m;
    }

    public String i() {
        MaxAdapter maxAdapter = this.g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getSdkVersion();
        } catch (Throwable th) {
            o.c("MediationAdapterWrapper", "Failed to get adapter's SDK version for " + this.d, th);
            this.f3403b.E().a("MediationAdapterWrapper", "sdk_version", th, (Map) CollectionUtils.hashMap("adapter_class", this.e.b()));
            a("sdk_version");
            this.f3403b.T().a(this.e.b(), "sdk_version", this.i);
            return null;
        }
    }

    public boolean j() {
        return this.q.get() && this.r.get();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxRewardedAdapter) this.g).loadRewardedAd(maxAdapterResponseParameters, activity, this.n);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MediationAdapterBase) this.g).loadNativeAd(maxAdapterResponseParameters, activity, this.n);
    }

    public void a(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        b("initialize", (Runnable) new C3377HISPj7KHQ7(6, this, onCompletionListener, maxAdapterInitializationParameters, activity, false));
    }

    public void b(q2 q2Var, Activity activity) {
        C3412BsUTWEAMAI bsUTWEAMAI;
        if (a(q2Var, activity)) {
            if (q2Var.getFormat() == MaxAdFormat.INTERSTITIAL) {
                bsUTWEAMAI = new C3412BsUTWEAMAI(this, activity, 0);
            } else if (q2Var.getFormat() == MaxAdFormat.APP_OPEN) {
                bsUTWEAMAI = new C3412BsUTWEAMAI(this, activity, 1);
            } else if (q2Var.getFormat() == MaxAdFormat.REWARDED) {
                bsUTWEAMAI = new C3412BsUTWEAMAI(this, activity, 2);
            } else {
                throw new IllegalStateException("Failed to show " + q2Var + ": " + q2Var.getFormat() + " is not a supported ad format");
            }
            a((Runnable) bsUTWEAMAI, q2Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(MaxAdapter.OnCompletionListener onCompletionListener, MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (o.a()) {
            o oVar = this.c;
            oVar.a("MediationAdapterWrapper", "Initializing " + this.f + " on thread: " + Thread.currentThread() + " with 'run_on_ui_thread' value: " + this.e.r());
        }
        this.g.initialize(maxAdapterInitializationParameters, activity, new c(this.f3403b, this.e, elapsedRealtime, onCompletionListener));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Activity activity) {
        ((MaxRewardedAdapter) this.g).showRewardedAd(this.o, activity, this.n);
    }

    public void a(String str, q2 q2Var) {
        this.h = str;
        this.i = q2Var;
    }

    public void a(MaxNativeAdView maxNativeAdView) {
        this.l = maxNativeAdView;
    }

    public void a(ViewGroup viewGroup) {
        this.m = viewGroup;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(Activity activity) {
        ((MaxAppOpenAdapter) this.g).showAppOpenAd(this.o, activity, this.n);
    }

    /* JADX WARNING: type inference failed for: r12v8, types: [oOOO0O0O.o00ooOo.DxDJysLV5r] */
    /* JADX WARNING: type inference failed for: r12v9, types: [oOOO0O0O.o00ooOo.DxDJysLV5r] */
    /* JADX WARNING: type inference failed for: r12v10, types: [oOOO0O0O.o00ooOo.DxDJysLV5r] */
    /* JADX WARNING: type inference failed for: r12v11, types: [oOOO0O0O.o00ooOo.DxDJysLV5r] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.lang.String r8, com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters r9, com.applovin.impl.q2 r10, android.app.Activity r11, com.applovin.impl.mediation.MediationServiceImpl.b r12) {
        /*
            r7 = this;
            if (r10 == 0) goto L_0x00a9
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.p
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x002e
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Mediation adapter '"
            r9.<init>(r10)
            java.lang.String r10 = r7.f
            r9.append(r10)
            java.lang.String r10 = "' was disabled due to earlier failures. Loading ads with this adapter is disabled."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "MediationAdapterWrapper"
            com.applovin.impl.sdk.o.h(r10, r9)
            com.applovin.impl.mediation.MaxErrorImpl r10 = new com.applovin.impl.mediation.MaxErrorImpl
            r11 = -1
            r10.<init>(r11, r9)
            r12.onAdLoadFailed(r8, r10)
            return
        L_0x002e:
            r7.o = r9
            com.applovin.impl.mediation.h$b r8 = r7.n
            r8.a((com.applovin.impl.mediation.MediationServiceImpl.b) r12)
            com.applovin.mediation.MaxAdFormat r8 = r10.getFormat()
            com.applovin.mediation.MaxAdFormat r12 = com.applovin.mediation.MaxAdFormat.INTERSTITIAL
            if (r8 != r12) goto L_0x0044
            oOOO0O0O.o00ooOo.DxDJysLV5r r12 = new oOOO0O0O.o00ooOo.DxDJysLV5r
            r0 = 0
            r12.<init>(r7, r9, r11, r0)
            goto L_0x0077
        L_0x0044:
            com.applovin.mediation.MaxAdFormat r12 = com.applovin.mediation.MaxAdFormat.APP_OPEN
            if (r8 != r12) goto L_0x004f
            oOOO0O0O.o00ooOo.DxDJysLV5r r12 = new oOOO0O0O.o00ooOo.DxDJysLV5r
            r0 = 1
            r12.<init>(r7, r9, r11, r0)
            goto L_0x0077
        L_0x004f:
            com.applovin.mediation.MaxAdFormat r12 = com.applovin.mediation.MaxAdFormat.REWARDED
            if (r8 != r12) goto L_0x005a
            oOOO0O0O.o00ooOo.DxDJysLV5r r12 = new oOOO0O0O.o00ooOo.DxDJysLV5r
            r0 = 2
            r12.<init>(r7, r9, r11, r0)
            goto L_0x0077
        L_0x005a:
            com.applovin.mediation.MaxAdFormat r12 = com.applovin.mediation.MaxAdFormat.NATIVE
            if (r8 != r12) goto L_0x0065
            oOOO0O0O.o00ooOo.DxDJysLV5r r12 = new oOOO0O0O.o00ooOo.DxDJysLV5r
            r0 = 3
            r12.<init>(r7, r9, r11, r0)
            goto L_0x0077
        L_0x0065:
            boolean r12 = r8.isAdViewAd()
            if (r12 == 0) goto L_0x0084
            oOOO0O0O.o00ooOO.HISPj7KHQ7 r12 = new oOOO0O0O.o00ooOO.HISPj7KHQ7
            r1 = 7
            r6 = 0
            r0 = r12
            r2 = r7
            r3 = r9
            r4 = r8
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
        L_0x0077:
            com.facebook.bolts.SJowARcXwM r9 = new com.facebook.bolts.SJowARcXwM
            r11 = 26
            r9.<init>(r7, r11, r10, r12)
            java.lang.String r10 = "load_ad"
            r7.a((java.lang.String) r10, (com.applovin.mediation.MaxAdFormat) r8, (java.lang.Runnable) r9)
            return
        L_0x0084:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "Failed to load "
            r9.<init>(r11)
            r9.append(r10)
            java.lang.String r11 = ": "
            r9.append(r11)
            com.applovin.mediation.MaxAdFormat r10 = r10.getFormat()
            r9.append(r10)
            java.lang.String r10 = " is not a supported ad format"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L_0x00a9:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "No mediated ad specified"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.mediation.h.a(java.lang.String, com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters, com.applovin.impl.q2, android.app.Activity, com.applovin.impl.mediation.MediationServiceImpl$b):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxRewardedAdViewAdapter) this.g).showRewardedAd(this.o, viewGroup, lifecycle, activity, this.n);
    }

    public String b() {
        MaxAdapter maxAdapter = this.g;
        if (maxAdapter == null) {
            return null;
        }
        try {
            return maxAdapter.getAdapterVersion();
        } catch (Throwable th) {
            o.c("MediationAdapterWrapper", "Failed to get adapter version for " + this.d, th);
            this.f3403b.E().a("MediationAdapterWrapper", "adapter_version", th, (Map) CollectionUtils.hashMap("adapter_class", this.e.b()));
            a("adapter_version");
            this.f3403b.T().a(this.e.b(), "adapter_version", this.i);
            return null;
        }
    }

    private void b(String str, Runnable runnable) {
        a(str, (MaxAdFormat) null, runnable);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity) {
        ((MaxInterstitialAdapter) this.g).loadInterstitialAd(maxAdapterResponseParameters, activity, this.n);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity) {
        ((MaxAdViewAdapter) this.g).loadAdViewAd(maxAdapterResponseParameters, maxAdFormat, activity, this.n);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(q2 q2Var, Runnable runnable) {
        a(this.e, q2Var);
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start loading ad for " + this.d + " due to: " + th;
            o.h("MediationAdapterWrapper", str);
            this.n.a(C7804OooO0Oo.LOAD_AD, (MaxError) new MaxErrorImpl(-1, str));
            this.f3403b.E().a("MediationAdapterWrapper", C7804OooO0Oo.LOAD_AD, th, (Map) CollectionUtils.hashMap("adapter_class", this.e.b()));
            a(C7804OooO0Oo.LOAD_AD);
            this.f3403b.T().a(this.e.b(), C7804OooO0Oo.LOAD_AD, this.i);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Activity activity) {
        ((MaxInterstitialAdapter) this.g).showInterstitialAd(this.o, activity, this.n);
    }

    public void a(q2 q2Var, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        C3415R7N8DF4OVS r7n8df4ovs;
        if (a(q2Var, activity)) {
            if (q2Var.getFormat() == MaxAdFormat.INTERSTITIAL) {
                r7n8df4ovs = new C3415R7N8DF4OVS(this, viewGroup, lifecycle, activity, 0);
            } else if (q2Var.getFormat() == MaxAdFormat.REWARDED) {
                r7n8df4ovs = new C3415R7N8DF4OVS(this, viewGroup, lifecycle, activity, 1);
            } else {
                throw new IllegalStateException("Failed to show " + q2Var + ": " + q2Var.getFormat() + " is not a supported ad format");
            }
            a((Runnable) r7n8df4ovs, q2Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
        ((MaxInterstitialAdViewAdapter) this.g).showInterstitialAd(this.o, viewGroup, lifecycle, activity, this.n);
    }

    private boolean a(q2 q2Var, Activity activity) {
        if (q2Var == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        } else if (q2Var.A() == null) {
            o.h("MediationAdapterWrapper", "Adapter has been garbage collected");
            this.n.a("ad_show", (MaxError) new MaxErrorImpl(-1, "Adapter has been garbage collected"), (Bundle) null);
            return false;
        } else if (q2Var.A() != this) {
            throw new IllegalArgumentException("Mediated ad belongs to a different adapter");
        } else if (activity == null && MaxAdFormat.APP_OPEN != q2Var.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        } else if (!this.p.get()) {
            String str = "Mediation adapter '" + this.f + "' is disabled. Showing ads with this adapter is disabled.";
            o.h("MediationAdapterWrapper", str);
            this.n.a("ad_show", (MaxError) new MaxErrorImpl(-1, str), (Bundle) null);
            return false;
        } else if (j()) {
            return true;
        } else {
            throw new IllegalStateException(C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Mediation adapter '"), this.f, "' does not have an ad loaded. Please load an ad first"));
        }
    }

    private void a(Runnable runnable, q2 q2Var) {
        a("show_ad", q2Var.getFormat(), (Runnable) new C3406SJowARcXwM(29, this, runnable));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            String str = "Failed to start displaying ad for " + this.d + " due to: " + th;
            o.h("MediationAdapterWrapper", str);
            this.n.a("show_ad", (MaxError) new MaxErrorImpl(-1, str), (Bundle) null);
            this.f3403b.E().a("MediationAdapterWrapper", "show_ad", th, (Map) CollectionUtils.hashMap("adapter_class", this.e.b()));
            a("show_ad");
            this.f3403b.T().a(this.e.b(), "show_ad", this.i);
        }
    }

    public void a(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, r4 r4Var, Activity activity, g4 g4Var) {
        if (g4Var == null) {
            throw new IllegalArgumentException("No callback specified");
        } else if (!this.p.get()) {
            o.h("MediationAdapterWrapper", "Mediation adapter '" + this.f + "' is disabled. Signal collection ads with this adapter is disabled.");
            g4Var.a((Object) new MaxErrorImpl(C2371HISPj7KHQ7.OooO0oO(new StringBuilder("The adapter ("), this.f, ") is disabled")));
        } else {
            MaxAdapter maxAdapter = this.g;
            if (maxAdapter instanceof MaxSignalProvider) {
                b("collect_signal", (Runnable) new C3416Wja3o2vx62(this, (MaxSignalProvider) maxAdapter, maxAdapterSignalCollectionParameters, activity, r4Var, g4Var));
                return;
            }
            g4Var.a((Object) new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_NOT_SUPPORTED, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("The adapter ("), this.f, ") does not support signal collection")));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(MaxSignalProvider maxSignalProvider, MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, r4 r4Var, g4 g4Var) {
        try {
            maxSignalProvider.collectSignal(maxAdapterSignalCollectionParameters, activity, new a(r4Var, g4Var));
        } catch (Throwable th) {
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl("Failed signal collection for " + this.d + " due to: " + th);
            o.h("MediationAdapterWrapper", maxErrorImpl.getMessage());
            g4Var.a((Object) maxErrorImpl);
            this.f3403b.E().a("MediationAdapterWrapper", "collect_signal", th, (Map) CollectionUtils.hashMap("adapter_class", this.e.b()));
            a("collect_signal");
            this.f3403b.T().a(this.e.b(), "collect_signal", this.i);
        }
        if (!g4Var.c() && r4Var.m() == 0) {
            if (o.a()) {
                o oVar = this.c;
                oVar.a("MediationAdapterWrapper", "Failing signal collection " + r4Var + " since it has 0 timeout");
            }
            g4Var.a((Object) new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("The adapter ("), this.f, ") has 0 timeout")));
        }
    }

    public void a() {
        if (!this.s) {
            b("destroy", (Runnable) new C3381OooO0Oo(this, 10));
        }
    }

    private void a(a3 a3Var, q2 q2Var) {
        a((w4) new d(this, (a) null), a3Var, q2Var);
    }

    private void a(w4 w4Var, a3 a3Var, q2 q2Var) {
        long m2 = a3Var.m();
        if (m2 > 0) {
            if (o.a()) {
                o oVar = this.c;
                StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Setting timeout ", "ms for ", m2);
                if (q2Var != null) {
                    a3Var = q2Var;
                }
                OooOO0o.append(a3Var);
                oVar.a("MediationAdapterWrapper", OooOO0o.toString());
            }
            this.f3403b.q0().a(w4Var, r5.b.TIMEOUT, m2);
        } else if (o.a()) {
            o oVar2 = this.c;
            StringBuilder sb = new StringBuilder("Non-positive timeout set for ");
            if (q2Var != null) {
                a3Var = q2Var;
            }
            sb.append(a3Var);
            sb.append(", not scheduling a timeout");
            oVar2.a("MediationAdapterWrapper", sb.toString());
        }
    }

    private void a(String str) {
        if (o.a()) {
            this.c.d("MediationAdapterWrapper", C0810OooO0o.OooOO0O(new StringBuilder("Marking "), this.f, " as disabled due to: ", str));
        }
        this.p.set(false);
    }

    private void a(String str, MaxAdFormat maxAdFormat, Runnable runnable) {
        SJowARcXwM sJowARcXwM = new SJowARcXwM(this, 27, str, runnable);
        if (a(str, maxAdFormat)) {
            this.a.post(sJowARcXwM);
            return;
        }
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, ":");
        OooOO0o.append(this.e.c());
        f6 f6Var = new f6(this.f3403b, OooOO0o.toString(), sJowARcXwM);
        if (((Boolean) this.f3403b.a(l4.X)).booleanValue()) {
            this.f3403b.q0().a((w4) f6Var, this.e);
        } else {
            this.f3403b.q0().a((w4) f6Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str, Runnable runnable) {
        try {
            if (o.a()) {
                o oVar = this.c;
                oVar.a("MediationAdapterWrapper", this.f + ": running " + str + "...");
            }
            runnable.run();
            if (o.a()) {
                o oVar2 = this.c;
                oVar2.a("MediationAdapterWrapper", this.f + ": finished " + str + "");
            }
        } catch (Throwable th) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Failed operation ", str, " for ");
            OooOOO0.append(this.d);
            o.c("MediationAdapterWrapper", OooOOO0.toString(), th);
            a("fail_" + str);
            if (!str.equals("destroy")) {
                this.f3403b.T().a(this.e.b(), str, this.i);
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("is_wrapper", "true");
            CollectionUtils.putStringIfValid("adapter_class", this.e.b(), hashMap);
            this.f3403b.E().a("MediationAdapterWrapper", str, th, (Map) hashMap);
        }
    }

    private boolean a(String str, MaxAdFormat maxAdFormat) {
        Boolean Z;
        Boolean b0;
        Boolean a0;
        MaxAdapter maxAdapter = this.g;
        if (maxAdapter == null) {
            return this.e.r();
        }
        if ("initialize".equals(str)) {
            Boolean shouldInitializeOnUiThread = maxAdapter.shouldInitializeOnUiThread();
            if (shouldInitializeOnUiThread != null) {
                return shouldInitializeOnUiThread.booleanValue();
            }
        } else if ("collect_signal".equals(str)) {
            Boolean shouldCollectSignalsOnUiThread = maxAdapter.shouldCollectSignalsOnUiThread();
            if (shouldCollectSignalsOnUiThread != null) {
                return shouldCollectSignalsOnUiThread.booleanValue();
            }
        } else if (C7804OooO0Oo.LOAD_AD.equals(str) && maxAdFormat != null) {
            q2 q2Var = this.i;
            if (q2Var != null && (a0 = q2Var.a0()) != null) {
                return a0.booleanValue();
            }
            Boolean shouldLoadAdsOnUiThread = maxAdapter.shouldLoadAdsOnUiThread(maxAdFormat);
            if (shouldLoadAdsOnUiThread != null) {
                return shouldLoadAdsOnUiThread.booleanValue();
            }
        } else if ("show_ad".equals(str) && maxAdFormat != null) {
            q2 q2Var2 = this.i;
            if (q2Var2 != null && (b0 = q2Var2.b0()) != null) {
                return b0.booleanValue();
            }
            Boolean shouldShowAdsOnUiThread = maxAdapter.shouldShowAdsOnUiThread(maxAdFormat);
            if (shouldShowAdsOnUiThread != null) {
                return shouldShowAdsOnUiThread.booleanValue();
            }
        } else if ("destroy".equals(str)) {
            q2 q2Var3 = this.i;
            if (q2Var3 != null && (Z = q2Var3.Z()) != null) {
                return Z.booleanValue();
            }
            Boolean shouldDestroyOnUiThread = maxAdapter.shouldDestroyOnUiThread();
            if (shouldDestroyOnUiThread != null) {
                return shouldDestroyOnUiThread.booleanValue();
            }
            return true;
        }
        return this.e.r();
    }
}
