package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class et {
    @NotNull
    public static final et a = new et();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f4743b;
    @NotNull
    private static dt c = dt.NOT_INIT;

    private et() {
    }

    @NotNull
    public final synchronized dt a() {
        return c;
    }

    @NotNull
    public final dt b() {
        Boolean bool = f4743b;
        if (bool == null ? true : bool.equals(Boolean.FALSE)) {
            return dt.NOT_INIT;
        }
        if (C8255OooO0o0.OooO0o(bool, Boolean.TRUE)) {
            return c;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final synchronized void a(@NotNull dt dtVar) {
        C8255OooO0o0.OooOOO0(dtVar, "<set-?>");
        c = dtVar;
    }

    public final void a(boolean z) {
        f4743b = Boolean.valueOf(z);
    }
}
