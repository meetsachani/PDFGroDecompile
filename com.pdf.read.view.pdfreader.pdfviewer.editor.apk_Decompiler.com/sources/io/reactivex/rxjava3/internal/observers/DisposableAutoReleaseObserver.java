package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9998eyd3OXAZgV;

public final class DisposableAutoReleaseObserver<T> extends AbstractDisposableAutoRelease implements C8081OooO0Oo {
    private static final long serialVersionUID = 8924480688481408726L;
    final C8095cWbN6pumKk onNext;

    public DisposableAutoReleaseObserver(C9998eyd3OXAZgV eyd3oxazgv, C8095cWbN6pumKk cwbn6pumkk, C8095cWbN6pumKk cwbn6pumkk2, C8092HISPj7KHQ7 hISPj7KHQ7) {
        super(eyd3oxazgv, cwbn6pumkk2, hISPj7KHQ7);
        this.onNext = cwbn6pumkk;
    }

    public void onNext(T t) {
        if (get() != DisposableHelper.DISPOSED) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                ((C9997Wja3o2vx62) get()).dispose();
                onError(th);
            }
        }
    }
}
