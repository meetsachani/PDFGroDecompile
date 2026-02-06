package oOOO0O0O.oO0OOO0;

import io.reactivex.internal.operators.completable.HISPj7KHQ7;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7864HISPj7KHQ7;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0O.C7906cWbN6pumKk;
import oOOO0O0O.oO0Oo0o.C7913OooO00o;

/* renamed from: oOOO0O0O.oO0OOO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7780HISPj7KHQ7 implements C7803eyd3OXAZgV {
    public final C7798OyIbF7L6XB BsUTWEAMAI() {
        return new C7913OooO00o(this);
    }

    public abstract void DxDJysLV5r(C7801Wja3o2vx62 wja3o2vx62);

    public final HISPj7KHQ7 HISPj7KHQ7(C7780HISPj7KHQ7 hISPj7KHQ7) {
        C7880Wja3o2vx62.Wja3o2vx62(hISPj7KHQ7, "next is null");
        return new HISPj7KHQ7(this, hISPj7KHQ7, 0);
    }

    public final C7906cWbN6pumKk Wja3o2vx62(C7864HISPj7KHQ7 hISPj7KHQ7) {
        return new C7906cWbN6pumKk(this, C7880Wja3o2vx62.DxDJysLV5r, hISPj7KHQ7);
    }

    public final void eyd3OXAZgV(C7801Wja3o2vx62 wja3o2vx62) {
        C7880Wja3o2vx62.Wja3o2vx62(wja3o2vx62, "observer is null");
        try {
            DxDJysLV5r(wja3o2vx62);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            DxDJysLV5r.OooOOo(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
