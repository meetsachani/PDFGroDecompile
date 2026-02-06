package oOOO0O0O.oO0ooO0O;

/* renamed from: oOOO0O0O.oO0ooO0O.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C8743OyIbF7L6XB {
    public static final char[] HISPj7KHQ7 = new char[117];
    public static final byte[] Wja3o2vx62 = new byte[126];

    static {
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
        }
        HISPj7KHQ7('b', 8);
        HISPj7KHQ7('t', 9);
        HISPj7KHQ7('n', 10);
        HISPj7KHQ7('f', 12);
        HISPj7KHQ7('r', 13);
        HISPj7KHQ7('/', 47);
        HISPj7KHQ7('\"', 34);
        HISPj7KHQ7('\\', 92);
        while (true) {
            byte[] bArr = Wja3o2vx62;
            if (i < 33) {
                bArr[i] = Byte.MAX_VALUE;
                i++;
            } else {
                bArr[9] = 3;
                bArr[10] = 3;
                bArr[13] = 3;
                bArr[32] = 3;
                bArr[44] = 4;
                bArr[58] = 5;
                bArr[123] = 6;
                bArr[125] = 7;
                bArr[91] = 8;
                bArr[93] = 9;
                bArr[34] = 1;
                bArr[92] = 2;
                return;
            }
        }
    }

    public static void HISPj7KHQ7(char c, int i) {
        if (c != 'u') {
            HISPj7KHQ7[c] = (char) i;
        }
    }
}
