package io.ktor.client.engine;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

public final class ClientEngineClosedException extends IllegalStateException {
    @Nullable
    private final Throwable cause;

    public ClientEngineClosedException() {
        this((Throwable) null, 1, (C8263OyIbF7L6XB) null);
    }

    @Nullable
    public Throwable getCause() {
        return this.cause;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClientEngineClosedException(Throwable th, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : th);
    }

    public ClientEngineClosedException(@Nullable Throwable th) {
        super("Client already closed");
        this.cause = th;
    }
}
