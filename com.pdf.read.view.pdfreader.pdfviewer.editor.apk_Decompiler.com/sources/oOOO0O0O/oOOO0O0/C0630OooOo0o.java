package oOOO0O0O.Oooo0o0;

import android.view.Window;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooOOOO;

/* renamed from: oOOO0O0O.Oooo0o0.OooOo0o  reason: case insensitive filesystem */
public final class C0630OooOo0o implements OooOOOO {
    public final /* synthetic */ OooOo o0000OO0;

    public C0630OooOo0o(OooOo oooOo) {
        this.o0000OO0 = oooOo;
    }

    public final boolean BsUTWEAMAI(C0744OooO0Oo oooO0Oo) {
        Window.Callback callback;
        if (oooO0Oo != oooO0Oo.OooO()) {
            return true;
        }
        OooOo oooOo = this.o0000OO0;
        if (!oooOo.o0000oOo || (callback = oooOo.o0000OOo.getCallback()) == null || oooOo.o000OoO) {
            return true;
        }
        callback.onMenuOpened(108, oooO0Oo);
        return true;
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        C0744OooO0Oo OooO = oooO0Oo.OooO();
        boolean z2 = OooO != oooO0Oo;
        if (z2) {
            oooO0Oo = OooO;
        }
        OooOo oooOo = this.o0000OO0;
        C0629OooOo0O Oooo00o = oooOo.Oooo00o(oooO0Oo);
        if (Oooo00o == null) {
            return;
        }
        if (z2) {
            oooOo.OooOoO0(Oooo00o.HISPj7KHQ7, Oooo00o, OooO);
            oooOo.OooOoOO(Oooo00o, true);
            return;
        }
        oooOo.OooOoOO(Oooo00o, z);
    }
}
