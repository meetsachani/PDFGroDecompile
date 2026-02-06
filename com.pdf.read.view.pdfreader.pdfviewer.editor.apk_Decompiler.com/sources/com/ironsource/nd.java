package com.ironsource;

import android.app.Activity;
import com.ironsource.h1;
import com.ironsource.hd;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class nd implements pd {
    @NotNull
    private final hm a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LevelPlayAdInfo f5020b;

    public nd(@NotNull hm hmVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(hmVar, "adInternal");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a = hmVar;
        this.f5020b = levelPlayAdInfo;
    }

    private final pd a(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        if (!cb.a.a(vv.a.a(levelPlayAdError))) {
            return new hd(this.a, hd.a.ShowFailed);
        }
        hm hmVar = this.a;
        return new ld(hmVar, levelPlayAdInfo, hmVar.k());
    }

    public void b() {
        m1 g = this.a.g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m1.a(g, "onAdDisplayed adInfo: " + this.f5020b, (String) null, 2, (Object) null));
        g.e().h().e();
        hm hmVar = this.a;
        hmVar.a((pd) new od(hmVar, this.f5020b));
        g.e(new C6573cWbN6pumKk(this, 26));
    }

    @NotNull
    public LevelPlayAdInfo c() {
        return this.f5020b;
    }

    @NotNull
    public h1 d() {
        return new h1.a("ad is showing");
    }

    public void loadAd() {
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        hm.a(this.a, new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, "Load is called while ad is showing"), 0, 2, (Object) null);
    }

    public void onAdClicked() {
        this.a.a("onAdClicked on showing state");
    }

    public void onAdClosed() {
        this.a.a("onAdClosed on showing state");
    }

    public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("onAdInfoChanged on showing state");
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdLoadFailed on showing state with error: " + levelPlayAdError.getErrorMessage());
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("onAdLoaded on showing state");
    }

    public void a() {
        this.a.a("onAdExpired on showing state");
    }

    public void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "adInternal.adId.toString()");
        this.a.a(new LevelPlayAdError(uuid, this.a.i(), LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW, "Ad is already showing"), this.f5020b);
    }

    /* access modifiers changed from: private */
    public static final void a(nd ndVar) {
        C8255OooO0o0.OooOOO0(ndVar, "this$0");
        im l = ndVar.a.l();
        if (l != null) {
            l.onAdDisplayed(ndVar.f5020b);
        }
    }

    public void a(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        this.a.a(a(levelPlayAdError, this.f5020b));
        this.a.a(levelPlayAdError, this.f5020b);
    }
}
