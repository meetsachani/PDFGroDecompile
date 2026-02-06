package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o000O.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableMerge$CompletableMergeSubscriber extends AtomicInteger implements R7N8DF4OVS, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -2108443387387077490L;
    final boolean delayErrors;
    final C8080HISPj7KHQ7 downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final int maxConcurrency;
    final C9996HISPj7KHQ7 set = new Object();
    DxDJysLV5r upstream;

    public final class MergeInnerObserver extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7, C9997Wja3o2vx62 {
        private static final long serialVersionUID = 251330541679988317L;

        public MergeInnerObserver() {
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
        }

        public void onComplete() {
            CompletableMerge$CompletableMergeSubscriber.this.innerComplete(this);
        }

        public void onError(Throwable th) {
            CompletableMerge$CompletableMergeSubscriber.this.innerError(this, th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.ooOOoOoo.HISPj7KHQ7] */
    public CompletableMerge$CompletableMergeSubscriber(C8080HISPj7KHQ7 hISPj7KHQ7, int i, boolean z) {
        this.downstream = hISPj7KHQ7;
        this.maxConcurrency = i;
        this.delayErrors = z;
        lazySet(1);
    }

    public void dispose() {
        this.upstream.cancel();
        this.set.dispose();
        this.errors.tryTerminateAndReport();
    }

    public void innerComplete(MergeInnerObserver mergeInnerObserver) {
        this.set.Wja3o2vx62(mergeInnerObserver);
        if (decrementAndGet() == 0) {
            this.errors.tryTerminateConsumer(this.downstream);
        } else if (this.maxConcurrency != Integer.MAX_VALUE) {
            this.upstream.request(1);
        }
    }

    public void innerError(MergeInnerObserver mergeInnerObserver, Throwable th) {
        this.set.Wja3o2vx62(mergeInnerObserver);
        if (!this.delayErrors) {
            this.upstream.cancel();
            this.set.dispose();
            if (this.errors.tryAddThrowableOrReport(th) && getAndSet(0) > 0) {
                this.errors.tryTerminateConsumer(this.downstream);
            }
        } else if (!this.errors.tryAddThrowableOrReport(th)) {
        } else {
            if (decrementAndGet() == 0) {
                this.errors.tryTerminateConsumer(this.downstream);
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1);
            }
        }
    }

    public boolean isDisposed() {
        return this.set.o0000OO;
    }

    public void onComplete() {
        if (decrementAndGet() == 0) {
            this.errors.tryTerminateConsumer(this.downstream);
        }
    }

    public void onError(Throwable th) {
        if (!this.delayErrors) {
            this.set.dispose();
            if (this.errors.tryAddThrowableOrReport(th) && getAndSet(0) > 0) {
                this.errors.tryTerminateConsumer(this.downstream);
            }
        } else if (this.errors.tryAddThrowableOrReport(th) && decrementAndGet() == 0) {
            this.errors.tryTerminateConsumer(this.downstream);
        }
    }

    public /* bridge */ /* synthetic */ void onNext(Object obj) {
        C2371HISPj7KHQ7.OooOo00(obj);
        onNext((Wja3o2vx62) null);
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

    public void onNext(Wja3o2vx62 wja3o2vx62) {
        getAndIncrement();
        this.set.HISPj7KHQ7(new MergeInnerObserver());
        wja3o2vx62.HISPj7KHQ7();
    }
}
