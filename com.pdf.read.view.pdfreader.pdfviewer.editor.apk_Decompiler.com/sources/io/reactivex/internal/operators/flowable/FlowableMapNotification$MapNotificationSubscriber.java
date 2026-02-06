package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableMapNotification$MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
    private static final long serialVersionUID = 2757120512858778108L;
    final Callable<? extends R> onCompleteSupplier;
    final C7867SJowARcXwM onErrorMapper;
    final C7867SJowARcXwM onNextMapper;

    public FlowableMapNotification$MapNotificationSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, Callable<? extends R> callable) {
        super(eyd3oxazgv);
        this.onNextMapper = sJowARcXwM;
        this.onErrorMapper = sJowARcXwM2;
        this.onCompleteSupplier = callable;
    }

    public void onComplete() {
        try {
            Object call = this.onCompleteSupplier.call();
            C7880Wja3o2vx62.Wja3o2vx62(call, "The onComplete publisher returned is null");
            complete(call);
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.downstream.onError(th);
        }
    }

    public void onError(Throwable th) {
        try {
            Object apply = this.onErrorMapper.apply(th);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The onError publisher returned is null");
            complete(apply);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        try {
            Object apply = this.onNextMapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The onNext publisher returned is null");
            this.produced++;
            this.downstream.onNext(apply);
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.downstream.onError(th);
        }
    }
}
