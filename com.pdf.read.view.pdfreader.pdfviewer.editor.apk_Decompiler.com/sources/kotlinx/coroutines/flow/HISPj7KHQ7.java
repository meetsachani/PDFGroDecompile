package kotlinx.coroutines.flow;

import kotlinx.coroutines.flow.internal.SafeCollector;
import oOOO0O0O.oO0oOoo0.C8444HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class HISPj7KHQ7 implements C8507R7N8DF4OVS, C8444HISPj7KHQ7 {
    public abstract Object DxDJysLV5r(SafeCollector safeCollector, C9872eyd3OXAZgV eyd3oxazgv);

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object collect(oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.AbstractFlow$collect$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            kotlinx.coroutines.flow.AbstractFlow$collect$1 r0 = (kotlinx.coroutines.flow.AbstractFlow$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.AbstractFlow$collect$1 r0 = new kotlinx.coroutines.flow.AbstractFlow$collect$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r6 = r0.L$0
            kotlinx.coroutines.flow.internal.SafeCollector r6 = (kotlinx.coroutines.flow.internal.SafeCollector) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x002b }
            goto L_0x004d
        L_0x002b:
            r7 = move-exception
            goto L_0x0059
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            kotlinx.coroutines.flow.internal.SafeCollector r7 = new kotlinx.coroutines.flow.internal.SafeCollector
            oOOO0O0O.oOo00OoO.SJowARcXwM r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.L$0 = r7     // Catch:{ all -> 0x0057 }
            r0.label = r3     // Catch:{ all -> 0x0057 }
            java.lang.Object r6 = r5.DxDJysLV5r(r7, r0)     // Catch:{ all -> 0x0057 }
            if (r6 != r1) goto L_0x004c
            return r1
        L_0x004c:
            r6 = r7
        L_0x004d:
            r6.releaseIntercepted()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L_0x0053:
            r4 = r7
            r7 = r6
            r6 = r4
            goto L_0x0059
        L_0x0057:
            r6 = move-exception
            goto L_0x0053
        L_0x0059:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.HISPj7KHQ7.collect(oOOO0O0O.oO0oOoo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
