package io.ktor.http;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class URLParserException extends IllegalStateException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public URLParserException(@NotNull String str, @NotNull Throwable th) {
        super("Fail to parse url: ".concat(str), th);
        C8255OooO0o0.OooOOO0(str, "urlString");
        C8255OooO0o0.OooOOO0(th, "cause");
    }
}
