package io.ktor.websocket;

import oOOO0O0O.oO0oOoO0.C8359OooOOOO;
import org.jetbrains.annotations.NotNull;

public final class FrameTooBigException extends Exception implements C8359OooOOOO {
    private final long frameSize;

    public FrameTooBigException(long j) {
        this.frameSize = j;
    }

    public final long getFrameSize() {
        return this.frameSize;
    }

    @NotNull
    public String getMessage() {
        return "Frame is too big: " + this.frameSize;
    }

    @NotNull
    public FrameTooBigException createCopy() {
        FrameTooBigException frameTooBigException = new FrameTooBigException(this.frameSize);
        frameTooBigException.initCause(this);
        return frameTooBigException;
    }
}
