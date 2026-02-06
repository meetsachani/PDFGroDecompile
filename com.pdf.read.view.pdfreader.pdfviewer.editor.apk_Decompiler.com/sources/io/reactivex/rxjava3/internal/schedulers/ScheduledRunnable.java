package io.reactivex.rxjava3.internal.schedulers;

import com.ironsource.d9;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9998eyd3OXAZgV;

public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, C9997Wja3o2vx62 {
    static final Object ASYNC_DISPOSED = new Object();
    static final Object DONE = new Object();
    static final int FUTURE_INDEX = 1;
    static final Object PARENT_DISPOSED = new Object();
    static final int PARENT_INDEX = 0;
    static final Object SYNC_DISPOSED = new Object();
    static final int THREAD_INDEX = 2;
    private static final long serialVersionUID = -6120223772001106981L;
    final Runnable actual;

    public ScheduledRunnable(Runnable runnable, C9998eyd3OXAZgV eyd3oxazgv) {
        super(3);
        this.actual = runnable;
        lazySet(0, eyd3oxazgv);
    }

    public Object call() {
        run();
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void dispose() {
        /*
            r7 = this;
        L_0x0000:
            r0 = 1
            java.lang.Object r1 = r7.get(r0)
            java.lang.Object r2 = DONE
            r3 = 0
            if (r1 == r2) goto L_0x0031
            java.lang.Object r2 = SYNC_DISPOSED
            if (r1 == r2) goto L_0x0031
            java.lang.Object r4 = ASYNC_DISPOSED
            if (r1 != r4) goto L_0x0013
            goto L_0x0031
        L_0x0013:
            r5 = 2
            java.lang.Object r5 = r7.get(r5)
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            if (r5 == r6) goto L_0x0020
            r5 = r0
            goto L_0x0021
        L_0x0020:
            r5 = r3
        L_0x0021:
            if (r5 == 0) goto L_0x0024
            r2 = r4
        L_0x0024:
            boolean r0 = r7.compareAndSet(r0, r1, r2)
            if (r0 == 0) goto L_0x0000
            if (r1 == 0) goto L_0x0031
            java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1
            r1.cancel(r5)
        L_0x0031:
            java.lang.Object r0 = r7.get(r3)
            java.lang.Object r1 = DONE
            if (r0 == r1) goto L_0x004d
            java.lang.Object r1 = PARENT_DISPOSED
            if (r0 == r1) goto L_0x004d
            if (r0 != 0) goto L_0x0040
            goto L_0x004d
        L_0x0040:
            boolean r1 = r7.compareAndSet(r3, r0, r1)
            if (r1 == 0) goto L_0x0031
            oOOO0O0O.ooOOoOoo.eyd3OXAZgV r0 = (oOOO0O0O.ooOOoOoo.C9998eyd3OXAZgV) r0
            oOOO0O0O.ooOOoOoo.HISPj7KHQ7 r0 = (oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7) r0
            r0.Wja3o2vx62(r7)
        L_0x004d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.schedulers.ScheduledRunnable.dispose():void");
    }

    public boolean isDisposed() {
        Object obj = get(0);
        return obj == PARENT_DISPOSED || obj == DONE;
    }

    public void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.actual.run();
            Object obj3 = get(0);
            if (!(obj3 == PARENT_DISPOSED || !compareAndSet(0, obj3, DONE) || obj3 == null)) {
                ((C9996HISPj7KHQ7) ((C9998eyd3OXAZgV) obj3)).Wja3o2vx62(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == SYNC_DISPOSED || obj2 == ASYNC_DISPOSED || compareAndSet(1, obj2, DONE)) {
                    lazySet(2, (Object) null);
                }
                obj2 = get(1);
                break;
            } while (compareAndSet(1, obj2, DONE));
            lazySet(2, (Object) null);
        } catch (Throwable th) {
            Object obj4 = get(0);
            if (!(obj4 == PARENT_DISPOSED || !compareAndSet(0, obj4, DONE) || obj4 == null)) {
                ((C9996HISPj7KHQ7) ((C9998eyd3OXAZgV) obj4)).Wja3o2vx62(this);
            }
            do {
                obj = get(1);
                if (obj == SYNC_DISPOSED || obj == ASYNC_DISPOSED || compareAndSet(1, obj, DONE)) {
                    lazySet(2, (Object) null);
                }
                obj = get(1);
                break;
            } while (compareAndSet(1, obj, DONE));
            lazySet(2, (Object) null);
            throw th;
        }
    }

    public void setFuture(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj != DONE) {
                if (obj == SYNC_DISPOSED) {
                    future.cancel(false);
                    return;
                } else if (obj == ASYNC_DISPOSED) {
                    future.cancel(true);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    public String toString() {
        String str;
        Object obj = get(1);
        if (obj == DONE) {
            str = "Finished";
        } else if (obj == SYNC_DISPOSED) {
            str = "Disposed(Sync)";
        } else if (obj == ASYNC_DISPOSED) {
            str = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            str = obj2 == null ? "Waiting" : C0810OooO0o.OooO0O0(obj2, "Running on ");
        }
        return OooOOO0.OooO00o("ScheduledRunnable[", str, d9.i.e);
    }
}
