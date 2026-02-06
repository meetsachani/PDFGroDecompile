package oOOO0O0O.oO0OoO0;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7786OooO0o;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OoO0.OooO00o  reason: case insensitive filesystem */
public final class C7945OooO00o extends C7786OooO0o {
    public final Iterable o0000OO0;

    public C7945OooO00o(Iterable iterable) {
        this.o0000OO0 = iterable;
    }

    public final void HISPj7KHQ7(C7781OooO oooO) {
        try {
            Iterator it2 = this.o0000OO0.iterator();
            try {
                if (!it2.hasNext()) {
                    EmptyDisposable.complete(oooO);
                    return;
                }
                C7953OyIbF7L6XB oyIbF7L6XB = new C7953OyIbF7L6XB(oooO, it2);
                oooO.onSubscribe(oyIbF7L6XB);
                if (!oyIbF7L6XB.o0000OOo) {
                    while (!oyIbF7L6XB.o0000OOO) {
                        try {
                            Object next = oyIbF7L6XB.o0000OO.next();
                            C7880Wja3o2vx62.Wja3o2vx62(next, "The iterator returned a null value");
                            oyIbF7L6XB.o0000OO0.onNext(next);
                            if (!oyIbF7L6XB.o0000OOO) {
                                try {
                                    if (!oyIbF7L6XB.o0000OO.hasNext()) {
                                        if (!oyIbF7L6XB.o0000OOO) {
                                            oyIbF7L6XB.o0000OO0.onComplete();
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th) {
                                    DxDJysLV5r.OooOoo0(th);
                                    oyIbF7L6XB.o0000OO0.onError(th);
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            DxDJysLV5r.OooOoo0(th2);
                            oyIbF7L6XB.o0000OO0.onError(th2);
                            return;
                        }
                    }
                }
            } catch (Throwable th3) {
                DxDJysLV5r.OooOoo0(th3);
                EmptyDisposable.error(th3, oooO);
            }
        } catch (Throwable th4) {
            DxDJysLV5r.OooOoo0(th4);
            EmptyDisposable.error(th4, oooO);
        }
    }
}
