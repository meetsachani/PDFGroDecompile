package oOOO0O0O.o0Oo0oOo;

/* renamed from: oOOO0O0O.o0Oo0oOo.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C4718OyIbF7L6XB {
    private static final int MAX_COORDINATE_COUNT = 10000;
    private static final int MAX_TRIANGLE_INDICES = 128000;
    private static final int MAX_VERTEX_COUNT = 32000;
    private static final int TYPE_DFL8 = 1684433976;
    private static final int TYPE_MESH = 1835365224;
    private static final int TYPE_MSHP = 1836279920;
    private static final int TYPE_PROJ = 1886547818;
    private static final int TYPE_RAW = 1918990112;
    private static final int TYPE_YTMP = 2037673328;

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e5, code lost:
        r20 = r5;
        r19 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e9, code lost:
        r1 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01bb  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01b9 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r28) {
        /*
            r0 = r28
            int r1 = r28.OooOOOo()
            r2 = 0
            if (r1 == 0) goto L_0x000a
            return r2
        L_0x000a:
            r1 = 7
            r0.OooOoo0(r1)
            int r3 = r28.OooO00o()
            r4 = 1684433976(0x64666c38, float:1.7002196E22)
            r5 = 1
            if (r3 != r4) goto L_0x0037
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r3.<init>()
            java.util.zip.Inflater r4 = new java.util.zip.Inflater
            r4.<init>(r5)
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOOo0(r0, r3, r4)     // Catch:{ all -> 0x0031 }
            if (r0 != 0) goto L_0x002c
            r4.end()
            return r2
        L_0x002c:
            r4.end()
            r0 = r3
            goto L_0x003d
        L_0x0031:
            r0 = move-exception
            r1 = r0
            r4.end()
            throw r1
        L_0x0037:
            r4 = 1918990112(0x72617720, float:4.465801E30)
            if (r3 == r4) goto L_0x003d
            return r2
        L_0x003d:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r0.BsUTWEAMAI()
            int r6 = r0.R7N8DF4OVS()
        L_0x004a:
            if (r4 >= r6) goto L_0x01d3
            int r7 = r0.OooO00o()
            int r7 = r7 + r4
            if (r7 <= r4) goto L_0x01b9
            if (r7 <= r6) goto L_0x0057
            goto L_0x01b9
        L_0x0057:
            int r4 = r0.OooO00o()
            r8 = 1835365224(0x6d657368, float:4.438224E27)
            if (r4 != r8) goto L_0x01c1
            int r4 = r0.OooO00o()
            r8 = 10000(0x2710, float:1.4013E-41)
            if (r4 <= r8) goto L_0x0071
        L_0x0068:
            r1 = r2
            r28 = r3
            r20 = r5
            r19 = r6
            goto L_0x01b7
        L_0x0071:
            float[] r8 = new float[r4]
            r10 = 0
        L_0x0074:
            if (r10 >= r4) goto L_0x0083
            int r11 = r0.OooO00o()
            float r11 = java.lang.Float.intBitsToFloat(r11)
            r8[r10] = r11
            int r10 = r10 + 1
            goto L_0x0074
        L_0x0083:
            int r10 = r0.OooO00o()
            r11 = 32000(0x7d00, float:4.4842E-41)
            if (r10 <= r11) goto L_0x008c
            goto L_0x0068
        L_0x008c:
            r11 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r13 = java.lang.Math.log(r11)
            r28 = r3
            double r2 = (double) r4
            double r2 = r2 * r11
            double r2 = java.lang.Math.log(r2)
            double r2 = r2 / r13
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            oOOO0O0O.o0Oo0Oo.OooOoOO r3 = new oOOO0O0O.o0Oo0Oo.OooOoOO
            byte[] r9 = r0.DxDJysLV5r()
            int r15 = r9.length
            r3.<init>(r9, r15)
            int r9 = r0.BsUTWEAMAI()
            r15 = 8
            int r9 = r9 * r15
            r3.OooO0OO(r9)
            int r9 = r10 * 5
            float[] r9 = new float[r9]
            r11 = 5
            int[] r12 = new int[r11]
            r15 = 0
            r18 = 0
        L_0x00be:
            if (r15 >= r10) goto L_0x00f1
            r1 = 0
        L_0x00c1:
            if (r1 >= r11) goto L_0x00ec
            r19 = r12[r1]
            int r20 = r3.SJowARcXwM(r2)
            int r21 = r20 >> 1
            r11 = r20 & 1
            int r11 = -r11
            r11 = r21 ^ r11
            int r11 = r11 + r19
            if (r11 >= r4) goto L_0x00e5
            if (r11 >= 0) goto L_0x00d7
            goto L_0x00e5
        L_0x00d7:
            int r19 = r18 + 1
            r20 = r8[r11]
            r9[r18] = r20
            r12[r1] = r11
            int r1 = r1 + 1
            r18 = r19
            r11 = 5
            goto L_0x00c1
        L_0x00e5:
            r20 = r5
            r19 = r6
        L_0x00e9:
            r1 = 0
            goto L_0x01b7
        L_0x00ec:
            int r15 = r15 + 1
            r1 = 7
            r11 = 5
            goto L_0x00be
        L_0x00f1:
            int r1 = r3.BsUTWEAMAI()
            r2 = 7
            int r1 = r1 + r2
            r1 = r1 & -8
            r3.OooO0OO(r1)
            r1 = 32
            int r4 = r3.SJowARcXwM(r1)
            oOOO0O0O.o0Oo0oOo.cWbN6pumKk[] r8 = new oOOO0O0O.o0Oo0oOo.C4722cWbN6pumKk[r4]
            r11 = 0
        L_0x0105:
            if (r11 >= r4) goto L_0x01ae
            r12 = 8
            int r15 = r3.SJowARcXwM(r12)
            int r2 = r3.SJowARcXwM(r12)
            int r12 = r3.SJowARcXwM(r1)
            r1 = 128000(0x1f400, float:1.79366E-40)
            if (r12 <= r1) goto L_0x011b
            goto L_0x00e5
        L_0x011b:
            r19 = r6
            double r5 = (double) r10
            r16 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r5 = r5 * r16
            double r5 = java.lang.Math.log(r5)
            double r5 = r5 / r13
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            int r6 = r12 * 3
            float[] r6 = new float[r6]
            int r1 = r12 * 2
            float[] r1 = new float[r1]
            r21 = r1
            r1 = 0
            r22 = 0
        L_0x0139:
            if (r1 >= r12) goto L_0x0190
            int r23 = r3.SJowARcXwM(r5)
            int r24 = r23 >> 1
            r25 = r3
            r20 = 1
            r3 = r23 & 1
            r27 = r21
            r21 = r4
            r4 = r27
            int r3 = -r3
            r3 = r24 ^ r3
            int r3 = r3 + r22
            if (r3 < 0) goto L_0x0156
            if (r3 < r10) goto L_0x0159
        L_0x0156:
            r20 = 1
            goto L_0x00e9
        L_0x0159:
            int r22 = r1 * 3
            int r23 = r3 * 5
            r24 = r9[r23]
            r6[r22] = r24
            int r24 = r22 + 1
            int r26 = r23 + 1
            r26 = r9[r26]
            r6[r24] = r26
            int r22 = r22 + 2
            int r24 = r23 + 2
            r24 = r9[r24]
            r6[r22] = r24
            int r22 = r1 * 2
            int r24 = r23 + 3
            r24 = r9[r24]
            r4[r22] = r24
            r20 = 1
            int r22 = r22 + 1
            int r23 = r23 + 4
            r23 = r9[r23]
            r4[r22] = r23
            int r1 = r1 + 1
            r22 = r3
            r3 = r25
            r27 = r21
            r21 = r4
            r4 = r27
            goto L_0x0139
        L_0x0190:
            r25 = r3
            r20 = 1
            r27 = r21
            r21 = r4
            r4 = r27
            oOOO0O0O.o0Oo0oOo.cWbN6pumKk r1 = new oOOO0O0O.o0Oo0oOo.cWbN6pumKk
            r1.<init>(r15, r2, r6, r4)
            r8[r11] = r1
            int r11 = r11 + 1
            r6 = r19
            r5 = r20
            r4 = r21
            r1 = 32
            r2 = 7
            goto L_0x0105
        L_0x01ae:
            r20 = r5
            r19 = r6
            oOOO0O0O.o0Oo0oOo.R7N8DF4OVS r1 = new oOOO0O0O.o0Oo0oOo.R7N8DF4OVS
            r1.<init>(r8)
        L_0x01b7:
            if (r1 != 0) goto L_0x01bb
        L_0x01b9:
            r2 = 0
            goto L_0x01d4
        L_0x01bb:
            r2 = r28
            r2.add(r1)
            goto L_0x01c6
        L_0x01c1:
            r2 = r3
            r20 = r5
            r19 = r6
        L_0x01c6:
            r0.OooOoOO(r7)
            r3 = r2
            r4 = r7
            r6 = r19
            r5 = r20
            r1 = 7
            r2 = 0
            goto L_0x004a
        L_0x01d3:
            r2 = r3
        L_0x01d4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0oOo.C4718OyIbF7L6XB.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):java.util.ArrayList");
    }
}
