package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7794OooOOO0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableObserveOn$ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements C7781OooO, Runnable {
    private static final long serialVersionUID = 6576896619930983584L;
    final int bufferSize;
    final boolean delayError;
    volatile boolean disposed;
    volatile boolean done;
    final C7781OooO downstream;
    Throwable error;
    boolean outputFused;
    cWbN6pumKk queue;
    int sourceMode;
    Wja3o2vx62 upstream;
    final C7794OooOOO0 worker;

    public ObservableObserveOn$ObserveOnObserver(C7781OooO oooO, C7794OooOOO0 oooOOO0, boolean z, int i) {
        this.downstream = oooO;
        this.worker = oooOOO0;
        this.delayError = z;
        this.bufferSize = i;
    }

    public boolean checkTerminated(boolean z, boolean z2, C7781OooO oooO) {
        if (this.disposed) {
            this.queue.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            Throwable th = this.error;
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                this.disposed = true;
                if (th != null) {
                    oooO.onError(th);
                } else {
                    oooO.onComplete();
                }
                this.worker.dispose();
                return true;
            } else if (th != null) {
                this.disposed = true;
                this.queue.clear();
                oooO.onError(th);
                this.worker.dispose();
                return true;
            } else if (!z2) {
                return false;
            } else {
                this.disposed = true;
                oooO.onComplete();
                this.worker.dispose();
                return true;
            }
        }
    }

    public void clear() {
        this.queue.clear();
    }

    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.upstream.dispose();
            this.worker.dispose();
            if (!this.outputFused && getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drainFused() {
        int i = 1;
        while (!this.disposed) {
            boolean z = this.done;
            Throwable th = this.error;
            if (this.delayError || !z || th == null) {
                this.downstream.onNext((Object) null);
                if (z) {
                    this.disposed = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                this.disposed = true;
                this.downstream.onError(this.error);
                this.worker.dispose();
                return;
            }
        }
    }

    public void drainNormal() {
        cWbN6pumKk cwbn6pumkk = this.queue;
        C7781OooO oooO = this.downstream;
        int i = 1;
        while (!checkTerminated(this.done, cwbn6pumkk.isEmpty(), oooO)) {
            while (true) {
                boolean z = this.done;
                try {
                    Object poll = cwbn6pumkk.poll();
                    boolean z2 = poll == null;
                    if (!checkTerminated(z, z2, oooO)) {
                        if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            oooO.onNext(poll);
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    this.disposed = true;
                    this.upstream.dispose();
                    cwbn6pumkk.clear();
                    oooO.onError(th);
                    this.worker.dispose();
                    return;
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.disposed;
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            schedule();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.error = th;
        this.done = true;
        schedule();
    }

    public void onNext(T t) {
        if (!this.done) {
            if (this.sourceMode != 2) {
                this.queue.offer(t);
            }
            schedule();
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C7898Wja3o2vx62) {
                C7898Wja3o2vx62 wja3o2vx622 = (C7898Wja3o2vx62) wja3o2vx62;
                int requestFusion = wja3o2vx622.requestFusion(7);
                if (requestFusion == 1) {
                    this.sourceMode = requestFusion;
                    this.queue = wja3o2vx622;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    schedule();
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = requestFusion;
                    this.queue = wja3o2vx622;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new C7960HISPj7KHQ7(this.bufferSize);
            this.downstream.onSubscribe(this);
        }
    }

    public T poll() throws Exception {
        return this.queue.poll();
    }

    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    public void run() {
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    public void schedule() {
        if (getAndIncrement() == 0) {
            this.worker.HISPj7KHQ7(this);
        }
    }
}
