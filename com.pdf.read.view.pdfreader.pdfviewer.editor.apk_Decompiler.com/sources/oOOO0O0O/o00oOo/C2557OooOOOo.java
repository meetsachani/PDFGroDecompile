package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00Ooo.OooOOOo  reason: case insensitive filesystem */
public final class C2557OooOOOo implements C2550OooO0oo {
    private final long backgroundColor;
    private final long contentColor;
    private final long disabledBackgroundColor;
    private final long disabledContentColor;
    private final long disabledLeadingIconContentColor;
    private final long leadingIconContentColor;

    public C2557OooOOOo(long j, long j2, long j3, long j4, long j5, long j6) {
        this.backgroundColor = j;
        this.contentColor = j2;
        this.leadingIconContentColor = j3;
        this.disabledBackgroundColor = j4;
        this.disabledContentColor = j5;
        this.disabledLeadingIconContentColor = j6;
    }

    public final C3036Oooo0oO HISPj7KHQ7(boolean z, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1593588247);
        return OooOOO0.OooO(z ? this.backgroundColor : this.disabledBackgroundColor, dxDJysLV5r, false);
    }

    public final C3036Oooo0oO Wja3o2vx62(boolean z, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(483145880);
        return OooOOO0.OooO(z ? this.contentColor : this.disabledContentColor, dxDJysLV5r, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(C2557OooOOOo.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            return false;
        }
        C2557OooOOOo oooOOOo = (C2557OooOOOo) obj;
        return OooOO0O.OooO00o(this.backgroundColor, oooOOOo.backgroundColor) && OooOO0O.OooO00o(this.contentColor, oooOOOo.contentColor) && OooOO0O.OooO00o(this.leadingIconContentColor, oooOOOo.leadingIconContentColor) && OooOO0O.OooO00o(this.disabledBackgroundColor, oooOOOo.disabledBackgroundColor) && OooOO0O.OooO00o(this.disabledContentColor, oooOOOo.disabledContentColor) && OooOO0O.OooO00o(this.disabledLeadingIconContentColor, oooOOOo.disabledLeadingIconContentColor);
    }

    public final C3036Oooo0oO eyd3OXAZgV(boolean z, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1955749013);
        return OooOOO0.OooO(z ? this.leadingIconContentColor : this.disabledLeadingIconContentColor, dxDJysLV5r, false);
    }

    public final int hashCode() {
        long j = this.backgroundColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.disabledLeadingIconContentColor) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(Long.hashCode(j) * 31, 31, this.contentColor), 31, this.leadingIconContentColor), 31, this.disabledBackgroundColor), 31, this.disabledContentColor);
    }
}
