package io.ktor.client.plugins.websocket;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WebSocketException extends IllegalStateException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebSocketException(@NotNull String str, @Nullable Throwable th) {
        super(str, th);
        C8255OooO0o0.OooOOO0(str, "message");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public WebSocketException(@NotNull String str) {
        this(str, (Throwable) null);
        C8255OooO0o0.OooOOO0(str, "message");
    }
}
