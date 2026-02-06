package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", l = {149}, m = "invokeSuspend")
final class FlowKt__LimitKt$transformWhile$1 extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8507R7N8DF4OVS $this_transformWhile;
    final /* synthetic */ Function3<C8510cWbN6pumKk, Object, C9872eyd3OXAZgV<? super Boolean>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__LimitKt$transformWhile$1(C8507R7N8DF4OVS r7n8df4ovs, Function3<? super C8510cWbN6pumKk, Object, ? super C9872eyd3OXAZgV<? super Boolean>, ? extends Object> function3, C9872eyd3OXAZgV<? super FlowKt__LimitKt$transformWhile$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_transformWhile = r7n8df4ovs;
        this.$transform = function3;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FlowKt__LimitKt$transformWhile$1 flowKt__LimitKt$transformWhile$1 = new FlowKt__LimitKt$transformWhile$1(this.$this_transformWhile, this.$transform, eyd3oxazgv);
        flowKt__LimitKt$transformWhile$1.L$0 = obj;
        return flowKt__LimitKt$transformWhile$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C7024OooOO0o oooOO0o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8507R7N8DF4OVS r7n8df4ovs = this.$this_transformWhile;
            C7024OooOO0o oooOO0o2 = new C7024OooOO0o(this.$transform, (C8510cWbN6pumKk) this.L$0);
            try {
                this.L$0 = oooOO0o2;
                this.label = 1;
                if (r7n8df4ovs.collect(oooOO0o2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (AbortFlowException e) {
                e = e;
                oooOO0o = oooOO0o2;
                if (e.owner != oooOO0o) {
                    throw e;
                }
                return Unit.INSTANCE;
            }
        } else if (i == 1) {
            oooOO0o = (C7024OooOO0o) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (AbortFlowException e2) {
                e = e2;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8510cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowKt__LimitKt$transformWhile$1) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
