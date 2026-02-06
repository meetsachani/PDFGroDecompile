package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class fn implements sc<en> {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ar f4761b;
    @NotNull
    private final c3 c;
    private final boolean d;

    public fn(@NotNull String str, @NotNull ar arVar, @NotNull c3 c3Var, boolean z) {
        C8255OooO0o0.OooOOO0(str, "adm");
        C8255OooO0o0.OooOOO0(arVar, "providerName");
        C8255OooO0o0.OooOOO0(c3Var, "adapterConfigs");
        this.a = str;
        this.f4761b = arVar;
        this.c = c3Var;
        this.d = z;
    }

    @Nullable
    /* renamed from: b */
    public en a() throws rs, Exception {
        cj a2 = this.c.a(this.f4761b);
        new r0(this.a, a2, this.d).a();
        if (a2 != null) {
            return new en(a2.c(), a2.b(), a2.e(), a2.a(), false, 16, (C8263OyIbF7L6XB) null);
        }
        return null;
    }
}
