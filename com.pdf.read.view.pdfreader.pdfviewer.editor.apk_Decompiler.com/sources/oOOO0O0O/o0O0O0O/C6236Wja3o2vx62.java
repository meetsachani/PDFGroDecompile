package oOOO0O0O.o0o0O0O;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o0o0O0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6236Wja3o2vx62 {
    private final byte[] bits;
    private final CharSequence codewords;
    private final int numcols;
    private final int numrows;

    public C6236Wja3o2vx62(String str, int i, int i2) {
        this.codewords = str;
        this.numcols = i;
        this.numrows = i2;
        byte[] bArr = new byte[(i * i2)];
        this.bits = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public final void DxDJysLV5r(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        Wja3o2vx62(i4, i5, i3, 1);
        int i6 = i2 - 1;
        Wja3o2vx62(i4, i6, i3, 2);
        int i7 = i - 1;
        Wja3o2vx62(i7, i5, i3, 3);
        Wja3o2vx62(i7, i6, i3, 4);
        Wja3o2vx62(i7, i2, i3, 5);
        Wja3o2vx62(i, i5, i3, 6);
        Wja3o2vx62(i, i6, i3, 7);
        Wja3o2vx62(i, i2, i3, 8);
    }

    public final boolean HISPj7KHQ7(int i, int i2) {
        return this.bits[(i2 * this.numcols) + i] == 1;
    }

    public final void Wja3o2vx62(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.numrows;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.numcols;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        int i7 = 1;
        if ((this.codewords.charAt(i3) & (1 << (8 - i4))) == 0) {
            i7 = 0;
        }
        this.bits[(i * this.numcols) + i2] = (byte) i7;
    }

    public final void eyd3OXAZgV() {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 4;
        while (true) {
            int i6 = this.numrows;
            if (i5 == i6 && i3 == 0) {
                Wja3o2vx62(i6 - 1, 0, i4, 1);
                Wja3o2vx62(this.numrows - 1, 1, i4, 2);
                Wja3o2vx62(this.numrows - 1, 2, i4, 3);
                Wja3o2vx62(0, this.numcols - 2, i4, 4);
                Wja3o2vx62(0, this.numcols - 1, i4, 5);
                Wja3o2vx62(1, this.numcols - 1, i4, 6);
                Wja3o2vx62(2, this.numcols - 1, i4, 7);
                Wja3o2vx62(3, this.numcols - 1, i4, 8);
                i4++;
            }
            int i7 = this.numrows;
            if (i5 == i7 - 2 && i3 == 0 && this.numcols % 4 != 0) {
                Wja3o2vx62(i7 - 3, 0, i4, 1);
                Wja3o2vx62(this.numrows - 2, 0, i4, 2);
                Wja3o2vx62(this.numrows - 1, 0, i4, 3);
                Wja3o2vx62(0, this.numcols - 4, i4, 4);
                Wja3o2vx62(0, this.numcols - 3, i4, 5);
                Wja3o2vx62(0, this.numcols - 2, i4, 6);
                Wja3o2vx62(0, this.numcols - 1, i4, 7);
                Wja3o2vx62(1, this.numcols - 1, i4, 8);
                i4++;
            }
            int i8 = this.numrows;
            if (i5 == i8 - 2 && i3 == 0 && this.numcols % 8 == 4) {
                Wja3o2vx62(i8 - 3, 0, i4, 1);
                Wja3o2vx62(this.numrows - 2, 0, i4, 2);
                Wja3o2vx62(this.numrows - 1, 0, i4, 3);
                Wja3o2vx62(0, this.numcols - 2, i4, 4);
                Wja3o2vx62(0, this.numcols - 1, i4, 5);
                Wja3o2vx62(1, this.numcols - 1, i4, 6);
                Wja3o2vx62(2, this.numcols - 1, i4, 7);
                Wja3o2vx62(3, this.numcols - 1, i4, 8);
                i4++;
            }
            int i9 = this.numrows;
            if (i5 == i9 + 4 && i3 == 2 && this.numcols % 8 == 0) {
                Wja3o2vx62(i9 - 1, 0, i4, 1);
                Wja3o2vx62(this.numrows - 1, this.numcols - 1, i4, 2);
                Wja3o2vx62(0, this.numcols - 3, i4, 3);
                Wja3o2vx62(0, this.numcols - 2, i4, 4);
                Wja3o2vx62(0, this.numcols - 1, i4, 5);
                Wja3o2vx62(1, this.numcols - 3, i4, 6);
                Wja3o2vx62(1, this.numcols - 2, i4, 7);
                Wja3o2vx62(1, this.numcols - 1, i4, 8);
                i4++;
            }
            while (true) {
                if (i5 < this.numrows && i3 >= 0 && this.bits[(this.numcols * i5) + i3] < 0) {
                    DxDJysLV5r(i5, i3, i4);
                    i4++;
                }
                int i10 = i5 - 2;
                int i11 = i3 + 2;
                if (i10 < 0 || i11 >= this.numcols) {
                    int i12 = i5 - 1;
                    int i13 = i3 + 5;
                } else {
                    i5 = i10;
                    i3 = i11;
                }
            }
            int i122 = i5 - 1;
            int i132 = i3 + 5;
            while (true) {
                if (i122 >= 0) {
                    int i14 = this.numcols;
                    if (i132 < i14 && this.bits[(i14 * i122) + i132] < 0) {
                        DxDJysLV5r(i122, i132, i4);
                        i4++;
                    }
                }
                int i15 = i122 + 2;
                int i16 = i132 - 2;
                i = this.numrows;
                if (i15 >= i || i16 < 0) {
                    i5 = i122 + 5;
                    i3 = i132 - 1;
                } else {
                    i122 = i15;
                    i132 = i16;
                }
            }
            i5 = i122 + 5;
            i3 = i132 - 1;
            if (i5 >= i && i3 >= (i2 = this.numcols)) {
                break;
            }
        }
        byte[] bArr = this.bits;
        if (bArr[((i - 1) * i2) + (i2 - 1)] < 0) {
            byte b2 = (byte) 1;
            bArr[((i - 1) * i2) + (i2 - 1)] = b2;
            bArr[((i - 2) * i2) + (i2 - 2)] = b2;
        }
    }
}
