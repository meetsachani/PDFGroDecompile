package oOOO0O0O.oO0OOO0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOO0.OooOOOO  reason: case insensitive filesystem */
public abstract class C7795OooOOOO implements C7797OooOOo0 {
    public final void HISPj7KHQ7(C7796OooOOOo oooOOOo) {
        C7880Wja3o2vx62.Wja3o2vx62(oooOOOo, "observer is null");
        try {
            Wja3o2vx62(oooOOOo);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void Wja3o2vx62(C7796OooOOOo oooOOOo);
}
