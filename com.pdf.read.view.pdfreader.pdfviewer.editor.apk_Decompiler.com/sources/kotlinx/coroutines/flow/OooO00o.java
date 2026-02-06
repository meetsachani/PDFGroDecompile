package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;

public final class OooO00o implements C8507R7N8DF4OVS {
    public final /* synthetic */ Function3 o0000OO;
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO0;

    public OooO00o(C8507R7N8DF4OVS r7n8df4ovs, Function3 function3) {
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = function3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0052
            if (r2 == r5) goto L_0x0044
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r9 = r0.L$0
            kotlinx.coroutines.flow.internal.SafeCollector r9 = (kotlinx.coroutines.flow.internal.SafeCollector) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0032 }
            goto L_0x007e
        L_0x0032:
            r10 = move-exception
            goto L_0x0088
        L_0x0034:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003c:
            java.lang.Object r9 = r0.L$0
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00a2
        L_0x0044:
            java.lang.Object r9 = r0.L$1
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r9 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r9
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.OooO00o r2 = (kotlinx.coroutines.flow.OooO00o) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x0050 }
            goto L_0x0065
        L_0x0050:
            r9 = move-exception
            goto L_0x008e
        L_0x0052:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS r10 = r8.o0000OO0     // Catch:{ all -> 0x008c }
            r0.L$0 = r8     // Catch:{ all -> 0x008c }
            r0.L$1 = r9     // Catch:{ all -> 0x008c }
            r0.label = r5     // Catch:{ all -> 0x008c }
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch:{ all -> 0x008c }
            if (r10 != r1) goto L_0x0064
            return r1
        L_0x0064:
            r2 = r8
        L_0x0065:
            kotlinx.coroutines.flow.internal.SafeCollector r10 = new kotlinx.coroutines.flow.internal.SafeCollector
            oOOO0O0O.oOo00OoO.SJowARcXwM r4 = r0.getContext()
            r10.<init>(r9, r4)
            kotlin.jvm.functions.Function3 r9 = r2.o0000OO     // Catch:{ all -> 0x0084 }
            r0.L$0 = r10     // Catch:{ all -> 0x0084 }
            r0.L$1 = r6     // Catch:{ all -> 0x0084 }
            r0.label = r3     // Catch:{ all -> 0x0084 }
            java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch:{ all -> 0x0084 }
            if (r9 != r1) goto L_0x007d
            return r1
        L_0x007d:
            r9 = r10
        L_0x007e:
            r9.releaseIntercepted()
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x0084:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x0088:
            r9.releaseIntercepted()
            throw r10
        L_0x008c:
            r9 = move-exception
            r2 = r8
        L_0x008e:
            oOOO0O0O.oO0oOoo0.o0OoOo0 r10 = new oOOO0O0O.oO0oOoo0.o0OoOo0
            r10.<init>(r9)
            kotlin.jvm.functions.Function3 r2 = r2.o0000OO
            r0.L$0 = r9
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r10 = kotlinx.coroutines.flow.BsUTWEAMAI.Wja3o2vx62(r10, r2, r9, r0)
            if (r10 != r1) goto L_0x00a2
            return r1
        L_0x00a2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.OooO00o.collect(oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
