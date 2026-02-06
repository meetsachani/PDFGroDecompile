package kotlinx.coroutines.flow;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "singleOrNull")
final class FlowKt__ReduceKt$singleOrNull$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    public FlowKt__ReduceKt$singleOrNull$1(C9872eyd3OXAZgV<? super FlowKt__ReduceKt$singleOrNull$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            r6.result = r7
            int r7 = r6.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.label = r7
            r1 = r7 & r0
            if (r1 == 0) goto L_0x0012
            int r7 = r7 - r0
            r6.label = r7
            r7 = r6
            goto L_0x0017
        L_0x0012:
            kotlinx.coroutines.flow.FlowKt__ReduceKt$singleOrNull$1 r7 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$singleOrNull$1
            r7.<init>(r6)
        L_0x0017:
            java.lang.Object r0 = r7.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            oOOO0O0O.oO0oo00O.OooOOOo r2 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.Wja3o2vx62
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L_0x003b
            if (r1 != r4) goto L_0x0033
            java.lang.Object r1 = r7.L$1
            oOOO0O0O.oO0oOoo0.OooOoO r1 = (oOOO0O0O.oO0oOoo0.C8469OooOoO) r1
            java.lang.Object r7 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ AbortFlowException -> 0x0031 }
            goto L_0x0055
        L_0x0031:
            r0 = move-exception
            goto L_0x0051
        L_0x0033:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x003b:
            kotlin.jvm.internal.Ref$ObjectRef r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r0)
            r0.element = r2
            oOOO0O0O.oO0oOoo0.OooOoO r1 = new oOOO0O0O.oO0oOoo0.OooOoO
            r1.<init>(r0)
            r7.L$0 = r0     // Catch:{ AbortFlowException -> 0x004d }
            r7.L$1 = r1     // Catch:{ AbortFlowException -> 0x004d }
            r7.label = r4     // Catch:{ AbortFlowException -> 0x004d }
            throw r3
        L_0x004d:
            r7 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L_0x0051:
            java.lang.Object r4 = r0.owner
            if (r4 != r1) goto L_0x005c
        L_0x0055:
            T r7 = r7.element
            if (r7 != r2) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r3 = r7
        L_0x005b:
            return r3
        L_0x005c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ReduceKt$singleOrNull$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
