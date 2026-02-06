package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableTakeUntilCompletable$TakeUntilMainObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = 3533011714830024923L;
    final C7801Wja3o2vx62 downstream;
    final AtomicBoolean once = new AtomicBoolean();
    final OtherObserver other = new OtherObserver(this);

    public static final class OtherObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62 {
        private static final long serialVersionUID = 5176264485428790318L;
        final CompletableTakeUntilCompletable$TakeUntilMainObserver parent;

        public OtherObserver(CompletableTakeUntilCompletable$TakeUntilMainObserver completableTakeUntilCompletable$TakeUntilMainObserver) {
            this.parent = completableTakeUntilCompletable$TakeUntilMainObserver;
        }

        public void onComplete() {
            this.parent.innerComplete();
        }

        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public CompletableTakeUntilCompletable$TakeUntilMainObserver(C7801Wja3o2vx62 wja3o2vx62) {
        this.downstream = wja3o2vx62;
    }

    public void dispose() {
        if (this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.other);
        }
    }

    public void innerComplete() {
        if (this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this);
            this.downstream.onComplete();
        }
    }

    public void innerError(Throwable th) {
        if (this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this);
            this.downstream.onError(th);
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public boolean isDisposed() {
        return this.once.get();
    }

    public void onComplete() {
        if (this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this.other);
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this.other);
            this.downstream.onError(th);
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
