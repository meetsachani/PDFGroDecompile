package oOOO0O0O.oO0Oo0o;

import io.reactivex.internal.disposables.DisposableHelper;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Oo0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7919OyIbF7L6XB implements C7801Wja3o2vx62, Wja3o2vx62, C7783OooO0O0 {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Wja3o2vx62 o0000OOO;

    public /* synthetic */ C7919OyIbF7L6XB(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void dispose() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.dispose();
                this.o0000OOO = DisposableHelper.DISPOSED;
                return;
            case 1:
                this.o0000OOO.dispose();
                return;
            default:
                this.o0000OOO.dispose();
                this.o0000OOO = DisposableHelper.DISPOSED;
                return;
        }
    }

    public final boolean isDisposed() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO.isDisposed();
            case 1:
                return this.o0000OOO.isDisposed();
            default:
                return this.o0000OOO.isDisposed();
        }
    }

    public final void onComplete() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO = DisposableHelper.DISPOSED;
                ((C7783OooO0O0) this.o0000OO).onComplete();
                return;
            case 1:
                ((C7783OooO0O0) this.o0000OO).onSuccess(Boolean.TRUE);
                return;
            default:
                this.o0000OOO = DisposableHelper.DISPOSED;
                ((C7796OooOOOo) this.o0000OO).onSuccess(Boolean.TRUE);
                return;
        }
    }

    public final void onError(Throwable th) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO = DisposableHelper.DISPOSED;
                ((C7783OooO0O0) this.o0000OO).onError(th);
                return;
            case 1:
                ((C7783OooO0O0) this.o0000OO).onError(th);
                return;
            default:
                this.o0000OOO = DisposableHelper.DISPOSED;
                ((C7796OooOOOo) this.o0000OO).onError(th);
                return;
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        switch (this.o0000OO0) {
            case 0:
                if (DisposableHelper.validate(this.o0000OOO, wja3o2vx62)) {
                    this.o0000OOO = wja3o2vx62;
                    ((C7783OooO0O0) this.o0000OO).onSubscribe(this);
                    return;
                }
                return;
            case 1:
                if (DisposableHelper.validate(this.o0000OOO, wja3o2vx62)) {
                    this.o0000OOO = wja3o2vx62;
                    ((C7783OooO0O0) this.o0000OO).onSubscribe(this);
                    return;
                }
                return;
            default:
                if (DisposableHelper.validate(this.o0000OOO, wja3o2vx62)) {
                    this.o0000OOO = wja3o2vx62;
                    ((C7796OooOOOo) this.o0000OO).onSubscribe(this);
                    return;
                }
                return;
        }
    }

    public void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                ((C7783OooO0O0) this.o0000OO).onSuccess(Boolean.FALSE);
                return;
            default:
                this.o0000OOO = DisposableHelper.DISPOSED;
                ((C7796OooOOOo) this.o0000OO).onSuccess(Boolean.FALSE);
                return;
        }
    }
}
