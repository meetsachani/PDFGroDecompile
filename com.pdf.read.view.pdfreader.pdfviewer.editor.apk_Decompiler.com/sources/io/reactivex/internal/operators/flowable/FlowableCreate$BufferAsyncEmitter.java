package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCreate$BufferAsyncEmitter<T> extends FlowableCreate$BaseEmitter<T> {
    private static final long serialVersionUID = 2427151001689639875L;
    volatile boolean done;
    Throwable error;
    final C7960HISPj7KHQ7 queue;
    final AtomicInteger wip = new AtomicInteger();

    public FlowableCreate$BufferAsyncEmitter(eyd3OXAZgV eyd3oxazgv, int i) {
        super(eyd3oxazgv);
        this.queue = new C7960HISPj7KHQ7(i);
    }

    public void drain() {
        int i;
        if (this.wip.getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            int i2 = 1;
            do {
                long j = get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (isCancelled()) {
                        hISPj7KHQ7.clear();
                        return;
                    } else {
                        boolean z = this.done;
                        Object poll = hISPj7KHQ7.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable th = this.error;
                            if (th != null) {
                                error(th);
                                return;
                            } else {
                                complete();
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
                        hISPj7KHQ7.clear();
                        return;
                    }
                    boolean z3 = this.done;
                    boolean isEmpty = hISPj7KHQ7.isEmpty();
                    if (z3 && isEmpty) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            error(th2);
                            return;
                        } else {
                            complete();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    C4651Wja3o2vx62.OoooO(this, j2);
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
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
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

    public boolean tryOnError(Throwable th) {
        if (this.done || isCancelled()) {
            return false;
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        this.error = th;
        this.done = true;
        drain();
        return true;
    }
}
