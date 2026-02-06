package io.ktor.client.network.sockets;

import java.net.ConnectException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ConnectTimeoutException extends ConnectException {
    @Nullable
    private final Throwable cause;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ConnectTimeoutException(String str, Throwable th, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? null : th);
    }

    @Nullable
    public Throwable getCause() {
        return this.cause;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConnectTimeoutException(@NotNull String str, @Nullable Throwable th) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "message");
        this.cause = th;
    }
}
