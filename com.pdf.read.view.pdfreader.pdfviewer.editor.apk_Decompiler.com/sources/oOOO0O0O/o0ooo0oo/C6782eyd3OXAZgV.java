package oOOO0O0O.o0ooO0Oo;

import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.o0ooO0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6782eyd3OXAZgV {
    private static final short HASHSIZE = 9973;
    private static final short HASHSTEP = 2039;
    private static final short HASH_FREE = -1;
    private static final int MAXBITS = 12;
    private static final int MAXSTR = 4096;
    private static final short NEXT_FIRST = -1;
    private static final int RES_CODES = 2;
    public int[] BsUTWEAMAI;
    public short DxDJysLV5r;
    public byte[] HISPj7KHQ7;
    public short[] Wja3o2vx62;
    public short[] eyd3OXAZgV;

    public final int HISPj7KHQ7(short s, byte b2) {
        int i;
        short[] sArr;
        if (this.DxDJysLV5r >= 4096) {
            return Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        }
        int i2 = (((short) (b2 << 8)) ^ s) & 65535;
        while (true) {
            i = i2 % 9973;
            sArr = this.eyd3OXAZgV;
            if (sArr[i] == -1) {
                break;
            }
            i2 = i + 2039;
        }
        short s2 = this.DxDJysLV5r;
        sArr[i] = s2;
        this.HISPj7KHQ7[s2] = b2;
        int[] iArr = this.BsUTWEAMAI;
        short[] sArr2 = this.Wja3o2vx62;
        if (s == -1) {
            sArr2[s2] = -1;
            iArr[s2] = 1;
        } else {
            sArr2[s2] = s;
            iArr[s2] = iArr[s] + 1;
        }
        this.DxDJysLV5r = (short) (s2 + 1);
        return s2;
    }

    public final void Wja3o2vx62(int i) {
        this.DxDJysLV5r = 0;
        for (int i2 = 0; i2 < 9973; i2++) {
            this.eyd3OXAZgV[i2] = -1;
        }
        int i3 = (1 << i) + 2;
        for (int i4 = 0; i4 < i3; i4++) {
            HISPj7KHQ7(-1, (byte) i4);
        }
    }
}
