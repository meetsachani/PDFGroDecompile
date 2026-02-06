package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.Objects;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableMapNotification$MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
    private static final long serialVersionUID = 2757120512858778108L;
    final OooO00o onCompleteSupplier;
    final SJowARcXwM onErrorMapper;
    final SJowARcXwM onNextMapper;

    public FlowableMapNotification$MapNotificationSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, OooO00o oooO00o) {
        super(eyd3oxazgv);
        this.onNextMapper = sJowARcXwM;
        this.onErrorMapper = sJowARcXwM2;
        this.onCompleteSupplier = oooO00o;
    }

    public void onComplete() {
        try {
            Object obj = this.onCompleteSupplier.get();
            Objects.requireNonNull(obj, "The onComplete publisher returned is null");
            complete(obj);
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }

    public void onError(Throwable th) {
        try {
            Object apply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(apply, "The onError publisher returned is null");
            complete(apply);
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        try {
            Object apply = this.onNextMapper.apply(t);
            Objects.requireNonNull(apply, "The onNext publisher returned is null");
            this.produced++;
            this.downstream.onNext(apply);
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }
}
