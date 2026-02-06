package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableMergeWithCompletable$MergeWithObserver<T> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -4592979584110982903L;
    final C7781OooO downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicReference<Wja3o2vx62> mainDisposable = new AtomicReference<>();
    volatile boolean mainDone;
    volatile boolean otherDone;
    final OtherObserver otherObserver = new OtherObserver(this);

    public static final class OtherObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62 {
        private static final long serialVersionUID = -2935427570954647017L;
        final ObservableMergeWithCompletable$MergeWithObserver<?> parent;

        public OtherObserver(ObservableMergeWithCompletable$MergeWithObserver<?> observableMergeWithCompletable$MergeWithObserver) {
            this.parent = observableMergeWithCompletable$MergeWithObserver;
        }

        public void onComplete() {
            this.parent.otherComplete();
        }

        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public ObservableMergeWithCompletable$MergeWithObserver(C7781OooO oooO) {
        this.downstream = oooO;
    }

    public void dispose() {
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.mainDisposable.get());
    }

    public void onComplete() {
        this.mainDone = true;
        if (this.otherDone) {
            C6676OooO0o.o000OOo(this.downstream, this, this.error);
        }
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.otherObserver);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C6676OooO0o.o00000(this.downstream, t, this, this.error);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.mainDisposable, wja3o2vx62);
    }

    public void otherComplete() {
        this.otherDone = true;
        if (this.mainDone) {
            C6676OooO0o.o000OOo(this.downstream, this, this.error);
        }
    }

    public void otherError(Throwable th) {
        DisposableHelper.dispose(this.mainDisposable);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }
}
