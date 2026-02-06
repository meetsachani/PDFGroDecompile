package oOOO0O0O.o0Ooooo0;

import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooooo0.OooOOOo  reason: case insensitive filesystem */
public final class C5528OooOOOo {
    private static final C5535OooOoO log = new C5535OooOoO(C5528OooOOOo.class);
    private boolean executed;
    private OooOOOO runnables;

    public static void eyd3OXAZgV(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger HISPj7KHQ7 = log.HISPj7KHQ7();
            Level level = Level.SEVERE;
            HISPj7KHQ7.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e);
        }
    }

    public final void HISPj7KHQ7(Runnable runnable, Executor executor) {
        C5505OooOOO0.OoooO0O(runnable, "Runnable was null.");
        C5505OooOOO0.OoooO0O(executor, "Executor was null.");
        synchronized (this) {
            try {
                if (!this.executed) {
                    this.runnables = new OooOOOO(runnable, executor, this.runnables);
                } else {
                    eyd3OXAZgV(runnable, executor);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0012, code lost:
        if (r0 == null) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0014, code lost:
        r2 = r0.eyd3OXAZgV;
        r0.eyd3OXAZgV = r1;
        r1 = r0;
        r0 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r1 == null) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        eyd3OXAZgV(r1.HISPj7KHQ7, r1.Wja3o2vx62);
        r1 = r1.eyd3OXAZgV;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0027, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.executed     // Catch:{ all -> 0x0007 }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r0 = move-exception
            goto L_0x0028
        L_0x0009:
            r0 = 1
            r3.executed = r0     // Catch:{ all -> 0x0007 }
            oOOO0O0O.o0Ooooo0.OooOOOO r0 = r3.runnables     // Catch:{ all -> 0x0007 }
            r1 = 0
            r3.runnables = r1     // Catch:{ all -> 0x0007 }
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
        L_0x0012:
            if (r0 == 0) goto L_0x001b
            oOOO0O0O.o0Ooooo0.OooOOOO r2 = r0.eyd3OXAZgV
            r0.eyd3OXAZgV = r1
            r1 = r0
            r0 = r2
            goto L_0x0012
        L_0x001b:
            if (r1 == 0) goto L_0x0027
            java.lang.Runnable r0 = r1.HISPj7KHQ7
            java.util.concurrent.Executor r2 = r1.Wja3o2vx62
            eyd3OXAZgV(r0, r2)
            oOOO0O0O.o0Ooooo0.OooOOOO r1 = r1.eyd3OXAZgV
            goto L_0x001b
        L_0x0027:
            return
        L_0x0028:
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Ooooo0.C5528OooOOOo.Wja3o2vx62():void");
    }
}
