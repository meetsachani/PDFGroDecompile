package oOOO0O0O.oO0Oo0o;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Oo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7924eyd3OXAZgV implements C7783OooO0O0, C7796OooOOOo {
    public final AtomicReference o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final C7783OooO0O0 o0000OOO;

    public /* synthetic */ C7924eyd3OXAZgV(AtomicReference atomicReference, C7783OooO0O0 oooO0O0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = atomicReference;
        this.o0000OOO = oooO0O0;
    }

    public void onComplete() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.onComplete();
                return;
            case 2:
                this.o0000OOO.onComplete();
                return;
            case 3:
                this.o0000OOO.onComplete();
                return;
            default:
                this.o0000OOO.onComplete();
                return;
        }
    }

    public final void onError(Throwable th) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.onError(th);
                return;
            case 1:
                this.o0000OOO.onError(th);
                return;
            case 2:
                this.o0000OOO.onError(th);
                return;
            case 3:
                this.o0000OOO.onError(th);
                return;
            default:
                this.o0000OOO.onError(th);
                return;
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        switch (this.o0000OO0) {
            case 0:
                DisposableHelper.replace(this.o0000OO, wja3o2vx62);
                return;
            case 1:
                DisposableHelper.replace(this.o0000OO, wja3o2vx62);
                return;
            case 2:
                DisposableHelper.setOnce(this.o0000OO, wja3o2vx62);
                return;
            case 3:
                DisposableHelper.setOnce(this.o0000OO, wja3o2vx62);
                return;
            default:
                DisposableHelper.replace(this.o0000OO, wja3o2vx62);
                return;
        }
    }

    public final void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.onSuccess(obj);
                return;
            case 1:
                this.o0000OOO.onSuccess(obj);
                return;
            case 2:
                this.o0000OOO.onSuccess(obj);
                return;
            case 3:
                this.o0000OOO.onSuccess(obj);
                return;
            default:
                this.o0000OOO.onSuccess(obj);
                return;
        }
    }

    public /* synthetic */ C7924eyd3OXAZgV(C7783OooO0O0 oooO0O0, AtomicReference atomicReference, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = oooO0O0;
        this.o0000OO = atomicReference;
    }
}
