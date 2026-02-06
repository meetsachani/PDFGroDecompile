package com.ironsource;

import com.ironsource.f0;
import com.ironsource.mediationsdk.logger.IronLog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public class ja extends f0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ja(@NotNull u1 u1Var, @NotNull jx jxVar) {
        super(u1Var, jxVar);
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
    }

    public void a(@NotNull z zVar, @NotNull f0.b bVar) {
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        C8255OooO0o0.OooOOO0(bVar, "loadSelection");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(zVar.d().name() + " - Instance " + zVar.p() + " is ready to load");
        bVar.a().add(zVar);
    }
}
