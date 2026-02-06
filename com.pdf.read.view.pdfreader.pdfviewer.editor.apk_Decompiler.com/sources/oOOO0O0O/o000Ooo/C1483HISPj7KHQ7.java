package oOOO0O0O.o000Ooo;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o000Ooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1483HISPj7KHQ7 {
    private static final long FocusMask = 3;
    private static final int[] HeightMask = {MinNonFocusMask, MaxNonFocusMask, 65535, MaxFocusMask};
    private static final int MaxFocusBits = 18;
    private static final long MaxFocusHeight = 3;
    private static final int MaxFocusMask = 262143;
    private static final long MaxFocusWidth = 1;
    private static final int MaxNonFocusBits = 13;
    private static final int MaxNonFocusMask = 8191;
    private static final int MinFocusBits = 16;
    private static final long MinFocusHeight = 2;
    private static final int MinFocusMask = 65535;
    private static final long MinFocusWidth = 0;
    /* access modifiers changed from: private */
    public static final int[] MinHeightOffsets = {18, 20, 17, 15};
    private static final int MinNonFocusBits = 15;
    private static final int MinNonFocusMask = 32767;
    private static final int[] WidthMask = {65535, MaxFocusMask, MinNonFocusMask, MaxNonFocusMask};
    private final long value;

    public /* synthetic */ C1483HISPj7KHQ7(long j) {
        this.value = j;
    }

    public static final boolean BsUTWEAMAI(long j) {
        return (((int) (j >> 33)) & WidthMask[(int) (3 & j)]) != 0;
    }

    public static final boolean DxDJysLV5r(long j) {
        int i = (int) (3 & j);
        return (((int) (j >> (MinHeightOffsets[i] + 31))) & HeightMask[i]) != 0;
    }

    public static final int OooO00o(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> MinHeightOffsets[i])) & HeightMask[i];
    }

    public static final int OooO0O0(long j) {
        return ((int) (j >> 2)) & WidthMask[(int) (3 & j)];
    }

    public static String OooO0OO(long j) {
        int OyIbF7L6XB = OyIbF7L6XB(j);
        String str = "Infinity";
        String valueOf = OyIbF7L6XB == Integer.MAX_VALUE ? str : String.valueOf(OyIbF7L6XB);
        int SJowARcXwM = SJowARcXwM(j);
        if (SJowARcXwM != Integer.MAX_VALUE) {
            str = String.valueOf(SJowARcXwM);
        }
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(OooO0O0(j));
        sb.append(", maxWidth = ");
        sb.append(valueOf);
        sb.append(", minHeight = ");
        sb.append(OooO00o(j));
        sb.append(", maxHeight = ");
        return OooOOO0.OooO0OO(sb, str, ')');
    }

    public static final int OyIbF7L6XB(long j) {
        int i = ((int) (j >> 33)) & WidthMask[(int) (3 & j)];
        if (i == 0) {
            return Integer.MAX_VALUE;
        }
        return i - 1;
    }

    public static final boolean R7N8DF4OVS(long j) {
        return SJowARcXwM(j) == OooO00o(j);
    }

    public static final int SJowARcXwM(long j) {
        int i = (int) (3 & j);
        int i2 = ((int) (j >> (MinHeightOffsets[i] + 31))) & HeightMask[i];
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2 - 1;
    }

    public static long Wja3o2vx62(long j, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = OooO0O0(j);
        }
        if ((i5 & 2) != 0) {
            i2 = OyIbF7L6XB(j);
        }
        if ((i5 & 4) != 0) {
            i3 = OooO00o(j);
        }
        if ((i5 & 8) != 0) {
            i4 = SJowARcXwM(j);
        }
        if (i3 < 0 || i < 0) {
            throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i3, i, "minHeight(", ") and minWidth(", ") must be >= 0").toString());
        } else if (i2 < i && i2 != Integer.MAX_VALUE) {
            throw new IllegalArgumentException(("maxWidth(" + i2 + ") must be >= minWidth(" + i + ')').toString());
        } else if (i4 >= i3 || i4 == Integer.MAX_VALUE) {
            return C8259OooOO0O.OooOOO(i, i2, i3, i4);
        } else {
            throw new IllegalArgumentException(("maxHeight(" + i4 + ") must be >= minHeight(" + i3 + ')').toString());
        }
    }

    public static final boolean cWbN6pumKk(long j) {
        return OyIbF7L6XB(j) == OooO0O0(j);
    }

    public static final boolean eyd3OXAZgV(long j, long j2) {
        return j == j2;
    }

    public final /* synthetic */ long OooO0Oo() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1483HISPj7KHQ7) && this.value == ((C1483HISPj7KHQ7) obj).value;
    }

    public final int hashCode() {
        return Long.hashCode(this.value);
    }

    public final String toString() {
        return OooO0OO(this.value);
    }
}
