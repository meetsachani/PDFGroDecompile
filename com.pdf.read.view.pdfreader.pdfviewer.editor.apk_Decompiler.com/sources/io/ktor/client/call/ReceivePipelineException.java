package io.ktor.client.call;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class ReceivePipelineException extends IllegalStateException {
    @NotNull
    private final Throwable cause;
    @NotNull
    private final C9764HISPj7KHQ7 info;
    @NotNull
    private final HISPj7KHQ7 request;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReceivePipelineException(@NotNull HISPj7KHQ7 hISPj7KHQ7, @NotNull C9764HISPj7KHQ7 hISPj7KHQ72, @NotNull Throwable th) {
        super("Fail to run receive pipeline: " + th);
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "request");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "info");
        C8255OooO0o0.OooOOO0(th, "cause");
        this.request = hISPj7KHQ7;
        this.info = hISPj7KHQ72;
        this.cause = th;
    }

    @NotNull
    public Throwable getCause() {
        return this.cause;
    }

    @NotNull
    public final C9764HISPj7KHQ7 getInfo() {
        return this.info;
    }

    @NotNull
    public final HISPj7KHQ7 getRequest() {
        return this.request;
    }
}
