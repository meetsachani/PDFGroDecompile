package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableTakeUntil$TakeUntilMainObserver<T, U> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 1418547743690811973L;
    final C8081OooO0Oo downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final ObservableTakeUntil$TakeUntilMainObserver<T, U>.OtherObserver otherObserver = new OtherObserver();
    final AtomicReference<C9997Wja3o2vx62> upstream = new AtomicReference<>();

    public final class OtherObserver extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo {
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

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    public ObservableTakeUntil$TakeUntilMainObserver(C8081OooO0Oo oooO0Oo) {
        this.downstream = oooO0Oo;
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
        C5505OooOOO0.o0O0O00(this.downstream, this, this.error);
    }

    public void onError(Throwable th) {
        DisposableHelper.dispose(this.otherObserver);
        C5505OooOOO0.o000000(this.downstream, th, this, this.error);
    }

    public void onNext(T t) {
        C5505OooOOO0.o000000o(this.downstream, t, this, this.error);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.upstream, wja3o2vx62);
    }

    public void otherComplete() {
        DisposableHelper.dispose(this.upstream);
        C5505OooOOO0.o0O0O00(this.downstream, this, this.error);
    }

    public void otherError(Throwable th) {
        DisposableHelper.dispose(this.upstream);
        C5505OooOOO0.o000000(this.downstream, th, this, this.error);
    }
}
