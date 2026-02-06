package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableAndThenCompletable$SourceObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Wja3o2vx62 {
    private static final long serialVersionUID = -4101678820158072998L;
    final C7801Wja3o2vx62 actualObserver;
    final C7803eyd3OXAZgV next;

    public CompletableAndThenCompletable$SourceObserver(C7801Wja3o2vx62 wja3o2vx62, C7803eyd3OXAZgV eyd3oxazgv) {
        this.actualObserver = wja3o2vx62;
        this.next = eyd3oxazgv;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        ((C7780HISPj7KHQ7) this.next).eyd3OXAZgV(new C4022HISPj7KHQ7(9, this, this.actualObserver));
    }

    public void onError(Throwable th) {
        this.actualObserver.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.actualObserver.onSubscribe(this);
        }
    }
}
