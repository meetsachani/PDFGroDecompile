package com.ironsource;

import com.ironsource.qt;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public class ns {
    @NotNull
    private final ws a;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ns(@NotNull ns nsVar) {
        this(nsVar.a);
        C8255OooO0o0.OooOOO0(nsVar, "sdkConfig");
    }

    @NotNull
    public final j4 a() {
        return this.a.a().b().c();
    }

    @NotNull
    public final c4 b() {
        return this.a.a().b().b();
    }

    @NotNull
    public final nc c() {
        return this.a.b();
    }

    @NotNull
    public final qt d() {
        return this.a.c();
    }

    @NotNull
    public final in e() {
        return this.a.a().b().e();
    }

    @NotNull
    public final qt.a f() {
        qt.a h = this.a.c().h();
        C8255OooO0o0.OooOO0o(h, "sdkInitResponse.fullResponse.origin");
        return h;
    }

    @NotNull
    public final ws g() {
        return this.a;
    }

    public ns(@NotNull ws wsVar) {
        C8255OooO0o0.OooOOO0(wsVar, "sdkInitResponse");
        this.a = wsVar;
    }
}
