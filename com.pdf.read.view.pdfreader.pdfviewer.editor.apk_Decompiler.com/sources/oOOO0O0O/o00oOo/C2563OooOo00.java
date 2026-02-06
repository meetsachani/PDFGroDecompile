package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00Ooo.OooOo00  reason: case insensitive filesystem */
public final class C2563OooOo00 implements C2593OoooOoo {
    private final long activeTickColor;
    private final long activeTrackColor;
    private final long disabledActiveTickColor;
    private final long disabledActiveTrackColor;
    private final long disabledInactiveTickColor;
    private final long disabledInactiveTrackColor;
    private final long disabledThumbColor;
    private final long inactiveTickColor;
    private final long inactiveTrackColor;
    private final long thumbColor;

    public C2563OooOo00(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.thumbColor = j;
        this.disabledThumbColor = j2;
        this.activeTrackColor = j3;
        this.inactiveTrackColor = j4;
        this.disabledActiveTrackColor = j5;
        this.disabledInactiveTrackColor = j6;
        this.activeTickColor = j7;
        this.inactiveTickColor = j8;
        this.disabledActiveTickColor = j9;
        this.disabledInactiveTickColor = j10;
    }

    public final C3036Oooo0oO HISPj7KHQ7(boolean z, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1733795637);
        return OooOOO0.OooO(z ? this.thumbColor : this.disabledThumbColor, dxDJysLV5r, false);
    }

    public final C3036Oooo0oO Wja3o2vx62(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1491563694);
        return OooOOO0.OooO(z ? z2 ? this.activeTickColor : this.inactiveTickColor : z2 ? this.disabledActiveTickColor : this.disabledInactiveTickColor, dxDJysLV5r, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(C2563OooOo00.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            return false;
        }
        C2563OooOo00 oooOo00 = (C2563OooOo00) obj;
        return OooOO0O.OooO00o(this.thumbColor, oooOo00.thumbColor) && OooOO0O.OooO00o(this.disabledThumbColor, oooOo00.disabledThumbColor) && OooOO0O.OooO00o(this.activeTrackColor, oooOo00.activeTrackColor) && OooOO0O.OooO00o(this.inactiveTrackColor, oooOo00.inactiveTrackColor) && OooOO0O.OooO00o(this.disabledActiveTrackColor, oooOo00.disabledActiveTrackColor) && OooOO0O.OooO00o(this.disabledInactiveTrackColor, oooOo00.disabledInactiveTrackColor) && OooOO0O.OooO00o(this.activeTickColor, oooOo00.activeTickColor) && OooOO0O.OooO00o(this.inactiveTickColor, oooOo00.inactiveTickColor) && OooOO0O.OooO00o(this.disabledActiveTickColor, oooOo00.disabledActiveTickColor) && OooOO0O.OooO00o(this.disabledInactiveTickColor, oooOo00.disabledInactiveTickColor);
    }

    public final C3036Oooo0oO eyd3OXAZgV(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1575395620);
        return OooOOO0.OooO(z ? z2 ? this.activeTrackColor : this.inactiveTrackColor : z2 ? this.disabledActiveTrackColor : this.disabledInactiveTrackColor, dxDJysLV5r, false);
    }

    public final int hashCode() {
        long j = this.thumbColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.disabledInactiveTickColor) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(Long.hashCode(j) * 31, 31, this.disabledThumbColor), 31, this.activeTrackColor), 31, this.inactiveTrackColor), 31, this.disabledActiveTrackColor), 31, this.disabledInactiveTrackColor), 31, this.activeTickColor), 31, this.inactiveTickColor), 31, this.disabledActiveTickColor);
    }
}
