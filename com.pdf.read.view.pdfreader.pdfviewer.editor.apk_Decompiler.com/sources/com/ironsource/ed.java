package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.vd;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ed extends m implements td, ud {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final gd f4731b;
    @NotNull
    private final e1 c;
    @NotNull
    private final vd d;

    public ed(@NotNull gd gdVar, @NotNull m1 m1Var, @NotNull e1 e1Var, @NotNull vd.b bVar, @NotNull rd rdVar) {
        C8255OooO0o0.OooOOO0(gdVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        C8255OooO0o0.OooOOO0(bVar, "adUnitStrategyFactory");
        C8255OooO0o0.OooOOO0(rdVar, "fullscreenAdUnitFactory");
        this.f4731b = gdVar;
        this.c = e1Var;
        this.d = bVar.a(m1Var, m1Var.b(e1Var.e(), e1Var.c()), rdVar, this, this);
    }

    public void a() {
        this.f4731b.a();
    }

    public void b() {
        this.f4731b.b();
    }

    public void h() {
        this.f4731b.onAdClicked();
    }

    public final void o() {
        this.d.loadAd();
    }

    public void onAdInfoChanged(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.f4731b.onAdInfoChanged(levelPlayAdInfo);
    }

    public void onClosed() {
        this.f4731b.onAdClosed();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ed(gd gdVar, m1 m1Var, e1 e1Var, vd.b bVar, rd rdVar, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(gdVar, m1Var, e1Var, (i & 8) != 0 ? new vd.b() : bVar, rdVar);
    }

    public final void a(@NotNull Activity activity, @Nullable Placement placement) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.c.a(placement);
        this.d.a(activity);
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        gd gdVar = this.f4731b;
        String uuid = this.c.b().toString();
        C8255OooO0o0.OooOO0o(uuid, "adProperties.adId.toString()");
        gdVar.a(new LevelPlayAdError(ironSourceError, uuid, this.c.c()));
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        gd gdVar = this.f4731b;
        String uuid = this.c.b().toString();
        C8255OooO0o0.OooOO0o(uuid, "adProperties.adId.toString()");
        gdVar.onAdLoadFailed(new LevelPlayAdError(ironSourceError, uuid, this.c.c()));
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.f4731b.onAdLoaded(levelPlayAdInfo);
    }

    public void a(@NotNull LevelPlayReward levelPlayReward) {
        C8255OooO0o0.OooOOO0(levelPlayReward, s.j);
        this.f4731b.a(levelPlayReward);
    }
}
