package io.ktor.util.cio;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ChannelWriteException extends ChannelIOException {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelWriteException(String str, Throwable th, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "Cannot write to a channel" : str, th);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelWriteException(@NotNull String str, @NotNull Throwable th) {
        super(str, th);
        C8255OooO0o0.OooOOO0(str, "message");
        C8255OooO0o0.OooOOO0(th, "exception");
    }
}
