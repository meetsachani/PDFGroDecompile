package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8092HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8095cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9998eyd3OXAZgV;

abstract class AbstractDisposableAutoRelease extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 8924480688481408726L;
    final AtomicReference<C9998eyd3OXAZgV> composite;
    final C8092HISPj7KHQ7 onComplete;
    final C8095cWbN6pumKk onError;

    public AbstractDisposableAutoRelease(C9998eyd3OXAZgV eyd3oxazgv, C8095cWbN6pumKk cwbn6pumkk, C8092HISPj7KHQ7 hISPj7KHQ7) {
        this.onError = cwbn6pumkk;
        this.composite = new AtomicReference<>(eyd3oxazgv);
    }

    public final void dispose() {
        DisposableHelper.dispose(this);
        removeSelf();
    }

    public final boolean hasCustomOnError() {
        return this.onError != C8089HISPj7KHQ7.Wja3o2vx62;
    }

    public final boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public final void onComplete() {
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper) {
            lazySet(disposableHelper);
            try {
                this.onComplete.getClass();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                C8252OooO0OO.OooOo00(th);
            }
        }
        removeSelf();
    }

    public final void onError(Throwable th) {
        Object obj = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (obj != disposableHelper) {
            lazySet(disposableHelper);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                C8252OooO0OO.OooOo00(new CompositeException(th, th2));
            }
        } else {
            C8252OooO0OO.OooOo00(th);
        }
        removeSelf();
    }

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public final void removeSelf() {
        C9998eyd3OXAZgV andSet = this.composite.getAndSet((Object) null);
        if (andSet != null) {
            ((C9996HISPj7KHQ7) andSet).Wja3o2vx62(this);
        }
    }
}
