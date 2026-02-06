package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ee implements ie {
    @NotNull
    private final ce a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qd f4732b;
    @NotNull
    private final qd c;
    @NotNull
    private LevelPlayAdInfo d;

    public ee(@NotNull ce ceVar, @NotNull qd qdVar, @NotNull qd qdVar2, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(ceVar, "strategy");
        C8255OooO0o0.OooOOO0(qdVar, "currentAdUnit");
        C8255OooO0o0.OooOOO0(qdVar2, "progressiveAdUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a = ceVar;
        this.f4732b = qdVar;
        this.c = qdVar2;
        this.d = levelPlayAdInfo;
    }

    public void a() {
        ce ceVar = this.a;
        ceVar.a((ie) new de(ceVar, this.f4732b, true));
    }

    public void b() {
        this.a.a("show success on progressive ad unit that already loaded");
    }

    public void loadAd() {
        this.a.d().a(this.d);
        ce ceVar = this.a;
        ceVar.a((ie) new ge(ceVar, this.c));
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.d().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show called before load success"));
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        this.a.a("show failed on progressive ad unit that already loaded");
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a("load failed on progressive ad unit that already loaded");
    }

    public void b(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("load success on progressive ad unit is already loaded");
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.d = levelPlayAdInfo;
    }
}
