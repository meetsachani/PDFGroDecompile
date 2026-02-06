package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8522OooO0Oo;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", l = {414}, m = "invokeSuspend")
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements Function3<C8365OooOo0, C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ C8507R7N8DF4OVS $this_sample;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$sample$2(long j, C8507R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super FlowKt__DelayKt$sample$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$periodMillis = j;
        this.$this_sample = r7n8df4ovs;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C8510cWbN6pumKk cwbn6pumkk;
        C8525OooO0oO oooO0oO;
        Ref$ObjectRef ref$ObjectRef;
        C8525OooO0oO oooO0oO2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8365OooOo0 oooOo0 = (C8365OooOo0) this.L$0;
            C8522OooO0Oo BsUTWEAMAI = kotlinx.coroutines.channels.Wja3o2vx62.BsUTWEAMAI(oooOo0, -1, new FlowKt__DelayKt$sample$2$values$1(this.$this_sample, (C9872eyd3OXAZgV<? super FlowKt__DelayKt$sample$2$values$1>) null), 1);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            cwbn6pumkk = (C8510cWbN6pumKk) this.L$1;
            oooO0oO2 = kotlinx.coroutines.channels.Wja3o2vx62.BsUTWEAMAI(oooOo0, 0, new FlowKt__DelayKt$fixedPeriodTicker$1(this.$periodMillis, (C9872eyd3OXAZgV<? super FlowKt__DelayKt$fixedPeriodTicker$1>) null), 1);
            Ref$ObjectRef ref$ObjectRef3 = ref$ObjectRef2;
            oooO0oO = BsUTWEAMAI;
            ref$ObjectRef = ref$ObjectRef3;
        } else if (i == 1) {
            oooO0oO2 = (C8525OooO0oO) this.L$3;
            ref$ObjectRef = (Ref$ObjectRef) this.L$2;
            oooO0oO = (C8525OooO0oO) this.L$1;
            cwbn6pumkk = (C8510cWbN6pumKk) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (ref$ObjectRef.element != C8440Wja3o2vx62.DxDJysLV5r) {
            kotlinx.coroutines.selects.Wja3o2vx62 wja3o2vx62 = new kotlinx.coroutines.selects.Wja3o2vx62(getContext());
            wja3o2vx62.OooO0O0(oooO0oO.OooO0o(), new FlowKt__DelayKt$sample$2$1$1(ref$ObjectRef, oooO0oO2, (C9872eyd3OXAZgV<? super FlowKt__DelayKt$sample$2$1$1>) null));
            wja3o2vx62.OooO0O0(oooO0oO2.OooO0o0(), new FlowKt__DelayKt$sample$2$1$2(ref$ObjectRef, cwbn6pumkk, (C9872eyd3OXAZgV<? super FlowKt__DelayKt$sample$2$1$2>) null));
            this.L$0 = cwbn6pumkk;
            this.L$1 = oooO0oO;
            this.L$2 = ref$ObjectRef;
            this.L$3 = oooO0oO2;
            this.label = 1;
            if (wja3o2vx62.SJowARcXwM(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @NotNull C8510cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$periodMillis, this.$this_sample, eyd3oxazgv);
        flowKt__DelayKt$sample$2.L$0 = oooOo0;
        flowKt__DelayKt$sample$2.L$1 = cwbn6pumkk;
        return flowKt__DelayKt$sample$2.invokeSuspend(Unit.INSTANCE);
    }
}
