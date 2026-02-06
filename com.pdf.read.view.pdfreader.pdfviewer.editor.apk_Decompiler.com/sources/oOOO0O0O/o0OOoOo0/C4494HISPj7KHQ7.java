package oOOO0O0O.o0OOooO0;

/* renamed from: oOOO0O0O.o0OOooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4494HISPj7KHQ7 {
    private static final int[] BYTE_BUFFER_LENGTHS = {8000, 8000, 2000, 2000};
    private static final int[] CHAR_BUFFER_LENGTHS = {4000, 4000, 200, 200};
    public final byte[][] HISPj7KHQ7 = new byte[4][];
    public final char[][] Wja3o2vx62 = new char[4][];

    public final byte[] HISPj7KHQ7(int i) {
        int i2 = BYTE_BUFFER_LENGTHS[i];
        if (i2 <= 0) {
            i2 = 0;
        }
        byte[][] bArr = this.HISPj7KHQ7;
        byte[] bArr2 = bArr[i];
        if (bArr2 == null || bArr2.length < i2) {
            return new byte[i2];
        }
        bArr[i] = null;
        return bArr2;
    }

    public final char[] Wja3o2vx62(int i, int i2) {
        int i3 = CHAR_BUFFER_LENGTHS[i];
        if (i2 < i3) {
            i2 = i3;
        }
        char[][] cArr = this.Wja3o2vx62;
        char[] cArr2 = cArr[i];
        if (cArr2 == null || cArr2.length < i2) {
            return new char[i2];
        }
        cArr[i] = null;
        return cArr2;
    }
}
