package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OooooOO  reason: case insensitive filesystem */
public final class C6749OooooOO implements C6710OooOOo {
    public final String HISPj7KHQ7(byte[] bArr) {
        return null;
    }

    public final byte[] Wja3o2vx62(String str) {
        char[] charArray = str.toCharArray();
        byte[] bArr = new byte[charArray.length];
        int i = 0;
        for (char c : charArray) {
            char c2 = 65280 & c;
            if (c2 == 0 || c2 == 61440) {
                bArr[i] = (byte) c;
                i++;
            }
        }
        if (i == r1) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public final byte[] eyd3OXAZgV(char c) {
        char c2 = 65280 & c;
        if (c2 != 0 && c2 != 61440) {
            return new byte[0];
        }
        return new byte[]{(byte) c};
    }
}
