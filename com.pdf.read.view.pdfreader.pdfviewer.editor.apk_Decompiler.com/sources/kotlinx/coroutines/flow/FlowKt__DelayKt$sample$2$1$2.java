package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", l = {293}, m = "invokeSuspend")
public final class FlowKt__DelayKt$sample$2$1$2 extends SuspendLambda implements Function2<Unit, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8510cWbN6pumKk $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2$1$2(Ref$ObjectRef<Object> ref$ObjectRef, C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super FlowKt__DelayKt$sample$2$1$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$lastValue = ref$ObjectRef;
        this.$downstream = cwbn6pumkk;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new FlowKt__DelayKt$sample$2$1$2(this.$lastValue, this.$downstream, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Ref$ObjectRef<Object> ref$ObjectRef = this.$lastValue;
            T t = ref$ObjectRef.element;
            if (t == null) {
                return Unit.INSTANCE;
            }
            ref$ObjectRef.element = null;
            C8510cWbN6pumKk cwbn6pumkk = this.$downstream;
            if (t == C8440Wja3o2vx62.Wja3o2vx62) {
                t = null;
            }
            this.label = 1;
            if (cwbn6pumkk.emit(t, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull Unit unit, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowKt__DelayKt$sample$2$1$2) create(unit, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
