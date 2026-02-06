package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.HISPj7KHQ7;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableWindowBoundary$WindowBoundaryMainObserver<T, B> extends AtomicInteger implements C7781OooO, Wja3o2vx62, Runnable {
    static final Object NEXT_WINDOW = new Object();
    private static final long serialVersionUID = 2233020065421370272L;
    final OyIbF7L6XB boundaryObserver = new OyIbF7L6XB(this);
    final int capacityHint;
    volatile boolean done;
    final C7781OooO downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final HISPj7KHQ7 queue = new HISPj7KHQ7();
    final AtomicBoolean stopWindows = new AtomicBoolean();
    final AtomicReference<Wja3o2vx62> upstream = new AtomicReference<>();
    io.reactivex.subjects.HISPj7KHQ7 window;
    final AtomicInteger windows = new AtomicInteger(1);

    public ObservableWindowBoundary$WindowBoundaryMainObserver(C7781OooO oooO, int i) {
        this.downstream = oooO;
        this.capacityHint = i;
    }

    public void dispose() {
        if (this.stopWindows.compareAndSet(false, true)) {
            this.boundaryObserver.dispose();
            if (this.windows.decrementAndGet() == 0) {
                DisposableHelper.dispose(this.upstream);
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C7781OooO oooO = this.downstream;
            HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            int i = 1;
            while (this.windows.get() != 0) {
                io.reactivex.subjects.HISPj7KHQ7 hISPj7KHQ72 = this.window;
                boolean z = this.done;
                if (!z || atomicThrowable.get() == null) {
                    Object poll = hISPj7KHQ7.poll();
                    boolean z2 = poll == null;
                    if (z && z2) {
                        Throwable terminate = atomicThrowable.terminate();
                        if (terminate == null) {
                            if (hISPj7KHQ72 != null) {
                                this.window = null;
                                hISPj7KHQ72.onComplete();
                            }
                            oooO.onComplete();
                            return;
                        }
                        if (hISPj7KHQ72 != null) {
                            this.window = null;
                            hISPj7KHQ72.onError(terminate);
                        }
                        oooO.onError(terminate);
                        return;
                    } else if (z2) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else if (poll != NEXT_WINDOW) {
                        hISPj7KHQ72.onNext(poll);
                    } else {
                        if (hISPj7KHQ72 != null) {
                            this.window = null;
                            hISPj7KHQ72.onComplete();
                        }
                        if (!this.stopWindows.get()) {
                            io.reactivex.subjects.HISPj7KHQ7 hISPj7KHQ73 = new io.reactivex.subjects.HISPj7KHQ7(this.capacityHint, this);
                            this.window = hISPj7KHQ73;
                            this.windows.getAndIncrement();
                            oooO.onNext(hISPj7KHQ73);
                        }
                    }
                } else {
                    hISPj7KHQ7.clear();
                    Throwable terminate2 = atomicThrowable.terminate();
                    if (hISPj7KHQ72 != null) {
                        this.window = null;
                        hISPj7KHQ72.onError(terminate2);
                    }
                    oooO.onError(terminate2);
                    return;
                }
            }
            hISPj7KHQ7.clear();
            this.window = null;
        }
    }

    public void innerComplete() {
        DisposableHelper.dispose(this.upstream);
        this.done = true;
        drain();
    }

    public void innerError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        if (this.errors.addThrowable(th)) {
            this.done = true;
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void innerNext() {
        this.queue.offer(NEXT_WINDOW);
        drain();
    }

    public boolean isDisposed() {
        return this.stopWindows.get();
    }

    public void onComplete() {
        this.boundaryObserver.dispose();
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.boundaryObserver.dispose();
        if (this.errors.addThrowable(th)) {
            this.done = true;
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this.upstream, wja3o2vx62)) {
            innerNext();
        }
    }

    public void run() {
        if (this.windows.decrementAndGet() == 0) {
            DisposableHelper.dispose(this.upstream);
        }
    }
}
