package oOOO0O0O.oO0OOO0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0o.C7916OooO0Oo;

/* renamed from: oOOO0O0O.oO0OOO0.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C7798OyIbF7L6XB implements C7784OooO0OO {
    public static C7916OooO0Oo HISPj7KHQ7(Object obj) {
        C7880Wja3o2vx62.Wja3o2vx62(obj, "item is null");
        return new C7916OooO0Oo(obj);
    }

    public final void Wja3o2vx62(C7783OooO0O0 oooO0O0) {
        C7880Wja3o2vx62.Wja3o2vx62(oooO0O0, "observer is null");
        try {
            eyd3OXAZgV(oooO0O0);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void eyd3OXAZgV(C7783OooO0O0 oooO0O0);
}
