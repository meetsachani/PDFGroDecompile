package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class CompletableMerge$CompletableMergeSubscriber extends AtomicInteger implements C7800SJowARcXwM, Wja3o2vx62 {
    private static final long serialVersionUID = -2108443387387077490L;
    final boolean delayErrors;
    final C7801Wja3o2vx62 downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final int maxConcurrency;
    final HISPj7KHQ7 set = new Object();
    DxDJysLV5r upstream;

    public final class MergeInnerObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Wja3o2vx62 {
        private static final long serialVersionUID = 251330541679988317L;

        public MergeInnerObserver() {
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((Wja3o2vx62) get());
        }

        public void onComplete() {
            CompletableMerge$CompletableMergeSubscriber.this.innerComplete(this);
        }

        public void onError(Throwable th) {
            CompletableMerge$CompletableMergeSubscriber.this.innerError(this, th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public CompletableMerge$CompletableMergeSubscriber(C7801Wja3o2vx62 wja3o2vx62, int i, boolean z) {
        this.downstream = wja3o2vx62;
        this.maxConcurrency = i;
        this.delayErrors = z;
        lazySet(1);
    }

    public void dispose() {
        this.upstream.cancel();
        this.set.dispose();
    }

    public void innerComplete(MergeInnerObserver mergeInnerObserver) {
        this.set.eyd3OXAZgV(mergeInnerObserver);
        if (decrementAndGet() == 0) {
            Throwable th = (Throwable) this.error.get();
            if (th != null) {
                this.downstream.onError(th);
            } else {
                this.downstream.onComplete();
            }
        } else if (this.maxConcurrency != Integer.MAX_VALUE) {
            this.upstream.request(1);
        }
    }

    public void innerError(MergeInnerObserver mergeInnerObserver, Throwable th) {
        this.set.eyd3OXAZgV(mergeInnerObserver);
        if (!this.delayErrors) {
            this.upstream.cancel();
            this.set.dispose();
            if (!this.error.addThrowable(th)) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            } else if (getAndSet(0) > 0) {
                this.downstream.onError(this.error.terminate());
            }
        } else if (!this.error.addThrowable(th)) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        } else if (decrementAndGet() == 0) {
            this.downstream.onError(this.error.terminate());
        } else if (this.maxConcurrency != Integer.MAX_VALUE) {
            this.upstream.request(1);
        }
    }

    public boolean isDisposed() {
        return this.set.o0000OO;
    }

    public void onComplete() {
        if (decrementAndGet() != 0) {
            return;
        }
        if (((Throwable) this.error.get()) != null) {
            this.downstream.onError(this.error.terminate());
        } else {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (!this.delayErrors) {
            this.set.dispose();
            if (!this.error.addThrowable(th)) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            } else if (getAndSet(0) > 0) {
                this.downstream.onError(this.error.terminate());
            }
        } else if (!this.error.addThrowable(th)) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        } else if (decrementAndGet() == 0) {
            this.downstream.onError(this.error.terminate());
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            int i = this.maxConcurrency;
            if (i == Integer.MAX_VALUE) {
                dxDJysLV5r.request(Long.MAX_VALUE);
            } else {
                dxDJysLV5r.request((long) i);
            }
        }
    }

    public void onNext(C7803eyd3OXAZgV eyd3oxazgv) {
        getAndIncrement();
        MergeInnerObserver mergeInnerObserver = new MergeInnerObserver();
        this.set.Wja3o2vx62(mergeInnerObserver);
        ((C7780HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(mergeInnerObserver);
    }
}
