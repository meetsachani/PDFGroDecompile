package oOOO0O0O.oO00OoOO;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;

/* renamed from: oOOO0O0O.oO00OoOO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7358R7N8DF4OVS extends FilterInputStream {
    public static final short[][] o0000OOO = {new short[]{2, 3}, new short[]{2, 3}, new short[]{2, 3}, new short[]{3}, new short[]{4, 5}, new short[]{4, 5, 7}, new short[]{4, 7}, new short[]{24}, new short[]{23, 24, 55, 8, 15}, new short[]{23, 24, 40, 55, 103, 104, 108, 8, 12, 13}, new short[]{18, 19, 20, 21, 22, 23, 28, 29, 30, 31, 36, 39, 40, 43, 44, 51, 52, 53, 55, 56, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 200, 201, 202, 203, 204, 205, 210, 211, 212, 213, 214, 215, 218, 219}, new short[]{74, 75, 76, 77, 82, 83, 84, 85, 90, 91, 100, 101, 108, 109, 114, 115, 116, 117, 118, 119}};
    public static final short[][] o0000OOo = {new short[]{3, 2}, new short[]{1, 4}, new short[]{6, 5}, new short[]{7}, new short[]{9, 8}, new short[]{10, 11, 12}, new short[]{13, 14}, new short[]{15}, new short[]{16, 17, 0, 18, 64}, new short[]{24, 25, 23, 22, 19, 20, 21, 1792, 1856, 1920}, new short[]{1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560, 52, 55, 56, 59, 60, 320, 384, 448, 53, 54, 50, 51, 44, 45, 46, 47, 57, 58, 61, 256, 48, 49, 62, 63, 30, 31, 32, 33, 40, 41, 128, 192, 26, 27, 28, 29, 34, 35, 36, 37, 38, 39, 42, 43}, new short[]{640, 704, 768, 832, 1280, 1344, 1408, 1472, 1536, 1600, 1664, 1728, 512, 576, 896, 960, 1024, 1088, 1152, 1216}};
    public static final short[][] o0000Oo = {new short[]{2, 3, 4, 5, 6, 7}, new short[]{128, 8, 9, 64, 10, 11}, new short[]{192, 1664, 16, 17, 13, 14, 15, 1, 12}, new short[]{26, 21, 28, 27, 18, 24, 25, 22, 256, 23, 20, 19}, new short[]{33, 34, 35, 36, 37, 38, 31, 32, 29, 53, 54, 39, 40, 41, 42, 43, 44, 30, 61, 62, 63, 0, 320, 384, 45, 59, 60, 46, 49, 50, 51, 52, 55, 56, 57, 58, 448, 512, 640, 576, 47, 48}, new short[]{1472, 1536, 1600, 1728, 704, 768, 832, 896, 960, 1024, 1088, 1152, 1216, 1280, 1344, 1408}, new short[0], new short[]{1792, 1856, 1920}, new short[]{1984, 2048, 2112, 2176, 2240, 2304, 2368, 2432, 2496, 2560}};
    public static final short[][] o0000Oo0 = {new short[]{7, 8, 11, 12, 14, 15}, new short[]{18, 19, 20, 27, 7, 8}, new short[]{23, 24, 42, 43, 3, 52, 53, 7, 8}, new short[]{19, 23, 24, 36, 39, 40, 43, 3, 55, 4, 8, 12}, new short[]{18, 19, 20, 21, 22, 23, 26, 27, 2, 36, 37, 40, 41, 42, 43, 44, 45, 3, 50, 51, 52, 53, 54, 55, 4, 74, 75, 5, 82, 83, 84, 85, 88, 89, 90, 91, 100, 101, 103, 104, 10, 11}, new short[]{152, 153, 154, 155, 204, 205, 210, 211, 212, 213, 214, 215, 216, 217, 218, 219}, new short[0], new short[]{8, 12, 13}, new short[]{18, 19, 20, 21, 22, 23, 28, 29, 30, 31}};
    public static final C7346BsUTWEAMAI o0000OoO;
    public static final C3471R7N8DF4OVS o0000o;
    public static final C7346BsUTWEAMAI o0000o0;
    public static final C3471R7N8DF4OVS o0000o0O = new C3471R7N8DF4OVS(9);
    public static final C3471R7N8DF4OVS o0000o0o = new C3471R7N8DF4OVS(9);
    public static final C3471R7N8DF4OVS o0000oO0;
    private int[] changesCurrentRow;
    private int changesCurrentRowCount;
    private int[] changesReferenceRow;
    private int changesReferenceRowCount;
    private final int columns;
    private int decodedLength;
    private int decodedPos;
    private final byte[] decodedRow;
    private int lastChangingElement = 0;
    public int o0000OO = -1;
    public int o0000OO0 = -1;
    private final boolean optionByteAligned;
    private final boolean optionG32D;
    private final boolean optionG3Fill;
    private final boolean optionUncompressed;
    private final int type;

    static {
        C7346BsUTWEAMAI bsUTWEAMAI = new C7346BsUTWEAMAI();
        o0000OoO = bsUTWEAMAI;
        bsUTWEAMAI.BsUTWEAMAI = true;
        bsUTWEAMAI.eyd3OXAZgV = -2000;
        C7346BsUTWEAMAI bsUTWEAMAI2 = new C7346BsUTWEAMAI();
        o0000o0 = bsUTWEAMAI2;
        bsUTWEAMAI2.eyd3OXAZgV = -1000;
        bsUTWEAMAI2.HISPj7KHQ7 = bsUTWEAMAI2;
        bsUTWEAMAI2.Wja3o2vx62 = bsUTWEAMAI;
        C3471R7N8DF4OVS r7n8df4ovs = new C3471R7N8DF4OVS(9);
        o0000o = r7n8df4ovs;
        try {
            r7n8df4ovs.OooOO0(0, bsUTWEAMAI2);
            r7n8df4ovs.OooOO0(1, bsUTWEAMAI);
            for (int i = 0; i < 12; i++) {
                int i2 = 0;
                while (true) {
                    try {
                        short[] sArr = o0000OOO[i];
                        if (i2 >= sArr.length) {
                            break;
                        }
                        o0000o0O.OooO(i + 2, sArr[i2], o0000OOo[i][i2]);
                        i2++;
                    } catch (IOException e) {
                        throw new AssertionError(e);
                    }
                }
            }
            C3471R7N8DF4OVS r7n8df4ovs2 = o0000o0O;
            r7n8df4ovs2.OooOO0(0, o0000o0);
            r7n8df4ovs2.OooOO0(1, o0000OoO);
            for (int i3 = 0; i3 < 9; i3++) {
                int i4 = 0;
                while (true) {
                    try {
                        short[] sArr2 = o0000Oo0[i3];
                        if (i4 >= sArr2.length) {
                            break;
                        }
                        o0000o0o.OooO(i3 + 4, sArr2[i4], o0000Oo[i3][i4]);
                        i4++;
                    } catch (IOException e2) {
                        throw new AssertionError(e2);
                    }
                }
            }
            C3471R7N8DF4OVS r7n8df4ovs3 = o0000o0o;
            r7n8df4ovs3.OooOO0(0, o0000o0);
            r7n8df4ovs3.OooOO0(1, o0000OoO);
            C3471R7N8DF4OVS r7n8df4ovs4 = new C3471R7N8DF4OVS(9);
            o0000oO0 = r7n8df4ovs4;
            try {
                r7n8df4ovs4.OooO(4, 1, -3000);
                r7n8df4ovs4.OooO(3, 1, -4000);
                r7n8df4ovs4.OooO(1, 1, 0);
                r7n8df4ovs4.OooO(3, 3, 1);
                r7n8df4ovs4.OooO(6, 3, 2);
                r7n8df4ovs4.OooO(7, 3, 3);
                r7n8df4ovs4.OooO(3, 2, -1);
                r7n8df4ovs4.OooO(6, 2, -2);
                r7n8df4ovs4.OooO(7, 2, -3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        } catch (IOException e4) {
            throw new AssertionError(e4);
        }
    }

    public C7358R7N8DF4OVS(InputStream inputStream, int i, int i2, long j, boolean z) {
        super(inputStream);
        boolean z2 = false;
        this.columns = i;
        this.type = i2;
        this.decodedRow = new byte[((i + 7) / 8)];
        int i3 = i + 2;
        this.changesReferenceRow = new int[i3];
        this.changesCurrentRow = new int[i3];
        if (i2 == 2) {
            this.optionByteAligned = z;
            this.optionG32D = false;
            this.optionG3Fill = false;
            this.optionUncompressed = false;
        } else if (i2 == 3) {
            this.optionByteAligned = z;
            this.optionG32D = (1 & j) != 0;
            this.optionG3Fill = (4 & j) != 0;
            this.optionUncompressed = (j & 2) != 0 ? true : z2;
        } else if (i2 == 4) {
            this.optionByteAligned = z;
            this.optionG32D = false;
            this.optionG3Fill = false;
            this.optionUncompressed = (j & 2) != 0 ? true : z2;
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "Illegal parameter: "));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x009f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r() {
        /*
            r11 = this;
            int r0 = r11.type
            r1 = 2
            r2 = -1
            if (r0 == r1) goto L_0x005d
            r1 = 3
            if (r0 == r1) goto L_0x002c
            r1 = 4
            if (r0 != r1) goto L_0x0016
            boolean r0 = r11.optionByteAligned
            if (r0 == 0) goto L_0x0012
            r11.o0000OO = r2
        L_0x0012:
            r11.eyd3OXAZgV()
            goto L_0x0066
        L_0x0016:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Illegal parameter: "
            r1.<init>(r2)
            int r2 = r11.type
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x002c:
            boolean r0 = r11.optionByteAligned
            if (r0 == 0) goto L_0x0032
            r11.o0000OO = r2
        L_0x0032:
            oOOO0O0O.o0ooOO.R7N8DF4OVS r0 = o0000o
            java.lang.Object r0 = r0.o0000OO
            oOOO0O0O.oO00OoOO.BsUTWEAMAI r0 = (oOOO0O0O.oO00OoOO.C7346BsUTWEAMAI) r0
        L_0x0038:
            boolean r1 = r11.OooOOO()
            if (r1 == 0) goto L_0x0041
            oOOO0O0O.oO00OoOO.BsUTWEAMAI r0 = r0.Wja3o2vx62
            goto L_0x0043
        L_0x0041:
            oOOO0O0O.oO00OoOO.BsUTWEAMAI r0 = r0.HISPj7KHQ7
        L_0x0043:
            if (r0 != 0) goto L_0x0046
            goto L_0x0032
        L_0x0046:
            boolean r1 = r0.BsUTWEAMAI
            if (r1 == 0) goto L_0x0038
            boolean r0 = r11.optionG32D
            if (r0 == 0) goto L_0x0059
            boolean r0 = r11.OooOOO()
            if (r0 == 0) goto L_0x0055
            goto L_0x0059
        L_0x0055:
            r11.eyd3OXAZgV()
            goto L_0x0066
        L_0x0059:
            r11.Wja3o2vx62()
            goto L_0x0066
        L_0x005d:
            boolean r0 = r11.optionByteAligned
            if (r0 == 0) goto L_0x0063
            r11.o0000OO = r2
        L_0x0063:
            r11.Wja3o2vx62()
        L_0x0066:
            r0 = 0
            r11.lastChangingElement = r0
            r1 = 1
            r2 = r0
            r3 = r2
            r4 = r1
        L_0x006d:
            int r5 = r11.changesCurrentRowCount
            r6 = 7
            if (r2 > r5) goto L_0x00d9
            int r7 = r11.columns
            if (r2 == r5) goto L_0x007b
            int[] r5 = r11.changesCurrentRow
            r5 = r5[r2]
            goto L_0x007c
        L_0x007b:
            r5 = r7
        L_0x007c:
            if (r5 <= r7) goto L_0x007f
            goto L_0x0080
        L_0x007f:
            r7 = r5
        L_0x0080:
            int r5 = r3 / 8
        L_0x0082:
            int r8 = r3 % 8
            if (r8 == 0) goto L_0x009d
            int r9 = r7 - r3
            if (r9 <= 0) goto L_0x009d
            byte[] r9 = r11.decodedRow
            byte r10 = r9[r5]
            if (r4 == 0) goto L_0x0092
            r8 = r0
            goto L_0x0096
        L_0x0092:
            int r8 = 7 - r8
            int r8 = r1 << r8
        L_0x0096:
            r8 = r8 | r10
            byte r8 = (byte) r8
            r9[r5] = r8
            int r3 = r3 + 1
            goto L_0x0082
        L_0x009d:
            if (r8 != 0) goto L_0x00b5
            int r5 = r3 / 8
            if (r4 == 0) goto L_0x00a5
            r8 = r0
            goto L_0x00a7
        L_0x00a5:
            r8 = 255(0xff, float:3.57E-43)
        L_0x00a7:
            byte r8 = (byte) r8
        L_0x00a8:
            int r9 = r7 - r3
            if (r9 <= r6) goto L_0x00b5
            byte[] r9 = r11.decodedRow
            r9[r5] = r8
            int r3 = r3 + 8
            int r5 = r5 + 1
            goto L_0x00a8
        L_0x00b5:
            int r6 = r7 - r3
            if (r6 <= 0) goto L_0x00d4
            int r6 = r3 % 8
            if (r6 != 0) goto L_0x00c1
            byte[] r8 = r11.decodedRow
            r8[r5] = r0
        L_0x00c1:
            byte[] r8 = r11.decodedRow
            byte r9 = r8[r5]
            if (r4 == 0) goto L_0x00c9
            r6 = r0
            goto L_0x00cd
        L_0x00c9:
            int r6 = 7 - r6
            int r6 = r1 << r6
        L_0x00cd:
            r6 = r6 | r9
            byte r6 = (byte) r6
            r8[r5] = r6
            int r3 = r3 + 1
            goto L_0x00b5
        L_0x00d4:
            r4 = r4 ^ 1
            int r2 = r2 + 1
            goto L_0x006d
        L_0x00d9:
            int r0 = r11.columns
            if (r3 != r0) goto L_0x00e3
            int r3 = r3 + r6
            int r3 = r3 / 8
            r11.decodedLength = r3
            return
        L_0x00e3:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Sum of run-lengths does not equal scan line width: "
            java.lang.String r2 = " > "
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r3, r1, r2)
            int r2 = r11.columns
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOO.C7358R7N8DF4OVS.DxDJysLV5r():void");
    }

    public final void OooO0O0() {
        if (this.decodedPos >= this.decodedLength) {
            this.decodedLength = 0;
            try {
                DxDJysLV5r();
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new IOException("Malformed CCITT stream", e);
            } catch (EOFException e2) {
                if (this.decodedLength == 0) {
                    this.decodedLength = -1;
                } else {
                    throw e2;
                }
            }
            this.decodedPos = 0;
        }
    }

    public final int OooO0oo(int i, boolean z) {
        int i2 = (this.lastChangingElement & true ? 1 : 0) + (z ^ true ? 1 : 0);
        if (i2 > 2) {
            i2 -= 2;
        }
        if (i == 0) {
            return i2;
        }
        while (i2 < this.changesReferenceRowCount) {
            if (i < this.changesReferenceRow[i2]) {
                this.lastChangingElement = i2;
                return i2;
            }
            i2 += 2;
        }
        return -1;
    }

    public final boolean OooOOO() {
        int i = this.o0000OO;
        boolean z = false;
        if (i < 0 || i > 7) {
            int read = this.in.read();
            this.o0000OO0 = read;
            if (read != -1) {
                this.o0000OO = 0;
            } else {
                throw new EOFException("Unexpected end of Huffman RLE stream");
            }
        }
        int i2 = this.o0000OO0;
        if ((i2 & 128) != 0) {
            z = true;
        }
        this.o0000OO0 = i2 << 1;
        this.o0000OO++;
        return z;
    }

    public final int OyIbF7L6XB(C3471R7N8DF4OVS r7n8df4ovs) {
        C7346BsUTWEAMAI bsUTWEAMAI = (C7346BsUTWEAMAI) r7n8df4ovs.o0000OO;
        int i = 0;
        while (true) {
            bsUTWEAMAI = OooOOO() ? bsUTWEAMAI.Wja3o2vx62 : bsUTWEAMAI.HISPj7KHQ7;
            if (bsUTWEAMAI == null) {
                throw new IOException("Unknown code in Huffman RLE stream");
            } else if (bsUTWEAMAI.BsUTWEAMAI) {
                int i2 = bsUTWEAMAI.eyd3OXAZgV;
                i += i2;
                if (i2 < 64) {
                    return i2 >= 0 ? i : this.columns;
                }
                bsUTWEAMAI = (C7346BsUTWEAMAI) r7n8df4ovs.o0000OO;
            }
        }
    }

    public final void Wja3o2vx62() {
        int i = 0;
        this.changesCurrentRowCount = 0;
        boolean z = true;
        do {
            i += z ? OyIbF7L6XB(o0000o0o) : OyIbF7L6XB(o0000o0O);
            int[] iArr = this.changesCurrentRow;
            int i2 = this.changesCurrentRowCount;
            this.changesCurrentRowCount = i2 + 1;
            iArr[i2] = i;
            z = !z;
        } while (i < this.columns);
    }

    public final void eyd3OXAZgV() {
        int i;
        int i2;
        this.changesReferenceRowCount = this.changesCurrentRowCount;
        int[] iArr = this.changesCurrentRow;
        this.changesCurrentRow = this.changesReferenceRow;
        this.changesReferenceRow = iArr;
        int i3 = 0;
        this.changesCurrentRowCount = 0;
        boolean z = true;
        while (i3 < this.columns) {
            C7346BsUTWEAMAI bsUTWEAMAI = (C7346BsUTWEAMAI) o0000oO0.o0000OO;
            while (true) {
                bsUTWEAMAI = OooOOO() ? bsUTWEAMAI.Wja3o2vx62 : bsUTWEAMAI.HISPj7KHQ7;
                if (bsUTWEAMAI == null) {
                    break;
                } else if (bsUTWEAMAI.BsUTWEAMAI) {
                    int i4 = bsUTWEAMAI.eyd3OXAZgV;
                    if (i4 == -4000) {
                        C3471R7N8DF4OVS r7n8df4ovs = o0000o0O;
                        C3471R7N8DF4OVS r7n8df4ovs2 = o0000o0o;
                        int OyIbF7L6XB = OyIbF7L6XB(z ? r7n8df4ovs2 : r7n8df4ovs) + i3;
                        int[] iArr2 = this.changesCurrentRow;
                        int i5 = this.changesCurrentRowCount;
                        this.changesCurrentRowCount = i5 + 1;
                        iArr2[i5] = OyIbF7L6XB;
                        if (!z) {
                            r7n8df4ovs = r7n8df4ovs2;
                        }
                        i3 = OyIbF7L6XB(r7n8df4ovs) + OyIbF7L6XB;
                        int[] iArr3 = this.changesCurrentRow;
                        int i6 = this.changesCurrentRowCount;
                        this.changesCurrentRowCount = i6 + 1;
                        iArr3[i6] = i3;
                    } else if (i4 != -3000) {
                        int OooO0oo = OooO0oo(i3, z);
                        if (OooO0oo >= this.changesReferenceRowCount || OooO0oo == -1) {
                            i = this.columns;
                            i2 = bsUTWEAMAI.eyd3OXAZgV;
                        } else {
                            i = this.changesReferenceRow[OooO0oo];
                            i2 = bsUTWEAMAI.eyd3OXAZgV;
                        }
                        i3 = i + i2;
                        int[] iArr4 = this.changesCurrentRow;
                        int i7 = this.changesCurrentRowCount;
                        iArr4[i7] = i3;
                        this.changesCurrentRowCount = i7 + 1;
                        z = !z;
                    } else {
                        int OooO0oo2 = OooO0oo(i3, z) + 1;
                        i3 = OooO0oo2 >= this.changesReferenceRowCount ? this.columns : this.changesReferenceRow[OooO0oo2];
                    }
                }
            }
        }
    }

    public final boolean markSupported() {
        return false;
    }

    public final int read() {
        int i = this.decodedLength;
        if (i < 0) {
            return 0;
        }
        if (this.decodedPos >= i) {
            OooO0O0();
            if (this.decodedLength < 0) {
                return 0;
            }
        }
        byte[] bArr = this.decodedRow;
        int i2 = this.decodedPos;
        this.decodedPos = i2 + 1;
        return bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final synchronized void reset() {
        throw new IOException("mark/reset not supported");
    }

    public final long skip(long j) {
        int i = this.decodedLength;
        if (i < 0) {
            return -1;
        }
        if (this.decodedPos >= i) {
            OooO0O0();
            if (this.decodedLength < 0) {
                return -1;
            }
        }
        int min = (int) Math.min((long) (this.decodedLength - this.decodedPos), j);
        this.decodedPos += min;
        return (long) min;
    }

    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.decodedLength;
        if (i3 < 0) {
            Arrays.fill(bArr, i, i + i2, (byte) 0);
            return i2;
        }
        if (this.decodedPos >= i3) {
            OooO0O0();
            if (this.decodedLength < 0) {
                Arrays.fill(bArr, i, i + i2, (byte) 0);
                return i2;
            }
        }
        int min = Math.min(this.decodedLength - this.decodedPos, i2);
        System.arraycopy(this.decodedRow, this.decodedPos, bArr, i, min);
        this.decodedPos += min;
        return min;
    }
}
