package io.ktor.client.plugins.observer;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.observer.ResponseObserver$Config$responseHandler$1", f = "ResponseObserver.kt", l = {}, m = "invokeSuspend")
final class ResponseObserver$Config$responseHandler$1 extends SuspendLambda implements Function2<C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;

    public ResponseObserver$Config$responseHandler$1(C9872eyd3OXAZgV<? super ResponseObserver$Config$responseHandler$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ResponseObserver$Config$responseHandler$1(eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object invoke(@NotNull C9972eyd3OXAZgV eyd3oxazgv, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        return ((ResponseObserver$Config$responseHandler$1) create(eyd3oxazgv, eyd3oxazgv2)).invokeSuspend(Unit.INSTANCE);
    }
}
