package oOOO0O0O.Ooooooo;

import androidx.compose.foundation.relocation.HISPj7KHQ7;
import androidx.compose.ui.node.R7N8DF4OVS;
import com.ironsource.e9;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.OooOo00;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooooo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C1065Wja3o2vx62 implements Wja3o2vx62, OooOo00 {
    private final C1066eyd3OXAZgV defaultParent;
    private C1174OooO0Oo layoutCoordinates;
    private C1066eyd3OXAZgV localParent;

    public C1065Wja3o2vx62(C1063HISPj7KHQ7 hISPj7KHQ7) {
        this.defaultParent = hISPj7KHQ7;
    }

    public final C1066eyd3OXAZgV OooO0O0() {
        C1066eyd3OXAZgV eyd3oxazgv = this.localParent;
        return eyd3oxazgv == null ? this.defaultParent : eyd3oxazgv;
    }

    public final void OooO0oo(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, e9.f);
        this.layoutCoordinates = oooO0Oo;
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        this.localParent = (C1066eyd3OXAZgV) dxDJysLV5r.R7N8DF4OVS(HISPj7KHQ7.HISPj7KHQ7());
    }

    public final C1174OooO0Oo SJowARcXwM() {
        C1174OooO0Oo oooO0Oo = this.layoutCoordinates;
        if (oooO0Oo == null || !((R7N8DF4OVS) oooO0Oo).o00000Oo()) {
            return null;
        }
        return oooO0Oo;
    }
}
