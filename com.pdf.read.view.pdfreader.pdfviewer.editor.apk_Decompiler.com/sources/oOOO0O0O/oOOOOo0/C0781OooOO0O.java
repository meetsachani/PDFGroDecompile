package oOOO0O0O.OoooOo0;

import androidx.collection.Wja3o2vx62;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooOO0O  reason: case insensitive filesystem */
public final class C0781OooOO0O extends Wja3o2vx62 {
    private int growthLimit;

    public C0781OooOO0O(int i) {
        this.HISPj7KHQ7 = C0786OooOOOo.HISPj7KHQ7;
        this.Wja3o2vx62 = C0799HISPj7KHQ7.eyd3OXAZgV;
        if (i >= 0) {
            SJowARcXwM(C0786OooOOOo.DxDJysLV5r(i));
            return;
        }
        throw new IllegalArgumentException("Capacity must be a positive value.".toString());
    }

    public final void BsUTWEAMAI() {
        this.DxDJysLV5r = 0;
        long[] jArr = this.HISPj7KHQ7;
        if (jArr != C0786OooOOOo.HISPj7KHQ7) {
            C8179OooO0oO.o00Ooo(jArr);
            long[] jArr2 = this.HISPj7KHQ7;
            int i = this.eyd3OXAZgV;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        C8179OooO0oO.o00O0O(0, this.eyd3OXAZgV, (Object) null, this.Wja3o2vx62);
        this.growthLimit = C0786OooOOOo.HISPj7KHQ7(this.eyd3OXAZgV) - this.DxDJysLV5r;
    }

    public final boolean DxDJysLV5r(Object obj) {
        int i = this.DxDJysLV5r;
        this.Wja3o2vx62[R7N8DF4OVS(obj)] = obj;
        return this.DxDJysLV5r != i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x006d, code lost:
        if (((r7 & ((~r7) << 6)) & -9187201950435737472L) == 0) goto L_0x0079;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x006f, code lost:
        r11 = -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooO00o(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto L_0x000c
            int r3 = r18.hashCode()
            goto L_0x000d
        L_0x000c:
            r3 = r2
        L_0x000d:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.eyd3OXAZgV
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L_0x001c:
            long[] r7 = r0.HISPj7KHQ7
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r7 = r7[r8]
            int r13 = 64 - r9
            long r7 = r7 << r13
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L_0x0047:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L_0x0066
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.Wja3o2vx62
            r15 = r15[r11]
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r1)
            if (r15 == 0) goto L_0x0060
            goto L_0x0070
        L_0x0060:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L_0x0047
        L_0x0066:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L_0x0079
            r11 = -1
        L_0x0070:
            if (r11 < 0) goto L_0x0073
            r2 = r12
        L_0x0073:
            if (r2 == 0) goto L_0x0078
            r0.OooO0O0(r11)
        L_0x0078:
            return r2
        L_0x0079:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L_0x001c
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0781OooOO0O.OooO00o(java.lang.Object):boolean");
    }

    public final void OooO0O0(int i) {
        this.DxDJysLV5r--;
        long[] jArr = this.HISPj7KHQ7;
        int i2 = i >> 3;
        int i3 = (i & 7) << 3;
        jArr[i2] = (jArr[i2] & (~(255 << i3))) | (254 << i3);
        int i4 = this.eyd3OXAZgV;
        int i5 = ((i - 7) & i4) + (i4 & 7);
        int i6 = i5 >> 3;
        int i7 = (i5 & 7) << 3;
        jArr[i6] = (jArr[i6] & (~(255 << i7))) | (254 << i7);
        this.Wja3o2vx62[i] = null;
    }

    public final void OyIbF7L6XB(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "elements");
        Object[] objArr = wja3o2vx62.Wja3o2vx62;
        long[] jArr = wja3o2vx62.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            this.Wja3o2vx62[R7N8DF4OVS(obj)] = obj;
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i != length) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final int R7N8DF4OVS(Object obj) {
        long j;
        int i;
        long[] jArr;
        Object[] objArr;
        long j2;
        int i2;
        int i3;
        long[] jArr2;
        Object obj2 = obj;
        int i4 = -862048943;
        int hashCode = (obj2 != null ? obj.hashCode() : 0) * -862048943;
        int i5 = hashCode ^ (hashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.eyd3OXAZgV;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr3 = this.HISPj7KHQ7;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j3 = ((jArr3[i11 + 1] << (64 - i12)) & ((-((long) i12)) >> 63)) | (jArr3[i11] >>> i12);
            long j4 = (long) i7;
            int i13 = i7;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & -9187201950435737472L; j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                if (C8255OooO0o0.OooO0o(this.Wja3o2vx62[numberOfTrailingZeros], obj2)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & -9187201950435737472L) != 0) {
                int cWbN6pumKk = cWbN6pumKk(i6);
                if (this.growthLimit != 0 || ((this.HISPj7KHQ7[cWbN6pumKk >> 3] >> ((cWbN6pumKk & 7) << 3)) & 255) == 254) {
                    j = j4;
                } else {
                    int i14 = this.eyd3OXAZgV;
                    if (i14 <= 8 || Long.compareUnsigned(((long) this.DxDJysLV5r) * 32, ((long) i14) * 25) > 0) {
                        int Wja3o2vx62 = C0786OooOOOo.Wja3o2vx62(this.eyd3OXAZgV);
                        long[] jArr4 = this.HISPj7KHQ7;
                        Object[] objArr2 = this.Wja3o2vx62;
                        int i15 = this.eyd3OXAZgV;
                        SJowARcXwM(Wja3o2vx62);
                        Object[] objArr3 = this.Wja3o2vx62;
                        int i16 = 0;
                        while (i16 < i15) {
                            if (((jArr4[i16 >> 3] >> ((i16 & 7) << 3)) & 255) < 128) {
                                Object obj3 = objArr2[i16];
                                int hashCode2 = (obj3 != null ? obj3.hashCode() : 0) * i4;
                                int i17 = hashCode2 ^ (hashCode2 << 16);
                                int cWbN6pumKk2 = cWbN6pumKk(i17 >>> 7);
                                i2 = i6;
                                long j7 = (long) (i17 & 127);
                                long[] jArr5 = this.HISPj7KHQ7;
                                int i18 = cWbN6pumKk2 >> 3;
                                int i19 = (cWbN6pumKk2 & 7) << 3;
                                jArr = jArr4;
                                objArr = objArr2;
                                jArr5[i18] = (jArr5[i18] & (~(255 << i19))) | (j7 << i19);
                                int i20 = this.eyd3OXAZgV;
                                int i21 = ((cWbN6pumKk2 - 7) & i20) + (i20 & 7);
                                int i22 = i21 >> 3;
                                int i23 = (i21 & 7) << 3;
                                j2 = j4;
                                jArr5[i22] = (j7 << i23) | (jArr5[i22] & (~(255 << i23)));
                                objArr3[cWbN6pumKk2] = obj3;
                            } else {
                                jArr = jArr4;
                                objArr = objArr2;
                                i2 = i6;
                                j2 = j4;
                            }
                            i16++;
                            jArr4 = jArr;
                            i6 = i2;
                            j4 = j2;
                            objArr2 = objArr;
                            i4 = -862048943;
                        }
                        j = j4;
                        i = i6;
                    } else {
                        long[] jArr6 = this.HISPj7KHQ7;
                        int i24 = this.eyd3OXAZgV;
                        int i25 = 0;
                        int i26 = 0;
                        while (i25 < i24) {
                            int i27 = i25 >> 3;
                            int i28 = (i25 & 7) << 3;
                            if (((jArr6[i27] >> i28) & 255) == 254) {
                                long[] jArr7 = this.HISPj7KHQ7;
                                jArr7[i27] = (jArr7[i27] & (~(255 << i28))) | (128 << i28);
                                int i29 = this.eyd3OXAZgV;
                                int i30 = ((i25 - 7) & i29) + (i29 & 7);
                                int i31 = i30 >> 3;
                                int i32 = (i30 & 7) << 3;
                                jArr2 = jArr6;
                                i3 = i24;
                                jArr7[i31] = ((~(255 << i32)) & jArr7[i31]) | (128 << i32);
                                i26++;
                            } else {
                                jArr2 = jArr6;
                                i3 = i24;
                            }
                            i25++;
                            jArr6 = jArr2;
                            i24 = i3;
                        }
                        this.growthLimit += i26;
                        i = i6;
                        j = j4;
                    }
                    cWbN6pumKk = cWbN6pumKk(i);
                }
                int i33 = 1;
                this.DxDJysLV5r++;
                int i34 = this.growthLimit;
                long[] jArr8 = this.HISPj7KHQ7;
                int i35 = cWbN6pumKk >> 3;
                long j8 = jArr8[i35];
                int i36 = (cWbN6pumKk & 7) << 3;
                if (((j8 >> i36) & 255) != 128) {
                    i33 = 0;
                }
                this.growthLimit = i34 - i33;
                jArr8[i35] = ((~(255 << i36)) & j8) | (j << i36);
                int i37 = this.eyd3OXAZgV;
                int i38 = ((cWbN6pumKk - 7) & i37) + (i37 & 7);
                int i39 = i38 >> 3;
                int i40 = (i38 & 7) << 3;
                jArr8[i39] = (jArr8[i39] & (~(255 << i40))) | (j << i40);
                return cWbN6pumKk;
            }
            int i41 = i6;
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
            i4 = -862048943;
        }
    }

    public final void SJowARcXwM(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, C0786OooOOOo.eyd3OXAZgV(i)) : 0;
        this.eyd3OXAZgV = max;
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
        this.growthLimit = C0786OooOOOo.HISPj7KHQ7(this.eyd3OXAZgV) - this.DxDJysLV5r;
        this.Wja3o2vx62 = new Object[max];
    }

    public final int cWbN6pumKk(int i) {
        int i2 = this.eyd3OXAZgV;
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

    public /* synthetic */ C0781OooOO0O() {
        this(6);
    }
}
