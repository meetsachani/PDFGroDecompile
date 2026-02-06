package io.reactivex.internal.operators.observable;

import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

public final class cWbN6pumKk implements C7781OooO {
    public final C7960HISPj7KHQ7 o0000OO;
    public final ObservableSequenceEqualSingle$EqualCoordinator o0000OO0;
    public final int o0000OOO;
    public volatile boolean o0000OOo;
    public Throwable o0000Oo0;

    public cWbN6pumKk(ObservableSequenceEqualSingle$EqualCoordinator observableSequenceEqualSingle$EqualCoordinator, int i, int i2) {
        this.o0000OO0 = observableSequenceEqualSingle$EqualCoordinator;
        this.o0000OOO = i;
        this.o0000OO = new C7960HISPj7KHQ7(i2);
    }

    public final void onComplete() {
        this.o0000OOo = true;
        this.o0000OO0.drain();
    }

    public final void onError(Throwable th) {
        this.o0000Oo0 = th;
        this.o0000OOo = true;
        this.o0000OO0.drain();
    }

    public final void onNext(Object obj) {
        this.o0000OO.offer(obj);
        this.o0000OO0.drain();
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0.setDisposable(wja3o2vx62, this.o0000OOO);
    }
}
