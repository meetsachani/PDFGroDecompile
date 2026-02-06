package oOOO0O0O.o0OoooOO;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0OoooOO.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C5485SJowARcXwM {
    private static final byte[] asciiDigits;

    static {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < 10; i++) {
            bArr[i + 48] = (byte) i;
        }
        for (int i2 = 0; i2 < 26; i2++) {
            byte b2 = (byte) (i2 + 10);
            bArr[i2 + 65] = b2;
            bArr[i2 + 97] = b2;
        }
        asciiDigits = bArr;
    }

    public static int HISPj7KHQ7(char c) {
        if (c < 128) {
            return asciiDigits[c];
        }
        return -1;
    }
}
