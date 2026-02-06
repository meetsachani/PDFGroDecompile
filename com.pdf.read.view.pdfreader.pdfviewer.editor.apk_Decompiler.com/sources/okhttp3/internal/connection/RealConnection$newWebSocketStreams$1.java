package okhttp3.internal.connection;

import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.internal.ws.RealWebSocket;

public final class RealConnection$newWebSocketStreams$1 extends RealWebSocket.Streams {
    final /* synthetic */ Exchange $exchange;
    final /* synthetic */ C8769OooO00o $sink;
    final /* synthetic */ C8770OooO0O0 $source;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RealConnection$newWebSocketStreams$1(C8770OooO0O0 oooO0O0, C8769OooO00o oooO00o, Exchange exchange) {
        super(true, oooO0O0, oooO00o);
        this.$source = oooO0O0;
        this.$sink = oooO00o;
        this.$exchange = exchange;
    }

    public void close() {
        this.$exchange.bodyComplete(-1, true, true, null);
    }
}
