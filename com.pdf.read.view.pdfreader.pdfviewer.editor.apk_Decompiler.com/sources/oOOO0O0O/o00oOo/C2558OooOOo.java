package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.OoooOoo.C0816OooOO0o;
import oOOO0O0O.Ooooo00.C0842OooO0oo;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00Ooo.OooOOo  reason: case insensitive filesystem */
public final class C2558OooOOo implements C2609o000oOoO {
    private final long disabledColor;
    private final long selectedColor;
    private final long unselectedColor;

    public C2558OooOOo(long j, long j2, long j3) {
        this.selectedColor = j;
        this.unselectedColor = j2;
        this.disabledColor = j3;
    }

    public final o00000O HISPj7KHQ7(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        o00000O o00000o;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1243421834);
        long j = !z ? this.disabledColor : !z2 ? this.unselectedColor : this.selectedColor;
        if (z) {
            dxDJysLV5r.o0ooOO0(-1052799218);
            o00000o = C0816OooOO0o.HISPj7KHQ7(j, OooO0O0.Oooo00o(100, 0, (C0842OooO0oo) null, 6), dxDJysLV5r, 48);
            dxDJysLV5r.OooOo(false);
        } else {
            dxDJysLV5r.o0ooOO0(-1052799113);
            o00000o = BsUTWEAMAI.OyIbF7L6XB(new OooOO0O(j), dxDJysLV5r);
            dxDJysLV5r.OooOo(false);
        }
        dxDJysLV5r.OooOo(false);
        return o00000o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(C2558OooOOo.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            return false;
        }
        C2558OooOOo oooOOo = (C2558OooOOo) obj;
        return OooOO0O.OooO00o(this.selectedColor, oooOOo.selectedColor) && OooOO0O.OooO00o(this.unselectedColor, oooOOo.unselectedColor) && OooOO0O.OooO00o(this.disabledColor, oooOOo.disabledColor);
    }

    public final int hashCode() {
        long j = this.selectedColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.disabledColor) + C0810OooO0o.DxDJysLV5r(Long.hashCode(j) * 31, 31, this.unselectedColor);
    }
}
