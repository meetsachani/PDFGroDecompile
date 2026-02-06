package io.reactivex.rxjava3.internal.operators.observable;

import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class R7N8DF4OVS implements C8081OooO0Oo {
    public final C8140cWbN6pumKk o0000OO;
    public final ObservableSequenceEqualSingle$EqualCoordinator o0000OO0;
    public final int o0000OOO;
    public volatile boolean o0000OOo;
    public Throwable o0000Oo0;

    public R7N8DF4OVS(ObservableSequenceEqualSingle$EqualCoordinator observableSequenceEqualSingle$EqualCoordinator, int i, int i2) {
        this.o0000OO0 = observableSequenceEqualSingle$EqualCoordinator;
        this.o0000OOO = i;
        this.o0000OO = new C8140cWbN6pumKk(i2);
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

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0.setDisposable(wja3o2vx62, this.o0000OOO);
    }
}
