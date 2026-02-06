package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableTakeUntil$TakeUntilMainObserver<T, U> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 1418547743690811973L;
    final C7781OooO downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final ObservableTakeUntil$TakeUntilMainObserver<T, U>.OtherObserver otherObserver = new OtherObserver();
    final AtomicReference<Wja3o2vx62> upstream = new AtomicReference<>();

    public final class OtherObserver extends AtomicReference<Wja3o2vx62> implements C7781OooO {
        private static final long serialVersionUID = -8693423678067375039L;

        public OtherObserver() {
        }

        public void onComplete() {
            ObservableTakeUntil$TakeUntilMainObserver.this.otherComplete();
        }

        public void onError(Throwable th) {
            ObservableTakeUntil$TakeUntilMainObserver.this.otherError(th);
        }

        public void onNext(U u) {
            DisposableHelper.dispose(this);
            ObservableTakeUntil$TakeUntilMainObserver.this.otherComplete();
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public ObservableTakeUntil$TakeUntilMainObserver(C7781OooO oooO) {
        this.downstream = oooO;
    }

    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this.otherObserver);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    public void onComplete() {
        DisposableHelper.dispose(this.otherObserver);
        C6676OooO0o.o000OOo(this.downstream, this, this.error);
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.otherObserver);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C6676OooO0o.o00000(this.downstream, t, this, this.error);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void otherComplete() {
        DisposableHelper.dispose(this.upstream);
        C6676OooO0o.o000OOo(this.downstream, this, this.error);
    }

    public void otherError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        C6676OooO0o.o000000O(this.downstream, th, this, this.error);
    }
}
