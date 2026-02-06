package oOOO0O0O.o0o0O0oO;

import java.lang.reflect.Array;

/* renamed from: oOOO0O0O.o0o0O0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6249HISPj7KHQ7 {
    private int currentRow;
    private final int height;
    private final C6251Wja3o2vx62[] matrix;
    private final int width;

    public C6249HISPj7KHQ7(int i, int i2) {
        C6251Wja3o2vx62[] wja3o2vx62Arr = new C6251Wja3o2vx62[i];
        this.matrix = wja3o2vx62Arr;
        int length = wja3o2vx62Arr.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.matrix[i3] = new C6251Wja3o2vx62(((i2 + 4) * 17) + 1);
        }
        this.width = i2 * 17;
        this.height = i;
        this.currentRow = -1;
    }

    public final C6251Wja3o2vx62 HISPj7KHQ7() {
        return this.matrix[this.currentRow];
    }

    public final byte[][] Wja3o2vx62(int i, int i2) {
        int[] iArr = new int[2];
        iArr[1] = this.width * i;
        iArr[0] = this.height * i2;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        int i3 = this.height * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.matrix[i4 / i2].Wja3o2vx62(i);
        }
        return bArr;
    }

    public final void eyd3OXAZgV() {
        this.currentRow++;
    }
}
