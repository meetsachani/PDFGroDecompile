package com.ping.comed.cache;

import oOOO0O0O.oO00OOOo.C7312OooOooO;
import sun.misc.Unsafe;

abstract class Striped64 extends Number {
    static final int NCPU = Runtime.getRuntime().availableProcessors();
    private static final Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;
    static final C7312OooOooO threadHashCode = new C7312OooOooO();
    volatile transient long base;
    volatile transient int busy;
    volatile transient OooO00o[] cells;

    static {
        Class<Striped64> cls = Striped64.class;
        try {
            Unsafe unsafe = getUnsafe();
            UNSAFE = unsafe;
            baseOffset = unsafe.objectFieldOffset(cls.getDeclaredField("base"));
            busyOffset = unsafe.objectFieldOffset(cls.getDeclaredField("busy"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0010, code lost:
        return (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new oOOO0O0O.oO00OOOo.C7311OooOoo0());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0011, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        throw new java.lang.RuntimeException("Could not initialize intrinsics", r0.getCause());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0005 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static sun.misc.Unsafe getUnsafe() {
        /*
            sun.misc.Unsafe r0 = sun.misc.Unsafe.getUnsafe()     // Catch:{ SecurityException -> 0x0005 }
            return r0
        L_0x0005:
            oOOO0O0O.oO00OOOo.OooOoo0 r0 = new oOOO0O0O.oO00OOOo.OooOoo0     // Catch:{ PrivilegedActionException -> 0x0011 }
            r0.<init>()     // Catch:{ PrivilegedActionException -> 0x0011 }
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch:{ PrivilegedActionException -> 0x0011 }
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0     // Catch:{ PrivilegedActionException -> 0x0011 }
            return r0
        L_0x0011:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Could not initialize intrinsics"
            java.lang.Throwable r0 = r0.getCause()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.Striped64.getUnsafe():sun.misc.Unsafe");
    }

    public final boolean casBase(long j, long j2) {
        return UNSAFE.compareAndSwapLong(this, baseOffset, j, j2);
    }

    public final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    public abstract long fn(long j, long j2);

    public final void internalReset(long j) {
        OooO00o[] oooO00oArr = this.cells;
        this.base = j;
        if (oooO00oArr != null) {
            for (OooO00o oooO00o : oooO00oArr) {
                if (oooO00o != null) {
                    oooO00o.HISPj7KHQ7 = j;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x006e, code lost:
        if (r11.cells != r3) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0070, code lost:
        r2 = new com.ping.comed.cache.OooO00o[(r5 << 1)];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0074, code lost:
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0075, code lost:
        if (r4 >= r5) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0077, code lost:
        r2[r4] = r3[r4];
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        r11.cells = r2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x00ce A[EDGE_INSN: B:80:0x00ce->B:78:0x00ce ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0004 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void retryUpdate(long r12, oOOO0O0O.oO00OOOo.C7310OooOoo r14, boolean r15) {
        /*
            r11 = this;
            int r0 = r14.HISPj7KHQ7
        L_0x0002:
            r1 = 0
            r2 = r1
        L_0x0004:
            com.ping.comed.cache.OooO00o[] r3 = r11.cells
            r4 = 1
            if (r3 == 0) goto L_0x0096
            int r5 = r3.length
            if (r5 <= 0) goto L_0x0096
            int r6 = r5 + -1
            r6 = r6 & r0
            r6 = r3[r6]
            if (r6 != 0) goto L_0x0043
            int r3 = r11.busy
            if (r3 != 0) goto L_0x008a
            com.ping.comed.cache.OooO00o r3 = new com.ping.comed.cache.OooO00o
            r3.<init>(r12)
            int r5 = r11.busy
            if (r5 != 0) goto L_0x008a
            boolean r5 = r11.casBusy()
            if (r5 == 0) goto L_0x008a
            com.ping.comed.cache.OooO00o[] r5 = r11.cells     // Catch:{ all -> 0x0037 }
            if (r5 == 0) goto L_0x0039
            int r6 = r5.length     // Catch:{ all -> 0x0037 }
            if (r6 <= 0) goto L_0x0039
            int r6 = r6 + -1
            r6 = r6 & r0
            r7 = r5[r6]
            if (r7 != 0) goto L_0x0039
            r5[r6] = r3
            goto L_0x003a
        L_0x0037:
            r12 = move-exception
            goto L_0x0040
        L_0x0039:
            r4 = r1
        L_0x003a:
            r11.busy = r1
            if (r4 == 0) goto L_0x0004
            goto L_0x00ce
        L_0x0040:
            r11.busy = r1
            throw r12
        L_0x0043:
            if (r15 != 0) goto L_0x0047
            r15 = r4
            goto L_0x008b
        L_0x0047:
            long r7 = r6.HISPj7KHQ7
            long r9 = r11.fn(r7, r12)
            boolean r6 = r6.HISPj7KHQ7(r7, r9)
            if (r6 == 0) goto L_0x0055
            goto L_0x00ce
        L_0x0055:
            int r6 = NCPU
            if (r5 >= r6) goto L_0x008a
            com.ping.comed.cache.OooO00o[] r6 = r11.cells
            if (r6 == r3) goto L_0x005e
            goto L_0x008a
        L_0x005e:
            if (r2 != 0) goto L_0x0062
            r2 = r4
            goto L_0x008b
        L_0x0062:
            int r4 = r11.busy
            if (r4 != 0) goto L_0x008b
            boolean r4 = r11.casBusy()
            if (r4 == 0) goto L_0x008b
            com.ping.comed.cache.OooO00o[] r2 = r11.cells     // Catch:{ all -> 0x0081 }
            if (r2 != r3) goto L_0x0083
            int r2 = r5 << 1
            com.ping.comed.cache.OooO00o[] r2 = new com.ping.comed.cache.OooO00o[r2]     // Catch:{ all -> 0x0081 }
            r4 = r1
        L_0x0075:
            if (r4 >= r5) goto L_0x007e
            r6 = r3[r4]
            r2[r4] = r6
            int r4 = r4 + 1
            goto L_0x0075
        L_0x007e:
            r11.cells = r2     // Catch:{ all -> 0x0081 }
            goto L_0x0083
        L_0x0081:
            r12 = move-exception
            goto L_0x0087
        L_0x0083:
            r11.busy = r1
            goto L_0x0002
        L_0x0087:
            r11.busy = r1
            throw r12
        L_0x008a:
            r2 = r1
        L_0x008b:
            int r3 = r0 << 13
            r0 = r0 ^ r3
            int r3 = r0 >>> 17
            r0 = r0 ^ r3
            int r3 = r0 << 5
            r0 = r0 ^ r3
            goto L_0x0004
        L_0x0096:
            int r5 = r11.busy
            if (r5 != 0) goto L_0x00c2
            com.ping.comed.cache.OooO00o[] r5 = r11.cells
            if (r5 != r3) goto L_0x00c2
            boolean r5 = r11.casBusy()
            if (r5 == 0) goto L_0x00c2
            com.ping.comed.cache.OooO00o[] r5 = r11.cells     // Catch:{ all -> 0x00b7 }
            if (r5 != r3) goto L_0x00b9
            r3 = 2
            com.ping.comed.cache.OooO00o[] r3 = new com.ping.comed.cache.OooO00o[r3]     // Catch:{ all -> 0x00b7 }
            com.ping.comed.cache.OooO00o r5 = new com.ping.comed.cache.OooO00o     // Catch:{ all -> 0x00b7 }
            r5.<init>(r12)     // Catch:{ all -> 0x00b7 }
            r6 = r0 & 1
            r3[r6] = r5
            r11.cells = r3     // Catch:{ all -> 0x00b7 }
            goto L_0x00ba
        L_0x00b7:
            r12 = move-exception
            goto L_0x00bf
        L_0x00b9:
            r4 = r1
        L_0x00ba:
            r11.busy = r1
            if (r4 == 0) goto L_0x0004
            goto L_0x00ce
        L_0x00bf:
            r11.busy = r1
            throw r12
        L_0x00c2:
            long r3 = r11.base
            long r5 = r11.fn(r3, r12)
            boolean r3 = r11.casBase(r3, r5)
            if (r3 == 0) goto L_0x0004
        L_0x00ce:
            r14.HISPj7KHQ7 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.Striped64.retryUpdate(long, oOOO0O0O.oO00OOOo.OooOoo, boolean):void");
    }
}
