package io.ktor.websocket;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8359OooOOOO;
import org.jetbrains.annotations.NotNull;

public final class ProtocolViolationException extends Exception implements C8359OooOOOO {
    @NotNull
    private final String violation;

    public ProtocolViolationException(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "violation");
        this.violation = str;
    }

    @NotNull
    public String getMessage() {
        return "Received illegal frame: " + this.violation;
    }

    @NotNull
    public final String getViolation() {
        return this.violation;
    }

    @NotNull
    public ProtocolViolationException createCopy() {
        ProtocolViolationException protocolViolationException = new ProtocolViolationException(this.violation);
        protocolViolationException.initCause(this);
        return protocolViolationException;
    }
}
