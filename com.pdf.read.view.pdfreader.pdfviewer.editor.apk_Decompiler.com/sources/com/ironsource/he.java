package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class he implements ie {
    @NotNull
    private final ce a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qd f4814b;

    public he(@NotNull ce ceVar, @NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(ceVar, "strategy");
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a = ceVar;
        this.f4814b = qdVar;
    }

    public void a() {
        this.a.a("ad expired while loading");
    }

    public void b() {
        this.a.a("show success while loading");
    }

    public void loadAd() {
        this.a.d().a(new IronSourceError(LevelPlayAdError.ERROR_CODE_LOAD_FAILED_ALREADY_CALLED, "Load called before load success"));
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.d().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show called before load success"));
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        this.a.a("show failed while loading");
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        ce ceVar = this.a;
        ceVar.a((ie) new de(ceVar, this.f4814b, false, 4, (C8263OyIbF7L6XB) null));
        this.a.d().a(ironSourceError);
    }

    public void b(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        ce ceVar = this.a;
        ceVar.a((ie) new ge(ceVar, this.f4814b));
        this.a.d().a(levelPlayAdInfo);
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("load success with better ad while loading");
    }
}
