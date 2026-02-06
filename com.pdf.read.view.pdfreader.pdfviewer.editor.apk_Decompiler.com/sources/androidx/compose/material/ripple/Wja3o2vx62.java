package androidx.compose.material.ripple;

import java.util.Map;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.o000000.OooO;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oo000o.SJowARcXwM;

public final class Wja3o2vx62 extends SJowARcXwM implements C3055OoooooO {
    private final boolean bounded;
    private final o00000O color;
    private final float radius;
    private final o00000O rippleAlpha;
    /* access modifiers changed from: private */
    public final OooO ripples = new OooO();

    public Wja3o2vx62(boolean z, float f, C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2) {
        super(oooo0oO2, z);
        this.bounded = z;
        this.radius = f;
        this.color = oooo0oO;
        this.rippleAlpha = oooo0oO2;
    }

    public final void BsUTWEAMAI(C0935OooO0o oooO0o, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooO0o, "interaction");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        for (Map.Entry value : this.ripples.entrySet()) {
            ((DxDJysLV5r) value.getValue()).R7N8DF4OVS();
        }
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this.bounded ? new eyd3OXAZgV(oooO0o.HISPj7KHQ7()) : null, this.radius, this.bounded);
        this.ripples.put(oooO0o, dxDJysLV5r);
        HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new CommonRippleIndicationInstance$addRipple$2(dxDJysLV5r, this, oooO0o, (C9872eyd3OXAZgV<? super CommonRippleIndicationInstance$addRipple$2>) null), 3);
    }

    public final void DxDJysLV5r() {
        this.ripples.clear();
    }

    public final void HISPj7KHQ7() {
    }

    public final void Wja3o2vx62() {
        this.ripples.clear();
    }

    public final void cWbN6pumKk(C0935OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "interaction");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.ripples.get(oooO0o);
        if (dxDJysLV5r != null) {
            dxDJysLV5r.R7N8DF4OVS();
        }
    }

    public final void eyd3OXAZgV(C1200OooO0oO oooO0oO) {
        long OooO0oo = ((OooOO0O) this.color.getValue()).OooO0oo();
        oooO0oO.DxDJysLV5r();
        R7N8DF4OVS(oooO0oO, this.radius, OooO0oo);
        for (Map.Entry value : this.ripples.entrySet()) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) value.getValue();
            float DxDJysLV5r = ((oOOO0O0O.oo000o.eyd3OXAZgV) this.rippleAlpha.getValue()).DxDJysLV5r();
            if (DxDJysLV5r != 0.0f) {
                dxDJysLV5r.BsUTWEAMAI(oooO0oO, OooOO0O.OyIbF7L6XB(OooO0oo, DxDJysLV5r));
            }
        }
    }
}
