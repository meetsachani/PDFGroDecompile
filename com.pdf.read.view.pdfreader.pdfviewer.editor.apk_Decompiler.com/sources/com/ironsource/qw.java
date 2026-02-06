package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class qw {
    @NotNull
    private final s9 a;

    public qw(@NotNull s9 s9Var) {
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        this.a = s9Var;
    }

    public final boolean a(long j, long j2) {
        long a2 = this.a.a();
        return j2 <= 0 || j <= 0 || a2 < j || a2 - j > j2;
    }
}
