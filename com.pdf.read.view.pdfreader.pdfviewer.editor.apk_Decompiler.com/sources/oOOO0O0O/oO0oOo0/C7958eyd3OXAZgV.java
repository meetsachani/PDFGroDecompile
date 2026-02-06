package oOOO0O0O.oO0OoO0;

import io.reactivex.internal.disposables.DisposableHelper;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO0OoO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7958eyd3OXAZgV implements C7781OooO, Wja3o2vx62 {
    public final C7865OyIbF7L6XB o0000OO;
    public final C7796OooOOOo o0000OO0;
    public Wja3o2vx62 o0000OOO;
    public boolean o0000OOo;

    public C7958eyd3OXAZgV(C7796OooOOOo oooOOOo, C7865OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oooOOOo;
        this.o0000OO = oyIbF7L6XB;
    }

    public final void dispose() {
        this.o0000OOO.dispose();
    }

    public final boolean isDisposed() {
        return this.o0000OOO.isDisposed();
    }

    public final void onComplete() {
        if (!this.o0000OOo) {
            this.o0000OOo = true;
            this.o0000OO0.onSuccess(Boolean.FALSE);
        }
    }

    public final void onError(Throwable th) {
        if (this.o0000OOo) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.o0000OOo = true;
        this.o0000OO0.onError(th);
    }

    public final void onNext(Object obj) {
        if (!this.o0000OOo) {
            try {
                if (this.o0000OO.test(obj)) {
                    this.o0000OOo = true;
                    this.o0000OOO.dispose();
                    this.o0000OO0.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                this.o0000OOO.dispose();
                onError(th);
            }
        }
    }

    public final void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.o0000OOO, wja3o2vx62)) {
            this.o0000OOO = wja3o2vx62;
            this.o0000OO0.onSubscribe(this);
        }
    }
}
