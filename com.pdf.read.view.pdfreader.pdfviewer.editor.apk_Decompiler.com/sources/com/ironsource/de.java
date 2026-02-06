package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.qd;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class de implements ie {
    @NotNull
    private final ce a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final qd f4700b;
    private final boolean c;

    public de(@NotNull ce ceVar, @Nullable qd qdVar, boolean z) {
        C8255OooO0o0.OooOOO0(ceVar, "strategy");
        this.a = ceVar;
        this.f4700b = qdVar;
        this.c = z;
    }

    public void a() {
        this.a.a(this.c ? "ad expired on expired ad" : "ad expired before load called");
    }

    public void b() {
        this.a.a(this.c ? "show success on expired ad" : "show success before load called");
    }

    public void loadAd() {
        qd a2 = this.a.b().a(true, this.a.c());
        ce ceVar = this.a;
        ceVar.a((ie) new he(ceVar, a2));
        a2.a((qd.b) this.a);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de(ce ceVar, qd qdVar, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(ceVar, qdVar, (i & 4) != 0 ? false : z);
    }

    public void a(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a.d().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, this.c ? "Show called on expired ad" : "Show called before load success"));
    }

    public void b(@Nullable IronSourceError ironSourceError) {
        this.a.a(this.c ? "show failed on expired ad" : "show failed before load called");
    }

    public void a(@Nullable IronSourceError ironSourceError) {
        this.a.a(this.c ? "load failed on expired ad" : "load failed before load called");
    }

    public void b(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a(this.c ? "load success on expired ad" : "load success before load called");
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.a.a(this.c ? "load with better ad on expired ad" : "load success with better ad before load success");
    }
}
