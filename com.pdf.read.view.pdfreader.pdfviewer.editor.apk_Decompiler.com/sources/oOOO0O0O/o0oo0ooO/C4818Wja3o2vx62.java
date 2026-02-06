package oOOO0O0O.o0oO0Ooo;

/* renamed from: oOOO0O0O.o0oO0Ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4818Wja3o2vx62 extends Thread {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4818Wja3o2vx62(Runnable runnable) {
        super(runnable);
        this.o0000OO0 = 0;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:4|5|6|7|(5:9|10|11|25|12)(5:14|15|16|17|(2:19|29)(1:28))|24) */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0034, code lost:
        r0.unlock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0037, code lost:
        throw r1;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x0009 */
    /* JADX WARNING: Removed duplicated region for block: B:4:0x0009 A[LOOP:0: B:4:0x0009->B:24:0x0009, LOOP_START, SYNTHETIC, Splitter:B:4:0x0009] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r3 = this;
            int r0 = r3.o0000OO0
            switch(r0) {
                case 0: goto L_0x0038;
                case 3: goto L_0x0009;
                default: goto L_0x0005;
            }
        L_0x0005:
            super.run()
            return
        L_0x0009:
            oOOO0O0O.oO0oooOO.eyd3OXAZgV r0 = oOOO0O0O.oO0oooOO.C8804R7N8DF4OVS.Companion     // Catch:{ InterruptedException -> 0x0009 }
            r0.getClass()     // Catch:{ InterruptedException -> 0x0009 }
            java.util.concurrent.locks.ReentrantLock r0 = oOOO0O0O.oO0oooOO.C8804R7N8DF4OVS.lock     // Catch:{ InterruptedException -> 0x0009 }
            r0.lock()     // Catch:{ InterruptedException -> 0x0009 }
            oOOO0O0O.oO0oooOO.R7N8DF4OVS r1 = oOOO0O0O.oO0oooOO.C8808eyd3OXAZgV.HISPj7KHQ7()     // Catch:{ all -> 0x0027 }
            oOOO0O0O.oO0oooOO.R7N8DF4OVS r2 = oOOO0O0O.oO0oooOO.C8804R7N8DF4OVS.head     // Catch:{ all -> 0x0027 }
            if (r1 != r2) goto L_0x0029
            r1 = 0
            oOOO0O0O.oO0oooOO.C8804R7N8DF4OVS.head = r1     // Catch:{ all -> 0x0027 }
            r0.unlock()     // Catch:{ InterruptedException -> 0x0009 }
            return
        L_0x0027:
            r1 = move-exception
            goto L_0x0034
        L_0x0029:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0027 }
            r0.unlock()     // Catch:{ InterruptedException -> 0x0009 }
            if (r1 == 0) goto L_0x0009
            r1.timedOut()     // Catch:{ InterruptedException -> 0x0009 }
            goto L_0x0009
        L_0x0034:
            r0.unlock()     // Catch:{ InterruptedException -> 0x0009 }
            throw r1     // Catch:{ InterruptedException -> 0x0009 }
        L_0x0038:
            r0 = 9
            android.os.Process.setThreadPriority(r0)
            super.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oO0Ooo.C4818Wja3o2vx62.run():void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4818Wja3o2vx62(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.o0000OO0 = i;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4818Wja3o2vx62(String str) {
        super(str);
        this.o0000OO0 = 3;
    }
}
