package oOOO0O0O.oO0O00o0;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class OooOo00 implements C7692OooOoO0 {
    @NotNull
    private final Function3<C7692OooOoO0, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> interceptor;
    @NotNull
    private final C7692OooOoO0 nextSender;

    public OooOo00(Function3 function3, C7692OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(function3, "interceptor");
        C8255OooO0o0.OooOOO0(oooOoO0, "nextSender");
        this.interceptor = function3;
        this.nextSender = oooOoO0;
    }

    public final Object HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV eyd3oxazgv) {
        return this.interceptor.invoke(this.nextSender, wja3o2vx62, eyd3oxazgv);
    }
}
