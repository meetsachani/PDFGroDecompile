package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableObserveOn$ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements C8081OooO0Oo, Runnable {
    private static final long serialVersionUID = 6576896619930983584L;
    final int bufferSize;
    final boolean delayError;
    volatile boolean disposed;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    Throwable error;
    boolean outputFused;
    C8138R7N8DF4OVS queue;
    int sourceMode;
    C9997Wja3o2vx62 upstream;
    final C8082OooO0o0 worker;

    public ObservableObserveOn$ObserveOnObserver(C8081OooO0Oo oooO0Oo, C8082OooO0o0 oooO0o0, boolean z, int i) {
        this.downstream = oooO0Oo;
        this.delayError = z;
        this.bufferSize = i;
    }

    public boolean checkTerminated(boolean z, boolean z2, C8081OooO0Oo oooO0Oo) {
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
                    oooO0Oo.onError(th);
                } else {
                    oooO0Oo.onComplete();
                }
                throw null;
            } else if (th != null) {
                this.disposed = true;
                this.queue.clear();
                oooO0Oo.onError(th);
                throw null;
            } else if (!z2) {
                return false;
            } else {
                this.disposed = true;
                oooO0Oo.onComplete();
                throw null;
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
            throw null;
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
                    throw null;
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                this.disposed = true;
                this.downstream.onError(this.error);
                throw null;
            }
        }
    }

    public void drainNormal() {
        C8138R7N8DF4OVS r7n8df4ovs = this.queue;
        C8081OooO0Oo oooO0Oo = this.downstream;
        int i = 1;
        while (!checkTerminated(this.done, r7n8df4ovs.isEmpty(), oooO0Oo)) {
            while (true) {
                boolean z = this.done;
                try {
                    Object poll = r7n8df4ovs.poll();
                    boolean z2 = poll == null;
                    if (!checkTerminated(z, z2, oooO0Oo)) {
                        if (z2) {
                            i = addAndGet(-i);
                            if (i == 0) {
                                return;
                            }
                        } else {
                            oooO0Oo.onNext(poll);
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    this.disposed = true;
                    this.upstream.dispose();
                    r7n8df4ovs.clear();
                    oooO0Oo.onError(th);
                    throw null;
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
            C8252OooO0OO.OooOo00(th);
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C8139Wja3o2vx62) {
                C8139Wja3o2vx62 wja3o2vx622 = (C8139Wja3o2vx62) wja3o2vx62;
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
            this.queue = new C8140cWbN6pumKk(this.bufferSize);
            this.downstream.onSubscribe(this);
        }
    }

    public T poll() throws Throwable {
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
            throw null;
        }
    }
}
