package oOOO0O0O.oO0Oo0o;

import io.reactivex.disposables.HISPj7KHQ7;
import java.util.concurrent.Callable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Oo0o.SJowARcXwM  reason: case insensitive filesystem */
public final class C7921SJowARcXwM extends C7798OyIbF7L6XB implements Callable {
    public final Callable o0000OO0;

    public C7921SJowARcXwM(Callable callable) {
        this.o0000OO0 = callable;
    }

    public final Object call() {
        return this.o0000OO0.call();
    }

    public final void eyd3OXAZgV(C7783OooO0O0 oooO0O0) {
        Wja3o2vx62 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(C7880Wja3o2vx62.Wja3o2vx62);
        oooO0O0.onSubscribe(HISPj7KHQ7);
        if (!HISPj7KHQ7.isDisposed()) {
            try {
                Object call = this.o0000OO0.call();
                if (HISPj7KHQ7.isDisposed()) {
                    return;
                }
                if (call == null) {
                    oooO0O0.onComplete();
                } else {
                    oooO0O0.onSuccess(call);
                }
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                if (!HISPj7KHQ7.isDisposed()) {
                    oooO0O0.onError(th);
                } else {
                    DxDJysLV5r.OooOOo(th);
                }
            }
        }
    }
}
