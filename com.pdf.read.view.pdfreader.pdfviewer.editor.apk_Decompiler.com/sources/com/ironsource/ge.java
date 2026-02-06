package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.qd;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ge implements ie {
    @NotNull
    private final ce a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qd f4794b;

    public ge(@NotNull ce ceVar, @NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(ceVar, "strategy");
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a = ceVar;
        this.f4794b = qdVar;
    }

    public void a() {
        ce ceVar = this.a;
        ceVar.a((ie) new de(ceVar, (qd) null, true));
        this.a.d().a();
    }

    public void b() {
        this.a.d().b();
        qd a2 = this.a.b().a(false, this.a.c());
        ce ceVar = this.a;
        ceVar.a((ie) new fe(ceVar, this.f4794b, a2));
        a2.a((qd.b) this.a);
    }

    public void loadAd() {
        ce ceVar = this.a;
        ceVar.a((ie) new de(ceVar, (qd) null, false, 4, (C8263OyIbF7L6XB) null));
        this.a.loadAd();
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.f4794b.a(activity, (qd.a) this.a);
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        if (!cb.a.a(ironSourceError)) {
            ce ceVar = this.a;
            ceVar.a((ie) new de(ceVar, (qd) null, false, 4, (C8263OyIbF7L6XB) null));
        }
        this.a.d().b(ironSourceError);
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a("load failed after ad unit is already loaded");
    }

    public void b(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("Ad unit is already loaded");
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.d().onAdInfoChanged(levelPlayAdInfo);
    }
}
