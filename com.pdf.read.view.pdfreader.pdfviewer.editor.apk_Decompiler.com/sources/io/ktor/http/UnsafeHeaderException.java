package io.ktor.http;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class UnsafeHeaderException extends IllegalArgumentException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UnsafeHeaderException(@NotNull String str) {
        super("Header(s) " + str + " are controlled by the engine and cannot be set explicitly");
        C8255OooO0o0.OooOOO0(str, "header");
    }
}
