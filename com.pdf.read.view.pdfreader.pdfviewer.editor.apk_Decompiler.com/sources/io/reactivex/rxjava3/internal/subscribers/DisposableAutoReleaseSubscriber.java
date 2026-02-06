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
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9998eyd3OXAZgV;

public final class DisposableAutoReleaseSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 8924480688481408726L;
    final AtomicReference<C9998eyd3OXAZgV> composite;
    final C8092HISPj7KHQ7 onComplete;
    final C8095cWbN6pumKk onError;
    final C8095cWbN6pumKk onNext;

    public DisposableAutoReleaseSubscriber(C9998eyd3OXAZgV eyd3oxazgv, C8095cWbN6pumKk cwbn6pumkk, C8095cWbN6pumKk cwbn6pumkk2, C8092HISPj7KHQ7 hISPj7KHQ7) {
        this.onNext = cwbn6pumkk;
        this.onError = cwbn6pumkk2;
        this.composite = new AtomicReference<>(eyd3oxazgv);
    }

    public void dispose() {
        SubscriptionHelper.cancel(this);
        removeSelf();
    }

    public boolean hasCustomOnError() {
        return this.onError != C8089HISPj7KHQ7.Wja3o2vx62;
    }

    public boolean isDisposed() {
        return SubscriptionHelper.CANCELLED == get();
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
        removeSelf();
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
        removeSelf();
    }

    public void onNext(T t) {
        if (get() != SubscriptionHelper.CANCELLED) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                ((DxDJysLV5r) get()).cancel();
                onError(th);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this, dxDJysLV5r)) {
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void removeSelf() {
        C9998eyd3OXAZgV andSet = this.composite.getAndSet((Object) null);
        if (andSet != null) {
            ((C9996HISPj7KHQ7) andSet).Wja3o2vx62(this);
        }
    }
}
