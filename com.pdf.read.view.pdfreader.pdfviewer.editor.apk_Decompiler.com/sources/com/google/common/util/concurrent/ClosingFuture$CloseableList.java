package com.google.common.util.concurrent;

import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0Ooooo0.C5525OooO0oO;
import oOOO0O0O.o0Ooooo0.C5526OooO0oo;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.o0Ooooo0.OooO;
import oOOO0O0O.o0Ooooo0.OooOo;
import oOOO0O0O.o0Ooooo0.OooOo00;

final class ClosingFuture$CloseableList extends IdentityHashMap<Closeable, Executor> implements Closeable {
    private volatile boolean closed;
    /* access modifiers changed from: private */
    public final BsUTWEAMAI closer;
    private volatile CountDownLatch whenClosed;

    private ClosingFuture$CloseableList() {
        this.closer = new BsUTWEAMAI(this);
    }

    public void add(Closeable closeable, Executor executor) {
        executor.getClass();
        if (closeable != null) {
            synchronized (this) {
                try {
                    if (!this.closed) {
                        put(closeable, executor);
                    } else {
                        R7N8DF4OVS.Wja3o2vx62(closeable, executor);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        }
    }

    public <V, U> OooOo00 applyAsyncClosingFunction(C5526OooO0oo oooO0oo, V v) throws Exception {
        ClosingFuture$CloseableList closingFuture$CloseableList = new ClosingFuture$CloseableList();
        try {
            oooO0oo.apply();
            int i = R7N8DF4OVS.HISPj7KHQ7;
            throw null;
        } catch (Throwable th) {
            add(closingFuture$CloseableList, DirectExecutor.INSTANCE);
            throw th;
        }
    }

    public <V, U> C5537OooOoOO applyClosingFunction(OooO oooO, V v) throws Exception {
        ClosingFuture$CloseableList closingFuture$CloseableList = new ClosingFuture$CloseableList();
        try {
            Object apply = oooO.apply();
            return apply == null ? OooOo.o0000OO0 : new OooOo(apply);
        } finally {
            add(closingFuture$CloseableList, DirectExecutor.INSTANCE);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0012, code lost:
        r0 = entrySet().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001e, code lost:
        if (r0.hasNext() == false) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0020, code lost:
        r1 = (java.util.Map.Entry) r0.next();
        com.google.common.util.concurrent.R7N8DF4OVS.Wja3o2vx62((java.io.Closeable) r1.getKey(), (java.util.concurrent.Executor) r1.getValue());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0036, code lost:
        clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003b, code lost:
        if (r3.whenClosed == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003d, code lost:
        r3.whenClosed.countDown();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void close() {
        /*
            r3 = this;
            boolean r0 = r3.closed
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r3)
            boolean r0 = r3.closed     // Catch:{ all -> 0x000c }
            if (r0 == 0) goto L_0x000e
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            return
        L_0x000c:
            r0 = move-exception
            goto L_0x0043
        L_0x000e:
            r0 = 1
            r3.closed = r0     // Catch:{ all -> 0x000c }
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x001a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0036
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.io.Closeable r2 = (java.io.Closeable) r2
            java.lang.Object r1 = r1.getValue()
            java.util.concurrent.Executor r1 = (java.util.concurrent.Executor) r1
            com.google.common.util.concurrent.R7N8DF4OVS.Wja3o2vx62(r2, r1)
            goto L_0x001a
        L_0x0036:
            r3.clear()
            java.util.concurrent.CountDownLatch r0 = r3.whenClosed
            if (r0 == 0) goto L_0x0042
            java.util.concurrent.CountDownLatch r0 = r3.whenClosed
            r0.countDown()
        L_0x0042:
            return
        L_0x0043:
            monitor-exit(r3)     // Catch:{ all -> 0x000c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.ClosingFuture$CloseableList.close():void");
    }

    public CountDownLatch whenClosedCountDown() {
        boolean z = false;
        if (this.closed) {
            return new CountDownLatch(0);
        }
        synchronized (this) {
            try {
                if (this.closed) {
                    CountDownLatch countDownLatch = new CountDownLatch(0);
                    return countDownLatch;
                }
                if (this.whenClosed == null) {
                    z = true;
                }
                C5505OooOOO0.OoooOo0(z);
                CountDownLatch countDownLatch2 = new CountDownLatch(1);
                this.whenClosed = countDownLatch2;
                return countDownLatch2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ ClosingFuture$CloseableList(C5525OooO0oO oooO0oO) {
        this();
    }
}
