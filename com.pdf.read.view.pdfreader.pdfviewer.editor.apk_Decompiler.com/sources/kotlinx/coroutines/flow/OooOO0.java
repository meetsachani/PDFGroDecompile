package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;

public final class OooOO0 implements C8507R7N8DF4OVS {
    public final /* synthetic */ Function2 o0000OO;
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO0;

    public OooOO0(OooO0O0 oooO0O0, Function2 function2) {
        this.o0000OO0 = oooO0O0;
        this.o0000OO = function2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.flow.OooOO0O r6 = (kotlinx.coroutines.flow.OooOO0O) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ AbortFlowException -> 0x002b }
            goto L_0x0052
        L_0x002b:
            r7 = move-exception
            goto L_0x004e
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r7 = r5.o0000OO0
            kotlinx.coroutines.flow.OooOO0O r2 = new kotlinx.coroutines.flow.OooOO0O
            kotlin.jvm.functions.Function2 r4 = r5.o0000OO
            r2.<init>(r4, r6)
            r0.L$0 = r2     // Catch:{ AbortFlowException -> 0x004c }
            r0.label = r3     // Catch:{ AbortFlowException -> 0x004c }
            java.lang.Object r6 = r7.collect(r2, r0)     // Catch:{ AbortFlowException -> 0x004c }
            if (r6 != r1) goto L_0x0052
            return r1
        L_0x004c:
            r7 = move-exception
            r6 = r2
        L_0x004e:
            java.lang.Object r0 = r7.owner
            if (r0 != r6) goto L_0x0055
        L_0x0052:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0055:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.OooOO0.collect(oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
