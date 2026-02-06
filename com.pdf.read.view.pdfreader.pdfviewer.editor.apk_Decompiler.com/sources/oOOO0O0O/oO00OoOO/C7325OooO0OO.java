package oOOO0O0O.oO00OOoo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO00OOoo.OooO0OO  reason: case insensitive filesystem */
public final class C7325OooO0OO implements ExecutorService {
    private final Lock lock;
    private int runningTasks = 0;
    private boolean shutdown = false;
    private final Condition termination;

    public C7325OooO0OO() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.termination = reentrantLock.newCondition();
    }

    public final void HISPj7KHQ7() {
        this.lock.lock();
        try {
            this.runningTasks--;
            if (isTerminated()) {
                this.termination.signalAll();
            }
        } finally {
            this.lock.unlock();
        }
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        boolean z;
        long nanos = timeUnit.toNanos(j);
        this.lock.lock();
        while (true) {
            try {
                if (isTerminated()) {
                    z = true;
                    break;
                } else if (nanos <= 0) {
                    z = false;
                    break;
                } else {
                    nanos = this.termination.awaitNanos(nanos);
                }
            } finally {
                this.lock.unlock();
            }
        }
        return z;
    }

    public final void execute(Runnable runnable) {
        this.lock.lock();
        try {
            if (!isShutdown()) {
                this.runningTasks++;
                try {
                    runnable.run();
                } finally {
                    HISPj7KHQ7();
                }
            } else {
                throw new RejectedExecutionException("Executor already shutdown");
            }
        } finally {
            this.lock.unlock();
        }
    }

    public final List invokeAll(Collection collection) {
        if (collection != null) {
            ArrayList arrayList = new ArrayList(collection.size());
            try {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    C7324OooO0O0 oooO0O0 = new C7324OooO0O0((Callable) it2.next());
                    arrayList.add(oooO0O0);
                    execute(oooO0O0);
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Future future = (Future) it3.next();
                    if (!future.isDone()) {
                        try {
                            future.get();
                        } catch (CancellationException | ExecutionException unused) {
                        }
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    ((Future) it4.next()).cancel(true);
                }
                throw th;
            }
        } else {
            throw new NullPointerException();
        }
    }

    public final Object invokeAny(Collection collection) {
        try {
            return eyd3OXAZgV.OooOO0O(this, collection, false, 0);
        } catch (TimeoutException unused) {
            throw new AssertionError();
        }
    }

    public final boolean isShutdown() {
        this.lock.lock();
        try {
            return this.shutdown;
        } finally {
            this.lock.unlock();
        }
    }

    public final boolean isTerminated() {
        this.lock.lock();
        try {
            return this.shutdown && this.runningTasks == 0;
        } finally {
            this.lock.unlock();
        }
    }

    public final void shutdown() {
        this.lock.lock();
        try {
            this.shutdown = true;
        } finally {
            this.lock.unlock();
        }
    }

    public final List shutdownNow() {
        shutdown();
        return Collections.emptyList();
    }

    public final Future submit(Runnable runnable) {
        C7324OooO0O0 oooO0O0 = new C7324OooO0O0(runnable, (Object) null);
        execute(oooO0O0);
        return oooO0O0;
    }

    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return eyd3OXAZgV.OooOO0O(this, collection, true, timeUnit.toNanos(j));
    }

    public final Future submit(Runnable runnable, Object obj) {
        C7324OooO0O0 oooO0O0 = new C7324OooO0O0(runnable, obj);
        execute(oooO0O0);
        return oooO0O0;
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00b3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List invokeAll(java.util.Collection r9, long r10, java.util.concurrent.TimeUnit r12) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x00d2
            if (r12 == 0) goto L_0x00d2
            long r10 = r12.toNanos(r10)
            java.util.ArrayList r12 = new java.util.ArrayList
            int r0 = r9.size()
            r12.<init>(r0)
            r0 = 1
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x002b }
        L_0x0016:
            boolean r1 = r9.hasNext()     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x002e
            java.lang.Object r1 = r9.next()     // Catch:{ all -> 0x002b }
            java.util.concurrent.Callable r1 = (java.util.concurrent.Callable) r1     // Catch:{ all -> 0x002b }
            oOOO0O0O.oO00OOoo.OooO0O0 r2 = new oOOO0O0O.oO00OOoo.OooO0O0     // Catch:{ all -> 0x002b }
            r2.<init>(r1)     // Catch:{ all -> 0x002b }
            r12.add(r2)     // Catch:{ all -> 0x002b }
            goto L_0x0016
        L_0x002b:
            r9 = move-exception
            goto L_0x00bd
        L_0x002e:
            long r1 = java.lang.System.nanoTime()     // Catch:{ all -> 0x002b }
            java.util.Iterator r9 = r12.iterator()     // Catch:{ all -> 0x002b }
        L_0x0036:
            boolean r3 = r9.hasNext()     // Catch:{ all -> 0x002b }
            r4 = 0
            if (r3 == 0) goto L_0x0069
            java.lang.Object r3 = r9.next()     // Catch:{ all -> 0x002b }
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch:{ all -> 0x002b }
            r8.execute(r3)     // Catch:{ all -> 0x002b }
            long r6 = java.lang.System.nanoTime()     // Catch:{ all -> 0x002b }
            long r1 = r6 - r1
            long r10 = r10 - r1
            int r1 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r1 > 0) goto L_0x0067
            java.util.Iterator r9 = r12.iterator()
        L_0x0056:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x0066
            java.lang.Object r10 = r9.next()
            java.util.concurrent.Future r10 = (java.util.concurrent.Future) r10
            r10.cancel(r0)
            goto L_0x0056
        L_0x0066:
            return r12
        L_0x0067:
            r1 = r6
            goto L_0x0036
        L_0x0069:
            java.util.Iterator r9 = r12.iterator()     // Catch:{ all -> 0x002b }
        L_0x006d:
            boolean r3 = r9.hasNext()     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x00bc
            java.lang.Object r3 = r9.next()     // Catch:{ all -> 0x002b }
            java.util.concurrent.Future r3 = (java.util.concurrent.Future) r3     // Catch:{ all -> 0x002b }
            boolean r6 = r3.isDone()     // Catch:{ all -> 0x002b }
            if (r6 != 0) goto L_0x006d
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x0098
            java.util.Iterator r9 = r12.iterator()
        L_0x0087:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x0097
            java.lang.Object r10 = r9.next()
            java.util.concurrent.Future r10 = (java.util.concurrent.Future) r10
            r10.cancel(r0)
            goto L_0x0087
        L_0x0097:
            return r12
        L_0x0098:
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ CancellationException | ExecutionException -> 0x00b3, TimeoutException -> 0x009e }
            r3.get(r10, r6)     // Catch:{ CancellationException | ExecutionException -> 0x00b3, TimeoutException -> 0x009e }
            goto L_0x00b3
        L_0x009e:
            java.util.Iterator r9 = r12.iterator()
        L_0x00a2:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x00b2
            java.lang.Object r10 = r9.next()
            java.util.concurrent.Future r10 = (java.util.concurrent.Future) r10
            r10.cancel(r0)
            goto L_0x00a2
        L_0x00b2:
            return r12
        L_0x00b3:
            long r6 = java.lang.System.nanoTime()     // Catch:{ all -> 0x002b }
            long r1 = r6 - r1
            long r10 = r10 - r1
            r1 = r6
            goto L_0x006d
        L_0x00bc:
            return r12
        L_0x00bd:
            java.util.Iterator r10 = r12.iterator()
        L_0x00c1:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x00d1
            java.lang.Object r11 = r10.next()
            java.util.concurrent.Future r11 = (java.util.concurrent.Future) r11
            r11.cancel(r0)
            goto L_0x00c1
        L_0x00d1:
            throw r9
        L_0x00d2:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            r9.<init>()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OOoo.C7325OooO0OO.invokeAll(java.util.Collection, long, java.util.concurrent.TimeUnit):java.util.List");
    }

    public final Future submit(Callable callable) {
        C7324OooO0O0 oooO0O0 = new C7324OooO0O0(callable);
        execute(oooO0O0);
        return oooO0O0;
    }
}
