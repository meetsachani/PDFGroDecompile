package com.ironsource;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.s7;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ma<Smash extends s7<?>> extends rx<Smash> {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ma(int i, boolean z, @NotNull List<? extends Smash> list) {
        super(i, z, list);
        C8255OooO0o0.OooOOO0(list, d.h);
    }

    public void c(@NotNull Smash smash) {
        C8255OooO0o0.OooOOO0(smash, "smash");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(smash.g().name() + " - Smash " + smash.k() + " is ready to load");
        smash.a(true);
        c().add(smash);
    }
}
