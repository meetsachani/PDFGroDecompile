package com.ironsource;

import android.app.Activity;
import com.ironsource.hm;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class um {
    @NotNull
    private final hm a;

    public static final class a implements v1 {
        final /* synthetic */ fg a;

        public a(fg fgVar) {
            this.a = fgVar;
        }

        @NotNull
        public u1 a(boolean z, @NotNull e1 e1Var) {
            C8255OooO0o0.OooOOO0(e1Var, "adProperties");
            return vr.z.a(e1Var, this.a.t().a(), z);
        }
    }

    public um(@NotNull String str, @NotNull hm.b bVar, @NotNull m1 m1Var, @NotNull fd fdVar, @NotNull fg fgVar, @NotNull s9 s9Var, @NotNull tf tfVar) {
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
        this.a = new hm(LevelPlay.AdFormat.REWARDED, str, bVar, m1Var, fdVar2, a(fgVar2), fgVar2, s9Var2, tfVar2);
    }

    private final a a(fg fgVar) {
        return new a(fgVar);
    }

    public final boolean b() {
        IronLog.API.info("LevelPlayRewardedAd.isAdReady()");
        return this.a.n();
    }

    public final void c() {
        IronLog.API.info("LevelPlayRewardedAd.loadAd()");
        this.a.o();
    }

    @NotNull
    public final String a() {
        String uuid = this.a.f().toString();
        C8255OooO0o0.OooOO0o(uuid, "fullScreenAdInternal.adId.toString()");
        return uuid;
    }

    public final void a(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlayRewardedAd.showAd() placementName: " + str);
        this.a.a(activity, str);
    }

    public final void a(@Nullable LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
        IronLog.API.info("LevelPlayRewardedAd.setListener()");
        this.a.a(levelPlayRewardedAdListener != null ? vm.b(levelPlayRewardedAdListener) : null);
    }
}
