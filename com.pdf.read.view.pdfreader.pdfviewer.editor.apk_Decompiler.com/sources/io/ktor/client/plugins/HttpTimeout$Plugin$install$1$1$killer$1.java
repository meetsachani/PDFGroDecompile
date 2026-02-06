package io.ktor.client.plugins;

import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0O00o0.OooOo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpTimeout$Plugin$install$1$1$killer$1", f = "HttpTimeout.kt", l = {164}, m = "invokeSuspend")
public final class HttpTimeout$Plugin$install$1$1$killer$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8395OoooOoO $executionContext;
    final /* synthetic */ Wja3o2vx62 $request;
    final /* synthetic */ Long $requestTimeout;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpTimeout$Plugin$install$1$1$killer$1(Long l, Wja3o2vx62 wja3o2vx62, C8395OoooOoO ooooOoO, C9872eyd3OXAZgV<? super HttpTimeout$Plugin$install$1$1$killer$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$requestTimeout = l;
        this.$request = wja3o2vx62;
        this.$executionContext = ooooOoO;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new HttpTimeout$Plugin$install$1$1$killer$1(this.$requestTimeout, this.$request, this.$executionContext, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            long longValue = this.$requestTimeout.longValue();
            this.label = 1;
            if (HISPj7KHQ7.DxDJysLV5r(longValue, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HttpRequestTimeoutException httpRequestTimeoutException = new HttpRequestTimeoutException(this.$request);
        oOOO0O0O.oOOOOo00.HISPj7KHQ7 HISPj7KHQ7 = OooOo.LOGGER;
        HISPj7KHQ7.trace("Request timeout: " + this.$request.OyIbF7L6XB());
        C8395OoooOoO ooooOoO = this.$executionContext;
        String message = httpRequestTimeoutException.getMessage();
        C8255OooO0o0.OooOO0(message);
        ooooOoO.Wja3o2vx62(eyd3OXAZgV.HISPj7KHQ7(message, httpRequestTimeoutException));
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((HttpTimeout$Plugin$install$1$1$killer$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
