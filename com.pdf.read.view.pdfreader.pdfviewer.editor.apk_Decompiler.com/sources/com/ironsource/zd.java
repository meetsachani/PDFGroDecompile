package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.qd;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class zd implements be {
    @NotNull
    private final wd a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qd f5378b;
    private boolean c;

    public zd(@NotNull wd wdVar, @NotNull qd qdVar, boolean z) {
        C8255OooO0o0.OooOOO0(wdVar, "strategy");
        C8255OooO0o0.OooOOO0(qdVar, "currentAdUnit");
        this.a = wdVar;
        this.f5378b = qdVar;
        this.c = z;
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.a("show called while loading");
    }

    public void b(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a("show success while loading");
    }

    public void loadAd() {
        if (this.c) {
            this.a.a("load called while loading");
        }
        this.c = true;
    }

    public void a(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a("ad expired while loading");
    }

    public void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a((be) new xd(this.a));
        if (this.c) {
            this.a.d().a(ironSourceError);
        }
    }

    public void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        this.a.a("show failed while loading");
    }

    public void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        if (this.c) {
            qd a2 = this.a.b().a(false, this.a.c());
            this.a.a((be) new yd(this.a, this.f5378b, a2, true));
            this.a.d().a(levelPlayAdInfo);
            a2.a((qd.b) this.a);
            return;
        }
        this.a.a((be) new yd(this.a, this.f5378b, (qd) null, false));
    }

    public void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a("ad info changed while loading");
    }
}
