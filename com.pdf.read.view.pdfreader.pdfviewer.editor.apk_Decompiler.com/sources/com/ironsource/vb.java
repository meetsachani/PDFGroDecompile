package com.ironsource;

import com.ironsource.h3;
import com.ironsource.k3;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class vb implements dn {
    @NotNull
    private final IronSourceError a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e7 f5289b;
    @NotNull
    private final o3 c;

    public vb(@NotNull IronSourceError ironSourceError, @NotNull e7 e7Var, @NotNull o3 o3Var) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        C8255OooO0o0.OooOOO0(e7Var, "adLoadTaskListener");
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        this.a = ironSourceError;
        this.f5289b = e7Var;
        this.c = o3Var;
    }

    @NotNull
    public final IronSourceError a() {
        return this.a;
    }

    public void start() {
        h3.c.a aVar = h3.c.a;
        aVar.a().a(this.c);
        aVar.a(new k3.j(this.a.getErrorCode()), new k3.k(this.a.getErrorMessage()), new k3.f(0)).a(this.c);
        this.f5289b.onAdLoadFailed(this.a);
    }
}
