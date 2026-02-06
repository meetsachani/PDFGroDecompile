package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutCancellationException;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2", f = "Delay.kt", l = {}, m = "invokeSuspend")
public final class FlowKt__DelayKt$timeoutInternal$1$1$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<?>, Object> {
    final /* synthetic */ long $timeout;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1$1$2(long j, C9872eyd3OXAZgV<? super FlowKt__DelayKt$timeoutInternal$1$1$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.$timeout = j;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new FlowKt__DelayKt$timeoutInternal$1$1$2(this.$timeout, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Wja3o2vx62.Wja3o2vx62(obj);
        throw new TimeoutCancellationException("Timed out waiting for " + C8326HISPj7KHQ7.OooO0O0(this.$timeout));
    }

    @Nullable
    public final Object invoke(@Nullable C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return ((FlowKt__DelayKt$timeoutInternal$1$1$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
