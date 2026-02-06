package oOOO0O0O.oO0Oo0O;

import io.reactivex.disposables.HISPj7KHQ7;
import java.util.concurrent.Callable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0Oo0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7907eyd3OXAZgV extends C7780HISPj7KHQ7 {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7907eyd3OXAZgV(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void DxDJysLV5r(C7801Wja3o2vx62 wja3o2vx62) {
        switch (this.o0000OO0) {
            case 0:
                Wja3o2vx62 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(C7880Wja3o2vx62.Wja3o2vx62);
                wja3o2vx62.onSubscribe(HISPj7KHQ7);
                try {
                    ((C7864HISPj7KHQ7) this.o0000OO).run();
                    if (!HISPj7KHQ7.isDisposed()) {
                        wja3o2vx62.onComplete();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    if (!HISPj7KHQ7.isDisposed()) {
                        wja3o2vx62.onError(th);
                        return;
                    } else {
                        DxDJysLV5r.OooOOo(th);
                        return;
                    }
                }
            default:
                Wja3o2vx62 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(C7880Wja3o2vx62.Wja3o2vx62);
                wja3o2vx62.onSubscribe(HISPj7KHQ72);
                try {
                    ((Callable) this.o0000OO).call();
                    if (!HISPj7KHQ72.isDisposed()) {
                        wja3o2vx62.onComplete();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    DxDJysLV5r.OooOoo0(th2);
                    if (!HISPj7KHQ72.isDisposed()) {
                        wja3o2vx62.onError(th2);
                        return;
                    } else {
                        DxDJysLV5r.OooOOo(th2);
                        return;
                    }
                }
        }
    }
}
