package oOOO0O0O.o0o0O00O;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0o0O00O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6227HISPj7KHQ7 implements Cloneable {
    private int[] bits = new int[1];
    private int size = 0;

    public final boolean BsUTWEAMAI(int i) {
        return ((1 << (i & 31)) & this.bits[i / 32]) != 0;
    }

    public final void DxDJysLV5r(int i) {
        int[] iArr = this.bits;
        if (i > (iArr.length << 5)) {
            int[] iArr2 = new int[((i + 31) / 32)];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.bits = iArr2;
        }
    }

    public final void HISPj7KHQ7(boolean z) {
        DxDJysLV5r(this.size + 1);
        if (z) {
            int[] iArr = this.bits;
            int i = this.size;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.size++;
    }

    public final int R7N8DF4OVS() {
        return this.size;
    }

    public final void SJowARcXwM(C6227HISPj7KHQ7 hISPj7KHQ7) {
        if (this.size == hISPj7KHQ7.size) {
            int i = 0;
            while (true) {
                int[] iArr = this.bits;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ hISPj7KHQ7.bits[i];
                    i++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    public final void Wja3o2vx62(C6227HISPj7KHQ7 hISPj7KHQ7) {
        int i = hISPj7KHQ7.size;
        DxDJysLV5r(this.size + i);
        for (int i2 = 0; i2 < i; i2++) {
            HISPj7KHQ7(hISPj7KHQ7.BsUTWEAMAI(i2));
        }
    }

    public final int cWbN6pumKk() {
        return (this.size + 7) / 8;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0o0O00O.HISPj7KHQ7] */
    public final Object clone() {
        int i = this.size;
        ? obj = new Object();
        obj.bits = (int[]) this.bits.clone();
        obj.size = i;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6227HISPj7KHQ7)) {
            return false;
        }
        C6227HISPj7KHQ7 hISPj7KHQ7 = (C6227HISPj7KHQ7) obj;
        return this.size == hISPj7KHQ7.size && Arrays.equals(this.bits, hISPj7KHQ7.bits);
    }

    public final void eyd3OXAZgV(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        DxDJysLV5r(this.size + i2);
        while (i2 > 0) {
            boolean z = true;
            if (((i >> (i2 - 1)) & 1) != 1) {
                z = false;
            }
            HISPj7KHQ7(z);
            i2--;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(this.bits) + (this.size * 31);
    }

    public final String toString() {
        int i = this.size;
        StringBuilder sb = new StringBuilder((i / 8) + i + 1);
        for (int i2 = 0; i2 < this.size; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(BsUTWEAMAI(i2) ? 'X' : '.');
        }
        return sb.toString();
    }
}
