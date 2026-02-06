package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OooooOo  reason: case insensitive filesystem */
public final class C6750OooooOo implements C6710OooOOo {
    private static final byte[] table = {0, 35, 34, 0, 0, 0, 41, 62, 81, 42, 0, 0, 65, 63, 0, 0, 0, 0, 0, -4, 0, 0, 0, -5, 0, 0, 0, 0, 0, 0, 86, 0, 88, 89, 0, 0, 0, 0, 0, 0, 0, 0, -75, 0, 0, 0, 0, 0, -74, 0, 0, 0, -83, -81, -84, 0, 0, 0, 0, 0, 0, 0, 0, 124, 123, 0, 0, 0, 84, 0, 0, 0, 0, 0, 0, 0, 0, -90, 0, 0, 0, 113, 114, 0, 0, 0, 117, 0, 0, 0, 0, 0, 0, 125, 126, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -116, -115, -114, -113, -112, -111, -110, -109, -108, -107, -127, -126, -125, -124, -123, -122, -121, -120, -119, -118, -116, -115, -114, -113, -112, -111, -110, -109, -108, -107, -24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -24, -40, 0, 0, -60, -58, 0, 0, -16, 0, 0, 0, 0, 0, 0, 0, 0, 0, -36, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    public final String HISPj7KHQ7(byte[] bArr) {
        return null;
    }

    public final byte[] Wja3o2vx62(String str) {
        byte b2;
        int i;
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[charArray.length];
        int i2 = 0;
        for (char c : charArray) {
            if (c == ' ') {
                i = i2 + 1;
                bArr[i2] = (byte) c;
            } else {
                if (c >= 9985 && c <= 10174 && (b2 = table[c - 9984]) != 0) {
                    i = i2 + 1;
                    bArr[i2] = b2;
                }
            }
            i2 = i;
        }
        if (i2 == r1) {
            return bArr;
        }
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, 0, bArr2, 0, i2);
        return bArr2;
    }

    public final byte[] eyd3OXAZgV(char c) {
        byte b2;
        if (c == ' ') {
            return new byte[]{(byte) c};
        } else if (c < 9985 || c > 10174 || (b2 = table[c - 9984]) == 0) {
            return new byte[0];
        } else {
            return new byte[]{b2};
        }
    }
}
