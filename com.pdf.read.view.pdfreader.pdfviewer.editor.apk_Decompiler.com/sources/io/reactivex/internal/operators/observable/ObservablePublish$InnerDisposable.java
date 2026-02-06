package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoO0.C7947OooO0OO;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

final class ObservablePublish$InnerDisposable<T> extends AtomicReference<Object> implements Wja3o2vx62 {
    private static final long serialVersionUID = -1100270633763673112L;
    final C7781OooO child;

    public ObservablePublish$InnerDisposable(C7781OooO oooO) {
        this.child = oooO;
    }

    public void dispose() {
        Object andSet = getAndSet(this);
        if (andSet != null && andSet != this) {
            C8900eyd3OXAZgV.OooO0O0(andSet);
            throw null;
        }
    }

    public boolean isDisposed() {
        return get() == this;
    }

    public void setParent(C7947OooO0OO oooO0OO) {
        if (!compareAndSet((Object) null, oooO0OO)) {
            throw null;
        }
    }
}
