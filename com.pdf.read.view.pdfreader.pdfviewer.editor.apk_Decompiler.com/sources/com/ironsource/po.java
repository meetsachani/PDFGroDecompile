package com.ironsource;

import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.IronSourceNetwork;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class po implements oo {
    public void a(@NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        try {
            IronSourceNetwork.destroyAd(zjVar);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("destroy ad with identifier: " + zjVar.e() + " failed. error: " + e.getMessage());
        }
    }
}
