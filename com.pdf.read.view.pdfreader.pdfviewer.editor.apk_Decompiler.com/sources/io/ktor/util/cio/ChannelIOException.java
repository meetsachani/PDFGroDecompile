package io.ktor.util.cio;

import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public class ChannelIOException extends IOException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelIOException(@NotNull String str, @NotNull Throwable th) {
        super(str, th);
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(th, "exception");
    }
}
