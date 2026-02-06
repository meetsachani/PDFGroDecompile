package io.reactivex.internal.observers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;

public final class ForEachWhileObserver<T> extends AtomicReference<Wja3o2vx62> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final C7864HISPj7KHQ7 onComplete;
    final C7869cWbN6pumKk onError;
    final C7865OyIbF7L6XB onNext;

    public ForEachWhileObserver(C7865OyIbF7L6XB oyIbF7L6XB, C7869cWbN6pumKk cwbn6pumkk, C7864HISPj7KHQ7 hISPj7KHQ7) {
        this.onNext = oyIbF7L6XB;
        this.onError = cwbn6pumkk;
        this.onComplete = hISPj7KHQ7;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                DxDJysLV5r.OooOOo(th);
            }
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            DxDJysLV5r.OooOOo(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                if (!this.onNext.test(t)) {
                    dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                dispose();
                onError(th);
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
