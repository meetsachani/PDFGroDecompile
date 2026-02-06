package io.ktor.utils.io.charsets;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MalformedInputException extends java.nio.charset.MalformedInputException {
    @NotNull
    private final String _message;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MalformedInputException(@NotNull String str) {
        super(0);
        C8255OooO0o0.OooOOO0(str, "message");
        this._message = str;
    }

    @Nullable
    public String getMessage() {
        return this._message;
    }
}
