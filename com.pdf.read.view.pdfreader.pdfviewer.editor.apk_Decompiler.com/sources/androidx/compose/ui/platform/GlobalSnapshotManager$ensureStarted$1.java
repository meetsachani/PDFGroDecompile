package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1", f = "GlobalSnapshotManager.android.kt", l = {63}, m = "invokeSuspend")
final class GlobalSnapshotManager$ensureStarted$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8515BsUTWEAMAI $channel;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GlobalSnapshotManager$ensureStarted$1(C8515BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super GlobalSnapshotManager$ensureStarted$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$channel = bsUTWEAMAI;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new GlobalSnapshotManager$ensureStarted$1(this.$channel, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0075, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0076, code lost:
        kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r3, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0079, code lost:
        throw r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003e A[Catch:{ all -> 0x0075 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            java.lang.Object r1 = r6.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r3 = r6.L$0
            oOOO0O0O.oO0oOooo.OooO0oO r3 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ all -> 0x0015 }
            goto L_0x0036
        L_0x0015:
            r7 = move-exception
            goto L_0x0074
        L_0x0017:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r3 = r6.$channel
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r7 = r3.iterator()     // Catch:{ all -> 0x0015 }
            r1 = r7
        L_0x0029:
            r6.L$0 = r3     // Catch:{ all -> 0x0015 }
            r6.L$1 = r1     // Catch:{ all -> 0x0015 }
            r6.label = r2     // Catch:{ all -> 0x0015 }
            java.lang.Object r7 = r1.Wja3o2vx62(r6)     // Catch:{ all -> 0x0015 }
            if (r7 != r0) goto L_0x0036
            return r0
        L_0x0036:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ all -> 0x0015 }
            boolean r7 = r7.booleanValue()     // Catch:{ all -> 0x0015 }
            if (r7 == 0) goto L_0x006d
            java.lang.Object r7 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0015 }
            kotlin.Unit r7 = (kotlin.Unit) r7     // Catch:{ all -> 0x0015 }
            java.lang.Object r7 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()     // Catch:{ all -> 0x0015 }
            monitor-enter(r7)     // Catch:{ all -> 0x0015 }
            java.util.concurrent.atomic.AtomicReference r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.currentGlobalSnapshot     // Catch:{ all -> 0x0062 }
            java.lang.Object r4 = r4.get()     // Catch:{ all -> 0x0062 }
            androidx.compose.runtime.snapshots.HISPj7KHQ7 r4 = (androidx.compose.runtime.snapshots.HISPj7KHQ7) r4     // Catch:{ all -> 0x0062 }
            oOOO0O0O.OoooOo0.OooOO0O r4 = r4.OooOo0()     // Catch:{ all -> 0x0062 }
            r5 = 0
            if (r4 == 0) goto L_0x0064
            boolean r4 = r4.eyd3OXAZgV()     // Catch:{ all -> 0x0062 }
            if (r4 != r2) goto L_0x0064
            r5 = r2
            goto L_0x0064
        L_0x0062:
            r0 = move-exception
            goto L_0x006b
        L_0x0064:
            monitor-exit(r7)     // Catch:{ all -> 0x0015 }
            if (r5 == 0) goto L_0x0029
            androidx.compose.runtime.snapshots.eyd3OXAZgV.HISPj7KHQ7()     // Catch:{ all -> 0x0015 }
            goto L_0x0029
        L_0x006b:
            monitor-exit(r7)     // Catch:{ all -> 0x0015 }
            throw r0     // Catch:{ all -> 0x0015 }
        L_0x006d:
            r7 = 0
            r3.Wja3o2vx62(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x0074:
            throw r7     // Catch:{ all -> 0x0075 }
        L_0x0075:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r3, r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((GlobalSnapshotManager$ensureStarted$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
