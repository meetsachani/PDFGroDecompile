package oOOO0O0O.Oooo0o0;

import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;

public final class OooOOO0 implements C0583Wja3o2vx62 {
    private C0583Wja3o2vx62 mWrapped;
    public final /* synthetic */ OooOo o0000OO0;

    public OooOOO0(OooOo oooOo, C0583Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = oooOo;
        this.mWrapped = wja3o2vx62;
    }

    public final boolean DxDJysLV5r(C0585eyd3OXAZgV eyd3oxazgv, Menu menu) {
        ViewGroup viewGroup = this.o0000OO0.o0000oOO;
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1542Oooo0oo.eyd3OXAZgV(viewGroup);
        return this.mWrapped.DxDJysLV5r(eyd3oxazgv, menu);
    }

    public final boolean HISPj7KHQ7(C0585eyd3OXAZgV eyd3oxazgv, MenuItem menuItem) {
        return this.mWrapped.HISPj7KHQ7(eyd3oxazgv, menuItem);
    }

    public final void Wja3o2vx62(C0585eyd3OXAZgV eyd3oxazgv) {
        this.mWrapped.Wja3o2vx62(eyd3oxazgv);
        OooOo oooOo = this.o0000OO0;
        if (oooOo.o0000o0o != null) {
            oooOo.o0000OOo.getDecorView().removeCallbacks(oooOo.o0000o);
        }
        if (oooOo.o0000o0O != null) {
            C1552OoooOoo ooooOoo = oooOo.o0000oO0;
            if (ooooOoo != null) {
                ooooOoo.Wja3o2vx62();
            }
            C1552OoooOoo Wja3o2vx62 = C1550OoooOo0.Wja3o2vx62(oooOo.o0000o0O);
            Wja3o2vx62.HISPj7KHQ7(0.0f);
            oooOo.o0000oO0 = Wja3o2vx62;
            Wja3o2vx62.OyIbF7L6XB(new OooOO0(this, 2));
        }
        OooO0O0 oooO0O0 = oooOo.o0000Oo0;
        if (oooO0O0 != null) {
            oooO0O0.onSupportActionModeFinished(oooOo.o0000o0);
        }
        oooOo.o0000o0 = null;
        ViewGroup viewGroup = oooOo.o0000oOO;
        int i = C1550OoooOo0.HISPj7KHQ7;
        C1542Oooo0oo.eyd3OXAZgV(viewGroup);
        oooOo.OoooOO0();
    }

    public final boolean eyd3OXAZgV(C0585eyd3OXAZgV eyd3oxazgv, Menu menu) {
        return this.mWrapped.eyd3OXAZgV(eyd3oxazgv, menu);
    }
}
