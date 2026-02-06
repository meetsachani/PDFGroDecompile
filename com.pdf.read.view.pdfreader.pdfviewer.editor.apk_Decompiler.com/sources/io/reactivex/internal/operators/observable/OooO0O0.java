package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

public final class OooO0O0 implements C7781OooO {
    public final C7960HISPj7KHQ7 o0000OO;
    public final ObservableZip$ZipCoordinator o0000OO0;
    public volatile boolean o0000OOO;
    public Throwable o0000OOo;
    public final AtomicReference o0000Oo0 = new AtomicReference();

    public OooO0O0(ObservableZip$ZipCoordinator observableZip$ZipCoordinator, int i) {
        this.o0000OO0 = observableZip$ZipCoordinator;
        this.o0000OO = new C7960HISPj7KHQ7(i);
    }

    public final void onComplete() {
        this.o0000OOO = true;
        this.o0000OO0.drain();
    }

    public final void onError(Throwable th) {
        this.o0000OOo = th;
        this.o0000OOO = true;
        this.o0000OO0.drain();
    }

    public final void onNext(Object obj) {
        this.o0000OO.offer(obj);
        this.o0000OO0.drain();
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.o0000Oo0, wja3o2vx62);
    }
}
