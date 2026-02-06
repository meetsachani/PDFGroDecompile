package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", l = {415}, m = "invokeSuspend")
final class FlowKt__DelayKt$timeoutInternal$1 extends SuspendLambda implements Function3<C8365OooOo0, C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8507R7N8DF4OVS $this_timeoutInternal;
    final /* synthetic */ long $timeout;
    long J$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$timeoutInternal$1(long j, C8507R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super FlowKt__DelayKt$timeoutInternal$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$timeout = j;
        this.$this_timeoutInternal = r7n8df4ovs;
    }

    /* JADX WARNING: type inference failed for: r4v12, types: [kotlinx.coroutines.flow.internal.HISPj7KHQ7] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x008c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0095  */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            long r4 = r12.J$0
            java.lang.Object r1 = r12.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r1 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r1
            java.lang.Object r6 = r12.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r6 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x008d
        L_0x0019:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0021:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            java.lang.Object r13 = r12.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r13 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r13
            java.lang.Object r1 = r12.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r1
            long r4 = r12.$timeout
            long r6 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.ZERO
            int r4 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.DxDJysLV5r(r4, r6)
            if (r4 <= 0) goto L_0x0098
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r4 = r12.$this_timeoutInternal
            r5 = 0
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r7 = kotlinx.coroutines.flow.BsUTWEAMAI.DxDJysLV5r(r4, r5)
            boolean r4 = r7 instanceof kotlinx.coroutines.flow.internal.HISPj7KHQ7
            if (r4 == 0) goto L_0x0047
            r4 = r7
            kotlinx.coroutines.flow.internal.HISPj7KHQ7 r4 = (kotlinx.coroutines.flow.internal.HISPj7KHQ7) r4
            goto L_0x0048
        L_0x0047:
            r4 = r3
        L_0x0048:
            if (r4 != 0) goto L_0x0055
            oOOO0O0O.oO0oOoo.BsUTWEAMAI r4 = new oOOO0O0O.oO0oOoo.BsUTWEAMAI
            r8 = 0
            r11 = 14
            r9 = 0
            r10 = 0
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11)
        L_0x0055:
            oOOO0O0O.oO0oOooo.OooO0oO r13 = r4.SJowARcXwM(r13)
            long r4 = r12.$timeout
            r6 = r1
            r1 = r13
        L_0x005d:
            kotlinx.coroutines.selects.Wja3o2vx62 r13 = new kotlinx.coroutines.selects.Wja3o2vx62
            oOOO0O0O.oOo00OoO.SJowARcXwM r7 = r12.getContext()
            r13.<init>(r7)
            oOOO0O0O.oO0oo0O0.DxDJysLV5r r7 = r1.OooO0o()
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1 r8 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$1
            r8.<init>(r6, r3)
            r13.OooO0O0(r7, r8)
            kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2 r7 = new kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1$1$2
            r7.<init>(r4, r3)
            long r8 = kotlinx.coroutines.HISPj7KHQ7.OooO0OO(r4)
            kotlinx.coroutines.selects.HISPj7KHQ7.HISPj7KHQ7(r13, r8, r7)
            r12.L$0 = r6
            r12.L$1 = r1
            r12.J$0 = r4
            r12.label = r2
            java.lang.Object r13 = r13.SJowARcXwM(r12)
            if (r13 != r0) goto L_0x008d
            return r0
        L_0x008d:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L_0x005d
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x0098:
            kotlinx.coroutines.TimeoutCancellationException r13 = new kotlinx.coroutines.TimeoutCancellationException
            java.lang.String r0 = "Timed out immediately"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @NotNull C8510cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        FlowKt__DelayKt$timeoutInternal$1 flowKt__DelayKt$timeoutInternal$1 = new FlowKt__DelayKt$timeoutInternal$1(this.$timeout, this.$this_timeoutInternal, eyd3oxazgv);
        flowKt__DelayKt$timeoutInternal$1.L$0 = oooOo0;
        flowKt__DelayKt$timeoutInternal$1.L$1 = cwbn6pumkk;
        return flowKt__DelayKt$timeoutInternal$1.invokeSuspend(Unit.INSTANCE);
    }
}
