package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class aq {
    private final long a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o8 f4638b;

    public aq(long j, @NotNull o8 o8Var) {
        C8255OooO0o0.OooOOO0(o8Var, "unit");
        this.a = j;
        this.f4638b = o8Var;
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final o8 b() {
        return this.f4638b;
    }

    @NotNull
    public String toString() {
        return "PacingCappingConfig(timeInterval=" + this.a + " unit=" + this.f4638b + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq(long j, o8 o8Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(j, (i & 2) != 0 ? o8.Second : o8Var);
    }
}
