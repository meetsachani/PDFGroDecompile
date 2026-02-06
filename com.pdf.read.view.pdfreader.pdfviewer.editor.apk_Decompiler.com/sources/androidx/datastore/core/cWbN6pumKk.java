package androidx.datastore.core;

public final class cWbN6pumKk {
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0049 A[SYNTHETIC, Splitter:B:15:0x0049] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(androidx.datastore.core.cWbN6pumKk r11, java.io.FileOutputStream r12, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r13) {
        /*
            r11.getClass()
            boolean r0 = r13 instanceof androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1
            if (r0 == 0) goto L_0x0016
            r0 = r13
            androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 r0 = (androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1 r0 = new androidx.datastore.core.MultiProcessCoordinator$Companion$getExclusiveFileLockWithRetryIfDeadlock$1
            r0.<init>(r11, r13)
        L_0x001b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r13 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L_0x0038
            if (r1 != r2) goto L_0x0030
            long r3 = r0.J$0
            java.lang.Object r12 = r0.L$0
            java.io.FileOutputStream r12 = (java.io.FileOutputStream) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x007d
        L_0x0030:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0038:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            long r3 = androidx.datastore.core.SJowARcXwM.INITIAL_WAIT_MILLIS
        L_0x003f:
            long r5 = androidx.datastore.core.SJowARcXwM.MAX_WAIT_MILLIS
            int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            java.lang.String r1 = "lockFileStream.getChanne…LUE, /* shared= */ false)"
            if (r11 > 0) goto L_0x0082
            java.nio.channels.FileChannel r5 = r12.getChannel()     // Catch:{ IOException -> 0x005e }
            r6 = 0
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            java.nio.channels.FileLock r11 = r5.lock(r6, r8, r10)     // Catch:{ IOException -> 0x005e }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r1)     // Catch:{ IOException -> 0x005e }
            r13 = r11
            goto L_0x0095
        L_0x005e:
            r11 = move-exception
            java.lang.String r1 = r11.getMessage()
            if (r1 == 0) goto L_0x0081
            java.lang.String r5 = androidx.datastore.core.SJowARcXwM.DEADLOCK_ERROR_MESSAGE
            r6 = 0
            boolean r1 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r1, r5, r6)
            if (r1 != r2) goto L_0x0081
            r0.L$0 = r12
            r0.J$0 = r3
            r0.label = r2
            java.lang.Object r11 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r3, r0)
            if (r11 != r13) goto L_0x007d
            goto L_0x0095
        L_0x007d:
            r11 = 2
            long r5 = (long) r11
            long r3 = r3 * r5
            goto L_0x003f
        L_0x0081:
            throw r11
        L_0x0082:
            java.nio.channels.FileChannel r5 = r12.getChannel()
            r6 = 0
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            java.nio.channels.FileLock r13 = r5.lock(r6, r8, r10)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r1)
        L_0x0095:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.cWbN6pumKk.HISPj7KHQ7(androidx.datastore.core.cWbN6pumKk, java.io.FileOutputStream, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
