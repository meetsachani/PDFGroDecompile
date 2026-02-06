package oOOO0O0O.o00000oo;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o00000oo.OooOo00  reason: case insensitive filesystem */
public final class C1161OooOo00 {
    private final C1158OooOOoo ctrlPoint = new C1158OooOOoo();
    private final C1158OooOOoo currentPoint = new C1158OooOOoo();
    private final List<C1157OooOOo0> nodes = new ArrayList();
    private final C1158OooOOoo reflectiveCtrlPoint = new C1158OooOOoo();
    private final C1158OooOOoo segmentPoint = new C1158OooOOoo();

    public static void DxDJysLV5r(C1101OooOoO oooOoO, double d, double d2, double d3, double d4, double d5, double d6, double d7, boolean z, boolean z2) {
        double d8;
        double d9;
        double d10 = d;
        double d11 = d3;
        double d12 = d5;
        boolean z3 = z2;
        double d13 = (d7 / ((double) 180)) * 3.141592653589793d;
        double cos = Math.cos(d13);
        double sin = Math.sin(d13);
        double d14 = ((d2 * sin) + (d10 * cos)) / d12;
        double d15 = ((d2 * cos) + ((-d10) * sin)) / d6;
        double d16 = ((d4 * sin) + (d11 * cos)) / d12;
        double d17 = ((d4 * cos) + ((-d11) * sin)) / d6;
        double d18 = d14 - d16;
        double d19 = d15 - d17;
        double d20 = (double) 2;
        double d21 = (d14 + d16) / d20;
        double d22 = (d15 + d17) / d20;
        double d23 = (d19 * d19) + (d18 * d18);
        if (d23 != 0.0d) {
            double d24 = (1.0d / d23) - 0.25d;
            if (d24 < 0.0d) {
                double sqrt = (double) ((float) (Math.sqrt(d23) / 1.99999d));
                DxDJysLV5r(oooOoO, d, d2, d3, d4, d12 * sqrt, d6 * sqrt, d7, z, z2);
                return;
            }
            double sqrt2 = Math.sqrt(d24);
            double d25 = d18 * sqrt2;
            double d26 = sqrt2 * d19;
            boolean z4 = z2;
            if (z == z4) {
                d9 = d21 - d26;
                d8 = d22 + d25;
            } else {
                d9 = d21 + d26;
                d8 = d22 - d25;
            }
            double atan2 = Math.atan2(d15 - d8, d14 - d9);
            double d27 = d20;
            double atan22 = Math.atan2(d17 - d8, d16 - d9) - atan2;
            int i = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
            if (z4 != (i >= 0)) {
                atan22 = i > 0 ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d28 = d9 * d12;
            double d29 = d8 * d6;
            double d30 = (d28 * cos) - (d29 * sin);
            double d31 = (d29 * cos) + (d28 * sin);
            double d32 = (double) 4;
            int ceil = (int) Math.ceil(Math.abs((atan22 * d32) / 3.141592653589793d));
            double cos2 = Math.cos(d13);
            double sin2 = Math.sin(d13);
            double cos3 = Math.cos(atan2);
            double sin3 = Math.sin(atan2);
            double d33 = d32;
            double d34 = -d12;
            double d35 = d34 * cos2;
            double d36 = d6 * sin2;
            double d37 = (d35 * sin3) - (d36 * cos3);
            double d38 = d34 * sin2;
            double d39 = d6 * cos2;
            double d40 = (cos3 * d39) + (sin3 * d38);
            double d41 = atan2;
            double d42 = atan22 / ((double) ceil);
            double d43 = d;
            double d44 = d41;
            double d45 = d37;
            int i2 = 0;
            double d46 = d40;
            double d47 = d2;
            while (i2 < ceil) {
                double d48 = d44 + d42;
                double sin4 = Math.sin(d48);
                double cos4 = Math.cos(d48);
                double d49 = d42;
                double d50 = (((d12 * cos2) * cos4) + d30) - (d36 * sin4);
                int i3 = ceil;
                double d51 = (d39 * sin4) + (d12 * sin2 * cos4) + d31;
                double d52 = (d35 * sin4) - (d36 * cos4);
                double d53 = (cos4 * d39) + (sin4 * d38);
                double d54 = d48 - d44;
                double tan = Math.tan(d54 / d27);
                double sqrt3 = ((Math.sqrt(((3.0d * tan) * tan) + d33) - ((double) 1)) * Math.sin(d54)) / ((double) 3);
                ((cWbN6pumKk) oooOoO).R7N8DF4OVS((float) ((d45 * sqrt3) + d43), (float) ((d46 * sqrt3) + d47), (float) (d50 - (sqrt3 * d52)), (float) (d51 - (sqrt3 * d53)), (float) d50, (float) d51);
                i2++;
                sin2 = sin2;
                d38 = d38;
                d43 = d50;
                d47 = d51;
                d44 = d48;
                d46 = d53;
                d45 = d52;
                ceil = i3;
                d42 = d49;
                d12 = d5;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x00f5 A[EDGE_INSN: B:106:0x00f5->B:64:0x00f5 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00ee A[LOOP:4: B:38:0x00b1->B:62:0x00ee, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void BsUTWEAMAI(java.lang.String r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            java.lang.String r2 = "pathData"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            java.util.List<oOOO0O0O.o00000oo.OooOOo0> r2 = r0.nodes
            r2.clear()
            r2 = 0
            r3 = 1
            r5 = r2
            r4 = r3
        L_0x0012:
            int r6 = r20.length()
            if (r4 >= r6) goto L_0x0148
        L_0x0018:
            int r6 = r20.length()
            r7 = 69
            r8 = 101(0x65, float:1.42E-43)
            if (r4 >= r6) goto L_0x003c
            char r6 = r1.charAt(r4)
            int r9 = r6 + -65
            int r10 = r6 + -90
            int r10 = r10 * r9
            if (r10 <= 0) goto L_0x0034
            int r9 = r6 + -97
            int r10 = r6 + -122
            int r10 = r10 * r9
            if (r10 > 0) goto L_0x0039
        L_0x0034:
            if (r6 == r8) goto L_0x0039
            if (r6 == r7) goto L_0x0039
            goto L_0x003c
        L_0x0039:
            int r4 = r4 + 1
            goto L_0x0018
        L_0x003c:
            java.lang.String r5 = r1.substring(r5, r4)
            java.lang.String r6 = "this as java.lang.String…ing(startIndex, endIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            int r9 = r5.length()
            int r9 = r9 - r3
            r10 = r2
            r11 = r10
        L_0x004c:
            r12 = 32
            if (r10 > r9) goto L_0x0071
            if (r11 != 0) goto L_0x0054
            r13 = r10
            goto L_0x0055
        L_0x0054:
            r13 = r9
        L_0x0055:
            char r13 = r5.charAt(r13)
            int r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r13, r12)
            if (r13 > 0) goto L_0x0061
            r13 = r3
            goto L_0x0062
        L_0x0061:
            r13 = r2
        L_0x0062:
            if (r11 != 0) goto L_0x006b
            if (r13 != 0) goto L_0x0068
            r11 = r3
            goto L_0x004c
        L_0x0068:
            int r10 = r10 + 1
            goto L_0x004c
        L_0x006b:
            if (r13 != 0) goto L_0x006e
            goto L_0x0071
        L_0x006e:
            int r9 = r9 + -1
            goto L_0x004c
        L_0x0071:
            int r9 = r9 + 1
            java.lang.CharSequence r5 = r5.subSequence(r10, r9)
            java.lang.String r5 = r5.toString()
            int r9 = r5.length()
            if (r9 <= 0) goto L_0x0141
            char r9 = r5.charAt(r2)
            r10 = 122(0x7a, float:1.71E-43)
            if (r9 == r10) goto L_0x0091
            char r9 = r5.charAt(r2)
            r10 = 90
            if (r9 != r10) goto L_0x0094
        L_0x0091:
            r7 = r2
            goto L_0x0138
        L_0x0094:
            int r9 = r5.length()
            float[] r10 = new float[r9]
            oOOO0O0O.o00000oo.OooOOo r11 = new oOOO0O0O.o00000oo.OooOOo
            r11.<init>()
            int r13 = r5.length()
            r15 = r2
            r14 = r3
        L_0x00a5:
            if (r14 >= r13) goto L_0x011d
            r11.DxDJysLV5r(r2)
            r16 = r2
            r17 = r16
            r18 = r17
            r2 = r14
        L_0x00b1:
            int r7 = r5.length()
            if (r2 >= r7) goto L_0x00f3
            char r7 = r5.charAt(r2)
            if (r7 != r12) goto L_0x00be
            goto L_0x00c2
        L_0x00be:
            r12 = 44
            if (r7 != r12) goto L_0x00c9
        L_0x00c2:
            r18 = r3
        L_0x00c4:
            r12 = 69
        L_0x00c6:
            r16 = 0
            goto L_0x00eb
        L_0x00c9:
            r12 = 45
            if (r7 != r12) goto L_0x00d5
            if (r2 == r14) goto L_0x00c4
            if (r16 != 0) goto L_0x00c4
            r11.DxDJysLV5r(r3)
            goto L_0x00c2
        L_0x00d5:
            r12 = 46
            if (r7 != r12) goto L_0x00e2
            if (r17 != 0) goto L_0x00de
            r17 = r3
            goto L_0x00c4
        L_0x00de:
            r11.DxDJysLV5r(r3)
            goto L_0x00c2
        L_0x00e2:
            r12 = 69
            if (r7 != r8) goto L_0x00e7
            goto L_0x00e9
        L_0x00e7:
            if (r7 != r12) goto L_0x00c6
        L_0x00e9:
            r16 = r3
        L_0x00eb:
            if (r18 == 0) goto L_0x00ee
            goto L_0x00f5
        L_0x00ee:
            int r2 = r2 + 1
            r12 = 32
            goto L_0x00b1
        L_0x00f3:
            r12 = 69
        L_0x00f5:
            r11.eyd3OXAZgV(r2)
            int r2 = r11.HISPj7KHQ7()
            if (r14 >= r2) goto L_0x010e
            int r7 = r15 + 1
            java.lang.String r14 = r5.substring(r14, r2)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r14, r6)
            float r14 = java.lang.Float.parseFloat(r14)
            r10[r15] = r14
            r15 = r7
        L_0x010e:
            boolean r7 = r11.Wja3o2vx62()
            if (r7 == 0) goto L_0x011a
            r14 = r2
        L_0x0115:
            r7 = r12
            r2 = 0
            r12 = 32
            goto L_0x00a5
        L_0x011a:
            int r14 = r2 + 1
            goto L_0x0115
        L_0x011d:
            if (r15 < 0) goto L_0x0132
            if (r9 < 0) goto L_0x012c
            int r2 = java.lang.Math.min(r15, r9)
            float[] r6 = new float[r15]
            r7 = 0
            java.lang.System.arraycopy(r10, r7, r6, r7, r2)
            goto L_0x013a
        L_0x012c:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            r1.<init>()
            throw r1
        L_0x0132:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>()
            throw r1
        L_0x0138:
            float[] r6 = new float[r7]
        L_0x013a:
            char r2 = r5.charAt(r7)
            r0.HISPj7KHQ7(r2, r6)
        L_0x0141:
            int r2 = r4 + 1
            r5 = r4
            r4 = r2
            r2 = 0
            goto L_0x0012
        L_0x0148:
            int r4 = r4 - r5
            if (r4 != r3) goto L_0x015b
            int r2 = r20.length()
            if (r5 >= r2) goto L_0x015b
            char r1 = r1.charAt(r5)
            r2 = 0
            float[] r2 = new float[r2]
            r0.HISPj7KHQ7(r1, r2)
        L_0x015b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00000oo.C1161OooOo00.BsUTWEAMAI(java.lang.String):void");
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v10, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v13, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v16, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v19, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v22, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v25, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v28, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v31, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v35, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v38, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v41, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v44, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v48, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v51, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v54, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v57, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r0v61, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    public final void HISPj7KHQ7(char c, float[] fArr) {
        List list;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        char c2 = c;
        float[] fArr2 = fArr;
        List<C1157OooOOo0> list2 = this.nodes;
        if (c2 == 'z' || c2 == 'Z') {
            list = C8368OooOo0o.Oooo0o0(C1170SJowARcXwM.HISPj7KHQ7);
        } else {
            if (c2 == 'm') {
                C8301R7N8DF4OVS o00000oO = C6676OooO0o.o00000oO(2, new C8301R7N8DF4OVS(0, fArr2.length - 2, 1));
                arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO, 10));
                C8304cWbN6pumKk R7N8DF4OVS = o00000oO.iterator();
                while (R7N8DF4OVS.hasNext()) {
                    int HISPj7KHQ7 = R7N8DF4OVS.HISPj7KHQ7();
                    float[] o0OoOo0 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ7, HISPj7KHQ7 + 2);
                    float f = o0OoOo0[0];
                    float f2 = o0OoOo0[1];
                    Object oooOO0O = new C1150OooOO0O(f, f2);
                    if (HISPj7KHQ7 > 0) {
                        oooOO0O = new C1149OooOO0(f, f2);
                    }
                    arrayList2.add(oooOO0O);
                }
            } else if (c2 == 'M') {
                C8301R7N8DF4OVS o00000oO2 = C6676OooO0o.o00000oO(2, new C8301R7N8DF4OVS(0, fArr2.length - 2, 1));
                arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO2, 10));
                C8304cWbN6pumKk R7N8DF4OVS2 = o00000oO2.iterator();
                while (R7N8DF4OVS2.hasNext()) {
                    int HISPj7KHQ72 = R7N8DF4OVS2.HISPj7KHQ7();
                    float[] o0OoOo02 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ72, HISPj7KHQ72 + 2);
                    float f3 = o0OoOo02[0];
                    float f4 = o0OoOo02[1];
                    Object oooO0OO = new C1143OooO0OO(f3, f4);
                    if (HISPj7KHQ72 > 0) {
                        oooO0OO = new C1142OooO0O0(f3, f4);
                    }
                    arrayList2.add(oooO0OO);
                }
            } else if (c2 == 'l') {
                C8301R7N8DF4OVS o00000oO3 = C6676OooO0o.o00000oO(2, new C8301R7N8DF4OVS(0, fArr2.length - 2, 1));
                arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO3, 10));
                C8304cWbN6pumKk R7N8DF4OVS3 = o00000oO3.iterator();
                while (R7N8DF4OVS3.hasNext()) {
                    int HISPj7KHQ73 = R7N8DF4OVS3.HISPj7KHQ7();
                    float[] o0OoOo03 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ73, HISPj7KHQ73 + 2);
                    arrayList2.add(new C1149OooOO0(o0OoOo03[0], o0OoOo03[1]));
                }
            } else if (c2 == 'L') {
                C8301R7N8DF4OVS o00000oO4 = C6676OooO0o.o00000oO(2, new C8301R7N8DF4OVS(0, fArr2.length - 2, 1));
                arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO4, 10));
                C8304cWbN6pumKk R7N8DF4OVS4 = o00000oO4.iterator();
                while (R7N8DF4OVS4.hasNext()) {
                    int HISPj7KHQ74 = R7N8DF4OVS4.HISPj7KHQ7();
                    float[] o0OoOo04 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ74, HISPj7KHQ74 + 2);
                    arrayList2.add(new C1142OooO0O0(o0OoOo04[0], o0OoOo04[1]));
                }
            } else {
                if (c2 == 'h') {
                    C8301R7N8DF4OVS o00000oO5 = C6676OooO0o.o00000oO(1, new C8301R7N8DF4OVS(0, fArr2.length - 1, 1));
                    arrayList4 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO5, 10));
                    C8304cWbN6pumKk R7N8DF4OVS5 = o00000oO5.iterator();
                    while (R7N8DF4OVS5.hasNext()) {
                        int HISPj7KHQ75 = R7N8DF4OVS5.HISPj7KHQ7();
                        arrayList4.add(new C1140OooO(C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ75, HISPj7KHQ75 + 1)[0]));
                    }
                } else if (c2 == 'H') {
                    C8301R7N8DF4OVS o00000oO6 = C6676OooO0o.o00000oO(1, new C8301R7N8DF4OVS(0, fArr2.length - 1, 1));
                    arrayList4 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO6, 10));
                    C8304cWbN6pumKk R7N8DF4OVS6 = o00000oO6.iterator();
                    while (R7N8DF4OVS6.hasNext()) {
                        int HISPj7KHQ76 = R7N8DF4OVS6.HISPj7KHQ7();
                        arrayList4.add(new C1141OooO00o(C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ76, HISPj7KHQ76 + 1)[0]));
                    }
                } else if (c2 == 'v') {
                    C8301R7N8DF4OVS o00000oO7 = C6676OooO0o.o00000oO(1, new C8301R7N8DF4OVS(0, fArr2.length - 1, 1));
                    arrayList4 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO7, 10));
                    C8304cWbN6pumKk R7N8DF4OVS7 = o00000oO7.iterator();
                    while (R7N8DF4OVS7.hasNext()) {
                        int HISPj7KHQ77 = R7N8DF4OVS7.HISPj7KHQ7();
                        arrayList4.add(new C1154OooOOOO(C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ77, HISPj7KHQ77 + 1)[0]));
                    }
                } else if (c2 == 'V') {
                    C8301R7N8DF4OVS o00000oO8 = C6676OooO0o.o00000oO(1, new C8301R7N8DF4OVS(0, fArr2.length - 1, 1));
                    arrayList4 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO8, 10));
                    C8304cWbN6pumKk R7N8DF4OVS8 = o00000oO8.iterator();
                    while (R7N8DF4OVS8.hasNext()) {
                        int HISPj7KHQ78 = R7N8DF4OVS8.HISPj7KHQ7();
                        arrayList4.add(new C1155OooOOOo(C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ78, HISPj7KHQ78 + 1)[0]));
                    }
                } else {
                    if (c2 == 'c') {
                        C8301R7N8DF4OVS o00000oO9 = C6676OooO0o.o00000oO(6, new C8301R7N8DF4OVS(0, fArr2.length - 6, 1));
                        arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO9, 10));
                        C8304cWbN6pumKk R7N8DF4OVS9 = o00000oO9.iterator();
                        while (R7N8DF4OVS9.hasNext()) {
                            int HISPj7KHQ79 = R7N8DF4OVS9.HISPj7KHQ7();
                            float[] o0OoOo05 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ79, HISPj7KHQ79 + 6);
                            arrayList3.add(new C1148OooO0oo(o0OoOo05[0], o0OoOo05[1], o0OoOo05[2], o0OoOo05[3], o0OoOo05[4], o0OoOo05[5]));
                        }
                    } else if (c2 == 'C') {
                        C8301R7N8DF4OVS o00000oO10 = C6676OooO0o.o00000oO(6, new C8301R7N8DF4OVS(0, fArr2.length - 6, 1));
                        arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO10, 10));
                        C8304cWbN6pumKk R7N8DF4OVS10 = o00000oO10.iterator();
                        while (R7N8DF4OVS10.hasNext()) {
                            int HISPj7KHQ710 = R7N8DF4OVS10.HISPj7KHQ7();
                            float[] o0OoOo06 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ710, HISPj7KHQ710 + 6);
                            arrayList3.add(new C1168OyIbF7L6XB(o0OoOo06[0], o0OoOo06[1], o0OoOo06[2], o0OoOo06[3], o0OoOo06[4], o0OoOo06[5]));
                        }
                    } else if (c2 == 's') {
                        C8301R7N8DF4OVS o00000oO11 = C6676OooO0o.o00000oO(4, new C8301R7N8DF4OVS(0, fArr2.length - 4, 1));
                        arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO11, 10));
                        C8304cWbN6pumKk R7N8DF4OVS11 = o00000oO11.iterator();
                        while (R7N8DF4OVS11.hasNext()) {
                            int HISPj7KHQ711 = R7N8DF4OVS11.HISPj7KHQ7();
                            float[] o0OoOo07 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ711, HISPj7KHQ711 + 4);
                            arrayList3.add(new C1153OooOOO0(o0OoOo07[0], o0OoOo07[1], o0OoOo07[2], o0OoOo07[3]));
                        }
                    } else if (c2 == 'S') {
                        C8301R7N8DF4OVS o00000oO12 = C6676OooO0o.o00000oO(4, new C8301R7N8DF4OVS(0, fArr2.length - 4, 1));
                        arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO12, 10));
                        C8304cWbN6pumKk R7N8DF4OVS12 = o00000oO12.iterator();
                        while (R7N8DF4OVS12.hasNext()) {
                            int HISPj7KHQ712 = R7N8DF4OVS12.HISPj7KHQ7();
                            float[] o0OoOo08 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ712, HISPj7KHQ712 + 4);
                            arrayList3.add(new C1146OooO0o0(o0OoOo08[0], o0OoOo08[1], o0OoOo08[2], o0OoOo08[3]));
                        }
                    } else if (c2 == 'q') {
                        C8301R7N8DF4OVS o00000oO13 = C6676OooO0o.o00000oO(4, new C8301R7N8DF4OVS(0, fArr2.length - 4, 1));
                        arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO13, 10));
                        C8304cWbN6pumKk R7N8DF4OVS13 = o00000oO13.iterator();
                        while (R7N8DF4OVS13.hasNext()) {
                            int HISPj7KHQ713 = R7N8DF4OVS13.HISPj7KHQ7();
                            float[] o0OoOo09 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ713, HISPj7KHQ713 + 4);
                            arrayList3.add(new C1151OooOO0o(o0OoOo09[0], o0OoOo09[1], o0OoOo09[2], o0OoOo09[3]));
                        }
                    } else if (c2 == 'Q') {
                        C8301R7N8DF4OVS o00000oO14 = C6676OooO0o.o00000oO(4, new C8301R7N8DF4OVS(0, fArr2.length - 4, 1));
                        arrayList3 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO14, 10));
                        C8304cWbN6pumKk R7N8DF4OVS14 = o00000oO14.iterator();
                        while (R7N8DF4OVS14.hasNext()) {
                            int HISPj7KHQ714 = R7N8DF4OVS14.HISPj7KHQ7();
                            float[] o0OoOo010 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ714, HISPj7KHQ714 + 4);
                            arrayList3.add(new C1144OooO0Oo(o0OoOo010[0], o0OoOo010[1], o0OoOo010[2], o0OoOo010[3]));
                        }
                    } else if (c2 == 't') {
                        C8301R7N8DF4OVS o00000oO15 = C6676OooO0o.o00000oO(2, new C8301R7N8DF4OVS(0, fArr2.length - 2, 1));
                        arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO15, 10));
                        C8304cWbN6pumKk R7N8DF4OVS15 = o00000oO15.iterator();
                        while (R7N8DF4OVS15.hasNext()) {
                            int HISPj7KHQ715 = R7N8DF4OVS15.HISPj7KHQ7();
                            float[] o0OoOo011 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ715, HISPj7KHQ715 + 2);
                            arrayList2.add(new C1152OooOOO(o0OoOo011[0], o0OoOo011[1]));
                        }
                    } else if (c2 == 'T') {
                        C8301R7N8DF4OVS o00000oO16 = C6676OooO0o.o00000oO(2, new C8301R7N8DF4OVS(0, fArr2.length - 2, 1));
                        arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO16, 10));
                        C8304cWbN6pumKk R7N8DF4OVS16 = o00000oO16.iterator();
                        while (R7N8DF4OVS16.hasNext()) {
                            int HISPj7KHQ716 = R7N8DF4OVS16.HISPj7KHQ7();
                            float[] o0OoOo012 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ716, HISPj7KHQ716 + 2);
                            arrayList2.add(new C1145OooO0o(o0OoOo012[0], o0OoOo012[1]));
                        }
                    } else {
                        if (c2 == 'a') {
                            C8301R7N8DF4OVS o00000oO17 = C6676OooO0o.o00000oO(7, new C8301R7N8DF4OVS(0, fArr2.length - 7, 1));
                            arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO17, 10));
                            C8304cWbN6pumKk R7N8DF4OVS17 = o00000oO17.iterator();
                            while (R7N8DF4OVS17.hasNext()) {
                                int HISPj7KHQ717 = R7N8DF4OVS17.HISPj7KHQ7();
                                float[] o0OoOo013 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ717, HISPj7KHQ717 + 7);
                                arrayList.add(new C1147OooO0oO(o0OoOo013[0], o0OoOo013[1], o0OoOo013[2], Float.compare(o0OoOo013[3], 0.0f) != 0, Float.compare(o0OoOo013[4], 0.0f) != 0, o0OoOo013[5], o0OoOo013[6]));
                            }
                        } else if (c2 == 'A') {
                            C8301R7N8DF4OVS o00000oO18 = C6676OooO0o.o00000oO(7, new C8301R7N8DF4OVS(0, fArr2.length - 7, 1));
                            arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o00000oO18, 10));
                            C8304cWbN6pumKk R7N8DF4OVS18 = o00000oO18.iterator();
                            while (R7N8DF4OVS18.hasNext()) {
                                int HISPj7KHQ718 = R7N8DF4OVS18.HISPj7KHQ7();
                                float[] o0OoOo014 = C8179OooO0oO.o0OoOo0(fArr2, HISPj7KHQ718, HISPj7KHQ718 + 7);
                                arrayList.add(new C1172cWbN6pumKk(o0OoOo014[0], o0OoOo014[1], o0OoOo014[2], Float.compare(o0OoOo014[3], 0.0f) != 0, Float.compare(o0OoOo014[4], 0.0f) != 0, o0OoOo014[5], o0OoOo014[6]));
                            }
                        } else {
                            throw new IllegalArgumentException(C0810OooO0o.OooO0OO("Unknown command for: ", c2));
                        }
                        list = arrayList;
                    }
                    list = arrayList3;
                }
                list = arrayList4;
            }
            list = arrayList2;
        }
        list2.addAll(list);
    }

    public final List R7N8DF4OVS() {
        return this.nodes;
    }

    public final void Wja3o2vx62(List list) {
        C8255OooO0o0.OooOOO0(list, "nodes");
        this.nodes.addAll(list);
    }

    public final void cWbN6pumKk(C1101OooOoO oooOoO) {
        List<C1157OooOOo0> list;
        cWbN6pumKk cwbn6pumkk;
        int i;
        C1157OooOOo0 oooOOo0;
        int i2;
        C1101OooOoO oooOoO2 = oooOoO;
        C8255OooO0o0.OooOOO0(oooOoO2, "target");
        cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) oooOoO2;
        cwbn6pumkk2.OooOO0();
        this.currentPoint.eyd3OXAZgV();
        this.ctrlPoint.eyd3OXAZgV();
        this.segmentPoint.eyd3OXAZgV();
        this.reflectiveCtrlPoint.eyd3OXAZgV();
        List<C1157OooOOo0> list2 = this.nodes;
        int size = list2.size();
        C1157OooOOo0 oooOOo02 = null;
        int i3 = 0;
        while (i3 < size) {
            C1157OooOOo0 oooOOo03 = list2.get(i3);
            if (oooOOo02 == null) {
                oooOOo02 = oooOOo03;
            }
            if (oooOOo03 instanceof C1170SJowARcXwM) {
                this.currentPoint.DxDJysLV5r(this.segmentPoint.HISPj7KHQ7());
                this.currentPoint.BsUTWEAMAI(this.segmentPoint.Wja3o2vx62());
                this.ctrlPoint.DxDJysLV5r(this.segmentPoint.HISPj7KHQ7());
                this.ctrlPoint.BsUTWEAMAI(this.segmentPoint.Wja3o2vx62());
                cwbn6pumkk2.BsUTWEAMAI();
                cwbn6pumkk2.OooO0OO(this.currentPoint.HISPj7KHQ7(), this.currentPoint.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1150OooOO0O) {
                C1150OooOO0O oooOO0O = (C1150OooOO0O) oooOOo03;
                C1158OooOOoo oooOOoo = this.currentPoint;
                oooOOoo.DxDJysLV5r(oooOO0O.eyd3OXAZgV() + oooOOoo.HISPj7KHQ7());
                C1158OooOOoo oooOOoo2 = this.currentPoint;
                oooOOoo2.BsUTWEAMAI(oooOO0O.DxDJysLV5r() + oooOOoo2.Wja3o2vx62());
                cwbn6pumkk2.OooO0oo(oooOO0O.eyd3OXAZgV(), oooOO0O.DxDJysLV5r());
                this.segmentPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7());
                this.segmentPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1143OooO0OO) {
                C1143OooO0OO oooO0OO = (C1143OooO0OO) oooOOo03;
                this.currentPoint.DxDJysLV5r(oooO0OO.eyd3OXAZgV());
                this.currentPoint.BsUTWEAMAI(oooO0OO.DxDJysLV5r());
                cwbn6pumkk2.OooO0OO(oooO0OO.eyd3OXAZgV(), oooO0OO.DxDJysLV5r());
                this.segmentPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7());
                this.segmentPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1149OooOO0) {
                C1149OooOO0 oooOO0 = (C1149OooOO0) oooOOo03;
                cwbn6pumkk2.OooO0oO(oooOO0.eyd3OXAZgV(), oooOO0.DxDJysLV5r());
                C1158OooOOoo oooOOoo3 = this.currentPoint;
                oooOOoo3.DxDJysLV5r(oooOO0.eyd3OXAZgV() + oooOOoo3.HISPj7KHQ7());
                C1158OooOOoo oooOOoo4 = this.currentPoint;
                oooOOoo4.BsUTWEAMAI(oooOO0.DxDJysLV5r() + oooOOoo4.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1142OooO0O0) {
                C1142OooO0O0 oooO0O0 = (C1142OooO0O0) oooOOo03;
                cwbn6pumkk2.OooO0O0(oooO0O0.eyd3OXAZgV(), oooO0O0.DxDJysLV5r());
                this.currentPoint.DxDJysLV5r(oooO0O0.eyd3OXAZgV());
                this.currentPoint.BsUTWEAMAI(oooO0O0.DxDJysLV5r());
            } else if (oooOOo03 instanceof C1140OooO) {
                C1140OooO oooO = (C1140OooO) oooOOo03;
                cwbn6pumkk2.OooO0oO(oooO.eyd3OXAZgV(), 0.0f);
                C1158OooOOoo oooOOoo5 = this.currentPoint;
                oooOOoo5.DxDJysLV5r(oooO.eyd3OXAZgV() + oooOOoo5.HISPj7KHQ7());
            } else if (oooOOo03 instanceof C1141OooO00o) {
                C1141OooO00o oooO00o = (C1141OooO00o) oooOOo03;
                cwbn6pumkk2.OooO0O0(oooO00o.eyd3OXAZgV(), this.currentPoint.Wja3o2vx62());
                this.currentPoint.DxDJysLV5r(oooO00o.eyd3OXAZgV());
            } else if (oooOOo03 instanceof C1154OooOOOO) {
                C1154OooOOOO oooOOOO = (C1154OooOOOO) oooOOo03;
                cwbn6pumkk2.OooO0oO(0.0f, oooOOOO.eyd3OXAZgV());
                C1158OooOOoo oooOOoo6 = this.currentPoint;
                oooOOoo6.BsUTWEAMAI(oooOOOO.eyd3OXAZgV() + oooOOoo6.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1155OooOOOo) {
                C1155OooOOOo oooOOOo = (C1155OooOOOo) oooOOo03;
                cwbn6pumkk2.OooO0O0(this.currentPoint.HISPj7KHQ7(), oooOOOo.eyd3OXAZgV());
                this.currentPoint.BsUTWEAMAI(oooOOOo.eyd3OXAZgV());
            } else if (oooOOo03 instanceof C1148OooO0oo) {
                C1148OooO0oo oooO0oo = (C1148OooO0oo) oooOOo03;
                cwbn6pumkk2.OooO0o(oooO0oo.eyd3OXAZgV(), oooO0oo.R7N8DF4OVS(), oooO0oo.DxDJysLV5r(), oooO0oo.cWbN6pumKk(), oooO0oo.BsUTWEAMAI(), oooO0oo.SJowARcXwM());
                this.ctrlPoint.DxDJysLV5r(oooO0oo.DxDJysLV5r() + this.currentPoint.HISPj7KHQ7());
                this.ctrlPoint.BsUTWEAMAI(oooO0oo.cWbN6pumKk() + this.currentPoint.Wja3o2vx62());
                C1158OooOOoo oooOOoo7 = this.currentPoint;
                oooOOoo7.DxDJysLV5r(oooO0oo.BsUTWEAMAI() + oooOOoo7.HISPj7KHQ7());
                C1158OooOOoo oooOOoo8 = this.currentPoint;
                oooOOoo8.BsUTWEAMAI(oooO0oo.SJowARcXwM() + oooOOoo8.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1168OyIbF7L6XB) {
                C1168OyIbF7L6XB oyIbF7L6XB = (C1168OyIbF7L6XB) oooOOo03;
                cwbn6pumkk2.R7N8DF4OVS(oyIbF7L6XB.eyd3OXAZgV(), oyIbF7L6XB.R7N8DF4OVS(), oyIbF7L6XB.DxDJysLV5r(), oyIbF7L6XB.cWbN6pumKk(), oyIbF7L6XB.BsUTWEAMAI(), oyIbF7L6XB.SJowARcXwM());
                this.ctrlPoint.DxDJysLV5r(oyIbF7L6XB.DxDJysLV5r());
                this.ctrlPoint.BsUTWEAMAI(oyIbF7L6XB.cWbN6pumKk());
                this.currentPoint.DxDJysLV5r(oyIbF7L6XB.BsUTWEAMAI());
                this.currentPoint.BsUTWEAMAI(oyIbF7L6XB.SJowARcXwM());
            } else if (oooOOo03 instanceof C1153OooOOO0) {
                C1153OooOOO0 oooOOO0 = (C1153OooOOO0) oooOOo03;
                C8255OooO0o0.OooOO0(oooOOo02);
                if (oooOOo02.HISPj7KHQ7()) {
                    this.reflectiveCtrlPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7() - this.ctrlPoint.HISPj7KHQ7());
                    this.reflectiveCtrlPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62() - this.ctrlPoint.Wja3o2vx62());
                } else {
                    this.reflectiveCtrlPoint.eyd3OXAZgV();
                }
                cwbn6pumkk2.OooO0o(this.reflectiveCtrlPoint.HISPj7KHQ7(), this.reflectiveCtrlPoint.Wja3o2vx62(), oooOOO0.eyd3OXAZgV(), oooOOO0.BsUTWEAMAI(), oooOOO0.DxDJysLV5r(), oooOOO0.R7N8DF4OVS());
                this.ctrlPoint.DxDJysLV5r(oooOOO0.eyd3OXAZgV() + this.currentPoint.HISPj7KHQ7());
                this.ctrlPoint.BsUTWEAMAI(oooOOO0.BsUTWEAMAI() + this.currentPoint.Wja3o2vx62());
                C1158OooOOoo oooOOoo9 = this.currentPoint;
                oooOOoo9.DxDJysLV5r(oooOOO0.DxDJysLV5r() + oooOOoo9.HISPj7KHQ7());
                C1158OooOOoo oooOOoo10 = this.currentPoint;
                oooOOoo10.BsUTWEAMAI(oooOOO0.R7N8DF4OVS() + oooOOoo10.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1146OooO0o0) {
                C1146OooO0o0 oooO0o0 = (C1146OooO0o0) oooOOo03;
                C8255OooO0o0.OooOO0(oooOOo02);
                if (oooOOo02.HISPj7KHQ7()) {
                    float f = (float) 2;
                    this.reflectiveCtrlPoint.DxDJysLV5r((this.currentPoint.HISPj7KHQ7() * f) - this.ctrlPoint.HISPj7KHQ7());
                    this.reflectiveCtrlPoint.BsUTWEAMAI((this.currentPoint.Wja3o2vx62() * f) - this.ctrlPoint.Wja3o2vx62());
                } else {
                    this.reflectiveCtrlPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7());
                    this.reflectiveCtrlPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62());
                }
                cwbn6pumkk2.R7N8DF4OVS(this.reflectiveCtrlPoint.HISPj7KHQ7(), this.reflectiveCtrlPoint.Wja3o2vx62(), oooO0o0.eyd3OXAZgV(), oooO0o0.BsUTWEAMAI(), oooO0o0.DxDJysLV5r(), oooO0o0.R7N8DF4OVS());
                this.ctrlPoint.DxDJysLV5r(oooO0o0.eyd3OXAZgV());
                this.ctrlPoint.BsUTWEAMAI(oooO0o0.BsUTWEAMAI());
                this.currentPoint.DxDJysLV5r(oooO0o0.DxDJysLV5r());
                this.currentPoint.BsUTWEAMAI(oooO0o0.R7N8DF4OVS());
            } else if (oooOOo03 instanceof C1151OooOO0o) {
                C1151OooOO0o oooOO0o = (C1151OooOO0o) oooOOo03;
                cwbn6pumkk2.OooO(oooOO0o.eyd3OXAZgV(), oooOO0o.BsUTWEAMAI(), oooOO0o.DxDJysLV5r(), oooOO0o.R7N8DF4OVS());
                this.ctrlPoint.DxDJysLV5r(oooOO0o.eyd3OXAZgV() + this.currentPoint.HISPj7KHQ7());
                this.ctrlPoint.BsUTWEAMAI(oooOO0o.BsUTWEAMAI() + this.currentPoint.Wja3o2vx62());
                C1158OooOOoo oooOOoo11 = this.currentPoint;
                oooOOoo11.DxDJysLV5r(oooOO0o.DxDJysLV5r() + oooOOoo11.HISPj7KHQ7());
                C1158OooOOoo oooOOoo12 = this.currentPoint;
                oooOOoo12.BsUTWEAMAI(oooOO0o.R7N8DF4OVS() + oooOOoo12.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1144OooO0Oo) {
                C1144OooO0Oo oooO0Oo = (C1144OooO0Oo) oooOOo03;
                cwbn6pumkk2.OooO0o0(oooO0Oo.eyd3OXAZgV(), oooO0Oo.BsUTWEAMAI(), oooO0Oo.DxDJysLV5r(), oooO0Oo.R7N8DF4OVS());
                this.ctrlPoint.DxDJysLV5r(oooO0Oo.eyd3OXAZgV());
                this.ctrlPoint.BsUTWEAMAI(oooO0Oo.BsUTWEAMAI());
                this.currentPoint.DxDJysLV5r(oooO0Oo.DxDJysLV5r());
                this.currentPoint.BsUTWEAMAI(oooO0Oo.R7N8DF4OVS());
            } else if (oooOOo03 instanceof C1152OooOOO) {
                C1152OooOOO oooOOO = (C1152OooOOO) oooOOo03;
                C8255OooO0o0.OooOO0(oooOOo02);
                if (oooOOo02.Wja3o2vx62()) {
                    this.reflectiveCtrlPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7() - this.ctrlPoint.HISPj7KHQ7());
                    this.reflectiveCtrlPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62() - this.ctrlPoint.Wja3o2vx62());
                } else {
                    this.reflectiveCtrlPoint.eyd3OXAZgV();
                }
                cwbn6pumkk2.OooO(this.reflectiveCtrlPoint.HISPj7KHQ7(), this.reflectiveCtrlPoint.Wja3o2vx62(), oooOOO.eyd3OXAZgV(), oooOOO.DxDJysLV5r());
                this.ctrlPoint.DxDJysLV5r(this.reflectiveCtrlPoint.HISPj7KHQ7() + this.currentPoint.HISPj7KHQ7());
                this.ctrlPoint.BsUTWEAMAI(this.reflectiveCtrlPoint.Wja3o2vx62() + this.currentPoint.Wja3o2vx62());
                C1158OooOOoo oooOOoo13 = this.currentPoint;
                oooOOoo13.DxDJysLV5r(oooOOO.eyd3OXAZgV() + oooOOoo13.HISPj7KHQ7());
                C1158OooOOoo oooOOoo14 = this.currentPoint;
                oooOOoo14.BsUTWEAMAI(oooOOO.DxDJysLV5r() + oooOOoo14.Wja3o2vx62());
            } else if (oooOOo03 instanceof C1145OooO0o) {
                C1145OooO0o oooO0o = (C1145OooO0o) oooOOo03;
                C8255OooO0o0.OooOO0(oooOOo02);
                if (oooOOo02.Wja3o2vx62()) {
                    float f2 = (float) 2;
                    this.reflectiveCtrlPoint.DxDJysLV5r((this.currentPoint.HISPj7KHQ7() * f2) - this.ctrlPoint.HISPj7KHQ7());
                    this.reflectiveCtrlPoint.BsUTWEAMAI((this.currentPoint.Wja3o2vx62() * f2) - this.ctrlPoint.Wja3o2vx62());
                } else {
                    this.reflectiveCtrlPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7());
                    this.reflectiveCtrlPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62());
                }
                cwbn6pumkk2.OooO0o0(this.reflectiveCtrlPoint.HISPj7KHQ7(), this.reflectiveCtrlPoint.Wja3o2vx62(), oooO0o.eyd3OXAZgV(), oooO0o.DxDJysLV5r());
                this.ctrlPoint.DxDJysLV5r(this.reflectiveCtrlPoint.HISPj7KHQ7());
                this.ctrlPoint.BsUTWEAMAI(this.reflectiveCtrlPoint.Wja3o2vx62());
                this.currentPoint.DxDJysLV5r(oooO0o.eyd3OXAZgV());
                this.currentPoint.BsUTWEAMAI(oooO0o.DxDJysLV5r());
            } else {
                if (oooOOo03 instanceof C1147OooO0oO) {
                    C1147OooO0oO oooO0oO = (C1147OooO0oO) oooOOo03;
                    float HISPj7KHQ7 = this.currentPoint.HISPj7KHQ7() + oooO0oO.eyd3OXAZgV();
                    float Wja3o2vx62 = this.currentPoint.Wja3o2vx62() + oooO0oO.DxDJysLV5r();
                    oooOOo0 = oooOOo03;
                    i = i3;
                    i2 = size;
                    list = list2;
                    cwbn6pumkk = cwbn6pumkk2;
                    DxDJysLV5r(oooOoO, (double) this.currentPoint.HISPj7KHQ7(), (double) this.currentPoint.Wja3o2vx62(), (double) HISPj7KHQ7, (double) Wja3o2vx62, (double) oooO0oO.BsUTWEAMAI(), (double) oooO0oO.cWbN6pumKk(), (double) oooO0oO.R7N8DF4OVS(), oooO0oO.SJowARcXwM(), oooO0oO.OyIbF7L6XB());
                    this.currentPoint.DxDJysLV5r(HISPj7KHQ7);
                    this.currentPoint.BsUTWEAMAI(Wja3o2vx62);
                    this.ctrlPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7());
                    this.ctrlPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62());
                } else {
                    C1157OooOOo0 oooOOo04 = oooOOo03;
                    i2 = size;
                    i = i3;
                    cwbn6pumkk = cwbn6pumkk2;
                    list = list2;
                    if (oooOOo04 instanceof C1172cWbN6pumKk) {
                        C1172cWbN6pumKk cwbn6pumkk3 = (C1172cWbN6pumKk) oooOOo04;
                        oooOOo0 = oooOOo04;
                        DxDJysLV5r(oooOoO, (double) this.currentPoint.HISPj7KHQ7(), (double) this.currentPoint.Wja3o2vx62(), (double) cwbn6pumkk3.eyd3OXAZgV(), (double) cwbn6pumkk3.DxDJysLV5r(), (double) cwbn6pumkk3.BsUTWEAMAI(), (double) cwbn6pumkk3.cWbN6pumKk(), (double) cwbn6pumkk3.R7N8DF4OVS(), cwbn6pumkk3.SJowARcXwM(), cwbn6pumkk3.OyIbF7L6XB());
                        this.currentPoint.DxDJysLV5r(cwbn6pumkk3.eyd3OXAZgV());
                        this.currentPoint.BsUTWEAMAI(cwbn6pumkk3.DxDJysLV5r());
                        this.ctrlPoint.DxDJysLV5r(this.currentPoint.HISPj7KHQ7());
                        this.ctrlPoint.BsUTWEAMAI(this.currentPoint.Wja3o2vx62());
                    } else {
                        oooOOo0 = oooOOo04;
                    }
                }
                i3 = i + 1;
                C1101OooOoO oooOoO3 = oooOoO;
                size = i2;
                oooOOo02 = oooOOo0;
                cwbn6pumkk2 = cwbn6pumkk;
                list2 = list;
            }
            oooOOo0 = oooOOo03;
            i2 = size;
            i = i3;
            cwbn6pumkk = cwbn6pumkk2;
            list = list2;
            i3 = i + 1;
            C1101OooOoO oooOoO32 = oooOoO;
            size = i2;
            oooOOo02 = oooOOo0;
            cwbn6pumkk2 = cwbn6pumkk;
            list2 = list;
        }
    }

    public final void eyd3OXAZgV() {
        this.nodes.clear();
    }
}
