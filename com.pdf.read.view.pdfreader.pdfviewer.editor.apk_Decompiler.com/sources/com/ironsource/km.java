package com.ironsource;

import android.app.Activity;
import com.ironsource.hm;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class km {
    /* access modifiers changed from: private */
    @NotNull
    public final fg a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final hm f4877b;

    public static final class a implements v1 {
        final /* synthetic */ km a;

        public a(km kmVar) {
            this.a = kmVar;
        }

        @NotNull
        public u1 a(boolean z, @NotNull e1 e1Var) {
            C8255OooO0o0.OooOOO0(e1Var, "adProperties");
            return sj.z.a(e1Var, this.a.a.t().a(), z);
        }
    }

    public km(@NotNull String str, @NotNull hm.b bVar, @NotNull m1 m1Var, @NotNull fd fdVar, @NotNull fg fgVar, @NotNull s9 s9Var, @NotNull tf tfVar) {
        fg fgVar2 = fgVar;
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(bVar, "config");
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        fd fdVar2 = fdVar;
        C8255OooO0o0.OooOOO0(fdVar2, "adControllerFactory");
        C8255OooO0o0.OooOOO0(fgVar2, IronSourceConstants.EVENTS_PROVIDER);
        s9 s9Var2 = s9Var;
        C8255OooO0o0.OooOOO0(s9Var2, "currentTimeProvider");
        tf tfVar2 = tfVar;
        C8255OooO0o0.OooOOO0(tfVar2, "idFactory");
        this.a = fgVar2;
        this.f4877b = new hm(LevelPlay.AdFormat.INTERSTITIAL, str, bVar, m1Var, fdVar2, a(), fgVar2, s9Var2, tfVar2);
    }

    @NotNull
    public final String b() {
        String uuid = this.f4877b.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "fullScreenAdInternal.adId.toString()");
        return uuid;
    }

    public final boolean c() {
        IronLog.API.info("LevelPlayInterstitialAd.isAdReady()");
        return this.f4877b.n();
    }

    public final void d() {
        IronLog.API.info("LevelPlayInterstitialAd.loadAd()");
        this.f4877b.o();
    }

    private final v1 a() {
        return new a(this);
    }

    public final void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlayInterstitialAd.showAd() placementName: " + str);
        this.f4877b.a(activity, str);
    }

    public final void a(@Nullable LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        IronLog.API.info("LevelPlayInterstitialAd.setListener()");
        this.f4877b.a(levelPlayInterstitialAdListener != null ? lm.b(levelPlayInterstitialAdListener) : null);
    }
}
