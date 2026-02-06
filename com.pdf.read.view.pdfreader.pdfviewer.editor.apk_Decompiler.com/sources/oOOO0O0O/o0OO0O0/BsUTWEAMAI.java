package oOOO0O0O.o0OO0O0;

import java.math.BigDecimal;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class BsUTWEAMAI {
    public static final String HISPj7KHQ7 = String.valueOf(Long.MAX_VALUE);
    public static final String Wja3o2vx62 = String.valueOf(Long.MIN_VALUE).substring(1);

    public static BigDecimal HISPj7KHQ7(int i, char[] cArr, int i2) {
        try {
            return new BigDecimal(cArr, i, i2);
        } catch (NumberFormatException unused) {
            throw new NumberFormatException(C2371HISPj7KHQ7.OooOOO0("Value \"", new String(cArr, i, i2), "\" can not be represented as BigDecimal").toString());
        }
    }

    public static int Wja3o2vx62(int i, char[] cArr, int i2) {
        int i3 = cArr[i] - '0';
        if (i2 > 4) {
            char c = cArr[i + 1];
            int i4 = i + 4;
            int i5 = cArr[i + 2] - '0';
            i3 = (cArr[i4] - '0') + (((cArr[i + 3] - '0') + ((i5 + (((c - '0') + (i3 * 10)) * 10)) * 10)) * 10);
            i2 -= 4;
            if (i2 > 4) {
                int i6 = cArr[i + 5] - '0';
                return (cArr[i + 8] - '0') + (((cArr[i + 7] - '0') + (((cArr[i + 6] - '0') + ((i6 + (i3 * 10)) * 10)) * 10)) * 10);
            }
            i = i4;
        }
        if (i2 <= 1) {
            return i3;
        }
        int i7 = (i3 * 10) + (cArr[i + 1] - '0');
        if (i2 <= 2) {
            return i7;
        }
        int i8 = (i7 * 10) + (cArr[i + 2] - '0');
        return i2 > 3 ? (i8 * 10) + (cArr[i + 3] - '0') : i8;
    }
}
