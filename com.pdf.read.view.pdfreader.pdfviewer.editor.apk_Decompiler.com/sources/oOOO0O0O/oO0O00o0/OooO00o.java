package oOOO0O0O.oO0O00o0;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.http.SJowARcXwM;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.OooOOO0;
import oOOO0O0O.oO0O0O0.Wja3o2vx62;
import oOOO0O0O.oO0O0o0O.C7724Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class OooO00o implements Wja3o2vx62 {
    @NotNull
    private final C7724Wja3o2vx62 attributes;
    @NotNull
    private final C7701OooO0oO headers;
    @NotNull
    private final OooOOO0 method;
    public final /* synthetic */ io.ktor.client.request.Wja3o2vx62 o0000OO0;
    @NotNull
    private final SJowARcXwM url;

    public OooO00o(io.ktor.client.request.Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = wja3o2vx62;
        this.method = wja3o2vx62.SJowARcXwM();
        this.url = wja3o2vx62.OyIbF7L6XB().Wja3o2vx62();
        this.attributes = wja3o2vx62.eyd3OXAZgV();
        this.headers = wja3o2vx62.HISPj7KHQ7().OooO0o0();
    }

    public final C7701OooO0oO HISPj7KHQ7() {
        return this.headers;
    }

    public final C7724Wja3o2vx62 eyd3OXAZgV() {
        return this.attributes;
    }

    public final C9935R7N8DF4OVS getContent() {
        io.ktor.client.request.Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
        Object DxDJysLV5r = wja3o2vx62.DxDJysLV5r();
        C9935R7N8DF4OVS r7n8df4ovs = DxDJysLV5r instanceof C9935R7N8DF4OVS ? (C9935R7N8DF4OVS) DxDJysLV5r : null;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs;
        }
        throw new IllegalStateException(("Content was not transformed to OutgoingContent yet. Current body is " + wja3o2vx62.DxDJysLV5r()).toString());
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        o0OOO0o();
        throw null;
    }

    public final SJowARcXwM getUrl() {
        return this.url;
    }

    public final OooOOO0 o00ooo() {
        return this.method;
    }

    public final HISPj7KHQ7 o0OOO0o() {
        throw new IllegalStateException("Call is not initialized".toString());
    }
}
