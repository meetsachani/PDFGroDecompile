package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public abstract class il {
    @NotNull
    private final m1 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f4842b = "";
    private boolean c;

    public il(@NotNull m1 m1Var) {
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        this.a = m1Var;
    }

    @NotNull
    public final m1 a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.f4842b;
    }

    public final boolean c() {
        return this.c;
    }

    public abstract boolean d();

    public final void a(@NotNull e1 e1Var) {
        C8255OooO0o0.OooOOO0(e1Var, "adProperties");
        this.a.e().a((b2) new a2(this.a, e1Var, (String) null, 4, (C8263OyIbF7L6XB) null));
    }

    public final void b(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "callback");
        this.a.e(runnable);
    }

    public final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        this.a.d(runnable);
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.f4842b = str;
    }

    public final void a(boolean z) {
        this.c = z;
    }
}
