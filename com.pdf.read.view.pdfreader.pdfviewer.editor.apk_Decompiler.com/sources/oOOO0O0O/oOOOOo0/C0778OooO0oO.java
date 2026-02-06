package oOOO0O0O.OoooOo0;

import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooO0oO  reason: case insensitive filesystem */
public final class C0778OooO0oO extends C0782OooOO0o {
    private int growthLimit;

    public C0778OooO0oO(int i) {
        this.HISPj7KHQ7 = C0786OooOOOo.HISPj7KHQ7;
        this.Wja3o2vx62 = C0799HISPj7KHQ7.eyd3OXAZgV;
        this.eyd3OXAZgV = C0797cWbN6pumKk.HISPj7KHQ7();
        if (i >= 0) {
            DxDJysLV5r(C0786OooOOOo.DxDJysLV5r(i));
            return;
        }
        throw new IllegalArgumentException("Capacity must be a positive value.".toString());
    }

    public final void BsUTWEAMAI(int i) {
        this.BsUTWEAMAI--;
        long[] jArr = this.HISPj7KHQ7;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (254 << i3);
        int i4 = this.DxDJysLV5r;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        this.Wja3o2vx62[i] = null;
    }

    public final void DxDJysLV5r(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, C0786OooOOOo.eyd3OXAZgV(i)) : 0;
        this.DxDJysLV5r = max;
        if (max == 0) {
            jArr = C0786OooOOOo.HISPj7KHQ7;
        } else {
            jArr = new long[(((max + 15) & -8) >> 3)];
            C8179OooO0oO.o00Ooo(jArr);
        }
        this.HISPj7KHQ7 = jArr;
        int i2 = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        this.growthLimit = C0786OooOOOo.HISPj7KHQ7(this.DxDJysLV5r) - this.BsUTWEAMAI;
        this.Wja3o2vx62 = new Object[max];
        this.eyd3OXAZgV = new int[max];
    }

    public final int Wja3o2vx62(int i) {
        int i2 = this.DxDJysLV5r;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.HISPj7KHQ7;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-((long) i6)) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & -9187201950435737472L;
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final int eyd3OXAZgV(Object obj) {
        long j;
        long[] jArr;
        Object[] objArr;
        long j2;
        int i;
        long[] jArr2;
        Object obj2 = obj;
        int i2 = -862048943;
        int hashCode = (obj2 != null ? obj.hashCode() : 0) * -862048943;
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.DxDJysLV5r;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr3 = this.HISPj7KHQ7;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr3[i9 + 1] << (64 - i10)) & ((-((long) i10)) >> 63)) | (jArr3[i9] >>> i10);
            long j4 = (long) i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & -9187201950435737472L; j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (C8255OooO0o0.OooO0o(this.Wja3o2vx62[numberOfTrailingZeros], obj2)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & -9187201950435737472L) != 0) {
                int Wja3o2vx62 = Wja3o2vx62(i4);
                long j7 = 255;
                if (this.growthLimit != 0 || ((this.HISPj7KHQ7[Wja3o2vx62 >> 3] >> ((Wja3o2vx62 & 7) << 3)) & 255) == 254) {
                    j = j4;
                } else {
                    int i12 = this.DxDJysLV5r;
                    if (i12 <= 8 || Long.compareUnsigned(((long) this.BsUTWEAMAI) * 32, ((long) i12) * 25) > 0) {
                        int Wja3o2vx622 = C0786OooOOOo.Wja3o2vx62(this.DxDJysLV5r);
                        long[] jArr4 = this.HISPj7KHQ7;
                        Object[] objArr2 = this.Wja3o2vx62;
                        int[] iArr = this.eyd3OXAZgV;
                        int i13 = this.DxDJysLV5r;
                        DxDJysLV5r(Wja3o2vx622);
                        Object[] objArr3 = this.Wja3o2vx62;
                        int[] iArr2 = this.eyd3OXAZgV;
                        int i14 = 0;
                        while (i14 < i13) {
                            if (((jArr4[i14 >> 3] >> ((i14 & 7) << 3)) & j7) < 128) {
                                Object obj3 = objArr2[i14];
                                int hashCode2 = (obj3 != null ? obj3.hashCode() : 0) * i2;
                                int i15 = hashCode2 ^ (hashCode2 << 16);
                                int Wja3o2vx623 = Wja3o2vx62(i15 >>> 7);
                                long j8 = (long) (i15 & 127);
                                long[] jArr5 = this.HISPj7KHQ7;
                                int i16 = Wja3o2vx623 >> 3;
                                int i17 = (Wja3o2vx623 & 7) << 3;
                                jArr = jArr4;
                                objArr = objArr2;
                                jArr5[i16] = (jArr5[i16] & (~(255 << i17))) | (j8 << i17);
                                int i18 = this.DxDJysLV5r;
                                int i19 = ((Wja3o2vx623 - 7) & i18) + (i18 & 7);
                                int i20 = i19 >> 3;
                                int i21 = (i19 & 7) << 3;
                                j2 = j4;
                                jArr5[i20] = (j8 << i21) | (jArr5[i20] & (~(255 << i21)));
                                objArr3[Wja3o2vx623] = obj3;
                                iArr2[Wja3o2vx623] = iArr[i14];
                            } else {
                                jArr = jArr4;
                                objArr = objArr2;
                                j2 = j4;
                            }
                            i14++;
                            jArr4 = jArr;
                            j4 = j2;
                            objArr2 = objArr;
                            i2 = -862048943;
                            j7 = 255;
                        }
                    } else {
                        long[] jArr6 = this.HISPj7KHQ7;
                        int i22 = this.DxDJysLV5r;
                        int i23 = 0;
                        int i24 = 0;
                        while (i23 < i22) {
                            int i25 = i23 >> 3;
                            int i26 = (i23 & 7) << 3;
                            if (((jArr6[i25] >> i26) & 255) == 254) {
                                long[] jArr7 = this.HISPj7KHQ7;
                                jArr7[i25] = (jArr7[i25] & (~(255 << i26))) | (128 << i26);
                                int i27 = this.DxDJysLV5r;
                                int i28 = ((i23 - 7) & i27) + (i27 & 7);
                                int i29 = i28 >> 3;
                                int i30 = (i28 & 7) << 3;
                                jArr2 = jArr6;
                                i = i22;
                                jArr7[i29] = ((~(255 << i30)) & jArr7[i29]) | (128 << i30);
                                i24++;
                            } else {
                                jArr2 = jArr6;
                                i = i22;
                            }
                            i23++;
                            jArr6 = jArr2;
                            i22 = i;
                        }
                        this.growthLimit += i24;
                    }
                    j = j4;
                    Wja3o2vx62 = Wja3o2vx62(i4);
                }
                int i31 = 1;
                this.BsUTWEAMAI++;
                int i32 = this.growthLimit;
                long[] jArr8 = this.HISPj7KHQ7;
                int i33 = Wja3o2vx62 >> 3;
                long j9 = jArr8[i33];
                int i34 = (Wja3o2vx62 & 7) << 3;
                if (((j9 >> i34) & 255) != 128) {
                    i31 = 0;
                }
                this.growthLimit = i32 - i31;
                jArr8[i33] = ((~(255 << i34)) & j9) | (j << i34);
                int i35 = this.DxDJysLV5r;
                int i36 = ((Wja3o2vx62 - 7) & i35) + (i35 & 7);
                int i37 = i36 >> 3;
                int i38 = (i36 & 7) << 3;
                jArr8[i37] = (jArr8[i37] & (~(255 << i38))) | (j << i38);
                return ~Wja3o2vx62;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
            i2 = -862048943;
        }
    }

    public /* synthetic */ C0778OooO0oO() {
        this(6);
    }
}
