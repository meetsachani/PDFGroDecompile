package io.ktor.http;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InvalidCookieDateException extends IllegalStateException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InvalidCookieDateException(@NotNull String str, @NotNull String str2) {
        super("Failed to parse date string: \"" + str + "\". Reason: \"" + str2 + '\"');
        C8255OooO0o0.OooOOO0(str, "data");
        C8255OooO0o0.OooOOO0(str2, "reason");
    }
}
