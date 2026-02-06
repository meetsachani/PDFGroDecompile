package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCreate$BufferAsyncEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 2427151001689639875L;
    volatile boolean done;
    Throwable error;
    final C8140cWbN6pumKk queue;
    final AtomicInteger wip = new AtomicInteger();

    public FlowableCreate$BufferAsyncEmitter(eyd3OXAZgV eyd3oxazgv, int i) {
        super(eyd3oxazgv);
        this.queue = new C8140cWbN6pumKk(i);
    }

    public void drain() {
        int i;
        if (this.wip.getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            C8140cWbN6pumKk cwbn6pumkk = this.queue;
            int i2 = 1;
            do {
                long j = get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (isCancelled()) {
                        cwbn6pumkk.clear();
                        return;
                    } else {
                        boolean z = this.done;
                        Object poll = cwbn6pumkk.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable th = this.error;
                            if (th != null) {
                                errorDownstream(th);
                                return;
                            } else {
                                completeDownstream();
                                return;
                            }
                        } else if (z2) {
                            break;
                        } else {
                            eyd3oxazgv.onNext(poll);
                            j2++;
                        }
                    }
                }
                if (i == 0) {
                    if (isCancelled()) {
                        cwbn6pumkk.clear();
                        return;
                    }
                    boolean z3 = this.done;
                    boolean isEmpty = cwbn6pumkk.isEmpty();
                    if (z3 && isEmpty) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            errorDownstream(th2);
                            return;
                        } else {
                            completeDownstream();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    C3595DxDJysLV5r.Oooo0o(this, j2);
                }
                i2 = this.wip.addAndGet(-i2);
            } while (i2 != 0);
        }
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        if (!this.done && !isCancelled()) {
            if (t == null) {
                onError(HISPj7KHQ7.Wja3o2vx62("onNext called with a null value."));
                return;
            }
            this.queue.offer(t);
            drain();
        }
    }

    public void onRequested() {
        drain();
    }

    public void onUnsubscribed() {
        if (this.wip.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public boolean signalError(Throwable th) {
        if (this.done || isCancelled()) {
            return false;
        }
        this.error = th;
        this.done = true;
        drain();
        return true;
    }
}
