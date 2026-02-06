package com.ironsource;

import com.ironsource.f0;
import com.ironsource.mediationsdk.logger.IronLog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class w7 extends f0 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w7(@NotNull u1 u1Var, @NotNull jx jxVar) {
        super(u1Var, jxVar);
        C8255OooO0o0.OooOOO0(u1Var, "adUnitData");
        C8255OooO0o0.OooOOO0(jxVar, "waterfallInstances");
    }

    public void a(@NotNull z zVar, @NotNull f0.b bVar) {
        String str;
        C8255OooO0o0.OooOOO0(zVar, m5.p);
        C8255OooO0o0.OooOOO0(bVar, "loadSelection");
        if (!zVar.t()) {
            IronLog.INTERNAL.verbose(zVar.d().name() + " - Instance " + zVar.o() + " (non-bidder) is ready to load");
            bVar.a().add(zVar);
            return;
        }
        bVar.a(true);
        if (bVar.e()) {
            str = "Advanced Loading: Starting to load bidder " + zVar.o() + ". No other instances will be loaded at the same time.";
            bVar.a().add(zVar);
        } else {
            str = "Advanced Loading: Won't start loading bidder " + zVar.o() + " as a non bidder is being loaded";
        }
        IronLog.INTERNAL.verbose(zVar.d().name() + " - " + str);
    }

    public boolean a(@NotNull f0.b bVar) {
        C8255OooO0o0.OooOOO0(bVar, "loadSelection");
        return super.a(bVar) || bVar.d();
    }
}
