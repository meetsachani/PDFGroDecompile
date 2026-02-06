package io.ktor.http;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class BadContentTypeFormatException extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BadContentTypeFormatException(@NotNull String str) {
        super("Bad Content-Type format: ".concat(str));
        C8255OooO0o0.OooOOO0(str, "value");
    }
}
