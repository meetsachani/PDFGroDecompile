package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class fe implements ie {
    @NotNull
    private final ce a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qd f4759b;
    @NotNull
    private final qd c;

    public fe(@NotNull ce ceVar, @NotNull qd qdVar, @NotNull qd qdVar2) {
        C8255OooO0o0.OooOOO0(ceVar, "strategy");
        C8255OooO0o0.OooOOO0(qdVar, "currentAdUnit");
        C8255OooO0o0.OooOOO0(qdVar2, "progressiveAdUnit");
        this.a = ceVar;
        this.f4759b = qdVar;
        this.c = qdVar2;
    }

    public void a() {
        this.a.a("ad expired before progressive load success");
    }

    public void b() {
        this.a.a("show success before progressive load success");
    }

    public void loadAd() {
        ce ceVar = this.a;
        ceVar.a((ie) new he(ceVar, this.c));
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.d().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_WHILE_LOAD, "Show called while progressive loading another ad"));
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        this.a.a("show failed before progressive load success");
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        ce ceVar = this.a;
        ceVar.a((ie) new de(ceVar, this.f4759b, false, 4, (C8263OyIbF7L6XB) null));
    }

    public void b(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        ce ceVar = this.a;
        ceVar.a((ie) new ee(ceVar, this.f4759b, this.c, levelPlayAdInfo));
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("load success with better ad before progressive load success");
    }
}
