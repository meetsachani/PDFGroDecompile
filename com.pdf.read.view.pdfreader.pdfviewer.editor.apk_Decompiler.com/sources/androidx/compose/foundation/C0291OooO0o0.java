package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooO0O0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.foundation.OooO0o0  reason: case insensitive filesystem */
public final class C0291OooO0o0 implements BsUTWEAMAI {
    private final boolean isReversed;
    private final boolean isVertical;
    private final OooOOO overscrollEffect;
    private final C0290OooO0Oo scrollerState;

    public C0291OooO0o0(C0290OooO0Oo oooO0Oo, boolean z, boolean z2, OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "scrollerState");
        C8255OooO0o0.OooOOO0(oooOOO, "overscrollEffect");
        this.scrollerState = oooO0Oo;
        this.isReversed = z;
        this.isVertical = z2;
        this.overscrollEffect = oooOOO;
    }

    public final int BsUTWEAMAI(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        return oooO0O0.DxDJysLV5r(i);
    }

    public final oOOO0O0O.o0000OO.OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C5505OooOOO0.o000oOoO(j, this.isVertical ? Orientation.Vertical : Orientation.Horizontal);
        int i = Integer.MAX_VALUE;
        int SJowARcXwM = this.isVertical ? Integer.MAX_VALUE : C1483HISPj7KHQ7.SJowARcXwM(j);
        if (this.isVertical) {
            i = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        }
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(j, 0, i, 0, SJowARcXwM, 5));
        int OooOoOO = cWbN6pumKk.OooOoOO();
        int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        if (OooOoOO > OyIbF7L6XB) {
            OooOoOO = OyIbF7L6XB;
        }
        int OooO0oO = cWbN6pumKk.OooO0oO();
        int SJowARcXwM2 = C1483HISPj7KHQ7.SJowARcXwM(j);
        if (OooO0oO > SJowARcXwM2) {
            OooO0oO = SJowARcXwM2;
        }
        int OooO0oO2 = cWbN6pumKk.OooO0oO() - OooO0oO;
        int OooOoOO2 = cWbN6pumKk.OooOoOO() - OooOoOO;
        if (!this.isVertical) {
            OooO0oO2 = OooOoOO2;
        }
        this.overscrollEffect.setEnabled(OooO0oO2 != 0);
        return oooOOOo.OooOooo(OooOoOO, OooO0oO, HISPj7KHQ7.BsUTWEAMAI(), new ScrollingLayoutModifier$measure$1(this, OooO0oO2, cWbN6pumKk));
    }

    public final boolean OooO0O0() {
        return this.isVertical;
    }

    public final int OyIbF7L6XB(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        return oooO0O0.BsUTWEAMAI(i);
    }

    public final C0290OooO0Oo R7N8DF4OVS() {
        return this.scrollerState;
    }

    public final boolean SJowARcXwM() {
        return this.isReversed;
    }

    public final int cWbN6pumKk(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        return oooO0O0.eyd3OXAZgV(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0291OooO0o0)) {
            return false;
        }
        C0291OooO0o0 oooO0o0 = (C0291OooO0o0) obj;
        return C8255OooO0o0.OooO0o(this.scrollerState, oooO0o0.scrollerState) && this.isReversed == oooO0o0.isReversed && this.isVertical == oooO0o0.isVertical && C8255OooO0o0.OooO0o(this.overscrollEffect, oooO0o0.overscrollEffect);
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        C8255OooO0o0.OooOOO0(oooO0O0, "measurable");
        return oooO0O0.HISPj7KHQ7(i);
    }

    public final int hashCode() {
        int hashCode = this.scrollerState.hashCode() * 31;
        boolean z = this.isReversed;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (hashCode + (z ? 1 : 0)) * 31;
        boolean z3 = this.isVertical;
        if (!z3) {
            z2 = z3;
        }
        return this.overscrollEffect.hashCode() + ((i + (z2 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return "ScrollingLayoutModifier(scrollerState=" + this.scrollerState + ", isReversed=" + this.isReversed + ", isVertical=" + this.isVertical + ", overscrollEffect=" + this.overscrollEffect + ')';
    }
}
