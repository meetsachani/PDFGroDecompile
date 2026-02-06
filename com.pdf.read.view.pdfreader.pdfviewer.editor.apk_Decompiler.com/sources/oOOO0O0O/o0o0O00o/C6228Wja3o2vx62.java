package oOOO0O0O.o0o0O00O;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0o0O00O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6228Wja3o2vx62 implements Cloneable {
    private final int[] bits;
    private final int height;
    private final int rowSize;
    private final int width;

    public C6228Wja3o2vx62(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.width = i;
        this.height = i2;
        int i3 = (i + 31) / 32;
        this.rowSize = i3;
        this.bits = new int[(i3 * i2)];
    }

    public final int BsUTWEAMAI() {
        return this.width;
    }

    public final int DxDJysLV5r() {
        return this.height;
    }

    public final void HISPj7KHQ7() {
        int length = this.bits.length;
        for (int i = 0; i < length; i++) {
            this.bits[i] = 0;
        }
    }

    public final void R7N8DF4OVS(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.rowSize);
        int[] iArr = this.bits;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public final void Wja3o2vx62(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.rowSize);
        int[] iArr = this.bits;
        iArr[i3] = (1 << (i & 31)) ^ iArr[i3];
    }

    public final void cWbN6pumKk(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i5 = i3 + i;
            int i6 = i4 + i2;
            if (i6 > this.height || i5 > this.width) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i2 < i6) {
                int i7 = this.rowSize * i2;
                for (int i8 = i; i8 < i5; i8++) {
                    int[] iArr = this.bits;
                    int i9 = (i8 / 32) + i7;
                    iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                }
                i2++;
            }
        }
    }

    public final Object clone() {
        return new C6228Wja3o2vx62((int[]) this.bits.clone(), this.width, this.height, this.rowSize);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6228Wja3o2vx62)) {
            return false;
        }
        C6228Wja3o2vx62 wja3o2vx62 = (C6228Wja3o2vx62) obj;
        return this.width == wja3o2vx62.width && this.height == wja3o2vx62.height && this.rowSize == wja3o2vx62.rowSize && Arrays.equals(this.bits, wja3o2vx62.bits);
    }

    public final boolean eyd3OXAZgV(int i, int i2) {
        return ((this.bits[(i / 32) + (i2 * this.rowSize)] >>> (i & 31)) & 1) != 0;
    }

    public final int hashCode() {
        int i = this.width;
        return Arrays.hashCode(this.bits) + (((((((i * 31) + i) * 31) + this.height) * 31) + this.rowSize) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.width + 1) * this.height);
        for (int i = 0; i < this.height; i++) {
            for (int i2 = 0; i2 < this.width; i2++) {
                sb.append(eyd3OXAZgV(i2, i) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public C6228Wja3o2vx62(int[] iArr, int i, int i2, int i3) {
        this.width = i;
        this.height = i2;
        this.rowSize = i3;
        this.bits = iArr;
    }
}
