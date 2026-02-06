package oOOO0O0O.OoooOo0;

import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooO  reason: case insensitive filesystem */
public final class C0771OooO extends C0785OooOOOO {
    private int growthLimit;

    public C0771OooO(int i) {
        this.HISPj7KHQ7 = C0786OooOOOo.HISPj7KHQ7;
        Object[] objArr = C0799HISPj7KHQ7.eyd3OXAZgV;
        this.Wja3o2vx62 = objArr;
        this.eyd3OXAZgV = objArr;
        if (i >= 0) {
            R7N8DF4OVS(C0786OooOOOo.DxDJysLV5r(i));
            return;
        }
        throw new IllegalArgumentException("Capacity must be a positive value.".toString());
    }

    public final int BsUTWEAMAI(Object obj) {
        Object obj2 = obj;
        int hashCode = (obj2 != null ? obj.hashCode() : 0) * -862048943;
        int i = hashCode ^ (hashCode << 16);
        int i2 = i >>> 7;
        int i3 = i & 127;
        int i4 = this.DxDJysLV5r;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr = this.HISPj7KHQ7;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-((long) i8)) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (long) i3;
            int i9 = i3;
            long j3 = j ^ (j2 * 72340172838076673L);
            for (long j4 = (~j3) & (j3 - 72340172838076673L) & -9187201950435737472L; j4 != 0; j4 &= j4 - 1) {
                int numberOfTrailingZeros = (i5 + (Long.numberOfTrailingZeros(j4) >> 3)) & i4;
                if (C8255OooO0o0.OooO0o(this.Wja3o2vx62[numberOfTrailingZeros], obj2)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((((~j) << 6) & j & -9187201950435737472L) != 0) {
                int DxDJysLV5r = DxDJysLV5r(i2);
                if (this.growthLimit == 0 && ((this.HISPj7KHQ7[DxDJysLV5r >> 3] >> ((DxDJysLV5r & 7) << 3)) & 255) != 254) {
                    int i10 = this.DxDJysLV5r;
                    if (i10 <= 8 || Long.compareUnsigned(((long) this.BsUTWEAMAI) * 32, ((long) i10) * 25) > 0) {
                        OyIbF7L6XB(C0786OooOOOo.Wja3o2vx62(this.DxDJysLV5r));
                    } else {
                        OyIbF7L6XB(this.DxDJysLV5r);
                    }
                    DxDJysLV5r = DxDJysLV5r(i2);
                }
                this.BsUTWEAMAI++;
                int i11 = this.growthLimit;
                long[] jArr2 = this.HISPj7KHQ7;
                int i12 = DxDJysLV5r >> 3;
                long j5 = jArr2[i12];
                int i13 = (DxDJysLV5r & 7) << 3;
                this.growthLimit = i11 - (((j5 >> i13) & 255) == 128 ? 1 : 0);
                jArr2[i12] = (j5 & (~(255 << i13))) | (j2 << i13);
                int i14 = this.DxDJysLV5r;
                int i15 = ((DxDJysLV5r - 7) & i14) + (i14 & 7);
                int i16 = i15 >> 3;
                int i17 = (i15 & 7) << 3;
                jArr2[i16] = ((~(255 << i17)) & jArr2[i16]) | (j2 << i17);
                return ~DxDJysLV5r;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
            i3 = i9;
        }
    }

    public final int DxDJysLV5r(int i) {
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

    public final void OooO00o(Object obj, Object obj2) {
        int BsUTWEAMAI = BsUTWEAMAI(obj);
        if (BsUTWEAMAI < 0) {
            BsUTWEAMAI = ~BsUTWEAMAI;
        }
        this.Wja3o2vx62[BsUTWEAMAI] = obj;
        this.eyd3OXAZgV[BsUTWEAMAI] = obj2;
    }

    public final void OyIbF7L6XB(int i) {
        int i2;
        long[] jArr = this.HISPj7KHQ7;
        Object[] objArr = this.Wja3o2vx62;
        Object[] objArr2 = this.eyd3OXAZgV;
        int i3 = this.DxDJysLV5r;
        R7N8DF4OVS(i);
        Object[] objArr3 = this.Wja3o2vx62;
        Object[] objArr4 = this.eyd3OXAZgV;
        int i4 = 0;
        while (i4 < i3) {
            if (((jArr[i4 >> 3] >> ((i4 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i4];
                int hashCode = (obj != null ? obj.hashCode() : 0) * -862048943;
                int i5 = hashCode ^ (hashCode << 16);
                int DxDJysLV5r = DxDJysLV5r(i5 >>> 7);
                long j = (long) (i5 & 127);
                long[] jArr2 = this.HISPj7KHQ7;
                int i6 = DxDJysLV5r >> 3;
                int i7 = (DxDJysLV5r & 7) << 3;
                i2 = i4;
                jArr2[i6] = (jArr2[i6] & (~(255 << i7))) | (j << i7);
                int i8 = this.DxDJysLV5r;
                int i9 = ((DxDJysLV5r - 7) & i8) + (i8 & 7);
                int i10 = i9 >> 3;
                int i11 = (i9 & 7) << 3;
                jArr2[i10] = (jArr2[i10] & (~(255 << i11))) | (j << i11);
                objArr3[DxDJysLV5r] = obj;
                objArr4[DxDJysLV5r] = objArr2[i2];
            } else {
                i2 = i4;
            }
            i4 = i2 + 1;
        }
    }

    public final void R7N8DF4OVS(int i) {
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
        this.eyd3OXAZgV = new Object[max];
    }

    public final Object SJowARcXwM(int i) {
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
        Object[] objArr = this.eyd3OXAZgV;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0068, code lost:
        if (((r4 & ((~r4) << 6)) & -9187201950435737472L) == 0) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x006a, code lost:
        r10 = -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object cWbN6pumKk(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L_0x0008
            int r1 = r14.hashCode()
            goto L_0x0009
        L_0x0008:
            r1 = r0
        L_0x0009:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13.DxDJysLV5r
            int r1 = r1 >>> 7
        L_0x0016:
            r1 = r1 & r3
            long[] r4 = r13.HISPj7KHQ7
            int r5 = r1 >> 3
            r6 = r1 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r4 = r4[r5]
            int r9 = 64 - r6
            long r4 = r4 << r9
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L_0x0042:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L_0x0061
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.Wja3o2vx62
            r11 = r11[r10]
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r14)
            if (r11 == 0) goto L_0x005b
            goto L_0x006b
        L_0x005b:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L_0x0042
        L_0x0061:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L_0x0074
            r10 = -1
        L_0x006b:
            if (r10 < 0) goto L_0x0072
            java.lang.Object r14 = r13.SJowARcXwM(r10)
            return r14
        L_0x0072:
            r14 = 0
            return r14
        L_0x0074:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0771OooO.cWbN6pumKk(java.lang.Object):java.lang.Object");
    }

    public final void eyd3OXAZgV() {
        this.BsUTWEAMAI = 0;
        long[] jArr = this.HISPj7KHQ7;
        if (jArr != C0786OooOOOo.HISPj7KHQ7) {
            C8179OooO0oO.o00Ooo(jArr);
            long[] jArr2 = this.HISPj7KHQ7;
            int i = this.DxDJysLV5r;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        C8179OooO0oO.o00O0O(0, this.DxDJysLV5r, (Object) null, this.eyd3OXAZgV);
        C8179OooO0oO.o00O0O(0, this.DxDJysLV5r, (Object) null, this.Wja3o2vx62);
        this.growthLimit = C0786OooOOOo.HISPj7KHQ7(this.DxDJysLV5r) - this.BsUTWEAMAI;
    }

    public /* synthetic */ C0771OooO() {
        this(6);
    }
}
