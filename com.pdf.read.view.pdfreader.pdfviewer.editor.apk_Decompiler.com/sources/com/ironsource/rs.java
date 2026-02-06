package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class rs extends IllegalArgumentException {
    @NotNull
    private final IronSourceError a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5103b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public rs(@NotNull IronSourceError ironSourceError) {
        super(ironSourceError.getErrorMessage());
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        this.a = ironSourceError;
        this.f5103b = ironSourceError.getErrorCode();
    }

    @NotNull
    public final IronSourceError a() {
        return this.a;
    }

    public final int b() {
        return this.f5103b;
    }
}
