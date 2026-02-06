package oOOO0O0O.o00Ooo;

import androidx.compose.material.BsUTWEAMAI;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1098OooOo0;
import oOOO0O0O.o00000Oo.C1099OooOo0O;
import oOOO0O0O.o00000Oo.C1100OooOo0o;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1106OooOooO;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.OooOo00;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOO.C3551cWbN6pumKk;

/* renamed from: oOOO0O0O.o00Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2540DxDJysLV5r implements C1113Oooo0o {
    private final C1113Oooo0o cutoutShape;
    private final C2575Oooo000 fabPlacement;

    public C2540DxDJysLV5r(C1113Oooo0o oooo0o, C2575Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "fabPlacement");
        this.cutoutShape = oooo0o;
        this.fabPlacement = oooo000;
    }

    public final C1100OooOo0o HISPj7KHQ7(long j, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62) {
        cWbN6pumKk cwbn6pumkk;
        cWbN6pumKk cwbn6pumkk2;
        LayoutDirection layoutDirection2 = layoutDirection;
        C1491Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        C8255OooO0o0.OooOOO0(layoutDirection2, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "density");
        cWbN6pumKk HISPj7KHQ7 = C3595DxDJysLV5r.HISPj7KHQ7();
        HISPj7KHQ7.eyd3OXAZgV(new DxDJysLV5r(0.0f, 0.0f, R7N8DF4OVS.cWbN6pumKk(j), R7N8DF4OVS.BsUTWEAMAI(j)));
        cWbN6pumKk HISPj7KHQ72 = C3595DxDJysLV5r.HISPj7KHQ7();
        float Oooo = wja3o2vx622.Oooo(BsUTWEAMAI.BottomAppBarCutoutOffset);
        float f = ((float) 2) * Oooo;
        long SJowARcXwM = HISPj7KHQ7.SJowARcXwM(((float) this.fabPlacement.eyd3OXAZgV()) + f, ((float) this.fabPlacement.HISPj7KHQ7()) + f);
        float Wja3o2vx62 = ((float) this.fabPlacement.Wja3o2vx62()) - Oooo;
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(SJowARcXwM) + Wja3o2vx62;
        float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(SJowARcXwM) / 2.0f;
        float f2 = -BsUTWEAMAI;
        C1100OooOo0o HISPj7KHQ73 = this.cutoutShape.HISPj7KHQ7(SJowARcXwM, layoutDirection2, wja3o2vx622);
        if (HISPj7KHQ73 instanceof C1098OooOo0) {
            HISPj7KHQ72.eyd3OXAZgV(((C1098OooOo0) HISPj7KHQ73).HISPj7KHQ7());
        } else if (HISPj7KHQ73 instanceof C1099OooOo0O) {
            HISPj7KHQ72.DxDJysLV5r(((C1099OooOo0O) HISPj7KHQ73).HISPj7KHQ7());
        } else if (HISPj7KHQ73 instanceof OooOo00) {
            C1101OooOoO.HISPj7KHQ7(HISPj7KHQ72, ((OooOo00) HISPj7KHQ73).HISPj7KHQ7());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        HISPj7KHQ72.OooOO0o(Wja3o2vx62.BsUTWEAMAI(Wja3o2vx62, f2));
        if (C8255OooO0o0.OooO0o(this.cutoutShape, C3551cWbN6pumKk.Wja3o2vx62())) {
            float Oooo2 = wja3o2vx622.Oooo(BsUTWEAMAI.BottomAppBarRoundedEdgeRadius);
            float f3 = BsUTWEAMAI * BsUTWEAMAI;
            float f4 = -((float) Math.sqrt((double) (f3 - 0.0f)));
            float f5 = BsUTWEAMAI + f4;
            float f6 = Wja3o2vx62 + f5;
            float f7 = cWbN6pumKk - f5;
            float f8 = f4 - 1.0f;
            float f9 = (f8 * f8) + 0.0f;
            float f10 = f8 * f3;
            float f11 = f8;
            double d = (double) ((f9 - f3) * 0.0f * f3);
            cwbn6pumkk = HISPj7KHQ7;
            cWbN6pumKk cwbn6pumkk3 = HISPj7KHQ72;
            float sqrt = (f10 - ((float) Math.sqrt(d))) / f9;
            float sqrt2 = (f10 + ((float) Math.sqrt(d))) / f9;
            float sqrt3 = (float) Math.sqrt((double) (f3 - (sqrt * sqrt)));
            float sqrt4 = (float) Math.sqrt((double) (f3 - (sqrt2 * sqrt2)));
            Pair pair = sqrt3 < sqrt4 ? new Pair(Float.valueOf(sqrt), Float.valueOf(sqrt3)) : new Pair(Float.valueOf(sqrt2), Float.valueOf(sqrt4));
            float floatValue = ((Number) pair.component1()).floatValue();
            float floatValue2 = ((Number) pair.component2()).floatValue();
            if (floatValue < f11) {
                floatValue2 = -floatValue2;
            }
            Pair pair2 = new Pair(Float.valueOf(floatValue), Float.valueOf(floatValue2));
            float floatValue3 = ((Number) pair2.component1()).floatValue() + BsUTWEAMAI;
            float floatValue4 = ((Number) pair2.component2()).floatValue() - 0.0f;
            cwbn6pumkk2 = cwbn6pumkk3;
            cwbn6pumkk2.OooO0OO(f6 - Oooo2, 0.0f);
            cwbn6pumkk2.OooO0o0(f6 - 1.0f, 0.0f, Wja3o2vx62 + floatValue3, floatValue4);
            cwbn6pumkk2.OooO0O0(cWbN6pumKk - floatValue3, floatValue4);
            cwbn6pumkk2.OooO0o0(f7 + 1.0f, 0.0f, Oooo2 + f7, 0.0f);
            cwbn6pumkk2.BsUTWEAMAI();
        } else {
            cwbn6pumkk = HISPj7KHQ7;
            cwbn6pumkk2 = HISPj7KHQ72;
        }
        cwbn6pumkk2.OooO0Oo(cwbn6pumkk, cwbn6pumkk2, C1106OooOooO.Difference);
        return new OooOo00(cwbn6pumkk2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2540DxDJysLV5r)) {
            return false;
        }
        C2540DxDJysLV5r dxDJysLV5r = (C2540DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.cutoutShape, dxDJysLV5r.cutoutShape) && C8255OooO0o0.OooO0o(this.fabPlacement, dxDJysLV5r.fabPlacement);
    }

    public final int hashCode() {
        return this.fabPlacement.hashCode() + (this.cutoutShape.hashCode() * 31);
    }

    public final String toString() {
        return "BottomAppBarCutoutShape(cutoutShape=" + this.cutoutShape + ", fabPlacement=" + this.fabPlacement + ')';
    }
}
