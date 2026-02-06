package com.ironsource;

import android.app.Activity;
import com.ironsource.h1;
import com.ironsource.hd;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ld implements pd {
    @NotNull
    private final hm a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private LevelPlayAdInfo f4891b;
    @NotNull
    private final s9 c;
    private final long d;

    public ld(@NotNull hm hmVar, @NotNull LevelPlayAdInfo levelPlayAdInfo, @NotNull s9 s9Var) {
        C8255OooO0o0.OooOOO0(hmVar, "adInternal");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        this.a = hmVar;
        this.f4891b = levelPlayAdInfo;
        this.c = s9Var;
        this.d = s9Var.a();
    }

    private final long e() {
        return this.c.a() - this.d;
    }

    public void a() {
        IronLog.INTERNAL.verbose(m1.a(this.a.g(), "onAdExpired", (String) null, 2, (Object) null));
        this.a.a(hd.a.Expired);
    }

    public void b() {
        this.a.a("onAdDisplayed on loaded state");
    }

    @NotNull
    public LevelPlayAdInfo c() {
        return this.f4891b;
    }

    @NotNull
    public h1 d() {
        n8 a2 = this.a.m().u().a(this.a.i());
        return a2.d() ? h1.a.c.a(a2.e()) : h1.b.a;
    }

    public void loadAd() {
        this.a.g().e().h().a(Long.valueOf(e()));
        this.a.a(this.f4891b);
    }

    public void onAdClicked() {
        this.a.a("onAdClicked on loaded state");
    }

    public void onAdClosed() {
        this.a.a("onAdClosed on loaded state");
    }

    public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        m1 g = this.a.g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m1.a(g, "onAdInfoChanged adInfo: " + levelPlayAdInfo, (String) null, 2, (Object) null));
        g.e().h().a(this.f4891b, levelPlayAdInfo);
        this.f4891b = levelPlayAdInfo;
        g.e(new C6585OooO0o0(1, this, levelPlayAdInfo));
    }

    public void onAdLoadFailed(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdLoadFailed on loaded state with error: " + levelPlayAdError.getErrorMessage());
    }

    public void onAdLoaded(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("onAdLoaded on loaded state");
    }

    public void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        Placement a2 = this.a.g().a(this.a.e(), str);
        LevelPlayAdInfo levelPlayAdInfo = new LevelPlayAdInfo(this.f4891b, str);
        this.f4891b = levelPlayAdInfo;
        hm hmVar = this.a;
        hmVar.a((pd) new nd(hmVar, levelPlayAdInfo));
        this.a.d().a(activity, a2);
    }

    /* access modifiers changed from: private */
    public static final void a(ld ldVar, LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(ldVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        im l = ldVar.a.l();
        if (l != null) {
            l.onAdInfoChanged(levelPlayAdInfo);
        }
    }

    public void a(@NotNull LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "error");
        hm hmVar = this.a;
        hmVar.a("onAdDisplayFailed on loaded state with error: " + levelPlayAdError.getErrorMessage());
    }
}
