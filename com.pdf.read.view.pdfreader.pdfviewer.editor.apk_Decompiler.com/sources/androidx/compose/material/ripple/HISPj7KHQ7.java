package androidx.compose.material.ripple;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oo000o.BsUTWEAMAI;
import oOOO0O0O.oo000o.DxDJysLV5r;
import oOOO0O0O.oo000o.SJowARcXwM;
import oOOO0O0O.oo000o.cWbN6pumKk;
import oOOO0O0O.oo000o.eyd3OXAZgV;

public final class HISPj7KHQ7 extends SJowARcXwM implements C3055OoooooO {
    private final boolean bounded;
    private final o00000O color;
    private final C3036Oooo0oO invalidateTick$delegate;
    private final Function0<Unit> onInvalidateRipple = new AndroidRippleIndicationInstance$onInvalidateRipple$1(this);
    private final float radius;
    private final o00000O rippleAlpha;
    private final BsUTWEAMAI rippleContainer;
    private final C3036Oooo0oO rippleHostView$delegate;
    private int rippleRadius = -1;
    private long rippleSize = R7N8DF4OVS.Zero;

    public HISPj7KHQ7(boolean z, float f, C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2, BsUTWEAMAI bsUTWEAMAI) {
        super(oooo0oO2, z);
        this.bounded = z;
        this.radius = f;
        this.color = oooo0oO;
        this.rippleAlpha = oooo0oO2;
        this.rippleContainer = bsUTWEAMAI;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.rippleHostView$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
        this.invalidateTick$delegate = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
    }

    public static final void OyIbF7L6XB(HISPj7KHQ7 hISPj7KHQ7, boolean z) {
        hISPj7KHQ7.invalidateTick$delegate.setValue(Boolean.valueOf(z));
    }

    public final void BsUTWEAMAI(C0935OooO0o oooO0o, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooO0o, "interaction");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        cWbN6pumKk Wja3o2vx62 = this.rippleContainer.Wja3o2vx62(this);
        Wja3o2vx62.Wja3o2vx62(oooO0o, this.bounded, this.rippleSize, this.rippleRadius, ((OooOO0O) this.color.getValue()).OooO0oo(), ((eyd3OXAZgV) this.rippleAlpha.getValue()).DxDJysLV5r(), this.onInvalidateRipple);
        OooO0O0(Wja3o2vx62);
    }

    public final void DxDJysLV5r() {
        this.rippleContainer.HISPj7KHQ7(this);
    }

    public final void HISPj7KHQ7() {
    }

    public final boolean OooO00o() {
        return ((Boolean) this.invalidateTick$delegate.getValue()).booleanValue();
    }

    public final void OooO0O0(cWbN6pumKk cwbn6pumkk) {
        this.rippleHostView$delegate.setValue(cwbn6pumkk);
    }

    public final void Wja3o2vx62() {
        this.rippleContainer.HISPj7KHQ7(this);
    }

    public final void cWbN6pumKk(C0935OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "interaction");
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.rippleHostView$delegate.getValue();
        if (cwbn6pumkk != null) {
            cwbn6pumkk.DxDJysLV5r();
        }
    }

    public final void eyd3OXAZgV(C1200OooO0oO oooO0oO) {
        this.rippleSize = oooO0oO.SJowARcXwM();
        this.rippleRadius = Float.isNaN(this.radius) ? C8275HISPj7KHQ7.OoooOO0(DxDJysLV5r.HISPj7KHQ7(oooO0oO, this.bounded, oooO0oO.SJowARcXwM())) : oooO0oO.OooOo00(this.radius);
        long OooO0oo = ((OooOO0O) this.color.getValue()).OooO0oo();
        float DxDJysLV5r = ((eyd3OXAZgV) this.rippleAlpha.getValue()).DxDJysLV5r();
        oooO0oO.DxDJysLV5r();
        R7N8DF4OVS(oooO0oO, this.radius, OooO0oo);
        OooO0o HISPj7KHQ7 = ((C1287Wja3o2vx62) oooO0oO.OoooO0()).HISPj7KHQ7();
        OooO00o();
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.rippleHostView$delegate.getValue();
        if (cwbn6pumkk != null) {
            cwbn6pumkk.BsUTWEAMAI(oooO0oO.SJowARcXwM(), this.rippleRadius, OooO0oo, DxDJysLV5r);
            cwbn6pumkk.draw(C1123eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7));
        }
    }
}
