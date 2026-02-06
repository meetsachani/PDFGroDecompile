package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1", f = "Combine.kt", l = {86}, m = "invokeSuspend")
public final class CombineKt$zipImpl$1$1$second$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8507R7N8DF4OVS $flow2;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1$second$1(C8507R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super CombineKt$zipImpl$1$1$second$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$flow2 = r7n8df4ovs;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        CombineKt$zipImpl$1$1$second$1 combineKt$zipImpl$1$1$second$1 = new CombineKt$zipImpl$1$1$second$1(this.$flow2, eyd3oxazgv);
        combineKt$zipImpl$1$1$second$1.L$0 = obj;
        return combineKt$zipImpl$1$1$second$1;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8507R7N8DF4OVS r7n8df4ovs = this.$flow2;
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk((C8524OooO0o0) this.L$0);
            this.label = 1;
            if (r7n8df4ovs.collect(cwbn6pumkk, this) == coroutineSingletons) {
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
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CombineKt$zipImpl$1$1$second$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
