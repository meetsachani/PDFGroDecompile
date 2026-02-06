package oOOO0O0O.OoooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.d9;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooO0o0  reason: case insensitive filesystem */
public final class C0777OooO0o0 {
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public long[] HISPj7KHQ7 = C0786OooOOOo.HISPj7KHQ7;
    public int[] Wja3o2vx62 = C0797cWbN6pumKk.HISPj7KHQ7();
    public Object[] eyd3OXAZgV = C0799HISPj7KHQ7.eyd3OXAZgV;
    private int growthLimit;

    public C0777OooO0o0() {
        eyd3OXAZgV(C0786OooOOOo.DxDJysLV5r(6));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0079, code lost:
        if (r0.growthLimit != 0) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x008b, code lost:
        if (((r0.HISPj7KHQ7[r2 >> 3] >> ((r2 & 7) << 3)) & 255) != 254) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x008d, code lost:
        r27 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0091, code lost:
        r2 = r0.DxDJysLV5r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0093, code lost:
        if (r2 <= 8) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0095, code lost:
        r18 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x00a7, code lost:
        if (java.lang.Long.compareUnsigned(((long) r0.BsUTWEAMAI) * 32, ((long) r2) * 25) > 0) goto L_0x0107;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x00a9, code lost:
        r2 = r0.HISPj7KHQ7;
        r3 = r0.DxDJysLV5r;
        r4 = 0;
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00af, code lost:
        if (r4 >= r3) goto L_0x00fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00b1, code lost:
        r8 = r4 >> 3;
        r17 = (r4 & 7) << 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00be, code lost:
        if (((r2[r8] >> r17) & 255) != 254) goto L_0x00f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00c0, code lost:
        r13 = r0.HISPj7KHQ7;
        r13[r8] = (r13[r8] & (~(255 << r17))) | (128 << r17);
        r6 = r0.DxDJysLV5r;
        r7 = ((r4 - 7) & r6) + (r6 & 7);
        r6 = r7 >> 3;
        r7 = (r7 & 7) << 3;
        r8 = r2;
        r14 = r3;
        r13[r6] = (r13[r6] & (~(255 << r7))) | (128 << r7);
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00f3, code lost:
        r8 = r2;
        r14 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00f5, code lost:
        r4 = r4 + 1;
        r2 = r8;
        r3 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00fa, code lost:
        r0.growthLimit += r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00ff, code lost:
        r27 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0105, code lost:
        r18 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0107, code lost:
        r2 = oOOO0O0O.OoooOo0.C0786OooOOOo.Wja3o2vx62(r0.DxDJysLV5r);
        r3 = r0.HISPj7KHQ7;
        r4 = r0.Wja3o2vx62;
        r5 = r0.eyd3OXAZgV;
        r6 = r0.DxDJysLV5r;
        eyd3OXAZgV(r2);
        r2 = r0.Wja3o2vx62;
        r7 = r0.eyd3OXAZgV;
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x011d, code lost:
        if (r8 >= r6) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x012d, code lost:
        if (((r3[r8 >> 3] >> ((r8 & 7) << 3)) & r11) >= 128) goto L_0x0185;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x012f, code lost:
        r13 = r4[r8];
        r14 = java.lang.Integer.hashCode(r13) * -862048943;
        r14 = r14 ^ (r14 << 16);
        r15 = HISPj7KHQ7(r14 >>> 7);
        r11 = (long) (r14 & 127);
        r14 = r0.HISPj7KHQ7;
        r16 = r15 >> 3;
        r22 = (r15 & 7) << 3;
        r25 = r3;
        r26 = r4;
        r14[r16] = (r14[r16] & (~(255 << r22))) | (r11 << r22);
        r3 = r0.DxDJysLV5r;
        r4 = ((r15 - 7) & r3) + (r3 & 7);
        r3 = r4 >> 3;
        r4 = (r4 & 7) << 3;
        r27 = r9;
        r14[r3] = (r14[r3] & (~(255 << r4))) | (r11 << r4);
        r2[r15] = r13;
        r7[r15] = r5[r8];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0185, code lost:
        r25 = r3;
        r26 = r4;
        r27 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x018b, code lost:
        r8 = r8 + 1;
        r3 = r25;
        r4 = r26;
        r9 = r27;
        r11 = 255;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0196, code lost:
        r2 = HISPj7KHQ7(r18);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x019a, code lost:
        r17 = r2;
        r3 = 1;
        r0.BsUTWEAMAI++;
        r2 = r0.growthLimit;
        r4 = r0.HISPj7KHQ7;
        r5 = r17 >> 3;
        r6 = r4[r5];
        r8 = (r17 & 7) << 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x01b7, code lost:
        if (((r6 >> r8) & 255) != 128) goto L_0x01ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x01ba, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x01bb, code lost:
        r0.growthLimit = r2 - r3;
        r4[r5] = ((~(255 << r8)) & r6) | (r27 << r8);
        r2 = r0.DxDJysLV5r;
        r3 = ((r17 - 7) & r2) + (r2 & 7);
        r2 = r3 >> 3;
        r3 = (r3 & 7) << 3;
        r4[r2] = (r4[r2] & (~(255 << r3))) | (r27 << r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006f, code lost:
        if (((r7 & ((~r7) << 6)) & -9187201950435737472L) == 0) goto L_0x01ea;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0071, code lost:
        r2 = HISPj7KHQ7(r4);
        r11 = 255;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(int r30, java.lang.Object r31) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            int r2 = java.lang.Integer.hashCode(r30)
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r2 = r2 * r3
            int r4 = r2 << 16
            r2 = r2 ^ r4
            int r4 = r2 >>> 7
            r2 = r2 & 127(0x7f, float:1.78E-43)
            int r5 = r0.DxDJysLV5r
            r6 = r4 & r5
            r8 = 0
        L_0x0018:
            long[] r9 = r0.HISPj7KHQ7
            int r10 = r6 >> 3
            r11 = r6 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            long r12 = r12 >>> r11
            r14 = 1
            int r10 = r10 + r14
            r9 = r9[r10]
            int r15 = 64 - r11
            long r9 = r9 << r15
            r16 = r8
            long r7 = (long) r11
            long r7 = -r7
            r11 = 63
            long r7 = r7 >> r11
            long r7 = r7 & r9
            long r7 = r7 | r12
            long r9 = (long) r2
            r11 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r17 = r9 * r11
            long r14 = r7 ^ r17
            long r11 = r14 - r11
            long r14 = ~r14
            long r11 = r11 & r14
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r14
        L_0x0047:
            r17 = 0
            int r19 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r19 == 0) goto L_0x0066
            int r17 = java.lang.Long.numberOfTrailingZeros(r11)
            int r17 = r17 >> 3
            int r17 = r6 + r17
            r17 = r17 & r5
            int[] r13 = r0.Wja3o2vx62
            r13 = r13[r17]
            if (r13 != r1) goto L_0x005f
            goto L_0x01e1
        L_0x005f:
            r17 = 1
            long r17 = r11 - r17
            long r11 = r11 & r17
            goto L_0x0047
        L_0x0066:
            long r11 = ~r7
            r13 = 6
            long r11 = r11 << r13
            long r7 = r7 & r11
            long r7 = r7 & r14
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            r8 = 8
            if (r7 == 0) goto L_0x01ea
            int r2 = r0.HISPj7KHQ7(r4)
            int r5 = r0.growthLimit
            r11 = 255(0xff, double:1.26E-321)
            if (r5 != 0) goto L_0x008d
            long[] r5 = r0.HISPj7KHQ7
            int r13 = r2 >> 3
            r13 = r5[r13]
            r5 = r2 & 7
            int r5 = r5 << 3
            long r13 = r13 >> r5
            long r13 = r13 & r11
            r15 = 254(0xfe, double:1.255E-321)
            int r5 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r5 != 0) goto L_0x0091
        L_0x008d:
            r27 = r9
            goto L_0x019a
        L_0x0091:
            int r2 = r0.DxDJysLV5r
            if (r2 <= r8) goto L_0x0105
            int r5 = r0.BsUTWEAMAI
            long r13 = (long) r5
            r17 = 32
            long r13 = r13 * r17
            r18 = r4
            long r3 = (long) r2
            r20 = 25
            long r3 = r3 * r20
            int r2 = java.lang.Long.compareUnsigned(r13, r3)
            if (r2 > 0) goto L_0x0107
            long[] r2 = r0.HISPj7KHQ7
            int r3 = r0.DxDJysLV5r
            r4 = 0
            r5 = 0
        L_0x00af:
            if (r4 >= r3) goto L_0x00fa
            int r8 = r4 >> 3
            r13 = r2[r8]
            r17 = r4 & 7
            int r17 = r17 << 3
            long r13 = r13 >> r17
            long r13 = r13 & r11
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 != 0) goto L_0x00f3
            long[] r13 = r0.HISPj7KHQ7
            r20 = r13[r8]
            long r6 = r11 << r17
            long r6 = ~r6
            long r6 = r20 & r6
            r20 = 128(0x80, double:6.32E-322)
            long r22 = r20 << r17
            long r6 = r6 | r22
            r13[r8] = r6
            int r6 = r0.DxDJysLV5r
            int r7 = r4 + -7
            r7 = r7 & r6
            r6 = r6 & 7
            int r7 = r7 + r6
            int r6 = r7 >> 3
            r7 = r7 & 7
            int r7 = r7 << 3
            r20 = r13[r6]
            r8 = r2
            r14 = r3
            long r2 = r11 << r7
            long r2 = ~r2
            long r2 = r20 & r2
            r20 = 128(0x80, double:6.32E-322)
            long r22 = r20 << r7
            long r2 = r2 | r22
            r13[r6] = r2
            int r5 = r5 + 1
            goto L_0x00f5
        L_0x00f3:
            r8 = r2
            r14 = r3
        L_0x00f5:
            int r4 = r4 + 1
            r2 = r8
            r3 = r14
            goto L_0x00af
        L_0x00fa:
            int r2 = r0.growthLimit
            int r2 = r2 + r5
            r0.growthLimit = r2
        L_0x00ff:
            r27 = r9
            r3 = r18
            goto L_0x0196
        L_0x0105:
            r18 = r4
        L_0x0107:
            int r2 = r0.DxDJysLV5r
            int r2 = oOOO0O0O.OoooOo0.C0786OooOOOo.Wja3o2vx62(r2)
            long[] r3 = r0.HISPj7KHQ7
            int[] r4 = r0.Wja3o2vx62
            java.lang.Object[] r5 = r0.eyd3OXAZgV
            int r6 = r0.DxDJysLV5r
            r0.eyd3OXAZgV(r2)
            int[] r2 = r0.Wja3o2vx62
            java.lang.Object[] r7 = r0.eyd3OXAZgV
            r8 = 0
        L_0x011d:
            if (r8 >= r6) goto L_0x00ff
            int r13 = r8 >> 3
            r13 = r3[r13]
            r15 = r8 & 7
            int r15 = r15 << 3
            long r13 = r13 >> r15
            long r13 = r13 & r11
            r15 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L_0x0185
            r13 = r4[r8]
            int r14 = java.lang.Integer.hashCode(r13)
            r15 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r14 = r14 * r15
            int r16 = r14 << 16
            r14 = r14 ^ r16
            int r15 = r14 >>> 7
            int r15 = r0.HISPj7KHQ7(r15)
            r14 = r14 & 127(0x7f, float:1.78E-43)
            long r11 = (long) r14
            long[] r14 = r0.HISPj7KHQ7
            int r16 = r15 >> 3
            r22 = r15 & 7
            int r22 = r22 << 3
            r23 = r14[r16]
            r25 = r3
            r26 = r4
            r20 = 255(0xff, double:1.26E-321)
            long r3 = r20 << r22
            long r3 = ~r3
            long r3 = r23 & r3
            long r22 = r11 << r22
            long r3 = r3 | r22
            r14[r16] = r3
            int r3 = r0.DxDJysLV5r
            int r4 = r15 + -7
            r4 = r4 & r3
            r3 = r3 & 7
            int r4 = r4 + r3
            int r3 = r4 >> 3
            r4 = r4 & 7
            int r4 = r4 << 3
            r22 = r14[r3]
            r27 = r9
            r20 = 255(0xff, double:1.26E-321)
            long r9 = r20 << r4
            long r9 = ~r9
            long r9 = r22 & r9
            long r11 = r11 << r4
            long r9 = r9 | r11
            r14[r3] = r9
            r2[r15] = r13
            r3 = r5[r8]
            r7[r15] = r3
            goto L_0x018b
        L_0x0185:
            r25 = r3
            r26 = r4
            r27 = r9
        L_0x018b:
            int r8 = r8 + 1
            r3 = r25
            r4 = r26
            r9 = r27
            r11 = 255(0xff, double:1.26E-321)
            goto L_0x011d
        L_0x0196:
            int r2 = r0.HISPj7KHQ7(r3)
        L_0x019a:
            r17 = r2
            int r2 = r0.BsUTWEAMAI
            r3 = 1
            int r2 = r2 + r3
            r0.BsUTWEAMAI = r2
            int r2 = r0.growthLimit
            long[] r4 = r0.HISPj7KHQ7
            int r5 = r17 >> 3
            r6 = r4[r5]
            r8 = r17 & 7
            int r8 = r8 << 3
            long r9 = r6 >> r8
            r11 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r11
            r13 = 128(0x80, double:6.32E-322)
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 != 0) goto L_0x01ba
            goto L_0x01bb
        L_0x01ba:
            r3 = 0
        L_0x01bb:
            int r2 = r2 - r3
            r0.growthLimit = r2
            long r2 = r11 << r8
            long r2 = ~r2
            long r2 = r2 & r6
            long r6 = r27 << r8
            long r2 = r2 | r6
            r4[r5] = r2
            int r2 = r0.DxDJysLV5r
            int r3 = r17 + -7
            r3 = r3 & r2
            r2 = r2 & 7
            int r3 = r3 + r2
            int r2 = r3 >> 3
            r3 = r3 & 7
            int r3 = r3 << 3
            r5 = r4[r2]
            r7 = 255(0xff, double:1.26E-321)
            long r7 = r7 << r3
            long r7 = ~r7
            long r5 = r5 & r7
            long r7 = r27 << r3
            long r5 = r5 | r7
            r4[r2] = r5
        L_0x01e1:
            int[] r2 = r0.Wja3o2vx62
            r2[r17] = r1
            java.lang.Object[] r1 = r0.eyd3OXAZgV
            r1[r17] = r31
            return
        L_0x01ea:
            r3 = r4
            int r8 = r16 + 8
            int r6 = r6 + r8
            r6 = r6 & r5
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0777OooO0o0.DxDJysLV5r(int, java.lang.Object):void");
    }

    public final int HISPj7KHQ7(int i) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0060, code lost:
        if (((r4 & ((~r4) << 6)) & -9187201950435737472L) == 0) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0062, code lost:
        r10 = -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.DxDJysLV5r
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L_0x0013:
            long[] r4 = r13.HISPj7KHQ7
            int r5 = r0 >> 3
            r6 = r0 & 7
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
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L_0x003e:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L_0x0059
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.Wja3o2vx62
            r11 = r11[r10]
            if (r11 != r14) goto L_0x0053
            goto L_0x0063
        L_0x0053:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L_0x003e
        L_0x0059:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L_0x006c
            r10 = -1
        L_0x0063:
            if (r10 < 0) goto L_0x006a
            java.lang.Object[] r14 = r13.eyd3OXAZgV
            r14 = r14[r10]
            goto L_0x006b
        L_0x006a:
            r14 = 0
        L_0x006b:
            return r14
        L_0x006c:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L_0x0013
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0777OooO0o0.Wja3o2vx62(int):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r26v0, types: [java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00cf, code lost:
        r24 = r3;
        r7 = -9187201950435737472L;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00dd, code lost:
        if (((r5 & ((~r5) << 6)) & -9187201950435737472L) == 0) goto L_0x00ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00df, code lost:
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
            boolean r3 = r1 instanceof oOOO0O0O.OoooOo0.C0777OooO0o0
            r4 = 0
            if (r3 != 0) goto L_0x000e
            return r4
        L_0x000e:
            oOOO0O0O.OoooOo0.OooO0o0 r1 = (oOOO0O0O.OoooOo0.C0777OooO0o0) r1
            int r3 = r1.BsUTWEAMAI
            int r5 = r0.BsUTWEAMAI
            if (r3 == r5) goto L_0x0017
            return r4
        L_0x0017:
            int[] r3 = r0.Wja3o2vx62
            java.lang.Object[] r5 = r0.eyd3OXAZgV
            long[] r6 = r0.HISPj7KHQ7
            int r7 = r6.length
            int r7 = r7 + -2
            if (r7 < 0) goto L_0x0149
            r8 = r4
        L_0x0023:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r14
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 == 0) goto L_0x014b
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
        L_0x003c:
            if (r4 >= r11) goto L_0x013a
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r9 & r16
            r18 = 128(0x80, double:6.32E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L_0x011c
            int r16 = r8 << 3
            int r16 = r16 + r4
            r12 = r3[r16]
            r14 = r5[r16]
            if (r14 != 0) goto L_0x0100
            java.lang.Object r14 = r1.Wja3o2vx62(r12)
            if (r14 != 0) goto L_0x00e8
            r1.getClass()
            int r14 = java.lang.Integer.hashCode(r12)
            r15 = -862048943(0xffffffffcc9e2d51, float:-8.2930312E7)
            int r14 = r14 * r15
            int r15 = r14 << 16
            r14 = r14 ^ r15
            r15 = r14 & 127(0x7f, float:1.78E-43)
            int r2 = r1.DxDJysLV5r
            int r14 = r14 >>> r13
            r14 = r14 & r2
            r19 = 0
        L_0x006e:
            long[] r13 = r1.HISPj7KHQ7
            int r20 = r14 >> 3
            r21 = r14 & 7
            int r0 = r21 << 3
            r21 = r13[r20]
            long r21 = r21 >>> r0
            r16 = 1
            int r20 = r20 + 1
            r23 = r13[r20]
            int r13 = 64 - r0
            long r23 = r23 << r13
            r13 = r5
            r20 = r6
            long r5 = (long) r0
            long r5 = -r5
            r0 = 63
            long r5 = r5 >> r0
            long r5 = r23 & r5
            long r5 = r21 | r5
            r0 = r7
            r21 = r8
            long r7 = (long) r15
            r22 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r7 = r7 * r22
            long r7 = r7 ^ r5
            long r22 = r7 - r22
            long r7 = ~r7
            long r7 = r22 & r7
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r17
        L_0x00a8:
            r22 = 0
            int r24 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r24 == 0) goto L_0x00cf
            int r22 = java.lang.Long.numberOfTrailingZeros(r7)
            int r22 = r22 >> 3
            int r22 = r14 + r22
            r22 = r22 & r2
            r24 = r3
            int[] r3 = r1.Wja3o2vx62
            r3 = r3[r22]
            if (r3 != r12) goto L_0x00c6
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L_0x00e1
        L_0x00c6:
            r22 = 1
            long r22 = r7 - r22
            long r7 = r7 & r22
            r3 = r24
            goto L_0x00a8
        L_0x00cf:
            r24 = r3
            long r7 = ~r5
            r3 = 6
            long r7 = r7 << r3
            long r5 = r5 & r7
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r7
            int r3 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r3 == 0) goto L_0x00ec
            r22 = -1
        L_0x00e1:
            if (r22 < 0) goto L_0x00e5
            r2 = 1
            goto L_0x00e6
        L_0x00e5:
            r2 = 0
        L_0x00e6:
            if (r2 != 0) goto L_0x00ea
        L_0x00e8:
            r2 = 0
            goto L_0x00ff
        L_0x00ea:
            r2 = 0
            goto L_0x0119
        L_0x00ec:
            r3 = 8
            int r19 = r19 + 8
            int r14 = r14 + r19
            r14 = r14 & r2
            r7 = r0
            r5 = r13
            r6 = r20
            r8 = r21
            r3 = r24
            r0 = r25
            goto L_0x006e
        L_0x00ff:
            return r2
        L_0x0100:
            r24 = r3
            r13 = r5
            r20 = r6
            r0 = r7
            r21 = r8
            r2 = 0
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            java.lang.Object r3 = r1.Wja3o2vx62(r12)
            boolean r3 = r14.equals(r3)
            if (r3 != 0) goto L_0x0119
            return r2
        L_0x0119:
            r3 = 8
            goto L_0x0127
        L_0x011c:
            r24 = r3
            r13 = r5
            r20 = r6
            r0 = r7
            r21 = r8
            r7 = r14
            r2 = 0
            r3 = r12
        L_0x0127:
            long r9 = r9 >> r3
            int r4 = r4 + 1
            r12 = r3
            r14 = r7
            r5 = r13
            r6 = r20
            r8 = r21
            r3 = r24
            r2 = 1
            r13 = 7
            r7 = r0
            r0 = r25
            goto L_0x003c
        L_0x013a:
            r24 = r3
            r13 = r5
            r20 = r6
            r0 = r7
            r21 = r8
            r3 = r12
            r2 = 0
            if (r11 != r3) goto L_0x0149
            r4 = r21
            goto L_0x0153
        L_0x0149:
            r0 = 1
            goto L_0x0163
        L_0x014b:
            r24 = r3
            r2 = r4
            r13 = r5
            r20 = r6
            r0 = r7
            r4 = r8
        L_0x0153:
            if (r4 == r0) goto L_0x0149
            int r8 = r4 + 1
            r7 = r0
            r4 = r2
            r5 = r13
            r6 = r20
            r3 = r24
            r2 = 1
            r0 = r25
            goto L_0x0023
        L_0x0163:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooOo0.C0777OooO0o0.equals(java.lang.Object):boolean");
    }

    public final void eyd3OXAZgV(int i) {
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
        this.Wja3o2vx62 = new int[max];
        this.eyd3OXAZgV = new Object[max];
    }

    public final int hashCode() {
        int[] iArr = this.Wja3o2vx62;
        Object[] objArr = this.eyd3OXAZgV;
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
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr[i6];
                            Object obj = objArr[i6];
                            i3 += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i7);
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
        if (this.BsUTWEAMAI == 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.Wja3o2vx62;
        Object[] objArr = this.eyd3OXAZgV;
        long[] jArr = this.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            sb.append(i6);
                            sb.append(d9.i.f4696b);
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i2++;
                            if (i2 < this.BsUTWEAMAI) {
                                sb.append(", ");
                            }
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
        sb.append('}');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "s.append('}').toString()");
        return sb2;
    }
}
