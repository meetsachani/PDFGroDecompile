package oOOO0O0O.OoooOo0;

import com.ironsource.d9;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooO0o  reason: case insensitive filesystem */
public final class C0776OooO0o {
    public long[] HISPj7KHQ7;
    public int[] Wja3o2vx62;
    public int eyd3OXAZgV;
    private int growthLimit;

    public final void HISPj7KHQ7(int i) {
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
        this.growthLimit = C0786OooOOOo.HISPj7KHQ7(this.eyd3OXAZgV) + 0;
        this.Wja3o2vx62 = new int[max];
    }

    /* JADX WARNING: type inference failed for: r26v0, types: [java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00c1, code lost:
        r5 = -9187201950435737472L;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00cd, code lost:
        if (((r2 & ((~r2) << 6)) & -9187201950435737472L) == 0) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00cf, code lost:
        r22 = -1;
     */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r26) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            r2 = 1
            if (r1 != r0) goto L_0x0008
            return r2
        L_0x0008:
            boolean r3 = r1 instanceof oOOO0O0O.OoooOo0.C0776OooO0o
            r4 = 0
            if (r3 != 0) goto L_0x000e
            return r4
        L_0x000e:
            oOOO0O0O.OoooOo0.OooO0o r1 = (oOOO0O0O.OoooOo0.C0776OooO0o) r1
            r1.getClass()
            int[] r3 = r0.Wja3o2vx62
            long[] r5 = r0.HISPj7KHQ7
            int r6 = r5.length
            int r6 = r6 + -2
            if (r6 < 0) goto L_0x0115
            r7 = r4
        L_0x001d:
            r8 = r5[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r13
            int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r10 == 0) goto L_0x0117
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r15 = r4
        L_0x0037:
            if (r15 >= r10) goto L_0x0109
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r8 & r16
            r18 = 128(0x80, double:6.32E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L_0x00f0
            int r16 = r7 << 3
            int r16 = r16 + r15
            r11 = r3[r16]
            r1.getClass()
            int r16 = java.lang.Integer.hashCode(r11)
            r17 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r16 = r16 * r17
            int r17 = r16 << 16
            r16 = r16 ^ r17
            r4 = r16 & 127(0x7f, float:1.78E-43)
            int r13 = r1.eyd3OXAZgV
            int r14 = r16 >>> 7
            r14 = r14 & r13
            r16 = 0
        L_0x0062:
            long[] r12 = r1.HISPj7KHQ7
            int r20 = r14 >> 3
            r21 = r14 & 7
            int r2 = r21 << 3
            r22 = r12[r20]
            long r22 = r22 >>> r2
            r21 = 1
            int r20 = r20 + 1
            r20 = r12[r20]
            int r12 = 64 - r2
            long r20 = r20 << r12
            r12 = r3
            long r2 = (long) r2
            long r2 = -r2
            r24 = 63
            long r2 = r2 >> r24
            long r2 = r20 & r2
            long r2 = r22 | r2
            r20 = r5
            r21 = r6
            long r5 = (long) r4
            r22 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r5 = r5 * r22
            long r5 = r5 ^ r2
            long r22 = r5 - r22
            long r5 = ~r5
            long r5 = r22 & r5
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r18
        L_0x009c:
            r22 = 0
            int r24 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r24 == 0) goto L_0x00c1
            int r22 = java.lang.Long.numberOfTrailingZeros(r5)
            int r22 = r22 >> 3
            int r22 = r14 + r22
            r22 = r22 & r13
            int[] r0 = r1.Wja3o2vx62
            r0 = r0[r22]
            if (r0 != r11) goto L_0x00b8
            r5 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L_0x00d1
        L_0x00b8:
            r22 = 1
            long r22 = r5 - r22
            long r5 = r5 & r22
            r0 = r25
            goto L_0x009c
        L_0x00c1:
            long r5 = ~r2
            r0 = 6
            long r5 = r5 << r0
            long r2 = r2 & r5
            r5 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r5
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L_0x00de
            r22 = -1
        L_0x00d1:
            if (r22 < 0) goto L_0x00d5
            r0 = 1
            goto L_0x00d6
        L_0x00d5:
            r0 = 0
        L_0x00d6:
            if (r0 != 0) goto L_0x00da
            r0 = 0
            return r0
        L_0x00da:
            r0 = 0
            r2 = 8
            goto L_0x00f8
        L_0x00de:
            r0 = 0
            r2 = 8
            int r16 = r16 + 8
            int r14 = r14 + r16
            r14 = r14 & r13
            r0 = r25
            r3 = r12
            r5 = r20
            r6 = r21
            r2 = 1
            goto L_0x0062
        L_0x00f0:
            r12 = r3
            r0 = r4
            r20 = r5
            r21 = r6
            r2 = r11
            r5 = r13
        L_0x00f8:
            long r8 = r8 >> r2
            int r15 = r15 + 1
            r4 = r0
            r11 = r2
            r13 = r5
            r3 = r12
            r5 = r20
            r6 = r21
            r2 = 1
            r12 = 7
            r0 = r25
            goto L_0x0037
        L_0x0109:
            r12 = r3
            r0 = r4
            r20 = r5
            r21 = r6
            r2 = r11
            if (r10 != r2) goto L_0x0115
            r6 = r21
            goto L_0x011b
        L_0x0115:
            r0 = 1
            goto L_0x0128
        L_0x0117:
            r12 = r3
            r0 = r4
            r20 = r5
        L_0x011b:
            if (r7 == r6) goto L_0x0115
            int r7 = r7 + 1
            r4 = r0
            r3 = r12
            r5 = r20
            r2 = 1
            r0 = r25
            goto L_0x001d
        L_0x0128:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0776OooO0o.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int[] iArr = this.Wja3o2vx62;
        long[] jArr = this.HISPj7KHQ7;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            i3 = Integer.hashCode(iArr[(i2 << 3) + i5]) + i3;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        return i3;
                    }
                }
                if (i2 == length) {
                    i = i3;
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(d9.i.d);
        int[] iArr = this.Wja3o2vx62;
        long[] jArr = this.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0:
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = iArr[(i << 3) + i4];
                            if (i2 == -1) {
                                sb.append("...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sb.append(", ");
                            }
                            sb.append(i5);
                            i2++;
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        sb.append(d9.i.e);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
