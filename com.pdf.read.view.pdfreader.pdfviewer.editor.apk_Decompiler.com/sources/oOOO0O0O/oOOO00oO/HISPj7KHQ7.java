package oOOO0O0O.oOOO00Oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.lang.reflect.Array;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public final class HISPj7KHQ7 {
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    private int length;
    private int[][] matrix;

    public HISPj7KHQ7(int i, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length == ((i + 31) >> 5)) {
            this.Wja3o2vx62 = i;
            this.HISPj7KHQ7 = iArr.length;
            this.length = iArr2.length;
            int i2 = i & 31;
            int i3 = i2 == 0 ? -1 : (1 << i2) - 1;
            for (int i4 = 0; i4 < this.HISPj7KHQ7; i4++) {
                int[] iArr3 = iArr[i4];
                int i5 = this.length - 1;
                iArr3[i5] = iArr3[i5] & i3;
            }
            this.matrix = iArr;
            return;
        }
        throw new ArithmeticException("Int array does not match given number of columns.");
    }

    public final byte[] HISPj7KHQ7() {
        int i = this.Wja3o2vx62;
        int i2 = this.HISPj7KHQ7;
        int i3 = 8;
        byte[] bArr = new byte[((((i + 7) >>> 3) * i2) + 8)];
        oOOO0O0O.o00O00O.HISPj7KHQ7.eyd3OXAZgV(i2, 0, bArr);
        oOOO0O0O.o00O00O.HISPj7KHQ7.eyd3OXAZgV(i, 4, bArr);
        int i4 = i >>> 5;
        int i5 = i & 31;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = 0;
            while (i7 < i4) {
                oOOO0O0O.o00O00O.HISPj7KHQ7.eyd3OXAZgV(this.matrix[i6][i7], i3, bArr);
                i7++;
                i3 += 4;
            }
            int i8 = 0;
            while (i8 < i5) {
                bArr[i3] = (byte) ((this.matrix[i6][i4] >>> i8) & 255);
                i8 += 8;
                i3++;
            }
        }
        return bArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r6 = (oOOO0O0O.oOOO00Oo.HISPj7KHQ7) r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof oOOO0O0O.oOOO00Oo.HISPj7KHQ7
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            oOOO0O0O.oOOO00Oo.HISPj7KHQ7 r6 = (oOOO0O0O.oOOO00Oo.HISPj7KHQ7) r6
            int r0 = r6.HISPj7KHQ7
            int r2 = r5.HISPj7KHQ7
            if (r2 != r0) goto L_0x0032
            int r0 = r5.Wja3o2vx62
            int r3 = r6.Wja3o2vx62
            if (r0 != r3) goto L_0x0032
            int r0 = r5.length
            int r3 = r6.length
            if (r0 == r3) goto L_0x001b
            goto L_0x0032
        L_0x001b:
            r0 = r1
        L_0x001c:
            if (r0 >= r2) goto L_0x0030
            int[][] r3 = r5.matrix
            r3 = r3[r0]
            int[][] r4 = r6.matrix
            r4 = r4[r0]
            boolean r3 = oOOO0O0O.o0000O0.DxDJysLV5r.OooO0Oo(r3, r4)
            if (r3 != 0) goto L_0x002d
            return r1
        L_0x002d:
            int r0 = r0 + 1
            goto L_0x001c
        L_0x0030:
            r6 = 1
            return r6
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOO00Oo.HISPj7KHQ7.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i = this.HISPj7KHQ7;
        int i2 = (((i * 31) + this.Wja3o2vx62) * 31) + this.length;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + C3607eyd3OXAZgV.OooOoOO(this.matrix[i3]);
        }
        return i2;
    }

    public final String toString() {
        int i = this.Wja3o2vx62 & 31;
        int i2 = this.length;
        if (i != 0) {
            i2--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < this.HISPj7KHQ7; i3++) {
            stringBuffer.append(i3 + ": ");
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = this.matrix[i3][i4];
                for (int i6 = 0; i6 < 32; i6++) {
                    if (((i5 >>> i6) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i7 = this.matrix[i3][this.length - 1];
            for (int i8 = 0; i8 < i; i8++) {
                if (((i7 >>> i8) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append(10);
        }
        return stringBuffer.toString();
    }

    public HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        this.Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62;
        this.HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7;
        this.length = hISPj7KHQ7.length;
        this.matrix = new int[hISPj7KHQ7.matrix.length][];
        int i = 0;
        while (true) {
            int[][] iArr = this.matrix;
            if (i < iArr.length) {
                int[] iArr2 = hISPj7KHQ7.matrix[i];
                int[] iArr3 = new int[iArr2.length];
                System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
                iArr[i] = iArr3;
                i++;
            } else {
                return;
            }
        }
    }

    public HISPj7KHQ7(byte[] bArr) {
        if (bArr.length >= 9) {
            int R7N8DF4OVS = oOOO0O0O.o00O00O.HISPj7KHQ7.R7N8DF4OVS(0, bArr);
            this.HISPj7KHQ7 = R7N8DF4OVS;
            int R7N8DF4OVS2 = oOOO0O0O.o00O00O.HISPj7KHQ7.R7N8DF4OVS(4, bArr);
            this.Wja3o2vx62 = R7N8DF4OVS2;
            int i = ((R7N8DF4OVS2 + 7) >>> 3) * R7N8DF4OVS;
            if (R7N8DF4OVS > 0) {
                int i2 = 8;
                if (i == bArr.length - 8) {
                    int i3 = (R7N8DF4OVS2 + 31) >>> 5;
                    this.length = i3;
                    int[] iArr = new int[2];
                    iArr[1] = i3;
                    iArr[0] = R7N8DF4OVS;
                    this.matrix = (int[][]) Array.newInstance(Integer.TYPE, iArr);
                    int i4 = R7N8DF4OVS2 >> 5;
                    int i5 = R7N8DF4OVS2 & 31;
                    for (int i6 = 0; i6 < this.HISPj7KHQ7; i6++) {
                        int i7 = 0;
                        while (i7 < i4) {
                            this.matrix[i6][i7] = oOOO0O0O.o00O00O.HISPj7KHQ7.R7N8DF4OVS(i2, bArr);
                            i7++;
                            i2 += 4;
                        }
                        int i8 = 0;
                        while (i8 < i5) {
                            int[] iArr2 = this.matrix[i6];
                            iArr2[i4] = ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i8) ^ iArr2[i4];
                            i8 += 8;
                            i2++;
                        }
                    }
                    return;
                }
            }
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }
}
