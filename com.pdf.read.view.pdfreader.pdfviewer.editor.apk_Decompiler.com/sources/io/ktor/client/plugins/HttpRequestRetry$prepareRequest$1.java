package io.ktor.client.plugins;

import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import org.jetbrains.annotations.Nullable;

final class HttpRequestRetry$prepareRequest$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Wja3o2vx62 $subRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestRetry$prepareRequest$1(Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.$subRequest = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        C8395OoooOoO cWbN6pumKk = this.$subRequest.cWbN6pumKk();
        C8255OooO0o0.OooOO0O(cWbN6pumKk, "null cannot be cast to non-null type kotlinx.coroutines.CompletableJob");
        C8355OooOO0O oooOO0O = (C8355OooOO0O) cWbN6pumKk;
        if (th == null) {
            ((C8397Ooooo00) oooOO0O).Ooooooo();
        } else {
            ((C8397Ooooo00) oooOO0O).OoooOOO(new C8358OooOOO0(false, th));
        }
    }
}
