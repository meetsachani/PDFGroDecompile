package io.ktor.http.parsing;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ParseException extends IllegalArgumentException {
    @Nullable
    private final Throwable cause;
    @NotNull
    private final String message;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ParseException(String str, Throwable th, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? null : th);
    }

    @Nullable
    public Throwable getCause() {
        return this.cause;
    }

    @NotNull
    public String getMessage() {
        return this.message;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ParseException(@NotNull String str, @Nullable Throwable th) {
        super(str, th);
        C8255OooO0o0.OooOOO0(str, "message");
        this.message = str;
        this.cause = th;
    }
}
