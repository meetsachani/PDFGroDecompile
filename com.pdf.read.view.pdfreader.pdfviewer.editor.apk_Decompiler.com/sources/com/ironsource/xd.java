package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.qd;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class xd implements be {
    @NotNull
    private final wd a;

    public xd(@NotNull wd wdVar) {
        C8255OooO0o0.OooOOO0(wdVar, "strategy");
        this.a = wdVar;
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.a("show called before load success");
    }

    public void b(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a("ad display success before load called");
    }

    public void loadAd() {
        qd a2 = this.a.b().a(true, this.a.c());
        this.a.a((be) new zd(this.a, a2, true));
        a2.a((qd.b) this.a);
    }

    public void a(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a("ad expired before load called");
    }

    public void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a("load failed before load called");
    }

    public void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a("ad display failed before load called");
    }

    public void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("load success before load called");
    }

    public void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("load success with better ad before load called");
    }
}
