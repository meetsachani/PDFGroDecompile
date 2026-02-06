package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class at {
    @Nullable
    private final ps a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final ws f4639b;

    public at(@NotNull ps psVar) {
        C8255OooO0o0.OooOOO0(psVar, "error");
        this.a = psVar;
        this.f4639b = null;
    }

    @Nullable
    public final ps a() {
        return this.a;
    }

    @Nullable
    public final ws b() {
        return this.f4639b;
    }

    public final boolean c() {
        ws wsVar;
        if (this.a == null && (wsVar = this.f4639b) != null) {
            return wsVar.c().p();
        }
        return false;
    }

    public at(@NotNull ws wsVar) {
        C8255OooO0o0.OooOOO0(wsVar, "sdkInitResponse");
        this.f4639b = wsVar;
        this.a = null;
    }
}
