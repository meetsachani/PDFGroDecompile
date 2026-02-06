package io.ktor.client.plugins;

import io.ktor.client.network.sockets.ConnectTimeoutException;
import io.ktor.client.network.sockets.SocketTimeoutException;
import io.ktor.client.request.Wja3o2vx62;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.C7684OooOOOo;
import oOOO0O0O.oO0O00o0.C7685OooOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;

final class HttpRequestRetry$Configuration$retryOnException$1 extends Lambda implements Function3<C7684OooOOOo, Wja3o2vx62, Throwable, Boolean> {
    final /* synthetic */ boolean $retryOnTimeout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestRetry$Configuration$retryOnException$1(boolean z) {
        super(3);
        this.$retryOnTimeout = z;
    }

    @NotNull
    public final Boolean invoke(@NotNull C7684OooOOOo oooOOOo, @NotNull Wja3o2vx62 wja3o2vx62, @NotNull Throwable th) {
        boolean z;
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$retryOnExceptionIf");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(th, "cause");
        int i = C7685OooOOo.HISPj7KHQ7;
        Throwable Oooooo = C8368OooOo0o.Oooooo(th);
        if ((Oooooo instanceof HttpRequestTimeoutException) || (Oooooo instanceof ConnectTimeoutException) || (Oooooo instanceof SocketTimeoutException)) {
            z = this.$retryOnTimeout;
        } else {
            z = !(th instanceof CancellationException);
        }
        return Boolean.valueOf(z);
    }
}
