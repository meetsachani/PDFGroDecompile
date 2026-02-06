package com.ironsource;

import com.ironsource.h3;
import com.ironsource.k3;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class tb {
    @NotNull
    private final o3 a;

    public tb(@NotNull o3 o3Var, @NotNull String str, @NotNull ar arVar) {
        C8255OooO0o0.OooOOO0(o3Var, "analytics");
        C8255OooO0o0.OooOOO0(str, "adRequestAdId");
        C8255OooO0o0.OooOOO0(arVar, "adRequestProviderName");
        this.a = o3Var;
        o3Var.a(new k3.s(arVar.value()), new k3.b(str));
    }

    public final void a() {
        h3.c.a.a().a(this.a);
    }

    public final void a(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        h3.c.a.a(new k3.j(ironSourceError.getErrorCode()), new k3.k(ironSourceError.getErrorMessage()), new k3.f(0)).a(this.a);
    }
}
