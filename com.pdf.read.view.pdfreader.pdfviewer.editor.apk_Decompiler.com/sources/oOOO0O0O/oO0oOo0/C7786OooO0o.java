package oOOO0O0O.oO0OOO0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOO0.OooO0o  reason: case insensitive filesystem */
public abstract class C7786OooO0o implements C7789OooO0oo {
    public abstract void HISPj7KHQ7(C7781OooO oooO);

    public final void subscribe(C7781OooO oooO) {
        C7880Wja3o2vx62.Wja3o2vx62(oooO, "observer is null");
        try {
            HISPj7KHQ7(oooO);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
