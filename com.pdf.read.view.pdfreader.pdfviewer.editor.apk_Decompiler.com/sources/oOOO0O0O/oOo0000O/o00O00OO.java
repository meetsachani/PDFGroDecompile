package oOOO0O0O.oOo0000O;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class o00O00OO implements Executor {
    private static final Logger log = Logger.getLogger(o00O00OO.class.getName());
    private boolean executing;
    private ArrayDeque<Runnable> taskQueue;

    public final void HISPj7KHQ7() {
        while (true) {
            Runnable poll = this.taskQueue.poll();
            if (poll != null) {
                try {
                    poll.run();
                } catch (Throwable th) {
                    Logger logger = log;
                    Level level = Level.SEVERE;
                    logger.log(level, "Exception while executing runnable " + poll, th);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0032, code lost:
        if (r6.taskQueue == null) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0014, code lost:
        if (r6.taskQueue != null) goto L_0x0016;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        HISPj7KHQ7();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        r6.executing = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void execute(java.lang.Runnable r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Exception while executing runnable "
            java.lang.String r1 = "'task' must not be null."
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r7, r1)
            boolean r1 = r6.executing
            if (r1 != 0) goto L_0x0040
            r1 = 1
            r6.executing = r1
            r1 = 0
            r7.run()     // Catch:{ all -> 0x001c }
            java.util.ArrayDeque<java.lang.Runnable> r7 = r6.taskQueue
            if (r7 == 0) goto L_0x0019
        L_0x0016:
            r6.HISPj7KHQ7()
        L_0x0019:
            r6.executing = r1
            goto L_0x0051
        L_0x001c:
            r2 = move-exception
            java.util.logging.Logger r3 = log     // Catch:{ all -> 0x0035 }
            java.util.logging.Level r4 = java.util.logging.Level.SEVERE     // Catch:{ all -> 0x0035 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0035 }
            r5.<init>(r0)     // Catch:{ all -> 0x0035 }
            r5.append(r7)     // Catch:{ all -> 0x0035 }
            java.lang.String r7 = r5.toString()     // Catch:{ all -> 0x0035 }
            r3.log(r4, r7, r2)     // Catch:{ all -> 0x0035 }
            java.util.ArrayDeque<java.lang.Runnable> r7 = r6.taskQueue
            if (r7 == 0) goto L_0x0019
            goto L_0x0016
        L_0x0035:
            r7 = move-exception
            java.util.ArrayDeque<java.lang.Runnable> r0 = r6.taskQueue
            if (r0 == 0) goto L_0x003d
            r6.HISPj7KHQ7()
        L_0x003d:
            r6.executing = r1
            throw r7
        L_0x0040:
            java.util.ArrayDeque<java.lang.Runnable> r0 = r6.taskQueue
            if (r0 != 0) goto L_0x004c
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 4
            r0.<init>(r1)
            r6.taskQueue = r0
        L_0x004c:
            java.util.ArrayDeque<java.lang.Runnable> r0 = r6.taskQueue
            r0.add(r7)
        L_0x0051:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.o00O00OO.execute(java.lang.Runnable):void");
    }
}
