package androidx.compose.foundation.text.selection;

import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public enum SelectionMode {
    ;

    public static final class Horizontal extends SelectionMode {
        public Horizontal(String str, int i) {
            super(str, i, (C8263OyIbF7L6XB) null);
        }

        /* renamed from: compare-3MmeM6k$foundation_release  reason: not valid java name */
        public int m145compare3MmeM6k$foundation_release(long j, DxDJysLV5r dxDJysLV5r) {
            C8255OooO0o0.OooOOO0(dxDJysLV5r, "bounds");
            if (dxDJysLV5r.Wja3o2vx62(j)) {
                return 0;
            }
            if (eyd3OXAZgV.R7N8DF4OVS(j) < dxDJysLV5r.OyIbF7L6XB()) {
                return -1;
            }
            return (eyd3OXAZgV.cWbN6pumKk(j) >= dxDJysLV5r.OooO0O0() || eyd3OXAZgV.R7N8DF4OVS(j) >= dxDJysLV5r.OooO00o()) ? 1 : -1;
        }
    }

    public static final class Vertical extends SelectionMode {
        public Vertical(String str, int i) {
            super(str, i, (C8263OyIbF7L6XB) null);
        }

        /* renamed from: compare-3MmeM6k$foundation_release  reason: not valid java name */
        public int m146compare3MmeM6k$foundation_release(long j, DxDJysLV5r dxDJysLV5r) {
            C8255OooO0o0.OooOOO0(dxDJysLV5r, "bounds");
            if (dxDJysLV5r.Wja3o2vx62(j)) {
                return 0;
            }
            if (eyd3OXAZgV.cWbN6pumKk(j) < dxDJysLV5r.OooO0O0()) {
                return -1;
            }
            return (eyd3OXAZgV.R7N8DF4OVS(j) >= dxDJysLV5r.OyIbF7L6XB() || eyd3OXAZgV.cWbN6pumKk(j) >= dxDJysLV5r.DxDJysLV5r()) ? 1 : -1;
        }
    }

    /* renamed from: compare-3MmeM6k$foundation_release  reason: not valid java name */
    public abstract int m143compare3MmeM6k$foundation_release(long j, DxDJysLV5r dxDJysLV5r);

    /* renamed from: isSelected-2x9bVx0$foundation_release  reason: not valid java name */
    public final boolean m144isSelected2x9bVx0$foundation_release(DxDJysLV5r dxDJysLV5r, long j, long j2) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "bounds");
        boolean z = true;
        if (dxDJysLV5r.Wja3o2vx62(j) || dxDJysLV5r.Wja3o2vx62(j2)) {
            return true;
        }
        int r4 = m143compare3MmeM6k$foundation_release(j, dxDJysLV5r);
        int r3 = m143compare3MmeM6k$foundation_release(j2, dxDJysLV5r);
        boolean z2 = r4 > 0;
        if (r3 <= 0) {
            z = false;
        }
        return z2 ^ z;
    }
}
