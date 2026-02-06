package io.reactivex.subjects;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0o0ooO.C8167R7N8DF4OVS;

final class PublishSubject$PublishDisposable<T> extends AtomicBoolean implements Wja3o2vx62 {
    private static final long serialVersionUID = 3562861878281475070L;
    final C7781OooO downstream;
    final C8167R7N8DF4OVS parent;

    public PublishSubject$PublishDisposable(C7781OooO oooO, C8167R7N8DF4OVS r7n8df4ovs) {
        this.downstream = oooO;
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
            DxDJysLV5r.OooOOo(th);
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
