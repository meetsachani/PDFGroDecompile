package oOOO0O0O.Ooooo0o;

import android.view.View;
import android.widget.Magnifier;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.Ooooo0o.OooOo0  reason: case insensitive filesystem */
public final class C0898OooOo0 implements C0896OooOOo0 {
    public static final C0898OooOo0 HISPj7KHQ7 = new Object();
    private static final boolean canUpdateZoom = true;

    public final C0894OooOOOo HISPj7KHQ7(OooOO0 oooOO0, View view, C1491Wja3o2vx62 wja3o2vx62, float f) {
        C8255OooO0o0.OooOOO0(oooOO0, "style");
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        if (oooOO0.equals(OooOO0.TextDefault)) {
            return new C0895OooOOo(new Magnifier(view));
        }
        long OoooOOo = wja3o2vx62.OoooOOo(oooOO0.BsUTWEAMAI());
        float Oooo = wja3o2vx62.Oooo(oooOO0.eyd3OXAZgV());
        float Oooo2 = wja3o2vx62.Oooo(oooOO0.DxDJysLV5r());
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (OoooOOo != R7N8DF4OVS.Unspecified) {
            builder.setSize(C8275HISPj7KHQ7.OoooOO0(R7N8DF4OVS.cWbN6pumKk(OoooOOo)), C8275HISPj7KHQ7.OoooOO0(R7N8DF4OVS.BsUTWEAMAI(OoooOOo)));
        }
        if (!Float.isNaN(Oooo)) {
            builder.setCornerRadius(Oooo);
        }
        if (!Float.isNaN(Oooo2)) {
            builder.setElevation(Oooo2);
        }
        if (!Float.isNaN(f)) {
            builder.setInitialZoom(f);
        }
        builder.setClippingEnabled(oooOO0.Wja3o2vx62());
        Magnifier build = builder.build();
        C8255OooO0o0.OooOO0o(build, "Builder(view).run {\n    …    build()\n            }");
        return new C0895OooOOo(build);
    }

    public final boolean Wja3o2vx62() {
        return canUpdateZoom;
    }
}
