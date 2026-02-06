package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", l = {123}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8507R7N8DF4OVS $flow;
    final /* synthetic */ C8507R7N8DF4OVS $flow2;
    final /* synthetic */ C8510cWbN6pumKk $this_unsafeFlow;
    final /* synthetic */ Function3<Object, Object, C9872eyd3OXAZgV<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CombineKt$zipImpl$1$1(C8507R7N8DF4OVS r7n8df4ovs, C8507R7N8DF4OVS r7n8df4ovs2, C8510cWbN6pumKk cwbn6pumkk, Function3<Object, Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function3, C9872eyd3OXAZgV<? super CombineKt$zipImpl$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$flow2 = r7n8df4ovs;
        this.$flow = r7n8df4ovs2;
        this.$this_unsafeFlow = cwbn6pumkk;
        this.$transform = function3;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.$flow2, this.$flow, this.$this_unsafeFlow, this.$transform, eyd3oxazgv);
        combineKt$zipImpl$1$1.L$0 = obj;
        return combineKt$zipImpl$1$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: oOOO0O0O.oO0oOooo.OooO0oO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0097 A[SYNTHETIC, Splitter:B:30:0x0097] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r1.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x002a
            if (r2 != r4) goto L_0x0022
            java.lang.Object r0 = r1.L$1
            r2 = r0
            oOOO0O0O.oO0oOoO0.OooOO0O r2 = (oOOO0O0O.oO0oOoO0.C8355OooOO0O) r2
            java.lang.Object r0 = r1.L$0
            r4 = r0
            oOOO0O0O.oO0oOooo.OooO0oO r4 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)     // Catch:{ AbortFlowException -> 0x001f, all -> 0x001b }
            r2 = r3
            goto L_0x0080
        L_0x001b:
            r0 = move-exception
            r2 = r3
            goto L_0x009a
        L_0x001f:
            r0 = move-exception
            goto L_0x008e
        L_0x0022:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x002a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            java.lang.Object r2 = r1.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r2 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r2
            kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1 r5 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r6 = r1.$flow2
            r5.<init>(r6, r3)
            r6 = 3
            r7 = 0
            oOOO0O0O.oO0oOooo.OooO0Oo r5 = kotlinx.coroutines.channels.Wja3o2vx62.BsUTWEAMAI(r2, r7, r5, r6)
            oOOO0O0O.oO0oOoO0.Ooooo00 r6 = oOOO0O0O.o00O0O.SJowARcXwM.eyd3OXAZgV()
            kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$1 r7 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$1
            r7.<init>(r6)
            r5.HISPj7KHQ7(r7)
            oOOO0O0O.oOo00OoO.SJowARcXwM r10 = r2.getCoroutineContext()     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            java.lang.Object r11 = kotlinx.coroutines.internal.eyd3OXAZgV.Wja3o2vx62(r10)     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            oOOO0O0O.oOo00OoO.SJowARcXwM r2 = r2.getCoroutineContext()     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            oOOO0O0O.oOo00OoO.SJowARcXwM r2 = r2.plus(r6)     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2 r15 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r9 = r1.$flow     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r13 = r1.$this_unsafeFlow     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r14 = r1.$transform     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            r16 = 0
            r8 = r15
            r12 = r5
            r3 = r15
            r15 = r6
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            r1.L$0 = r5     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            r1.L$1 = r6     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            r1.label = r4     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            java.lang.Object r4 = kotlinx.coroutines.internal.eyd3OXAZgV.Wja3o2vx62(r2)     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            java.lang.Object r2 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.Wja3o2vx62(r2, r7, r4, r3, r1)     // Catch:{ AbortFlowException -> 0x008c, all -> 0x008a }
            if (r2 != r0) goto L_0x007e
            return r0
        L_0x007e:
            r4 = r5
            goto L_0x0092
        L_0x0080:
            r4.Wja3o2vx62(r2)
            goto L_0x0094
        L_0x0084:
            r4 = r5
        L_0x0085:
            r2 = 0
            goto L_0x009a
        L_0x0087:
            r4 = r5
            r2 = r6
            goto L_0x008e
        L_0x008a:
            r0 = move-exception
            goto L_0x0084
        L_0x008c:
            r0 = move-exception
            goto L_0x0087
        L_0x008e:
            java.lang.Object r3 = r0.owner     // Catch:{ all -> 0x0098 }
            if (r3 != r2) goto L_0x0097
        L_0x0092:
            r2 = 0
            goto L_0x0080
        L_0x0094:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L_0x0097:
            throw r0     // Catch:{ all -> 0x0098 }
        L_0x0098:
            r0 = move-exception
            goto L_0x0085
        L_0x009a:
            r4.Wja3o2vx62(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CombineKt$zipImpl$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
