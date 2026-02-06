package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class mu {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5008b;

    public mu(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "identifier");
        C8255OooO0o0.OooOOO0(str2, "baseConst");
        this.a = str;
        this.f5008b = str2;
    }

    @NotNull
    public final String a() {
        return this.a + '_' + this.f5008b;
    }
}
