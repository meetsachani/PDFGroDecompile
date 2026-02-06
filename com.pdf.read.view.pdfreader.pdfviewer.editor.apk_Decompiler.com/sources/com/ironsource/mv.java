package com.ironsource;

import android.content.Context;
import android.os.Handler;
import com.ironsource.dv;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.ironsource.ni;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0oo0OoO.C6588OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class mv implements dv.c, dv.d, dv.b {
    @NotNull
    private final ni.a a = on.s.a().s();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<TestSuiteActivity> f5009b;
    @NotNull
    private final Handler c;
    @NotNull
    private final AtomicReference<LevelPlayBannerAdView> d;
    @NotNull
    private final AtomicReference<LevelPlayInterstitialAd> e;
    @NotNull
    private final AtomicReference<LevelPlayRewardedAd> f;

    public mv(@NotNull TestSuiteActivity testSuiteActivity, @NotNull Handler handler) {
        C8255OooO0o0.OooOOO0(testSuiteActivity, "activity");
        C8255OooO0o0.OooOOO0(handler, "handler");
        this.f5009b = new WeakReference<>(testSuiteActivity);
        this.c = handler;
        this.d = new AtomicReference<>();
        this.e = new AtomicReference<>();
        this.f = new AtomicReference<>();
    }

    private final TestSuiteActivity f() {
        return this.f5009b.get();
    }

    public void a(double d2) {
        LevelPlayBannerAdView levelPlayBannerAdView;
        TestSuiteActivity f2 = f();
        if (f2 != null && (levelPlayBannerAdView = this.d.get()) != null && levelPlayBannerAdView.getParent() == null) {
            this.c.post(new C6588OooOO0(f2, levelPlayBannerAdView, 1));
        }
    }

    public void b() {
        LevelPlayBannerAdView andSet;
        TestSuiteActivity f2 = f();
        if (f2 != null && (andSet = this.d.getAndSet((Object) null)) != null) {
            andSet.destroy();
            this.c.post(new C6588OooOO0(f2, andSet, 0));
        }
    }

    public void c() {
        TestSuiteActivity f2 = f();
        if (f2 != null) {
            LevelPlayInterstitialAd levelPlayInterstitialAd = this.e.get();
            C8255OooO0o0.OooOO0o(levelPlayInterstitialAd, "interstitialAdRef.get()");
            LevelPlayInterstitialAd.showAd$default(levelPlayInterstitialAd, f2, (String) null, 2, (Object) null);
        }
    }

    public void d() {
        TestSuiteActivity f2 = f();
        if (f2 != null) {
            LevelPlayRewardedAd levelPlayRewardedAd = this.f.get();
            C8255OooO0o0.OooOO0o(levelPlayRewardedAd, "rewardedAdRef.get()");
            LevelPlayRewardedAd.showAd$default(levelPlayRewardedAd, f2, (String) null, 2, (Object) null);
        }
    }

    public boolean e() {
        LevelPlayInterstitialAd levelPlayInterstitialAd = this.e.get();
        if (levelPlayInterstitialAd != null) {
            return levelPlayInterstitialAd.isAdReady();
        }
        return false;
    }

    public void a(@NotNull jv jvVar) {
        C8255OooO0o0.OooOOO0(jvVar, "loadAdConfig");
        this.a.a(jvVar);
        AtomicReference<LevelPlayInterstitialAd> atomicReference = this.e;
        String a2 = jvVar.a();
        if (a2 == null) {
            a2 = "";
        }
        LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(a2);
        levelPlayInterstitialAd.setListener(new ov());
        levelPlayInterstitialAd.loadAd();
        atomicReference.set(levelPlayInterstitialAd);
    }

    public void b(@NotNull jv jvVar) {
        C8255OooO0o0.OooOOO0(jvVar, "loadAdConfig");
        this.a.a(jvVar);
        AtomicReference<LevelPlayRewardedAd> atomicReference = this.f;
        String a2 = jvVar.a();
        if (a2 == null) {
            a2 = "";
        }
        LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(a2);
        levelPlayRewardedAd.setListener(new pv());
        levelPlayRewardedAd.loadAd();
        atomicReference.set(levelPlayRewardedAd);
    }

    /* access modifiers changed from: private */
    public static final void b(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        C8255OooO0o0.OooOOO0(testSuiteActivity, "$testSuiteActivity");
        C8255OooO0o0.OooOOO0(levelPlayBannerAdView, "$it");
        testSuiteActivity.getContainer().removeView(levelPlayBannerAdView);
    }

    public void a(@NotNull jv jvVar, @NotNull String str, int i, int i2) {
        C8255OooO0o0.OooOOO0(jvVar, "loadAdConfig");
        C8255OooO0o0.OooOOO0(str, "description");
        b();
        TestSuiteActivity f2 = f();
        if (f2 != null) {
            this.a.a(jvVar);
            LevelPlayBannerAdView.Config build = new LevelPlayBannerAdView.Config.Builder().setAdSize(qv.a.b(str, i, i2)).build();
            AtomicReference<LevelPlayBannerAdView> atomicReference = this.d;
            String a2 = jvVar.a();
            if (a2 == null) {
                a2 = "";
            }
            LevelPlayBannerAdView levelPlayBannerAdView = new LevelPlayBannerAdView((Context) f2, a2, build);
            levelPlayBannerAdView.setBannerListener(new nv());
            levelPlayBannerAdView.pauseAutoRefresh();
            levelPlayBannerAdView.loadAd();
            atomicReference.set(levelPlayBannerAdView);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView levelPlayBannerAdView) {
        C8255OooO0o0.OooOOO0(testSuiteActivity, "$testSuiteActivity");
        C8255OooO0o0.OooOOO0(levelPlayBannerAdView, "$banner");
        testSuiteActivity.getContainer().addView(levelPlayBannerAdView, vv.a.a((Context) testSuiteActivity));
    }

    public boolean a() {
        LevelPlayRewardedAd levelPlayRewardedAd = this.f.get();
        if (levelPlayRewardedAd != null) {
            return levelPlayRewardedAd.isAdReady();
        }
        return false;
    }
}
