package com.ironsource;

import com.ironsource.s7;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class qx<Smash extends s7<?>> {
    @NotNull
    private final rx<Smash> a;

    public qx(@NotNull rx<Smash> rxVar) {
        C8255OooO0o0.OooOOO0(rxVar, "smashPicker");
        this.a = rxVar;
    }

    @NotNull
    public final List<Smash> a() {
        return this.a.c();
    }

    public final boolean b() {
        return this.a.c().isEmpty() && this.a.a().isEmpty();
    }

    public final boolean c() {
        return this.a.d() == 0;
    }
}
