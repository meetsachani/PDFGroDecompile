package oOOO0O0O.oO0o0ooO;

import io.reactivex.internal.util.HISPj7KHQ7;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0o0ooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8171eyd3OXAZgV extends C8166OyIbF7L6XB {
    private static final Object[] EMPTY_ARRAY = new Object[0];
    public static final C8169Wja3o2vx62[] o0000OoO = new C8169Wja3o2vx62[0];
    public static final C8169Wja3o2vx62[] o0000o0 = new C8169Wja3o2vx62[0];
    public final AtomicReference o0000OO = new AtomicReference(o0000OoO);
    public final AtomicReference o0000OO0 = new AtomicReference();
    public final Lock o0000OOO;
    public final Lock o0000OOo;
    public long o0000Oo;
    public final AtomicReference o0000Oo0 = new AtomicReference();

    public C8171eyd3OXAZgV() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.o0000OOO = reentrantReadWriteLock.readLock();
        this.o0000OOo = reentrantReadWriteLock.writeLock();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: oOOO0O0O.oO0o0ooO.Wja3o2vx62[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0076, code lost:
        if (r7 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x007c, code lost:
        if (r0.test(r7) == false) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0081, code lost:
        if (r0.o0000OoO == false) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0084, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        r7 = r0.o0000Oo0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0087, code lost:
        if (r7 != null) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0089, code lost:
        r0.o0000OOo = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008b, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x008d, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x008f, code lost:
        r0.o0000Oo0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0092, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0093, code lost:
        r7.Wja3o2vx62(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0098, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        return;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.oO0OOO0.C7781OooO r7) {
        /*
            r6 = this;
            oOOO0O0O.oO0o0ooO.Wja3o2vx62 r0 = new oOOO0O0O.oO0o0ooO.Wja3o2vx62
            r0.<init>(r7, r6)
            r7.onSubscribe(r0)
        L_0x0008:
            java.util.concurrent.atomic.AtomicReference r1 = r6.o0000OO
            java.lang.Object r2 = r1.get()
            oOOO0O0O.oO0o0ooO.Wja3o2vx62[] r2 = (oOOO0O0O.oO0o0ooO.C8169Wja3o2vx62[]) r2
            oOOO0O0O.oO0o0ooO.Wja3o2vx62[] r3 = o0000o0
            if (r2 != r3) goto L_0x002a
            java.util.concurrent.atomic.AtomicReference r0 = r6.o0000Oo0
            java.lang.Object r0 = r0.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Throwable r1 = io.reactivex.internal.util.HISPj7KHQ7.HISPj7KHQ7
            if (r0 != r1) goto L_0x0025
            r7.onComplete()
            goto L_0x0099
        L_0x0025:
            r7.onError(r0)
            goto L_0x0099
        L_0x002a:
            int r3 = r2.length
            int r4 = r3 + 1
            oOOO0O0O.oO0o0ooO.Wja3o2vx62[] r4 = new oOOO0O0O.oO0o0ooO.C8169Wja3o2vx62[r4]
            r5 = 0
            java.lang.System.arraycopy(r2, r5, r4, r5, r3)
            r4[r3] = r0
        L_0x0035:
            boolean r3 = r1.compareAndSet(r2, r4)
            if (r3 == 0) goto L_0x009c
            boolean r7 = r0.o0000OoO
            if (r7 == 0) goto L_0x0043
            r6.Wja3o2vx62(r0)
            goto L_0x0099
        L_0x0043:
            boolean r7 = r0.o0000OoO
            if (r7 == 0) goto L_0x0048
            goto L_0x0099
        L_0x0048:
            monitor-enter(r0)
            boolean r7 = r0.o0000OoO     // Catch:{ all -> 0x004f }
            if (r7 == 0) goto L_0x0051
            monitor-exit(r0)     // Catch:{ all -> 0x004f }
            goto L_0x0099
        L_0x004f:
            r7 = move-exception
            goto L_0x009a
        L_0x0051:
            boolean r7 = r0.o0000OOO     // Catch:{ all -> 0x004f }
            if (r7 == 0) goto L_0x0057
            monitor-exit(r0)     // Catch:{ all -> 0x004f }
            goto L_0x0099
        L_0x0057:
            oOOO0O0O.oO0o0ooO.eyd3OXAZgV r7 = r0.o0000OO     // Catch:{ all -> 0x004f }
            java.util.concurrent.locks.Lock r1 = r7.o0000OOO     // Catch:{ all -> 0x004f }
            r1.lock()     // Catch:{ all -> 0x004f }
            long r2 = r7.o0000Oo     // Catch:{ all -> 0x004f }
            r0.o0000o0 = r2     // Catch:{ all -> 0x004f }
            java.util.concurrent.atomic.AtomicReference r7 = r7.o0000OO0     // Catch:{ all -> 0x004f }
            java.lang.Object r7 = r7.get()     // Catch:{ all -> 0x004f }
            r1.unlock()     // Catch:{ all -> 0x004f }
            r1 = 1
            if (r7 == 0) goto L_0x0070
            r2 = r1
            goto L_0x0071
        L_0x0070:
            r2 = r5
        L_0x0071:
            r0.o0000OOo = r2     // Catch:{ all -> 0x004f }
            r0.o0000OOO = r1     // Catch:{ all -> 0x004f }
            monitor-exit(r0)     // Catch:{ all -> 0x004f }
            if (r7 == 0) goto L_0x0099
            boolean r7 = r0.test(r7)
            if (r7 == 0) goto L_0x007f
            goto L_0x0099
        L_0x007f:
            boolean r7 = r0.o0000OoO
            if (r7 == 0) goto L_0x0084
            goto L_0x0099
        L_0x0084:
            monitor-enter(r0)
            oOOO0O0O.oO0OooO.Wja3o2vx62 r7 = r0.o0000Oo0     // Catch:{ all -> 0x008d }
            if (r7 != 0) goto L_0x008f
            r0.o0000OOo = r5     // Catch:{ all -> 0x008d }
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            goto L_0x0099
        L_0x008d:
            r7 = move-exception
            goto L_0x0097
        L_0x008f:
            r1 = 0
            r0.o0000Oo0 = r1     // Catch:{ all -> 0x008d }
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            r7.Wja3o2vx62(r0)
            goto L_0x007f
        L_0x0097:
            monitor-exit(r0)     // Catch:{ all -> 0x008d }
            throw r7
        L_0x0099:
            return
        L_0x009a:
            monitor-exit(r0)     // Catch:{ all -> 0x004f }
            throw r7
        L_0x009c:
            java.lang.Object r3 = r1.get()
            if (r3 == r2) goto L_0x0035
            goto L_0x0008
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0o0ooO.C8171eyd3OXAZgV.HISPj7KHQ7(oOOO0O0O.oO0OOO0.OooO):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: oOOO0O0O.oO0o0ooO.Wja3o2vx62[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: oOOO0O0O.oO0o0ooO.Wja3o2vx62} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.oO0o0ooO.C8169Wja3o2vx62 r8) {
        /*
            r7 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference r0 = r7.o0000OO
            java.lang.Object r1 = r0.get()
            oOOO0O0O.oO0o0ooO.Wja3o2vx62[] r1 = (oOOO0O0O.oO0o0ooO.C8169Wja3o2vx62[]) r1
            int r2 = r1.length
            if (r2 != 0) goto L_0x000c
            return
        L_0x000c:
            r3 = 0
            r4 = r3
        L_0x000e:
            if (r4 >= r2) goto L_0x0018
            r5 = r1[r4]
            if (r5 != r8) goto L_0x0015
            goto L_0x0019
        L_0x0015:
            int r4 = r4 + 1
            goto L_0x000e
        L_0x0018:
            r4 = -1
        L_0x0019:
            if (r4 >= 0) goto L_0x001c
            return
        L_0x001c:
            r5 = 1
            if (r2 != r5) goto L_0x0022
            oOOO0O0O.oO0o0ooO.Wja3o2vx62[] r2 = o0000OoO
            goto L_0x0031
        L_0x0022:
            int r6 = r2 + -1
            oOOO0O0O.oO0o0ooO.Wja3o2vx62[] r6 = new oOOO0O0O.oO0o0ooO.C8169Wja3o2vx62[r6]
            java.lang.System.arraycopy(r1, r3, r6, r3, r4)
            int r3 = r4 + 1
            int r2 = r2 - r4
            int r2 = r2 - r5
            java.lang.System.arraycopy(r1, r3, r6, r4, r2)
            r2 = r6
        L_0x0031:
            boolean r3 = r0.compareAndSet(r1, r2)
            if (r3 == 0) goto L_0x0038
            return
        L_0x0038:
            java.lang.Object r3 = r0.get()
            if (r3 == r1) goto L_0x0031
            goto L_0x0000
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0o0ooO.C8171eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.oO0o0ooO.Wja3o2vx62):void");
    }

    public final void onComplete() {
        AtomicReference atomicReference = this.o0000Oo0;
        Throwable th = HISPj7KHQ7.HISPj7KHQ7;
        while (!atomicReference.compareAndSet((Object) null, th)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        Object complete = NotificationLite.complete();
        AtomicReference atomicReference2 = this.o0000OO;
        C8169Wja3o2vx62[] wja3o2vx62Arr = o0000o0;
        C8169Wja3o2vx62[] wja3o2vx62Arr2 = (C8169Wja3o2vx62[]) atomicReference2.getAndSet(wja3o2vx62Arr);
        if (wja3o2vx62Arr2 != wja3o2vx62Arr) {
            Lock lock = this.o0000OOo;
            lock.lock();
            this.o0000Oo++;
            this.o0000OO0.lazySet(complete);
            lock.unlock();
        }
        for (C8169Wja3o2vx62 HISPj7KHQ7 : wja3o2vx62Arr2) {
            HISPj7KHQ7.HISPj7KHQ7(complete, this.o0000Oo);
        }
    }

    public final void onError(Throwable th) {
        C7880Wja3o2vx62.Wja3o2vx62(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference = this.o0000Oo0;
        while (!atomicReference.compareAndSet((Object) null, th)) {
            if (atomicReference.get() != null) {
                DxDJysLV5r.OooOOo(th);
                return;
            }
        }
        Object error = NotificationLite.error(th);
        AtomicReference atomicReference2 = this.o0000OO;
        C8169Wja3o2vx62[] wja3o2vx62Arr = o0000o0;
        C8169Wja3o2vx62[] wja3o2vx62Arr2 = (C8169Wja3o2vx62[]) atomicReference2.getAndSet(wja3o2vx62Arr);
        if (wja3o2vx62Arr2 != wja3o2vx62Arr) {
            Lock lock = this.o0000OOo;
            lock.lock();
            this.o0000Oo++;
            this.o0000OO0.lazySet(error);
            lock.unlock();
        }
        for (C8169Wja3o2vx62 HISPj7KHQ7 : wja3o2vx62Arr2) {
            HISPj7KHQ7.HISPj7KHQ7(error, this.o0000Oo);
        }
    }

    public final void onNext(Object obj) {
        C7880Wja3o2vx62.Wja3o2vx62(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.o0000Oo0.get() == null) {
            Object next = NotificationLite.next(obj);
            Lock lock = this.o0000OOo;
            lock.lock();
            this.o0000Oo++;
            this.o0000OO0.lazySet(next);
            lock.unlock();
            for (C8169Wja3o2vx62 HISPj7KHQ7 : (C8169Wja3o2vx62[]) this.o0000OO.get()) {
                HISPj7KHQ7.HISPj7KHQ7(next, this.o0000Oo);
            }
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (this.o0000Oo0.get() != null) {
            wja3o2vx62.dispose();
        }
    }
}
