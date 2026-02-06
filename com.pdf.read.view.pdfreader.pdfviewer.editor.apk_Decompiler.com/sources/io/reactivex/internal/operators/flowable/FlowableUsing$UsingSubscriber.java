package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableUsing$UsingSubscriber<T, D> extends AtomicBoolean implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = 5904473792286235046L;
    final C7869cWbN6pumKk disposer;
    final eyd3OXAZgV downstream;
    final boolean eager;
    final D resource;
    DxDJysLV5r upstream;

    public FlowableUsing$UsingSubscriber(eyd3OXAZgV eyd3oxazgv, D d, C7869cWbN6pumKk cwbn6pumkk, boolean z) {
        this.downstream = eyd3oxazgv;
        this.resource = d;
        this.disposer = cwbn6pumkk;
        this.eager = z;
    }

    public void cancel() {
        disposeAfter();
        this.upstream.cancel();
    }

    public void disposeAfter() {
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            }
        }
    }

    public void onComplete() {
        if (this.eager) {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th) {
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                    this.downstream.onError(th);
                    return;
                }
            }
            this.upstream.cancel();
            this.downstream.onComplete();
            return;
        }
        this.downstream.onComplete();
        this.upstream.cancel();
        disposeAfter();
    }

    public void onError(Throwable th) {
        Throwable th2;
        if (this.eager) {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th3) {
                    th2 = th3;
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
                }
            }
            th2 = null;
            this.upstream.cancel();
            if (th2 != null) {
                this.downstream.onError(new CompositeException(th, th2));
            } else {
                this.downstream.onError(th);
            }
        } else {
            this.downstream.onError(th);
            this.upstream.cancel();
            disposeAfter();
        }
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        this.upstream.request(j);
    }
}
