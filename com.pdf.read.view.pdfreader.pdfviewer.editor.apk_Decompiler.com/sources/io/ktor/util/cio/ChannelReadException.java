package io.ktor.util.cio;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ChannelReadException extends ChannelIOException {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelReadException(String str, Throwable th, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "Cannot read from a channel" : str, th);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelReadException(@NotNull String str, @NotNull Throwable th) {
        super(str, th);
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(th, "exception");
    }
}
