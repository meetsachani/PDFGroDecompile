package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00Ooo.OooOO0o  reason: case insensitive filesystem */
public final class C2553OooOO0o implements C2544OooO0O0 {
    private final long backgroundColor;
    private final long contentColor;
    private final long disabledBackgroundColor;
    private final long disabledContentColor;

    public C2553OooOO0o(long j, long j2, long j3, long j4) {
        this.backgroundColor = j;
        this.contentColor = j2;
        this.disabledBackgroundColor = j3;
        this.disabledContentColor = j4;
    }

    public final C3036Oooo0oO HISPj7KHQ7(boolean z, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-655254499);
        return OooOOO0.OooO(z ? this.backgroundColor : this.disabledBackgroundColor, dxDJysLV5r, false);
    }

    public final C3036Oooo0oO Wja3o2vx62(boolean z, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-2133647540);
        return OooOOO0.OooO(z ? this.contentColor : this.disabledContentColor, dxDJysLV5r, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(C2553OooOO0o.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            return false;
        }
        C2553OooOO0o oooOO0o = (C2553OooOO0o) obj;
        return OooOO0O.OooO00o(this.backgroundColor, oooOO0o.backgroundColor) && OooOO0O.OooO00o(this.contentColor, oooOO0o.contentColor) && OooOO0O.OooO00o(this.disabledBackgroundColor, oooOO0o.disabledBackgroundColor) && OooOO0O.OooO00o(this.disabledContentColor, oooOO0o.disabledContentColor);
    }

    public final int hashCode() {
        long j = this.backgroundColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.disabledContentColor) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(Long.hashCode(j) * 31, 31, this.contentColor), 31, this.disabledBackgroundColor);
    }
}
