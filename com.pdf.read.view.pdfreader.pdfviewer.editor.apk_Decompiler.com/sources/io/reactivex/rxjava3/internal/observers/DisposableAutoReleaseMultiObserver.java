package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9998eyd3OXAZgV;

public final class DisposableAutoReleaseMultiObserver<T> extends AbstractDisposableAutoRelease implements C8083OooO0oO, cWbN6pumKk, C8080HISPj7KHQ7 {
    private static final long serialVersionUID = 8924480688481408726L;
    final C8095cWbN6pumKk onSuccess;

    public DisposableAutoReleaseMultiObserver(C9998eyd3OXAZgV eyd3oxazgv, C8095cWbN6pumKk cwbn6pumkk, C8095cWbN6pumKk cwbn6pumkk2, C8092HISPj7KHQ7 hISPj7KHQ7) {
        super(eyd3oxazgv, cwbn6pumkk2, hISPj7KHQ7);
        this.onSuccess = cwbn6pumkk;
    }

    public void onSuccess(T t) {
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper) {
            lazySet(disposableHelper);
            try {
                this.onSuccess.accept(t);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
        removeSelf();
    }
}
