package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class OyIbF7L6XB {
    private final C8345OooO didRun = C8368OooOo0o.OyIbF7L6XB();
    private final C8593HISPj7KHQ7 runMutex = C8596eyd3OXAZgV.HISPj7KHQ7();

    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOOo0 = ((C8354OooOO0) this.didRun).OooOOo0(eyd3oxazgv);
        return OooOOo0 == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOOo0 : Unit.INSTANCE;
    }

    public abstract Object Wja3o2vx62(C9872eyd3OXAZgV eyd3oxazgv);

    /* JADX WARNING: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0074 A[Catch:{ all -> 0x007a }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007e A[SYNTHETIC, Splitter:B:33:0x007e] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.datastore.core.RunOnce$runIfNeeded$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = (androidx.datastore.core.RunOnce$runIfNeeded$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = new androidx.datastore.core.RunOnce$runIfNeeded$1
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x004a
            if (r2 == r4) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r1 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r1 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r1
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.OyIbF7L6XB r0 = (androidx.datastore.core.OyIbF7L6XB) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x0033 }
            goto L_0x008d
        L_0x0033:
            r7 = move-exception
            goto L_0x009a
        L_0x0035:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x003d:
            java.lang.Object r2 = r0.L$1
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r2 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r2
            java.lang.Object r4 = r0.L$0
            androidx.datastore.core.OyIbF7L6XB r4 = (androidx.datastore.core.OyIbF7L6XB) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r7 = r2
            goto L_0x006a
        L_0x004a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.oO0oOoO0.OooO r7 = r6.didRun
            kotlinx.coroutines.OyIbF7L6XB r7 = (kotlinx.coroutines.OyIbF7L6XB) r7
            boolean r7 = r7.OoooO()
            if (r7 == 0) goto L_0x005a
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x005a:
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r7 = r6.runMutex
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r2 = r7.Wja3o2vx62(r5, r0)
            if (r2 != r1) goto L_0x0069
            return r1
        L_0x0069:
            r4 = r6
        L_0x006a:
            oOOO0O0O.oO0oOoO0.OooO r2 = r4.didRun     // Catch:{ all -> 0x007a }
            kotlinx.coroutines.OyIbF7L6XB r2 = (kotlinx.coroutines.OyIbF7L6XB) r2     // Catch:{ all -> 0x007a }
            boolean r2 = r2.OoooO()     // Catch:{ all -> 0x007a }
            if (r2 == 0) goto L_0x007e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x007a }
            r7.OyIbF7L6XB(r5)
            return r0
        L_0x007a:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L_0x009a
        L_0x007e:
            r0.L$0 = r4     // Catch:{ all -> 0x007a }
            r0.L$1 = r7     // Catch:{ all -> 0x007a }
            r0.label = r3     // Catch:{ all -> 0x007a }
            java.lang.Object r0 = r4.Wja3o2vx62(r0)     // Catch:{ all -> 0x007a }
            if (r0 != r1) goto L_0x008b
            return r1
        L_0x008b:
            r1 = r7
            r0 = r4
        L_0x008d:
            oOOO0O0O.oO0oOoO0.OooO r7 = r0.didRun     // Catch:{ all -> 0x0033 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0033 }
            oOOO0O0O.oO0oOoO0.OooOO0 r7 = (oOOO0O0O.oO0oOoO0.C8354OooOO0) r7     // Catch:{ all -> 0x0033 }
            r7.OoooOOO(r0)     // Catch:{ all -> 0x0033 }
            r1.OyIbF7L6XB(r5)
            return r0
        L_0x009a:
            r1.OyIbF7L6XB(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.OyIbF7L6XB.eyd3OXAZgV(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
