package io.ktor.client.statement;

import io.ktor.client.call.HISPj7KHQ7;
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

@C8241eyd3OXAZgV(c = "io.ktor.client.statement.HttpStatement$execute$4", f = "HttpStatement.kt", l = {63}, m = "invokeSuspend")
final class HttpStatement$execute$4 extends SuspendLambda implements Function2<C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super C9972eyd3OXAZgV>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public HttpStatement$execute$4(C9872eyd3OXAZgV<? super HttpStatement$execute$4> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        HttpStatement$execute$4 httpStatement$execute$4 = new HttpStatement$execute$4(eyd3oxazgv);
        httpStatement$execute$4.L$0 = obj;
        return httpStatement$execute$4;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 o0OOO0o = ((C9972eyd3OXAZgV) this.L$0).o0OOO0o();
            this.label = 1;
            obj = io.ktor.client.call.Wja3o2vx62.HISPj7KHQ7(o0OOO0o, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((HISPj7KHQ7) obj).R7N8DF4OVS();
    }

    @Nullable
    public final Object invoke(@NotNull C9972eyd3OXAZgV eyd3oxazgv, @Nullable C9872eyd3OXAZgV<? super C9972eyd3OXAZgV> eyd3oxazgv2) {
        return ((HttpStatement$execute$4) create(eyd3oxazgv, eyd3oxazgv2)).invokeSuspend(Unit.INSTANCE);
    }
}
