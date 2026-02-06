package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7863DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class MaybeEqualSingle$EqualCoordinator<T> extends AtomicInteger implements Wja3o2vx62 {
    final C7796OooOOOo downstream;
    final C7863DxDJysLV5r isEqual;
    final MaybeEqualSingle$EqualObserver<T> observer1 = new MaybeEqualSingle$EqualObserver<>(this);
    final MaybeEqualSingle$EqualObserver<T> observer2 = new MaybeEqualSingle$EqualObserver<>(this);

    public MaybeEqualSingle$EqualCoordinator(C7796OooOOOo oooOOOo, C7863DxDJysLV5r dxDJysLV5r) {
        super(2);
        this.downstream = oooOOOo;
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
                ((C7880Wja3o2vx62) this.isEqual).getClass();
                this.downstream.onSuccess(Boolean.valueOf(C7880Wja3o2vx62.HISPj7KHQ7(obj, obj2)));
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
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
        DxDJysLV5r.OooOOo(th);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) this.observer1.get());
    }

    public void subscribe(C7784OooO0OO oooO0OO, C7784OooO0OO oooO0OO2) {
        ((C7798OyIbF7L6XB) oooO0OO).Wja3o2vx62(this.observer1);
        ((C7798OyIbF7L6XB) oooO0OO2).Wja3o2vx62(this.observer2);
    }
}
