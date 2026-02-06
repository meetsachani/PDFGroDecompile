package io.ktor.client.network.sockets;

import io.ktor.client.plugins.OyIbF7L6XB;
import java.net.SocketTimeoutException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0O00o0.C7689OooOo0O;
import oOOO0O0O.oO0O00o0.C7690OooOo0o;
import oOOO0O0O.oO0O00o0.OooOo;
import oOOO0O0O.oO0O0O0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

final class TimeoutExceptionsKt$ByteChannelWithMappedExceptions$1 extends Lambda implements Function1<Throwable, Throwable> {
    final /* synthetic */ eyd3OXAZgV $request;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TimeoutExceptionsKt$ByteChannelWithMappedExceptions$1(eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.$request = eyd3oxazgv;
    }

    @Nullable
    public final Throwable invoke(@Nullable Throwable th) {
        Object obj;
        Throwable th2 = null;
        if (th != null) {
            Throwable th3 = th;
            while (true) {
                if ((th3 != null ? th3.getCause() : null) == null) {
                    break;
                }
                th3 = th3.getCause();
            }
            th2 = th3;
        }
        if (!(th2 instanceof SocketTimeoutException)) {
            return th;
        }
        eyd3OXAZgV eyd3oxazgv = this.$request;
        int i = OooOo.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "request");
        StringBuilder sb = new StringBuilder("Socket timeout has expired [url=");
        sb.append(eyd3oxazgv.SJowARcXwM());
        sb.append(", socket_timeout=");
        OyIbF7L6XB oyIbF7L6XB = C7690OooOo0o.HISPj7KHQ7;
        C7689OooOo0O oooOo0O = (C7689OooOo0O) eyd3oxazgv.eyd3OXAZgV();
        if (oooOo0O == null || (obj = oooOo0O.BsUTWEAMAI()) == null) {
            obj = "unknown";
        }
        return new SocketTimeoutException(C0810OooO0o.OooOO0(sb, obj, "] ms"), th);
    }
}
