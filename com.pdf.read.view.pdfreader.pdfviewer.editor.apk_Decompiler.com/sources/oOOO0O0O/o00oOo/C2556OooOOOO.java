package oOOO0O0O.o00Ooo;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.state.ToggleableState;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.OoooOoo.C0816OooOO0o;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0842OooO0oo;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.OooOOOO  reason: case insensitive filesystem */
public final class C2556OooOOOO implements C2547OooO0o {
    private final long checkedBorderColor;
    private final long checkedBoxColor;
    private final long checkedCheckmarkColor;
    private final long disabledBorderColor;
    private final long disabledCheckedBoxColor;
    private final long disabledIndeterminateBorderColor;
    private final long disabledIndeterminateBoxColor;
    private final long disabledUncheckedBoxColor;
    private final long uncheckedBorderColor;
    private final long uncheckedBoxColor;
    private final long uncheckedCheckmarkColor;

    public C2556OooOOOO(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
        this.checkedCheckmarkColor = j;
        this.uncheckedCheckmarkColor = j2;
        this.checkedBoxColor = j3;
        this.uncheckedBoxColor = j4;
        this.disabledCheckedBoxColor = j5;
        this.disabledUncheckedBoxColor = j6;
        this.disabledIndeterminateBoxColor = j7;
        this.checkedBorderColor = j8;
        this.uncheckedBorderColor = j9;
        this.disabledBorderColor = j10;
        this.disabledIndeterminateBorderColor = j11;
    }

    public final o00000O HISPj7KHQ7(boolean z, ToggleableState toggleableState, C3061cWbN6pumKk cwbn6pumkk) {
        long j;
        o00000O o00000o;
        C8255OooO0o0.OooOOO0(toggleableState, "state");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1568341342);
        if (z) {
            int i = C2554OooOOO.HISPj7KHQ7[toggleableState.ordinal()];
            if (i == 1 || i == 2) {
                j = this.checkedBorderColor;
            } else if (i == 3) {
                j = this.uncheckedBorderColor;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            int i2 = C2554OooOOO.HISPj7KHQ7[toggleableState.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    j = this.disabledIndeterminateBorderColor;
                } else if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            j = this.disabledBorderColor;
        }
        if (z) {
            dxDJysLV5r.o0ooOO0(-796405338);
            o00000o = C0816OooOO0o.HISPj7KHQ7(j, OooO0O0.Oooo00o(toggleableState == ToggleableState.Off ? 100 : 50, 0, (C0842OooO0oo) null, 6), dxDJysLV5r, 0);
            dxDJysLV5r.OooOo(false);
        } else {
            dxDJysLV5r.o0ooOO0(-796405152);
            o00000o = BsUTWEAMAI.OyIbF7L6XB(new OooOO0O(j), dxDJysLV5r);
            dxDJysLV5r.OooOo(false);
        }
        dxDJysLV5r.OooOo(false);
        return o00000o;
    }

    public final o00000O Wja3o2vx62(boolean z, ToggleableState toggleableState, C3061cWbN6pumKk cwbn6pumkk) {
        long j;
        o00000O o00000o;
        C8255OooO0o0.OooOOO0(toggleableState, "state");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(840901029);
        if (z) {
            int i = C2554OooOOO.HISPj7KHQ7[toggleableState.ordinal()];
            if (i == 1 || i == 2) {
                j = this.checkedBoxColor;
            } else if (i == 3) {
                j = this.uncheckedBoxColor;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            int i2 = C2554OooOOO.HISPj7KHQ7[toggleableState.ordinal()];
            if (i2 == 1) {
                j = this.disabledCheckedBoxColor;
            } else if (i2 == 2) {
                j = this.disabledIndeterminateBoxColor;
            } else if (i2 == 3) {
                j = this.disabledUncheckedBoxColor;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (z) {
            dxDJysLV5r.o0ooOO0(-2010643579);
            o00000o = C0816OooOO0o.HISPj7KHQ7(j, OooO0O0.Oooo00o(toggleableState == ToggleableState.Off ? 100 : 50, 0, (C0842OooO0oo) null, 6), dxDJysLV5r, 0);
            dxDJysLV5r.OooOo(false);
        } else {
            dxDJysLV5r.o0ooOO0(-2010643393);
            o00000o = BsUTWEAMAI.OyIbF7L6XB(new OooOO0O(j), dxDJysLV5r);
            dxDJysLV5r.OooOo(false);
        }
        dxDJysLV5r.OooOo(false);
        return o00000o;
    }

    public final C0831BsUTWEAMAI eyd3OXAZgV(ToggleableState toggleableState, C3061cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(toggleableState, "state");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(544656267);
        ToggleableState toggleableState2 = ToggleableState.Off;
        C0831BsUTWEAMAI HISPj7KHQ7 = C0816OooOO0o.HISPj7KHQ7(toggleableState == toggleableState2 ? this.uncheckedCheckmarkColor : this.checkedCheckmarkColor, OooO0O0.Oooo00o(toggleableState == toggleableState2 ? 100 : 50, 0, (C0842OooO0oo) null, 6), dxDJysLV5r, 0);
        dxDJysLV5r.OooOo(false);
        return HISPj7KHQ7;
    }
}
