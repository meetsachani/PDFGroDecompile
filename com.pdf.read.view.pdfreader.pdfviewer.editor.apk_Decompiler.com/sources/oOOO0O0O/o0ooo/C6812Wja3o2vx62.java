package oOOO0O0O.o0ooo;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6812Wja3o2vx62 {
    private final byte[][] bytes;
    private final int height;
    private final int width;

    public C6812Wja3o2vx62(int i, int i2) {
        int[] iArr = new int[2];
        iArr[1] = i;
        iArr[0] = i2;
        this.bytes = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        this.width = i;
        this.height = i2;
    }

    public final int BsUTWEAMAI() {
        return this.width;
    }

    public final int DxDJysLV5r() {
        return this.height;
    }

    public final void HISPj7KHQ7() {
        for (byte[] fill : this.bytes) {
            Arrays.fill(fill, (byte) -1);
        }
    }

    public final void R7N8DF4OVS(int i, int i2, int i3) {
        this.bytes[i2][i] = (byte) i3;
    }

    public final byte Wja3o2vx62(int i, int i2) {
        return this.bytes[i2][i];
    }

    public final void cWbN6pumKk(int i, int i2, boolean z) {
        this.bytes[i2][i] = z ? (byte) 1 : 0;
    }

    public final byte[][] eyd3OXAZgV() {
        return this.bytes;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.width * 2 * this.height) + 2);
        for (int i = 0; i < this.height; i++) {
            byte[] bArr = this.bytes[i];
            for (int i2 = 0; i2 < this.width; i2++) {
                byte b2 = bArr[i2];
                if (b2 == 0) {
                    sb.append(" 0");
                } else if (b2 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append(10);
        }
        return sb.toString();
    }
}
