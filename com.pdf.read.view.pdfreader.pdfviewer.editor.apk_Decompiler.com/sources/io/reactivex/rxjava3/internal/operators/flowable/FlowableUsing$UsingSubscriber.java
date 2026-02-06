package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableUsing$UsingSubscriber<T, D> extends AtomicBoolean implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 5904473792286235046L;
    final C8095cWbN6pumKk disposer;
    final eyd3OXAZgV downstream;
    final boolean eager;
    final D resource;
    DxDJysLV5r upstream;

    public FlowableUsing$UsingSubscriber(eyd3OXAZgV eyd3oxazgv, D d, C8095cWbN6pumKk cwbn6pumkk, boolean z) {
        this.downstream = eyd3oxazgv;
        this.resource = d;
        this.disposer = cwbn6pumkk;
        this.eager = z;
    }

    public void cancel() {
        if (this.eager) {
            disposeResource();
            this.upstream.cancel();
            this.upstream = SubscriptionHelper.CANCELLED;
            return;
        }
        this.upstream.cancel();
        this.upstream = SubscriptionHelper.CANCELLED;
        disposeResource();
    }

    public void disposeResource() {
        if (compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
    }

    public void onComplete() {
        if (this.eager) {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th) {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    this.downstream.onError(th);
                    return;
                }
            }
            this.downstream.onComplete();
            return;
        }
        this.downstream.onComplete();
        disposeResource();
    }

    public void onError(Throwable th) {
        Throwable th2;
        if (this.eager) {
            if (compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                } catch (Throwable th3) {
                    th2 = th3;
                    C3607eyd3OXAZgV.Oooo0OO(th2);
                }
            }
            th2 = null;
            if (th2 != null) {
                this.downstream.onError(new CompositeException(th, th2));
            } else {
                this.downstream.onError(th);
            }
        } else {
            this.downstream.onError(th);
            disposeResource();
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
