package oOOO0O0O.o0OoooO;

import com.artifex.sonui.editor.R;
import java.math.RoundingMode;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o0OoooO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C5464DxDJysLV5r {
    private static final int[] factorials = {1, 1, 2, 6, 24, R.styleable.AppCompatTheme_windowNoTitle, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    public static int HISPj7KHQ7(int i, int i2) {
        long j = ((long) i) + ((long) i2);
        int i3 = (int) j;
        C8258OooOO0.OooO0oO(i, i2, "checkedAdd", j == ((long) i3));
        return i3;
    }

    public static int Wja3o2vx62(int i, int i2, RoundingMode roundingMode) {
        roundingMode.getClass();
        if (i2 != 0) {
            int i3 = i / i2;
            int i4 = i - (i2 * i3);
            if (i4 == 0) {
                return i3;
            }
            boolean z = true;
            int i5 = ((i ^ i2) >> 31) | 1;
            switch (C5474eyd3OXAZgV.HISPj7KHQ7[roundingMode.ordinal()]) {
                case 1:
                    if (i4 == 0) {
                        return i3;
                    }
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                case 2:
                    return i3;
                case 3:
                    if (i5 >= 0) {
                        return i3;
                    }
                    break;
                case 4:
                    break;
                case 5:
                    if (i5 <= 0) {
                        return i3;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int abs = Math.abs(i4);
                    int abs2 = abs - (Math.abs(i2) - abs);
                    if (abs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            boolean z2 = roundingMode == RoundingMode.HALF_EVEN;
                            if ((i3 & 1) == 0) {
                                z = false;
                            }
                            if (!z2 || !z) {
                                return i3;
                            }
                        }
                    } else if (abs2 <= 0) {
                        return i3;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return i3 + i5;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static int eyd3OXAZgV(int i, RoundingMode roundingMode) {
        if (i > 0) {
            boolean z = true;
            switch (C5474eyd3OXAZgV.HISPj7KHQ7[roundingMode.ordinal()]) {
                case 1:
                    boolean z2 = i > 0;
                    if (((i - 1) & i) != 0) {
                        z = false;
                    }
                    if (!z2 || !z) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                    break;
                case 2:
                case 3:
                    break;
                case 4:
                case 5:
                    return 32 - Integer.numberOfLeadingZeros(i - 1);
                case 6:
                case 7:
                case 8:
                    int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                    return (31 - numberOfLeadingZeros) + ((~(~((-1257966797 >>> numberOfLeadingZeros) - i))) >>> 31);
                default:
                    throw new AssertionError();
            }
            return 31 - Integer.numberOfLeadingZeros(i);
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("x (", i, ") must be > 0"));
    }
}
