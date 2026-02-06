package io.ktor.client.plugins;

import com.ironsource.qt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.C7684OooOOOo;
import oOOO0O0O.oO0O0O0.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

final class HttpRequestRetry$Configuration$retryOnServerErrors$1 extends Lambda implements Function3<C7684OooOOOo, Wja3o2vx62, C9972eyd3OXAZgV, Boolean> {
    public static final HttpRequestRetry$Configuration$retryOnServerErrors$1 INSTANCE = new HttpRequestRetry$Configuration$retryOnServerErrors$1();

    public HttpRequestRetry$Configuration$retryOnServerErrors$1() {
        super(3);
    }

    @NotNull
    public final Boolean invoke(@NotNull C7684OooOOOo oooOOOo, @NotNull Wja3o2vx62 wja3o2vx62, @NotNull C9972eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$retryIf");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
        int OooO0oo = eyd3oxazgv.R7N8DF4OVS().OooO0oo();
        boolean z = false;
        if (500 <= OooO0oo && OooO0oo < 600) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
