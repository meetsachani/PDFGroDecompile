package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

public final class BoundedSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, DxDJysLV5r, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -7251123623727029452L;
    final int bufferSize;
    int consumed;
    final int limit;
    final C8092HISPj7KHQ7 onComplete;
    final C8095cWbN6pumKk onError;
    final C8095cWbN6pumKk onNext;
    final C8095cWbN6pumKk onSubscribe;

    public BoundedSubscriber(C8095cWbN6pumKk cwbn6pumkk, C8095cWbN6pumKk cwbn6pumkk2, C8092HISPj7KHQ7 hISPj7KHQ7, C8095cWbN6pumKk cwbn6pumkk3, int i) {
        this.onNext = cwbn6pumkk;
        this.onError = cwbn6pumkk2;
        this.onSubscribe = cwbn6pumkk3;
        this.bufferSize = i;
        this.limit = i - (i >> 2);
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void dispose() {
        cancel();
    }

    public boolean hasCustomOnError() {
        return this.onError != C8089HISPj7KHQ7.Wja3o2vx62;
    }

    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    public void onComplete() {
        Object obj = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (obj != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onComplete.getClass();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public void onError(Throwable th) {
        Object obj = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (obj != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                C8252OooO0OO.OooOo00(new CompositeException(th, th2));
            }
        } else {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
                int i = this.consumed + 1;
                if (i == this.limit) {
                    this.consumed = 0;
                    ((DxDJysLV5r) get()).request((long) this.limit);
                    return;
                }
                this.consumed = i;
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                ((DxDJysLV5r) get()).cancel();
                onError(th);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this, dxDJysLV5r)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                dxDJysLV5r.cancel();
                onError(th);
            }
        }
    }

    public void request(long j) {
        ((DxDJysLV5r) get()).request(j);
    }
}
