package com.ironsource;

import android.app.Activity;
import com.ironsource.h1;
import com.ironsource.hd;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.o0oo0OoO.C6589OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class od implements pd {
    @NotNull
    private final hm a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LevelPlayAdInfo f5039b;

    public od(@NotNull hm hmVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(hmVar, "adInternal");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a = hmVar;
        this.f5039b = levelPlayAdInfo;
    }

    public void a() {
        this.a.a("onAdExpired on shown state");
    }

    public void b() {
        this.a.a("onAdDisplayed on shown state");
    }

    @NotNull
    public LevelPlayAdInfo c() {
        return this.f5039b;
    }

    @NotNull
    public h1 d() {
        return new h1.a("ad is shown");
    }

    public void loadAd() {
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        hm.a(this.a, new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, "Load is called while ad is shown"), 0, 2, (Object) null);
    }

    public void onAdClicked() {
        IronLog ironLog = IronLog.INTERNAL;
        m1 g = this.a.g();
        ironLog.verbose(m1.a(g, "onAdClicked adInfo: " + this.f5039b, (String) null, 2, (Object) null));
        this.a.g().e(new C6589OooOO0O(this, 2));
    }

    public void onAdClosed() {
        IronLog ironLog = IronLog.INTERNAL;
        m1 g = this.a.g();
        ironLog.verbose(m1.a(g, "onAdClosed adInfo: " + this.f5039b, (String) null, 2, (Object) null));
        this.a.g().d(new C6589OooOO0O(this, 0));
        this.a.g().e(new C6589OooOO0O(this, 1));
    }

    public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("onAdInfoChanged on shown state");
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdLoadFailed on shown state with error: " + levelPlayAdError.getErrorMessage());
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("onAdLoaded on shown state");
    }

    /* access modifiers changed from: private */
    public static final void b(od odVar) {
        C8255OooO0o0.OooOOO0(odVar, "this$0");
        odVar.a.a(hd.a.Closed);
    }

    /* access modifiers changed from: private */
    public static final void c(od odVar) {
        C8255OooO0o0.OooOOO0(odVar, "this$0");
        im l = odVar.a.l();
        if (l != null) {
            l.onAdClosed(odVar.f5039b);
        }
    }

    public void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW, "Ad is already shown"), this.f5039b);
    }

    /* access modifiers changed from: private */
    public static final void a(od odVar) {
        C8255OooO0o0.OooOOO0(odVar, "this$0");
        im l = odVar.a.l();
        if (l != null) {
            l.onAdClicked(odVar.f5039b);
        }
    }

    public void a(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdDisplayFailed on shown state with error: " + levelPlayAdError.getErrorMessage());
    }
}
