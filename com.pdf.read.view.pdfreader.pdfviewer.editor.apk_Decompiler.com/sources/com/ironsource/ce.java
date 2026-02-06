package com.ironsource;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.qd;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ce implements vd, qd.b, qd.a {
    @NotNull
    public static final a f = new a((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String g = "Fullscreen ProgressiveOnShown Strategy";
    @NotNull
    private final m1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final rd f4665b;
    @NotNull
    private final td c;
    @NotNull
    private final ud d;
    @NotNull
    private ie e = new de(this, (qd) null, false, 4, (C8263OyIbF7L6XB) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public ce(@NotNull m1 m1Var, @NotNull rd rdVar, @NotNull td tdVar, @NotNull ud udVar) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        C8255OooO0o0.OooOOO0(rdVar, "factory");
        C8255OooO0o0.OooOOO0(tdVar, "fullscreenAdUnitListener");
        C8255OooO0o0.OooOOO0(udVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = m1Var;
        this.f4665b = rdVar;
        this.c = tdVar;
        this.d = udVar;
    }

    @NotNull
    public final m1 a() {
        return this.a;
    }

    @NotNull
    public final rd b() {
        return this.f4665b;
    }

    @NotNull
    public final td c() {
        return this.c;
    }

    @NotNull
    public final ud d() {
        return this.d;
    }

    public void loadAd() {
        this.e.loadAd();
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.e.a(activity);
    }

    public void b(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.e.b();
    }

    public final void a(@NotNull ie ieVar) {
        C8255OooO0o0.OooOOO0(ieVar, "state");
        this.e = ieVar;
    }

    public void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.e.a(ironSourceError);
    }

    public void a(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.e.a();
    }

    public void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.b(levelPlayAdInfo);
    }

    public void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.e.b(ironSourceError);
    }

    public void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.a(levelPlayAdInfo);
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "message");
        this.a.e().h().f("Fullscreen ProgressiveOnShown Strategy - ".concat(str));
    }
}
