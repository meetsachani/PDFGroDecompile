package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;

public final class OooO0O0 implements C8507R7N8DF4OVS {
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO;
    public final /* synthetic */ Function2 o0000OO0;

    public OooO0O0(Function2 function2, C8491OoooOO0 ooooOO0) {
        this.o0000OO0 = function2;
        this.o0000OO = ooooOO0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0078 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0079
        L_0x002a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0032:
            java.lang.Object r7 = r0.L$2
            kotlinx.coroutines.flow.internal.SafeCollector r7 = (kotlinx.coroutines.flow.internal.SafeCollector) r7
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r2 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r2
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.flow.OooO0O0 r4 = (kotlinx.coroutines.flow.OooO0O0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0042 }
            goto L_0x0064
        L_0x0042:
            r8 = move-exception
            goto L_0x0080
        L_0x0044:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            kotlinx.coroutines.flow.internal.SafeCollector r8 = new kotlinx.coroutines.flow.internal.SafeCollector
            oOOO0O0O.oOo00OoO.SJowARcXwM r2 = r0.getContext()
            r8.<init>(r7, r2)
            kotlin.jvm.functions.Function2 r2 = r6.o0000OO0     // Catch:{ all -> 0x007c }
            r0.L$0 = r6     // Catch:{ all -> 0x007c }
            r0.L$1 = r7     // Catch:{ all -> 0x007c }
            r0.L$2 = r8     // Catch:{ all -> 0x007c }
            r0.label = r4     // Catch:{ all -> 0x007c }
            java.lang.Object r2 = r2.invoke(r8, r0)     // Catch:{ all -> 0x007c }
            if (r2 != r1) goto L_0x0061
            return r1
        L_0x0061:
            r4 = r6
            r2 = r7
            r7 = r8
        L_0x0064:
            r7.releaseIntercepted()
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r7 = r4.o0000OO
            r8 = 0
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r7 = r7.collect(r2, r0)
            if (r7 != r1) goto L_0x0079
            return r1
        L_0x0079:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x007c:
            r7 = move-exception
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x0080:
            r7.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.OooO0O0.collect(oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
