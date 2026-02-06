package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableGroupJoin$LeftRightObserver extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 1883890389173668373L;
    final boolean isLeft;
    final Wja3o2vx62 parent;

    public ObservableGroupJoin$LeftRightObserver(Wja3o2vx62 wja3o2vx62, boolean z) {
        this.parent = wja3o2vx62;
        this.isLeft = z;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        this.parent.innerComplete(this);
    }

    public void onError(Throwable th) {
        this.parent.innerError(th);
    }

    public void onNext(Object obj) {
        this.parent.innerValue(this.isLeft, obj);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
