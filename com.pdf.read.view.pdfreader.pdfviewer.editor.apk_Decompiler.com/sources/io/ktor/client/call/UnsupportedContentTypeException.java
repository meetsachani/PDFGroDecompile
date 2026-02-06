package io.ktor.client.call;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class UnsupportedContentTypeException extends IllegalStateException {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UnsupportedContentTypeException(@NotNull C9935R7N8DF4OVS r7n8df4ovs) {
        super("Failed to write body: " + C8256OooO0oO.Wja3o2vx62(r7n8df4ovs.getClass()));
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "content");
    }
}
