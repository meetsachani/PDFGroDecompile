package io.reactivex.rxjava3.internal.operators.completable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class CompletableResumeNext$ResumeNextObserver extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 5018523762564524046L;
    final C8080HISPj7KHQ7 downstream;
    final SJowARcXwM errorMapper;
    boolean once;

    public CompletableResumeNext$ResumeNextObserver(C8080HISPj7KHQ7 hISPj7KHQ7, SJowARcXwM sJowARcXwM) {
        this.downstream = hISPj7KHQ7;
        this.errorMapper = sJowARcXwM;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        if (this.once) {
            this.downstream.onError(th);
            return;
        }
        this.once = true;
        try {
            Object apply = this.errorMapper.apply(th);
            Objects.requireNonNull(apply, "The errorMapper returned a null CompletableSource");
            C8900eyd3OXAZgV.OooO0O0(apply);
            throw null;
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
