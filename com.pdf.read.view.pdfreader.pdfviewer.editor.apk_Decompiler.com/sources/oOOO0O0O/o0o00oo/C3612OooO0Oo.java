package oOOO0O0O.o0O00OO;

import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4727OooO00o;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00OO.OooO0Oo  reason: case insensitive filesystem */
public final class C3612OooO0Oo {
    private C4727OooO00o encoder;
    private C4724BsUTWEAMAI key;
    private C3628OooOoo0 toEncode;

    public final void DxDJysLV5r(C4724BsUTWEAMAI bsUTWEAMAI, C4727OooO00o oooO00o, C3628OooOoo0 oooOoo0) {
        this.key = bsUTWEAMAI;
        this.encoder = oooO00o;
        this.toEncode = oooOoo0;
    }

    public final void HISPj7KHQ7() {
        this.key = null;
        this.encoder = null;
        this.toEncode = null;
    }

    public final void Wja3o2vx62(C3613OooO0o0 oooO0o0, C4731SJowARcXwM sJowARcXwM) {
        try {
            ((C3616OooOO0o) oooO0o0).HISPj7KHQ7().OooOOo0(this.key, new cWbN6pumKk(this.encoder, this.toEncode, sJowARcXwM));
        } finally {
            this.toEncode.BsUTWEAMAI();
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.toEncode != null;
    }
}
