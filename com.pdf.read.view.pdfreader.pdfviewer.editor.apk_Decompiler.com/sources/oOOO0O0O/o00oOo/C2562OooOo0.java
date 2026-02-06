package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00Ooo.OooOo0  reason: case insensitive filesystem */
public final class C2562OooOo0 implements C2602Ooooooo {
    private final long checkedThumbColor;
    private final long checkedTrackColor;
    private final long disabledCheckedThumbColor;
    private final long disabledCheckedTrackColor;
    private final long disabledUncheckedThumbColor;
    private final long disabledUncheckedTrackColor;
    private final long uncheckedThumbColor;
    private final long uncheckedTrackColor;

    public C2562OooOo0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.checkedThumbColor = j;
        this.checkedTrackColor = j2;
        this.uncheckedThumbColor = j3;
        this.uncheckedTrackColor = j4;
        this.disabledCheckedThumbColor = j5;
        this.disabledCheckedTrackColor = j6;
        this.disabledUncheckedThumbColor = j7;
        this.disabledUncheckedTrackColor = j8;
    }

    public final C3036Oooo0oO HISPj7KHQ7(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-66424183);
        return OooOOO0.OooO(z ? z2 ? this.checkedThumbColor : this.uncheckedThumbColor : z2 ? this.disabledCheckedThumbColor : this.disabledUncheckedThumbColor, dxDJysLV5r, false);
    }

    public final C3036Oooo0oO Wja3o2vx62(boolean z, boolean z2, C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1176343362);
        return OooOOO0.OooO(z ? z2 ? this.checkedTrackColor : this.uncheckedTrackColor : z2 ? this.disabledCheckedTrackColor : this.disabledUncheckedTrackColor, dxDJysLV5r, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C8256OooO0oO.Wja3o2vx62(C2562OooOo0.class).equals(C8256OooO0oO.Wja3o2vx62(obj.getClass()))) {
            return false;
        }
        C2562OooOo0 oooOo0 = (C2562OooOo0) obj;
        return OooOO0O.OooO00o(this.checkedThumbColor, oooOo0.checkedThumbColor) && OooOO0O.OooO00o(this.checkedTrackColor, oooOo0.checkedTrackColor) && OooOO0O.OooO00o(this.uncheckedThumbColor, oooOo0.uncheckedThumbColor) && OooOO0O.OooO00o(this.uncheckedTrackColor, oooOo0.uncheckedTrackColor) && OooOO0O.OooO00o(this.disabledCheckedThumbColor, oooOo0.disabledCheckedThumbColor) && OooOO0O.OooO00o(this.disabledCheckedTrackColor, oooOo0.disabledCheckedTrackColor) && OooOO0O.OooO00o(this.disabledUncheckedThumbColor, oooOo0.disabledUncheckedThumbColor) && OooOO0O.OooO00o(this.disabledUncheckedTrackColor, oooOo0.disabledUncheckedTrackColor);
    }

    public final int hashCode() {
        long j = this.checkedThumbColor;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(this.disabledUncheckedTrackColor) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(Long.hashCode(j) * 31, 31, this.checkedTrackColor), 31, this.uncheckedThumbColor), 31, this.uncheckedTrackColor), 31, this.disabledCheckedThumbColor), 31, this.disabledCheckedTrackColor), 31, this.disabledUncheckedThumbColor);
    }
}
