package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.WindowInsets;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.o00o0O  reason: case insensitive filesystem */
public class C1569o00o0O extends oo000o {
    public final WindowInsets.Builder Wja3o2vx62;

    public C1569o00o0O() {
        this.Wja3o2vx62 = o00Ooo.BsUTWEAMAI();
    }

    public void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv) {
        this.Wja3o2vx62.setStableInsets(eyd3oxazgv.DxDJysLV5r());
    }

    public void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        this.Wja3o2vx62.setMandatorySystemGestureInsets(eyd3oxazgv.DxDJysLV5r());
    }

    public void R7N8DF4OVS(eyd3OXAZgV eyd3oxazgv) {
        this.Wja3o2vx62.setSystemGestureInsets(eyd3oxazgv.DxDJysLV5r());
    }

    public void SJowARcXwM(eyd3OXAZgV eyd3oxazgv) {
        this.Wja3o2vx62.setTappableElementInsets(eyd3oxazgv.DxDJysLV5r());
    }

    public oo0o0Oo Wja3o2vx62() {
        HISPj7KHQ7();
        oo0o0Oo OooOOO = oo0o0Oo.OooOOO((View) null, this.Wja3o2vx62.build());
        OooOOO.OooOO0(this.HISPj7KHQ7);
        return OooOOO;
    }

    public void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv) {
        this.Wja3o2vx62.setSystemWindowInsets(eyd3oxazgv.DxDJysLV5r());
    }

    public C1569o00o0O(oo0o0Oo oo0o0oo) {
        super(oo0o0oo);
        WindowInsets.Builder builder;
        WindowInsets OooOOO0 = oo0o0oo.OooOOO0();
        if (OooOOO0 != null) {
            builder = o00Ooo.R7N8DF4OVS(OooOOO0);
        } else {
            builder = o00Ooo.BsUTWEAMAI();
        }
        this.Wja3o2vx62 = builder;
    }
}
