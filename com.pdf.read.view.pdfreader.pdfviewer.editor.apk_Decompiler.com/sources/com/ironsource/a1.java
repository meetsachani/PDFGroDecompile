package com.ironsource;

import android.app.Activity;
import com.ironsource.d9;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class a1 implements z0 {
    @NotNull
    private final dp a;

    public a1(@NotNull dp dpVar) {
        C8255OooO0o0.OooOOO0(dpVar, "networkShowApi");
        this.a = dpVar;
    }

    public void a(@NotNull Activity activity, @NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        IronLog ironLog = IronLog.ADAPTER_API;
        ironLog.verbose("Show: networkInstanceId=" + zjVar.g() + " adInstanceId=" + zjVar.e());
        this.a.a(activity, zjVar, new HashMap());
    }

    public boolean a(@NotNull zj zjVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        return this.a.a(zjVar);
    }
}
