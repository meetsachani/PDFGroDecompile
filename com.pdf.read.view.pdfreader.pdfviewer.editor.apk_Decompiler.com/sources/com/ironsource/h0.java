package com.ironsource;

import com.ironsource.o1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class h0 {
    @NotNull
    private o1.a a;

    public h0(@NotNull o1.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "performance");
        this.a = aVar;
    }

    public static /* synthetic */ h0 a(h0 h0Var, o1.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = h0Var.a;
        }
        return h0Var.a(aVar);
    }

    @NotNull
    public final o1.a b() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && this.a == ((h0) obj).a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdInstancePerformance(performance=" + this.a + ')';
    }

    @NotNull
    public final h0 a(@NotNull o1.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "performance");
        return new h0(aVar);
    }

    public final void b(@NotNull o1.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "<set-?>");
        this.a = aVar;
    }

    @NotNull
    public final o1.a a() {
        return this.a;
    }
}
