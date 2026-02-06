package oOOO0O0O.oO0Oo0;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;

public final class Wja3o2vx62 implements C7796OooOOOo {
    public final AtomicReference o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final C7796OooOOOo o0000OOO;

    public /* synthetic */ Wja3o2vx62(AtomicReference atomicReference, C7796OooOOOo oooOOOo, int i) {
        this.o0000OO0 = i;
        this.o0000OO = atomicReference;
        this.o0000OOO = oooOOOo;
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
            default:
                this.o0000OOO.onError(th);
                return;
        }
    }

    public final void onSubscribe(oOOO0O0O.oO0OOOO0.Wja3o2vx62 wja3o2vx62) {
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
            default:
                this.o0000OOO.onSuccess(obj);
                return;
        }
    }

    public Wja3o2vx62(C7796OooOOOo oooOOOo, AtomicReference atomicReference) {
        this.o0000OO0 = 2;
        this.o0000OOO = oooOOOo;
        this.o0000OO = atomicReference;
    }
}
