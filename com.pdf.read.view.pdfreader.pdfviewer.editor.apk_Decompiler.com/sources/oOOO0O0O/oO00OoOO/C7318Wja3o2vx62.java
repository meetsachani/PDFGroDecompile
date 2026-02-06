package oOOO0O0O.oO00OOoO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.oO00OOoO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7318Wja3o2vx62 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final byte[] asciiDigits;

    static {
        byte[] bArr = new byte[128];
        asciiDigits = bArr;
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i <= 9; i++) {
            asciiDigits[i + 48] = (byte) ((byte) ((byte) ((byte) ((byte) i))));
        }
        for (int i2 = 0; i2 <= 26; i2++) {
            byte[] bArr2 = asciiDigits;
            byte b2 = (byte) ((byte) ((byte) ((byte) ((byte) (i2 + 10)))));
            bArr2[i2 + 65] = b2;
            bArr2[i2 + 97] = b2;
        }
    }

    public static int HISPj7KHQ7(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }
}
