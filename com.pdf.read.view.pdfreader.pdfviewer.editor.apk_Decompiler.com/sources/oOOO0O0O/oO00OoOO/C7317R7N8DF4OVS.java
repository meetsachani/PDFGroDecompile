package oOOO0O0O.oO00OOoO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.math.BigInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO00OOoO.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C7317R7N8DF4OVS {
    private static final int[] maxSafeDigits = new int[37];
    private static final long[] maxValueDivs = new long[37];
    private static final int[] maxValueMods = new int[37];

    static {
        BigInteger bigInteger = new BigInteger("10000000000000000", 16);
        for (int i = 2; i <= 36; i++) {
            long j = (long) i;
            maxValueDivs[i] = Wja3o2vx62(-1, j);
            maxValueMods[i] = (int) DxDJysLV5r(-1, j);
            maxSafeDigits[i] = bigInteger.toString(i).length() - 1;
        }
    }

    public static String BsUTWEAMAI(int i, long j) {
        C6887OooO0oo.OooOO0O(i >= 2 && i <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", Integer.valueOf(i));
        int i2 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i2 == 0) {
            return "0";
        }
        int i3 = 64;
        char[] cArr = new char[64];
        if (i2 < 0) {
            long j2 = (long) i;
            long Wja3o2vx62 = Wja3o2vx62(j, j2);
            i3 = 63;
            cArr[63] = Character.forDigit((int) (j - (j2 * Wja3o2vx62)), i);
            j = Wja3o2vx62;
        }
        while (j > 0) {
            i3--;
            long j3 = (long) i;
            cArr[i3] = Character.forDigit((int) (j % j3), i);
            j /= j3;
        }
        return new String(cArr, i3, 64 - i3);
    }

    public static long DxDJysLV5r(long j, long j2) {
        if (j2 < 0) {
            return HISPj7KHQ7(j, j2) < 0 ? j : j - j2;
        }
        if (j >= 0) {
            return j % j2;
        }
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (HISPj7KHQ7(j3, j2) < 0) {
            j2 = 0;
        }
        return j3 - j2;
    }

    public static int HISPj7KHQ7(long j, long j2) {
        int i = ((j ^ Long.MIN_VALUE) > (j2 ^ Long.MIN_VALUE) ? 1 : ((j ^ Long.MIN_VALUE) == (j2 ^ Long.MIN_VALUE) ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    public static long Wja3o2vx62(long j, long j2) {
        if (j2 < 0) {
            return HISPj7KHQ7(j, j2) < 0 ? 0 : 1;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (HISPj7KHQ7(j - (j3 * j2), j2) < 0) {
            i = 0;
        }
        return j3 + ((long) i);
    }

    public static long eyd3OXAZgV(int i, String str) {
        int i2;
        str.getClass();
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        } else if (i < 2 || i > 36) {
            throw new NumberFormatException(C2371HISPj7KHQ7.OooO(i, "illegal radix: ").toString());
        } else {
            int i3 = maxSafeDigits[i];
            int i4 = 0;
            long j = 0;
            while (i4 < str.length()) {
                int digit = Character.digit(str.charAt(i4), i);
                if (digit == -1) {
                    throw new NumberFormatException(str);
                } else if (i4 <= i3 - 1 || (j >= 0 && (j < maxValueDivs[i] || (i2 <= 0 && digit <= maxValueMods[i])))) {
                    j = (j * ((long) i)) + ((long) digit);
                    i4++;
                } else {
                    throw new NumberFormatException("Too large for unsigned long: ".concat(str));
                }
            }
            return j;
        }
    }
}
