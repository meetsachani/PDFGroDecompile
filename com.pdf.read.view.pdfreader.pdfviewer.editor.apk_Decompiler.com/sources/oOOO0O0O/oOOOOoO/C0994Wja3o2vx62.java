package oOOO0O0O.OooooOo;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0994Wja3o2vx62 implements C0988Oooo0oo {
    private final C3036Oooo0oO insets$delegate;
    private final C3036Oooo0oO isVisible$delegate;
    private final String name;
    private final int type;

    public C0994Wja3o2vx62(int i, String str) {
        this.type = i;
        this.name = str;
        eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.BsUTWEAMAI;
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.insets$delegate = BsUTWEAMAI.cWbN6pumKk(eyd3oxazgv, oooo00o);
        this.isVisible$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
    }

    public final eyd3OXAZgV BsUTWEAMAI() {
        return (eyd3OXAZgV) this.insets$delegate.getValue();
    }

    public final int DxDJysLV5r(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return BsUTWEAMAI().Wja3o2vx62;
    }

    public final int HISPj7KHQ7(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return BsUTWEAMAI().eyd3OXAZgV;
    }

    public final int R7N8DF4OVS() {
        return this.type;
    }

    public final void SJowARcXwM(oo0o0Oo oo0o0oo, int i) {
        C8255OooO0o0.OooOOO0(oo0o0oo, "windowInsetsCompat");
        if (i == 0 || (i & this.type) != 0) {
            eyd3OXAZgV R7N8DF4OVS = oo0o0oo.R7N8DF4OVS(this.type);
            C8255OooO0o0.OooOOO0(R7N8DF4OVS, "<set-?>");
            this.insets$delegate.setValue(R7N8DF4OVS);
            this.isVisible$delegate.setValue(Boolean.valueOf(oo0o0oo.OooO(this.type)));
        }
    }

    public final int Wja3o2vx62(C1491Wja3o2vx62 wja3o2vx62, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return BsUTWEAMAI().HISPj7KHQ7;
    }

    public final boolean cWbN6pumKk() {
        return ((Boolean) this.isVisible$delegate.getValue()).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0994Wja3o2vx62)) {
            return false;
        }
        return this.type == ((C0994Wja3o2vx62) obj).type;
    }

    public final int eyd3OXAZgV(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return BsUTWEAMAI().DxDJysLV5r;
    }

    public final int hashCode() {
        return this.type;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append('(');
        sb.append(BsUTWEAMAI().HISPj7KHQ7);
        sb.append(", ");
        sb.append(BsUTWEAMAI().Wja3o2vx62);
        sb.append(", ");
        sb.append(BsUTWEAMAI().eyd3OXAZgV);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0Oo(sb, BsUTWEAMAI().DxDJysLV5r, ')');
    }
}
