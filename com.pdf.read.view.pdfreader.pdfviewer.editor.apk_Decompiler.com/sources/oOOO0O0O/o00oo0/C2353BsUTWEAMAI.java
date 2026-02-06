package oOOO0O0O.o00Oo0;

import androidx.compose.foundation.text.selection.HandleReferencePoint;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o000O00.OooO0O0;
import oOOO0O0O.o000Ooo.C1490SJowARcXwM;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00Oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C2353BsUTWEAMAI implements OooO0O0 {
    private final HandleReferencePoint handleReferencePoint;
    private final long offset;

    public C2353BsUTWEAMAI(HandleReferencePoint handleReferencePoint2, long j) {
        this.handleReferencePoint = handleReferencePoint2;
        this.offset = j;
    }

    public final long HISPj7KHQ7(C1490SJowARcXwM sJowARcXwM, long j, LayoutDirection layoutDirection, long j2) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "anchorBounds");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        int i = C2354DxDJysLV5r.HISPj7KHQ7[this.handleReferencePoint.ordinal()];
        if (i == 1) {
            int eyd3OXAZgV = sJowARcXwM.eyd3OXAZgV();
            long j3 = this.offset;
            int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
            return Wja3o2vx62.HISPj7KHQ7(eyd3OXAZgV + ((int) (j3 >> 32)), sJowARcXwM.BsUTWEAMAI() + ((int) (this.offset & 4294967295L)));
        } else if (i == 2) {
            int eyd3OXAZgV2 = sJowARcXwM.eyd3OXAZgV();
            long j4 = this.offset;
            int i3 = C1492cWbN6pumKk.HISPj7KHQ7;
            return Wja3o2vx62.HISPj7KHQ7((eyd3OXAZgV2 + ((int) (j4 >> 32))) - ((int) (j2 >> 32)), sJowARcXwM.BsUTWEAMAI() + ((int) (this.offset & 4294967295L)));
        } else if (i == 3) {
            int eyd3OXAZgV3 = sJowARcXwM.eyd3OXAZgV();
            long j5 = this.offset;
            int i4 = C1492cWbN6pumKk.HISPj7KHQ7;
            return Wja3o2vx62.HISPj7KHQ7((eyd3OXAZgV3 + ((int) (j5 >> 32))) - (((int) (j2 >> 32)) / 2), sJowARcXwM.BsUTWEAMAI() + ((int) (this.offset & 4294967295L)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
