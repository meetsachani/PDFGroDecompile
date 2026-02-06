package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00Ooo.OooOOoo  reason: case insensitive filesystem */
public final class C2560OooOOoo implements C2591OoooOo0 {
    private final long backgroundColor;
    private final long contentColor;
    private final long disabledBackgroundColor;
    private final long disabledContentColor;
    private final long disabledLeadingIconColor;
    private final long leadingIconColor;
    private final long selectedBackgroundColor;
    private final long selectedContentColor;
    private final long selectedLeadingIconColor;

    public C2560OooOOoo(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.backgroundColor = j;
        this.contentColor = j2;
        this.leadingIconColor = j3;
        this.disabledBackgroundColor = j4;
        this.disabledContentColor = j5;
        this.disabledLeadingIconColor = j6;
        this.selectedBackgroundColor = j7;
        this.selectedContentColor = j8;
        this.selectedLeadingIconColor = j9;
    }

    public final C3036Oooo0oO HISPj7KHQ7(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-403836585);
        return OooOOO0.OooO(!z ? this.disabledBackgroundColor : !z2 ? this.backgroundColor : this.selectedBackgroundColor, dxDJysLV5r, false);
    }

    public final C3036Oooo0oO Wja3o2vx62(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(2025240134);
        return OooOOO0.OooO(!z ? this.disabledContentColor : !z2 ? this.contentColor : this.selectedContentColor, dxDJysLV5r, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(C2560OooOOoo.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            return false;
        }
        C2560OooOOoo oooOOoo = (C2560OooOOoo) obj;
        return OooOO0O.OooO00o(this.backgroundColor, oooOOoo.backgroundColor) && OooOO0O.OooO00o(this.contentColor, oooOOoo.contentColor) && OooOO0O.OooO00o(this.leadingIconColor, oooOOoo.leadingIconColor) && OooOO0O.OooO00o(this.disabledBackgroundColor, oooOOoo.disabledBackgroundColor) && OooOO0O.OooO00o(this.disabledContentColor, oooOOoo.disabledContentColor) && OooOO0O.OooO00o(this.disabledLeadingIconColor, oooOOoo.disabledLeadingIconColor) && OooOO0O.OooO00o(this.selectedBackgroundColor, oooOOoo.selectedBackgroundColor) && OooOO0O.OooO00o(this.selectedContentColor, oooOOoo.selectedContentColor) && OooOO0O.OooO00o(this.selectedLeadingIconColor, oooOOoo.selectedLeadingIconColor);
    }

    public final C3036Oooo0oO eyd3OXAZgV(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(189838188);
        return OooOOO0.OooO(!z ? this.disabledLeadingIconColor : !z2 ? this.leadingIconColor : this.selectedLeadingIconColor, dxDJysLV5r, false);
    }

    public final int hashCode() {
        long j = this.backgroundColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.selectedLeadingIconColor) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(Long.hashCode(j) * 31, 31, this.contentColor), 31, this.leadingIconColor), 31, this.disabledBackgroundColor), 31, this.disabledContentColor), 31, this.disabledLeadingIconColor), 31, this.selectedBackgroundColor), 31, this.selectedContentColor);
    }
}
