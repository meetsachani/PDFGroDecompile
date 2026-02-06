package oOOO0O0O.oOo0000O;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.o00O00oO  reason: case insensitive filesystem */
public final class C9716o00O00oO implements Executor, Runnable {
    private static final int RUNNING = -1;
    private static final int STOPPED = 0;
    private static final C9714o00O00Oo atomicHelper;
    private static final Logger log;
    private Executor executor;
    private final Queue<Runnable> runQueue = new ConcurrentLinkedQueue();
    /* access modifiers changed from: private */
    public volatile int runState = 0;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.oOo0000O.o00O00o0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: oOOO0O0O.oOo0000O.o00O00o0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: oOOO0O0O.oOo0000O.o00O00o0} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<oOOO0O0O.oOo0000O.o00O00oO> r0 = oOOO0O0O.oOo0000O.C9716o00O00oO.class
            java.lang.String r1 = r0.getName()
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)
            log = r1
            oOOO0O0O.oOo0000O.o00O00o0 r1 = new oOOO0O0O.oOo0000O.o00O00o0     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = "runState"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r2)     // Catch:{ all -> 0x0018 }
            r1.<init>(r0)     // Catch:{ all -> 0x0018 }
            goto L_0x0027
        L_0x0018:
            r0 = move-exception
            java.util.logging.Logger r1 = log
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "FieldUpdaterAtomicHelper failed"
            r1.log(r2, r3, r0)
            oOOO0O0O.oOo0000O.o00O00o r1 = new oOOO0O0O.oOo0000O.o00O00o
            r1.<init>()
        L_0x0027:
            atomicHelper = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9716o00O00oO.<clinit>():void");
    }

    public C9716o00O00oO(Executor executor2) {
        C5505OooOOO0.OoooO0O(executor2, "'executor' must not be null.");
        this.executor = executor2;
    }

    public final void execute(Runnable runnable) {
        Queue<Runnable> queue = this.runQueue;
        C5505OooOOO0.OoooO0O(runnable, "'r' must not be null.");
        queue.add(runnable);
        eyd3OXAZgV(runnable);
    }

    public final void eyd3OXAZgV(Runnable runnable) {
        if (atomicHelper.HISPj7KHQ7(this)) {
            try {
                this.executor.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.runQueue.remove(runnable);
                }
                atomicHelper.Wja3o2vx62(this);
                throw th;
            }
        }
    }

    public final void run() {
        Runnable poll;
        try {
            Executor executor2 = this.executor;
            while (executor2 == this.executor && (poll = this.runQueue.poll()) != null) {
                poll.run();
            }
            atomicHelper.Wja3o2vx62(this);
            if (!this.runQueue.isEmpty()) {
                eyd3OXAZgV((Runnable) null);
            }
        } catch (RuntimeException e) {
            Logger logger = log;
            Level level = Level.SEVERE;
            logger.log(level, "Exception while executing runnable " + poll, e);
        } catch (Throwable th) {
            atomicHelper.Wja3o2vx62(this);
            throw th;
        }
    }
}
