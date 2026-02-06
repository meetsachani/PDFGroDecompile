package com.ironsource;

import com.ironsource.lifecycle.b;
import com.ironsource.mediationsdk.logger.IronLog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class rg implements m4 {
    public void a(@NotNull uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "observer");
        IronLog.INTERNAL.verbose("Adding lifecycle event observer");
        b.d().a(ukVar);
    }

    public void b(@NotNull uk ukVar) {
        C8255OooO0o0.OooOOO0(ukVar, "observer");
        IronLog.INTERNAL.verbose("Removing lifecycle event observer");
        b.d().b(ukVar);
    }
}
