package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {226}, m = "invokeSuspend")
public final class FlowKt__DelayKt$debounceInternal$1$3$1 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8510cWbN6pumKk $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1$3$1(C8510cWbN6pumKk cwbn6pumkk, Ref$ObjectRef<Object> ref$ObjectRef, C9872eyd3OXAZgV<? super FlowKt__DelayKt$debounceInternal$1$3$1> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.$downstream = cwbn6pumkk;
        this.$lastValue = ref$ObjectRef;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new FlowKt__DelayKt$debounceInternal$1$3$1(this.$downstream, this.$lastValue, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8510cWbN6pumKk cwbn6pumkk = this.$downstream;
            T t = C8440Wja3o2vx62.Wja3o2vx62;
            T t2 = this.$lastValue.element;
            if (t2 == t) {
                t2 = null;
            }
            this.label = 1;
            if (cwbn6pumkk.emit(t2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$lastValue.element = null;
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$1) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
