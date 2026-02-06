package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public final class BoundedSubscriber<T> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM, DxDJysLV5r, Wja3o2vx62 {
    private static final long serialVersionUID = -7251123623727029452L;
    final int bufferSize;
    int consumed;
    final int limit;
    final C7864HISPj7KHQ7 onComplete;
    final C7869cWbN6pumKk onError;
    final C7869cWbN6pumKk onNext;
    final C7869cWbN6pumKk onSubscribe;

    public BoundedSubscriber(C7869cWbN6pumKk cwbn6pumkk, C7869cWbN6pumKk cwbn6pumkk2, C7864HISPj7KHQ7 hISPj7KHQ7, C7869cWbN6pumKk cwbn6pumkk3, int i) {
        this.onNext = cwbn6pumkk;
        this.onError = cwbn6pumkk2;
        this.onComplete = hISPj7KHQ7;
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
        return this.onError != C7880Wja3o2vx62.BsUTWEAMAI;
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
                this.onComplete.run();
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(new CompositeException(th, th2));
            }
        } else {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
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
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                dxDJysLV5r.cancel();
                onError(th);
            }
        }
    }

    public void request(long j) {
        ((DxDJysLV5r) get()).request(j);
    }
}
