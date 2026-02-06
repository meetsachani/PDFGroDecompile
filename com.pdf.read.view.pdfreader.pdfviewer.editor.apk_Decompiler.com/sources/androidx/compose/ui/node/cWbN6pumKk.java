package androidx.compose.ui.node;

import androidx.compose.ui.layout.BsUTWEAMAI;
import androidx.compose.ui.platform.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000Oo.C1086BsUTWEAMAI;
import oOOO0O0O.o00000Oo.C1102OooOoO0;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000Oo.OooOo;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.HISPj7KHQ7;
import oOOO0O0O.o0000OO.OooO00o;
import oOOO0O0O.o0000OOo.C1206OooOOoo;
import oOOO0O0O.o0000OOo.OooO;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk extends R7N8DF4OVS {
    private static final OooOo modifierBoundsPaint;
    private BsUTWEAMAI modifier;
    private C3036Oooo0oO modifierState;
    private boolean toBeReusedForSameModifier;
    private R7N8DF4OVS wrapped;

    static {
        C1086BsUTWEAMAI bsUTWEAMAI = new C1086BsUTWEAMAI();
        int i = OooOO0O.HISPj7KHQ7;
        bsUTWEAMAI.OooO0o0(OooOO0O.Blue);
        bsUTWEAMAI.OooOOO0(1.0f);
        bsUTWEAMAI.OooOOO(C1102OooOoO0.Stroke);
        modifierBoundsPaint = bsUTWEAMAI;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public cWbN6pumKk(R7N8DF4OVS r7n8df4ovs, BsUTWEAMAI bsUTWEAMAI) {
        super(r7n8df4ovs.o0ooOoO());
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "wrapped");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "modifier");
        this.wrapped = r7n8df4ovs;
        this.modifier = bsUTWEAMAI;
    }

    public final int BsUTWEAMAI(int i) {
        return o0000oOo().OyIbF7L6XB(this.wrapped.o0Oo0oo(), this.wrapped, i);
    }

    public final int DxDJysLV5r(int i) {
        return o0000oOo().BsUTWEAMAI(this.wrapped.o0Oo0oo(), this.wrapped, i);
    }

    public final int HISPj7KHQ7(int i) {
        return o0000oOo().eyd3OXAZgV(this.wrapped.o0Oo0oo(), this.wrapped, i);
    }

    public final void Oooo00O(long j, float f, Function1 function1) {
        super.Oooo00O(j, f, function1);
        R7N8DF4OVS o000000O = o000000O();
        if (o000000O == null || !o000000O.o00000o0()) {
            o000OO();
            oOOO0O0O.o0000OO.OooOo oooOo = C1187OooOoO0.HISPj7KHQ7;
            LayoutDirection layoutDirection = this.wrapped.o0Oo0oo().getLayoutDirection();
            int eyd3OXAZgV = C1187OooOoO0.parentWidth;
            LayoutDirection HISPj7KHQ7 = C1187OooOoO0.parentLayoutDirection;
            C1187OooOoO0.parentWidth = (int) (OooOO0O() >> 32);
            C1187OooOoO0.parentLayoutDirection = layoutDirection;
            o0OOO0o().eyd3OXAZgV();
            C1187OooOoO0.parentWidth = eyd3OXAZgV;
            C1187OooOoO0.parentLayoutDirection = HISPj7KHQ7;
        }
    }

    public final int Ooooooo(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "alignmentLine");
        if (o0OOO0o().DxDJysLV5r().containsKey(hISPj7KHQ7)) {
            Integer num = (Integer) o0OOO0o().DxDJysLV5r().get(hISPj7KHQ7);
            if (num != null) {
                return num.intValue();
            }
            return Integer.MIN_VALUE;
        }
        int OooO00o = this.wrapped.OooO00o(hISPj7KHQ7);
        if (OooO00o == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        o0000OOO(true);
        Oooo00O(o000OOo(), o000000o(), o0ooOOo());
        o0000OOO(false);
        return OooO00o + ((int) (hISPj7KHQ7 instanceof OooO00o ? this.wrapped.o000OOo() & 4294967295L : this.wrapped.o000OOo() >> 32));
    }

    public final C1186OooOoO cWbN6pumKk(long j) {
        OoooOO0(j);
        o0000OO(this.modifier.HISPj7KHQ7(this.wrapped.o0Oo0oo(), this.wrapped, j));
        C1206OooOOoo o0ooOO0 = o0ooOO0();
        if (o0ooOO0 != null) {
            o0ooOO0.eyd3OXAZgV(OooOO0O());
        }
        o0000O0();
        return this;
    }

    public final int eyd3OXAZgV(int i) {
        return o0000oOo().cWbN6pumKk(this.wrapped.o0Oo0oo(), this.wrapped, i);
    }

    public final void o000(R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "<set-?>");
        this.wrapped = r7n8df4ovs;
    }

    public final R7N8DF4OVS o000000() {
        return this.wrapped;
    }

    public final void o0000O(OooO0o oooO0o) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        this.wrapped.o00Oo0(oooO0o);
        if (((eyd3OXAZgV) OooO.HISPj7KHQ7(o0ooOoO())).getShowLayoutBounds()) {
            o00Ooo(oooO0o, modifierBoundsPaint);
        }
    }

    public final void o0000O0O() {
        super.o0000O0O();
        C3036Oooo0oO oooo0oO = this.modifierState;
        if (oooo0oO != null) {
            oooo0oO.setValue(this.modifier);
        }
    }

    public final BsUTWEAMAI o0000oO0() {
        return this.modifier;
    }

    public final boolean o0000oOO() {
        return this.toBeReusedForSameModifier;
    }

    public final BsUTWEAMAI o0000oOo() {
        C3036Oooo0oO oooo0oO = this.modifierState;
        if (oooo0oO == null) {
            oooo0oO = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(this.modifier, C3031Oooo00o.o0000Oo);
        }
        this.modifierState = oooo0oO;
        return (BsUTWEAMAI) oooo0oO.getValue();
    }

    public final void o0000oo() {
        super.o0000oo();
        this.wrapped.o0000OOo(this);
    }

    public final void o0000oo0(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "<set-?>");
        this.modifier = bsUTWEAMAI;
    }

    public final void o0000ooO(boolean z) {
        this.toBeReusedForSameModifier = z;
    }

    public final C1179OooOOOo o0Oo0oo() {
        return this.wrapped.o0Oo0oo();
    }
}
