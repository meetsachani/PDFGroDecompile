package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class CompletableConcat$CompletableConcatSubscriber extends AtomicInteger implements C7800SJowARcXwM, Wja3o2vx62 {
    private static final long serialVersionUID = 9032184911934499404L;
    volatile boolean active;
    int consumed;
    volatile boolean done;
    final C7801Wja3o2vx62 downstream;
    final ConcatInnerObserver inner = new ConcatInnerObserver(this);
    final int limit;
    final AtomicBoolean once = new AtomicBoolean();
    final int prefetch;
    cWbN6pumKk queue;
    int sourceFused;
    DxDJysLV5r upstream;

    public static final class ConcatInnerObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62 {
        private static final long serialVersionUID = -5454794857847146511L;
        final CompletableConcat$CompletableConcatSubscriber parent;

        public ConcatInnerObserver(CompletableConcat$CompletableConcatSubscriber completableConcat$CompletableConcatSubscriber) {
            this.parent = completableConcat$CompletableConcatSubscriber;
        }

        public void onComplete() {
            this.parent.innerComplete();
        }

        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.replace(this, wja3o2vx62);
        }
    }

    public CompletableConcat$CompletableConcatSubscriber(C7801Wja3o2vx62 wja3o2vx62, int i) {
        this.downstream = wja3o2vx62;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public void dispose() {
        this.upstream.cancel();
        DisposableHelper.dispose(this.inner);
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            while (!isDisposed()) {
                if (!this.active) {
                    boolean z = this.done;
                    try {
                        C7803eyd3OXAZgV eyd3oxazgv = (C7803eyd3OXAZgV) this.queue.poll();
                        boolean z2 = eyd3oxazgv == null;
                        if (!z || !z2) {
                            if (!z2) {
                                this.active = true;
                                ((C7780HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(this.inner);
                                request();
                            }
                        } else if (this.once.compareAndSet(false, true)) {
                            this.downstream.onComplete();
                            return;
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                        innerError(th);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public void innerComplete() {
        this.active = false;
        drain();
    }

    public void innerError(Throwable th) {
        if (this.once.compareAndSet(false, true)) {
            this.upstream.cancel();
            this.downstream.onError(th);
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) this.inner.get());
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this.inner);
            this.downstream.onError(th);
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            int i = this.prefetch;
            long j = i == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i;
            if (dxDJysLV5r instanceof C7895DxDJysLV5r) {
                C7895DxDJysLV5r dxDJysLV5r2 = (C7895DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(3);
                if (requestFusion == 1) {
                    this.sourceFused = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.sourceFused = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.downstream.onSubscribe(this);
                    dxDJysLV5r.request(j);
                    return;
                }
            }
            if (this.prefetch == Integer.MAX_VALUE) {
                this.queue = new C7960HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
            } else {
                this.queue = new SpscArrayQueue(this.prefetch);
            }
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(j);
        }
    }

    public void request() {
        if (this.sourceFused != 1) {
            int i = this.consumed + 1;
            if (i == this.limit) {
                this.consumed = 0;
                this.upstream.request((long) i);
                return;
            }
            this.consumed = i;
        }
    }

    public void onNext(C7803eyd3OXAZgV eyd3oxazgv) {
        if (this.sourceFused != 0 || this.queue.offer(eyd3oxazgv)) {
            drain();
        } else {
            onError(new MissingBackpressureException());
        }
    }
}
