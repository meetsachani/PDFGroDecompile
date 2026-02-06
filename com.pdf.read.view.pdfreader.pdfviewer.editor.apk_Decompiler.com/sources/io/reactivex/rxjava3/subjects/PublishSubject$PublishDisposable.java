package io.reactivex.rxjava3.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0oO.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class PublishSubject$PublishDisposable<T> extends AtomicBoolean implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 3562861878281475070L;
    final C8081OooO0Oo downstream;
    final DxDJysLV5r parent;

    public PublishSubject$PublishDisposable(C8081OooO0Oo oooO0Oo, DxDJysLV5r dxDJysLV5r) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public boolean isDisposed() {
        return get();
    }

    public void onComplete() {
        if (!get()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get()) {
            C8252OooO0OO.OooOo00(th);
        } else {
            this.downstream.onError(th);
        }
    }

    public void onNext(T t) {
        if (!get()) {
            this.downstream.onNext(t);
        }
    }
}
