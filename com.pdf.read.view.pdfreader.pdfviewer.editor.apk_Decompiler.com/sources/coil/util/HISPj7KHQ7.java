package coil.util;

public abstract class HISPj7KHQ7 {
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(androidx.lifecycle.Lifecycle r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            boolean r0 = r6 instanceof coil.util.Lifecycles$awaitStarted$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            coil.util.-Lifecycles$awaitStarted$1 r0 = (coil.util.Lifecycles$awaitStarted$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            coil.util.-Lifecycles$awaitStarted$1 r0 = new coil.util.-Lifecycles$awaitStarted$1
            r0.<init>(r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r0 = r0.L$0
            androidx.lifecycle.Lifecycle r0 = (androidx.lifecycle.Lifecycle) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x002f }
            goto L_0x0075
        L_0x002f:
            r6 = move-exception
            goto L_0x0086
        L_0x0031:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0039:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            androidx.lifecycle.Lifecycle$State r6 = r5.getCurrentState()
            androidx.lifecycle.Lifecycle$State r2 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r6 = r6.isAtLeast(r2)
            if (r6 == 0) goto L_0x004b
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x004b:
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            r0.L$0 = r5     // Catch:{ all -> 0x0081 }
            r0.L$1 = r6     // Catch:{ all -> 0x0081 }
            r0.label = r3     // Catch:{ all -> 0x0081 }
            oOOO0O0O.oO0oOoO0.OooO0O0 r2 = new oOOO0O0O.oO0oOoO0.OooO0O0     // Catch:{ all -> 0x0081 }
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)     // Catch:{ all -> 0x0081 }
            r2.<init>(r3, r0)     // Catch:{ all -> 0x0081 }
            r2.OooOO0()     // Catch:{ all -> 0x0081 }
            oOOO0O0O.o00oOoOO.Wja3o2vx62 r0 = new oOOO0O0O.o00oOoOO.Wja3o2vx62     // Catch:{ all -> 0x0081 }
            r0.<init>(r2)     // Catch:{ all -> 0x0081 }
            r6.element = r0     // Catch:{ all -> 0x0081 }
            r5.addObserver(r0)     // Catch:{ all -> 0x0081 }
            java.lang.Object r0 = r2.OooO()     // Catch:{ all -> 0x0081 }
            if (r0 != r1) goto L_0x0073
            return r1
        L_0x0073:
            r0 = r5
            r5 = r6
        L_0x0075:
            T r5 = r5.element
            androidx.lifecycle.LifecycleObserver r5 = (androidx.lifecycle.LifecycleObserver) r5
            if (r5 == 0) goto L_0x007e
            r0.removeObserver(r5)
        L_0x007e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x0081:
            r0 = move-exception
            r4 = r0
            r0 = r5
            r5 = r6
            r6 = r4
        L_0x0086:
            T r5 = r5.element
            androidx.lifecycle.LifecycleObserver r5 = (androidx.lifecycle.LifecycleObserver) r5
            if (r5 == 0) goto L_0x008f
            r0.removeObserver(r5)
        L_0x008f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.util.HISPj7KHQ7.HISPj7KHQ7(androidx.lifecycle.Lifecycle, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
