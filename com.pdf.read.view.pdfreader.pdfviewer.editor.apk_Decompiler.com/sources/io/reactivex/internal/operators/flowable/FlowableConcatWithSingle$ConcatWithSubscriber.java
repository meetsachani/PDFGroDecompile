package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatWithSingle$ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements C7796OooOOOo {
    private static final long serialVersionUID = -7346385463600070225L;
    C7797OooOOo0 other;
    final AtomicReference<Wja3o2vx62> otherDisposable = new AtomicReference<>();

    public FlowableConcatWithSingle$ConcatWithSubscriber(eyd3OXAZgV eyd3oxazgv, C7797OooOOo0 oooOOo0) {
        super(eyd3oxazgv);
        this.other = oooOOo0;
    }

    public void cancel() {
        super.cancel();
        DisposableHelper.dispose(this.otherDisposable);
    }

    public void onComplete() {
        this.upstream = SubscriptionHelper.CANCELLED;
        C7797OooOOo0 oooOOo0 = this.other;
        this.other = null;
        ((C7795OooOOOO) oooOOo0).HISPj7KHQ7(this);
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this.otherDisposable, wja3o2vx62);
    }

    public void onSuccess(T t) {
        complete(t);
    }
}
