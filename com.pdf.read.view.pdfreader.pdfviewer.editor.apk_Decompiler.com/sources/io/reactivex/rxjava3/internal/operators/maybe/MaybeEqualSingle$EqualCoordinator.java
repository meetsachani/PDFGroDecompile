package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.SJowARcXwM;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8091DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeEqualSingle$EqualCoordinator<T> extends AtomicInteger implements C9997Wja3o2vx62 {
    final C8083OooO0oO downstream;
    final C8091DxDJysLV5r isEqual;
    final MaybeEqualSingle$EqualObserver<T> observer1 = new MaybeEqualSingle$EqualObserver<>(this);
    final MaybeEqualSingle$EqualObserver<T> observer2 = new MaybeEqualSingle$EqualObserver<>(this);

    public MaybeEqualSingle$EqualCoordinator(C8083OooO0oO oooO0oO, C8091DxDJysLV5r dxDJysLV5r) {
        super(2);
        this.downstream = oooO0oO;
    }

    public void dispose() {
        this.observer1.dispose();
        this.observer2.dispose();
    }

    public void done() {
        if (decrementAndGet() == 0) {
            Object obj = this.observer1.value;
            Object obj2 = this.observer2.value;
            if (obj == null || obj2 == null) {
                this.downstream.onSuccess(Boolean.valueOf(obj == null && obj2 == null));
                return;
            }
            try {
                ((C8089HISPj7KHQ7) this.isEqual).getClass();
                this.downstream.onSuccess(Boolean.valueOf(obj.equals(obj2)));
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                this.downstream.onError(th);
            }
        }
    }

    public void error(MaybeEqualSingle$EqualObserver<T> maybeEqualSingle$EqualObserver, Throwable th) {
        if (getAndSet(0) > 0) {
            MaybeEqualSingle$EqualObserver<T> maybeEqualSingle$EqualObserver2 = this.observer1;
            if (maybeEqualSingle$EqualObserver == maybeEqualSingle$EqualObserver2) {
                this.observer2.dispose();
            } else {
                maybeEqualSingle$EqualObserver2.dispose();
            }
            this.downstream.onError(th);
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) this.observer1.get());
    }

    public void subscribe(SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2) {
        sJowARcXwM.HISPj7KHQ7();
        sJowARcXwM2.HISPj7KHQ7();
    }
}
