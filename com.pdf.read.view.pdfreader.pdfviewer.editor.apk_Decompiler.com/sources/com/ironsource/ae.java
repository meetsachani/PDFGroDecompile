package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ae implements be, td {
    @NotNull
    private final wd a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final qd f4616b;
    @Nullable
    private qd c;

    public ae(@NotNull wd wdVar, @NotNull qd qdVar, @Nullable qd qdVar2) {
        C8255OooO0o0.OooOOO0(wdVar, "strategy");
        C8255OooO0o0.OooOOO0(qdVar, "currentAdUnit");
        this.a = wdVar;
        this.f4616b = qdVar;
        this.c = qdVar2;
        qdVar.a((td) this);
    }

    public static /* synthetic */ be a(ae aeVar, IronSourceError ironSourceError, int i, Object obj) {
        if ((i & 1) != 0) {
            ironSourceError = null;
        }
        return aeVar.a(ironSourceError);
    }

    public void b(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (qdVar == this.c) {
            this.c = null;
        } else {
            this.a.a("load failed while current ad is showing");
        }
    }

    public void h() {
        this.a.c().h();
    }

    public void loadAd() {
        this.a.a("load called while showing");
    }

    public void onClosed() {
        this.a.a(a(this, (IronSourceError) null, 1, (Object) null));
        this.a.c().onClosed();
    }

    private final be a(IronSourceError ironSourceError) {
        if (cb.a.a(ironSourceError)) {
            return new yd(this.a, this.f4616b, this.c, true);
        }
        qd qdVar = this.c;
        if (qdVar == null) {
            return new xd(this.a);
        }
        return qdVar.e() != null ? new yd(this.a, qdVar, (qd) null, false, 8, (C8263OyIbF7L6XB) null) : new zd(this.a, qdVar, false);
    }

    public void b(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        if (qdVar == this.f4616b) {
            this.a.a("load success while current ad is showing");
        }
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.a("show called while showing");
    }

    public void b(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (!qdVar.equals(this.f4616b)) {
            this.a.a("progressive show success while showing current ad");
        } else {
            this.a.d().b();
        }
    }

    public void a(@NotNull qd qdVar) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (qdVar == this.c) {
            this.c = null;
        } else {
            this.a.a("ad expired while current ad is showing");
        }
    }

    public void a(@NotNull qd qdVar, @NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        if (qdVar == this.f4616b) {
            this.a.a("ad info changed while current ad is showing");
        }
    }

    public void a(@NotNull LevelPlayReward levelPlayReward) {
        C8255OooO0o0.OooOOO0(levelPlayReward, s.j);
        this.a.c().a(levelPlayReward);
    }

    public void a(@NotNull qd qdVar, @Nullable IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(qdVar, "adUnit");
        if (!qdVar.equals(this.f4616b)) {
            this.a.a("progressive show failed while showing current ad");
            return;
        }
        this.a.a(a(ironSourceError));
        this.a.d().b(ironSourceError);
    }
}
