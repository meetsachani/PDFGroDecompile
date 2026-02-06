package oOOO0O0O.o0OOoOOO;

/* renamed from: oOOO0O0O.o0OOoOOO.OooOO0o  reason: case insensitive filesystem */
public abstract class C4397OooOO0o {
    private static final int[] COMPATIBLE_BRANDS = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    private static final int SEARCH_LENGTH = 4096;

    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0101, code lost:
        r0 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean HISPj7KHQ7(oOOO0O0O.o0OOo0oO.C4318OooO0oO r21, boolean r22, boolean r23) {
        /*
            r0 = r21
            long r1 = r21.getLength()
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r6 = 4096(0x1000, double:2.0237E-320)
            if (r5 == 0) goto L_0x0014
            int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r8 <= 0) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r6 = r1
        L_0x0014:
            int r6 = (int) r6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r8 = 64
            r7.<init>((int) r8)
            r8 = 0
            r9 = r8
            r10 = r9
        L_0x001f:
            r11 = 1
            if (r9 >= r6) goto L_0x0031
            r12 = 8
            r7.OooOo(r12)
            byte[] r13 = r7.DxDJysLV5r()
            boolean r13 = r0.peekFully(r13, r8, r12, r11)
            if (r13 != 0) goto L_0x0035
        L_0x0031:
            r5 = r8
            r8 = r11
            goto L_0x0103
        L_0x0035:
            long r13 = r7.OooOOo()
            int r15 = r7.OooO00o()
            r16 = 1
            int r16 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r16 != 0) goto L_0x0057
            byte[] r13 = r7.DxDJysLV5r()
            r0.peekFully(r13, r12, r12)
            r13 = 16
            r7.OooOoO(r13)
            long r16 = r7.OooOO0()
            r3 = r13
            r13 = r16
            goto L_0x006f
        L_0x0057:
            r16 = 0
            int r16 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r16 != 0) goto L_0x006e
            long r16 = r21.getLength()
            int r18 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r18 == 0) goto L_0x006e
            long r13 = r21.getPeekPosition()
            long r16 = r16 - r13
            long r13 = (long) r12
            long r13 = r16 + r13
        L_0x006e:
            r3 = r12
        L_0x006f:
            long r11 = (long) r3
            int r19 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r19 >= 0) goto L_0x0075
            return r8
        L_0x0075:
            int r9 = r9 + r3
            r3 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r15 != r3) goto L_0x0088
            int r3 = (int) r13
            int r6 = r6 + r3
            if (r5 == 0) goto L_0x0085
            long r3 = (long) r6
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x0085
            int r6 = (int) r1
        L_0x0085:
            r3 = -1
            goto L_0x001f
        L_0x0088:
            r3 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r15 == r3) goto L_0x0092
            r3 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r15 != r3) goto L_0x0096
        L_0x0092:
            r5 = r8
            r8 = 1
            goto L_0x0101
        L_0x0096:
            r3 = r5
            long r4 = (long) r9
            long r4 = r4 + r13
            long r4 = r4 - r11
            r20 = r9
            long r8 = (long) r6
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 < 0) goto L_0x00a5
            r5 = 0
            r8 = 1
            goto L_0x0103
        L_0x00a5:
            long r13 = r13 - r11
            int r4 = (int) r13
            int r9 = r20 + r4
            r5 = 1718909296(0x66747970, float:2.8862439E23)
            if (r15 != r5) goto L_0x00f8
            r5 = 8
            if (r4 >= r5) goto L_0x00b4
            r5 = 0
            return r5
        L_0x00b4:
            r5 = 0
            r7.OooOo(r4)
            byte[] r8 = r7.DxDJysLV5r()
            r0.peekFully(r8, r5, r4)
            int r4 = r4 / 4
            r5 = 0
        L_0x00c2:
            if (r5 >= r4) goto L_0x00f2
            r8 = 1
            if (r5 != r8) goto L_0x00cc
            r11 = 4
            r7.OooOoo0(r11)
            goto L_0x00ef
        L_0x00cc:
            int r11 = r7.OooO00o()
            int r12 = r11 >>> 8
            r13 = 3368816(0x336770, float:4.720717E-39)
            if (r12 != r13) goto L_0x00d8
            goto L_0x00ea
        L_0x00d8:
            r12 = 1751476579(0x68656963, float:4.333464E24)
            if (r11 != r12) goto L_0x00e0
            if (r23 == 0) goto L_0x00e0
            goto L_0x00ea
        L_0x00e0:
            int[] r12 = COMPATIBLE_BRANDS
            int r13 = r12.length
            r14 = 0
        L_0x00e4:
            if (r14 >= r13) goto L_0x00ef
            r15 = r12[r14]
            if (r15 != r11) goto L_0x00ec
        L_0x00ea:
            r10 = r8
            goto L_0x00f2
        L_0x00ec:
            int r14 = r14 + 1
            goto L_0x00e4
        L_0x00ef:
            int r5 = r5 + 1
            goto L_0x00c2
        L_0x00f2:
            if (r10 != 0) goto L_0x00f6
            r5 = 0
            return r5
        L_0x00f6:
            r5 = 0
            goto L_0x00fe
        L_0x00f8:
            r5 = 0
            if (r4 == 0) goto L_0x00fe
            r0.advancePeekPosition(r4)
        L_0x00fe:
            r8 = r5
            r5 = r3
            goto L_0x0085
        L_0x0101:
            r0 = r8
            goto L_0x0104
        L_0x0103:
            r0 = r5
        L_0x0104:
            if (r10 == 0) goto L_0x010b
            r1 = r22
            if (r1 != r0) goto L_0x010b
            goto L_0x010c
        L_0x010b:
            r8 = r5
        L_0x010c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOOO.C4397OooOO0o.HISPj7KHQ7(oOOO0O0O.o0OOo0oO.OooO0oO, boolean, boolean):boolean");
    }
}
