package oOOO0O0O.OooOoO0;

import android.view.Menu;
import android.view.MenuItem;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.OooOo0O.cWbN6pumKk;
import oOOO0O0O.OooOoo.C0479BsUTWEAMAI;
import oOOO0O0O.OooOoo.C0483Wja3o2vx62;
import oOOO0O0O.OooOoo.C0484eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooOoO0.OooO0o0  reason: case insensitive filesystem */
public final class C0465OooO0o0 implements C0483Wja3o2vx62 {
    public final /* synthetic */ OooOO0O HISPj7KHQ7;
    private C0483Wja3o2vx62 mWrapped;

    public C0465OooO0o0(OooOO0O oooOO0O, C0483Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = oooOO0O;
        this.mWrapped = wja3o2vx62;
    }

    public final void DxDJysLV5r(C0484eyd3OXAZgV eyd3oxazgv) {
        this.mWrapped.DxDJysLV5r(eyd3oxazgv);
        OooOO0O oooOO0O = this.HISPj7KHQ7;
        if (oooOO0O.o0000OO != null) {
            oooOO0O.o000O000.getDecorView().removeCallbacks(oooOO0O.o000);
        }
        if (oooOO0O.o0000OOO != null) {
            cWbN6pumKk cwbn6pumkk = oooOO0O.o0000OoO;
            if (cwbn6pumkk != null) {
                cwbn6pumkk.Wja3o2vx62();
            }
            cWbN6pumKk HISPj7KHQ72 = C0456R7N8DF4OVS.HISPj7KHQ7(oooOO0O.o0000OOO);
            HISPj7KHQ72.HISPj7KHQ7(0.0f);
            oooOO0O.o0000OoO = HISPj7KHQ72;
            HISPj7KHQ72.eyd3OXAZgV(new OooO0OO(this, 1));
        }
        oooOO0O.o0000OO0 = null;
    }

    public final boolean HISPj7KHQ7(C0484eyd3OXAZgV eyd3oxazgv, MenuItem menuItem) {
        return this.mWrapped.HISPj7KHQ7(eyd3oxazgv, menuItem);
    }

    public final boolean Wja3o2vx62(C0479BsUTWEAMAI bsUTWEAMAI, Menu menu) {
        return this.mWrapped.Wja3o2vx62(bsUTWEAMAI, menu);
    }

    public final boolean eyd3OXAZgV(C0484eyd3OXAZgV eyd3oxazgv, Menu menu) {
        return this.mWrapped.eyd3OXAZgV(eyd3oxazgv, menu);
    }
}
