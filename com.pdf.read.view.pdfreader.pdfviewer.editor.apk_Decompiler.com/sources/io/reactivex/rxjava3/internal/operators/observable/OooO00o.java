package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class OooO00o implements C8081OooO0Oo {
    public final C8140cWbN6pumKk o0000OO;
    public final ObservableZip$ZipCoordinator o0000OO0;
    public volatile boolean o0000OOO;
    public Throwable o0000OOo;
    public final AtomicReference o0000Oo0 = new AtomicReference();

    public OooO00o(ObservableZip$ZipCoordinator observableZip$ZipCoordinator, int i) {
        this.o0000OO0 = observableZip$ZipCoordinator;
        this.o0000OO = new C8140cWbN6pumKk(i);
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

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.o0000Oo0, wja3o2vx62);
    }
}
