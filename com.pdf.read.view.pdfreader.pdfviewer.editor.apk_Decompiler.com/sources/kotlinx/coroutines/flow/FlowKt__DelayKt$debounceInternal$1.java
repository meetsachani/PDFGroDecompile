package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", l = {215, 417}, m = "invokeSuspend")
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements Function3<C8365OooOo0, C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8507R7N8DF4OVS $this_debounceInternal;
    final /* synthetic */ Function1<Object, Long> $timeoutMillisSelector;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(Function1<Object, Long> function1, C8507R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super FlowKt__DelayKt$debounceInternal$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$timeoutMillisSelector = function1;
        this.$this_debounceInternal = r7n8df4ovs;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e1 A[RETURN] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            r14 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r14.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x003c
            if (r1 == r3) goto L_0x0028
            if (r1 != r2) goto L_0x0020
            java.lang.Object r1 = r14.L$2
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r5 = r14.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r5 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r5
            java.lang.Object r6 = r14.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r6 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
        L_0x001c:
            r7 = r6
            r6 = r5
            r5 = r1
            goto L_0x005b
        L_0x0020:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x0028:
            java.lang.Object r1 = r14.L$3
            kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref$LongRef) r1
            java.lang.Object r5 = r14.L$2
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r6 = r14.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r14.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r7 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x009b
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            java.lang.Object r15 = r14.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r15 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r15
            java.lang.Object r1 = r14.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r1
            kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1 r5 = new kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r6 = r14.$this_debounceInternal
            r5.<init>(r6, r4)
            r6 = 3
            r7 = 0
            oOOO0O0O.oO0oOooo.OooO0Oo r15 = kotlinx.coroutines.channels.Wja3o2vx62.BsUTWEAMAI(r15, r7, r5, r6)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            r6 = r15
            r7 = r1
        L_0x005b:
            T r15 = r5.element
            oOOO0O0O.oO0oo00O.OooOOOo r1 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.DxDJysLV5r
            if (r15 == r1) goto L_0x00e2
            kotlin.jvm.internal.Ref$LongRef r1 = new kotlin.jvm.internal.Ref$LongRef
            r1.<init>()
            T r15 = r5.element
            if (r15 == 0) goto L_0x009d
            kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Long> r8 = r14.$timeoutMillisSelector
            oOOO0O0O.oO0oo00O.OooOOOo r9 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.Wja3o2vx62
            if (r15 != r9) goto L_0x0071
            r15 = r4
        L_0x0071:
            java.lang.Object r15 = r8.invoke(r15)
            java.lang.Number r15 = (java.lang.Number) r15
            long r10 = r15.longValue()
            r1.element = r10
            r12 = 0
            int r15 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r15 < 0) goto L_0x00a2
            if (r15 != 0) goto L_0x009d
            T r15 = r5.element
            if (r15 != r9) goto L_0x008a
            r15 = r4
        L_0x008a:
            r14.L$0 = r7
            r14.L$1 = r6
            r14.L$2 = r5
            r14.L$3 = r1
            r14.label = r3
            java.lang.Object r15 = r7.emit(r15, r14)
            if (r15 != r0) goto L_0x009b
            return r0
        L_0x009b:
            r5.element = r4
        L_0x009d:
            r15 = r1
            r1 = r5
            r5 = r6
            r6 = r7
            goto L_0x00ae
        L_0x00a2:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Debounce timeout should not be negative"
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
        L_0x00ae:
            kotlinx.coroutines.selects.Wja3o2vx62 r7 = new kotlinx.coroutines.selects.Wja3o2vx62
            oOOO0O0O.oOo00OoO.SJowARcXwM r8 = r14.getContext()
            r7.<init>(r8)
            T r8 = r1.element
            if (r8 == 0) goto L_0x00c5
            long r8 = r15.element
            kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1 r15 = new kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1
            r15.<init>(r6, r1, r4)
            kotlinx.coroutines.selects.HISPj7KHQ7.HISPj7KHQ7(r7, r8, r15)
        L_0x00c5:
            oOOO0O0O.oO0oo0O0.DxDJysLV5r r15 = r5.OooO0o()
            kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2 r8 = new kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$2
            r8.<init>(r1, r6, r4)
            r7.OooO0O0(r15, r8)
            r14.L$0 = r6
            r14.L$1 = r5
            r14.L$2 = r1
            r14.L$3 = r4
            r14.label = r2
            java.lang.Object r15 = r7.SJowARcXwM(r14)
            if (r15 != r0) goto L_0x001c
            return r0
        L_0x00e2:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @NotNull C8510cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, eyd3oxazgv);
        flowKt__DelayKt$debounceInternal$1.L$0 = oooOo0;
        flowKt__DelayKt$debounceInternal$1.L$1 = cwbn6pumkk;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(Unit.INSTANCE);
    }
}
