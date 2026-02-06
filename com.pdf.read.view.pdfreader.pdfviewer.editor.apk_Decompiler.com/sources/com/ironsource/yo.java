package com.ironsource;

import com.ironsource.d9;
import com.ironsource.sdk.IronSourceNetwork;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class yo implements xo {
    @NotNull
    public String a() {
        String version = IronSourceNetwork.getVersion();
        C8255OooO0o0.OooOO0o(version, "getVersion()");
        return version;
    }

    public void a(@NotNull zj zjVar, @NotNull zo zoVar) {
        C8255OooO0o0.OooOOO0(zjVar, d9.h.p0);
        C8255OooO0o0.OooOOO0(zoVar, "loadParams");
        IronSourceNetwork.loadAd(zjVar, zoVar.a());
    }
}
