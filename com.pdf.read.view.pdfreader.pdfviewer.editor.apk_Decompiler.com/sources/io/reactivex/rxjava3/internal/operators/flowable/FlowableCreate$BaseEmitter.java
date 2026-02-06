package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.BsUTWEAMAI;
import oOOO0O0O.oO0o0O00.C8093R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

abstract class FlowableCreate$BaseEmitter<T> extends AtomicLong implements BsUTWEAMAI, DxDJysLV5r {
    private static final long serialVersionUID = 7326289992464377023L;
    final eyd3OXAZgV downstream;
    final SequentialDisposable serial = new SequentialDisposable();

    public FlowableCreate$BaseEmitter(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public final void cancel() {
        this.serial.dispose();
        onUnsubscribed();
    }

    public void completeDownstream() {
        if (!isCancelled()) {
            try {
                this.downstream.onComplete();
            } finally {
                this.serial.dispose();
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public boolean errorDownstream(Throwable th) {
        if (isCancelled()) {
            return false;
        }
        try {
            this.downstream.onError(th);
            this.serial.dispose();
            return true;
        } catch (Throwable th2) {
            this.serial.dispose();
            throw th2;
        }
    }

    public final boolean isCancelled() {
        return this.serial.isDisposed();
    }

    public void onComplete() {
        completeDownstream();
    }

    public final void onError(Throwable th) {
        if (th == null) {
            th = HISPj7KHQ7.Wja3o2vx62("onError called with a null Throwable.");
        }
        if (!signalError(th)) {
            C8252OooO0OO.OooOo00(th);
        }
    }

    public abstract /* synthetic */ void onNext(Object obj);

    public void onRequested() {
    }

    public void onUnsubscribed() {
    }

    public final void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this, j);
            onRequested();
        }
    }

    public final long requested() {
        return get();
    }

    public final BsUTWEAMAI serialize() {
        return new FlowableCreate$SerializedEmitter(this);
    }

    public final void setCancellable(C8093R7N8DF4OVS r7n8df4ovs) {
        setDisposable(new CancellableDisposable(r7n8df4ovs));
    }

    public final void setDisposable(C9997Wja3o2vx62 wja3o2vx62) {
        this.serial.update(wja3o2vx62);
    }

    public boolean signalError(Throwable th) {
        return errorDownstream(th);
    }

    public String toString() {
        return C3038OoooO.OooO0o(getClass().getSimpleName(), "{", super.toString(), "}");
    }

    public final boolean tryOnError(Throwable th) {
        if (th == null) {
            th = HISPj7KHQ7.Wja3o2vx62("tryOnError called with a null Throwable.");
        }
        return signalError(th);
    }
}
