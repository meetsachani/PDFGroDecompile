package oOOO0O0O.oO0Ooo0;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Ooo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7987BsUTWEAMAI implements Callable, Wja3o2vx62 {
    public static final FutureTask o0000Oo = new FutureTask(C7880Wja3o2vx62.Wja3o2vx62, (Object) null);
    public final AtomicReference o0000OO = new AtomicReference();
    public final Runnable o0000OO0;
    public final AtomicReference o0000OOO = new AtomicReference();
    public final ExecutorService o0000OOo;
    public Thread o0000Oo0;

    public C7987BsUTWEAMAI(Runnable runnable, ExecutorService executorService) {
        this.o0000OO0 = runnable;
        this.o0000OOo = executorService;
    }

    public final void HISPj7KHQ7(Future future) {
        while (true) {
            AtomicReference atomicReference = this.o0000OOO;
            Future future2 = (Future) atomicReference.get();
            if (future2 == o0000Oo) {
                future.cancel(this.o0000Oo0 != Thread.currentThread());
                return;
            }
            while (true) {
                if (!atomicReference.compareAndSet(future2, future)) {
                    if (atomicReference.get() != future2) {
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final Object call() {
        this.o0000Oo0 = Thread.currentThread();
        try {
            this.o0000OO0.run();
            Future submit = this.o0000OOo.submit(this);
            loop0:
            while (true) {
                AtomicReference atomicReference = this.o0000OO;
                Future future = (Future) atomicReference.get();
                if (future == o0000Oo) {
                    submit.cancel(this.o0000Oo0 != Thread.currentThread());
                } else {
                    while (true) {
                        if (atomicReference.compareAndSet(future, submit)) {
                            break loop0;
                        } else if (atomicReference.get() != future) {
                        }
                    }
                }
            }
            this.o0000Oo0 = null;
        } catch (Throwable th) {
            this.o0000Oo0 = null;
            DxDJysLV5r.OooOOo(th);
        }
        return null;
    }

    public final void dispose() {
        AtomicReference atomicReference = this.o0000OOO;
        FutureTask futureTask = o0000Oo;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        boolean z = false;
        if (!(future == null || future == futureTask)) {
            future.cancel(this.o0000Oo0 != Thread.currentThread());
        }
        Future future2 = (Future) this.o0000OO.getAndSet(futureTask);
        if (future2 != null && future2 != futureTask) {
            if (this.o0000Oo0 != Thread.currentThread()) {
                z = true;
            }
            future2.cancel(z);
        }
    }

    public final boolean isDisposed() {
        return this.o0000OOO.get() == o0000Oo;
    }
}
