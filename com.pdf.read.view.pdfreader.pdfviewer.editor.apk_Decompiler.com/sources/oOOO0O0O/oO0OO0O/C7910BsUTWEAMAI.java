package oOOO0O0O.oO0Oo0o;

import io.reactivex.internal.disposables.DisposableHelper;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO0Oo0o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7910BsUTWEAMAI implements C7783OooO0O0, Wja3o2vx62, C7796OooOOOo {
    public final C7783OooO0O0 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final C7865OyIbF7L6XB o0000OOO;
    public Wja3o2vx62 o0000OOo;

    public /* synthetic */ C7910BsUTWEAMAI(C7783OooO0O0 oooO0O0, C7865OyIbF7L6XB oyIbF7L6XB, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0O0;
        this.o0000OOO = oyIbF7L6XB;
    }

    public final void dispose() {
        switch (this.o0000OO0) {
            case 0:
                Wja3o2vx62 wja3o2vx62 = this.o0000OOo;
                this.o0000OOo = DisposableHelper.DISPOSED;
                wja3o2vx62.dispose();
                return;
            default:
                Wja3o2vx62 wja3o2vx622 = this.o0000OOo;
                this.o0000OOo = DisposableHelper.DISPOSED;
                wja3o2vx622.dispose();
                return;
        }
    }

    public final boolean isDisposed() {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOo.isDisposed();
            default:
                return this.o0000OOo.isDisposed();
        }
    }

    public void onComplete() {
        this.o0000OO.onComplete();
    }

    public final void onError(Throwable th) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.onError(th);
                return;
            default:
                this.o0000OO.onError(th);
                return;
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        switch (this.o0000OO0) {
            case 0:
                if (DisposableHelper.validate(this.o0000OOo, wja3o2vx62)) {
                    this.o0000OOo = wja3o2vx62;
                    this.o0000OO.onSubscribe(this);
                    return;
                }
                return;
            default:
                if (DisposableHelper.validate(this.o0000OOo, wja3o2vx62)) {
                    this.o0000OOo = wja3o2vx62;
                    this.o0000OO.onSubscribe(this);
                    return;
                }
                return;
        }
    }

    public final void onSuccess(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C7783OooO0O0 oooO0O0 = this.o0000OO;
                try {
                    if (this.o0000OOO.test(obj)) {
                        oooO0O0.onSuccess(obj);
                        return;
                    } else {
                        oooO0O0.onComplete();
                        return;
                    }
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    oooO0O0.onError(th);
                    return;
                }
            default:
                C7783OooO0O0 oooO0O02 = this.o0000OO;
                try {
                    if (this.o0000OOO.test(obj)) {
                        oooO0O02.onSuccess(obj);
                        return;
                    } else {
                        oooO0O02.onComplete();
                        return;
                    }
                } catch (Throwable th2) {
                    DxDJysLV5r.OooOoo0(th2);
                    oooO0O02.onError(th2);
                    return;
                }
        }
    }
}
