package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0o0O00.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class ForEachWhileSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final C8092HISPj7KHQ7 onComplete;
    final C8095cWbN6pumKk onError;
    final OyIbF7L6XB onNext;

    public ForEachWhileSubscriber(OyIbF7L6XB oyIbF7L6XB, C8095cWbN6pumKk cwbn6pumkk, C8092HISPj7KHQ7 hISPj7KHQ7) {
        this.onNext = oyIbF7L6XB;
        this.onError = cwbn6pumkk;
    }

    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            try {
                this.onComplete.getClass();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            C8252OooO0OO.OooOo00(new CompositeException(th, th2));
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
                C3607eyd3OXAZgV.Oooo0OO(th);
                dispose();
                onError(th);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
    }
}
