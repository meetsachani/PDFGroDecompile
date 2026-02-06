package com.itextpdf.text.pdf.parser.clipper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import oOOO0O0O.o0ooo000.C6825Wja3o2vx62;
import oOOO0O0O.o0ooo000.C6827eyd3OXAZgV;

public class Path extends ArrayList<C6827eyd3OXAZgV> {
    private static final long serialVersionUID = -7120161578077546673L;

    public Path() {
    }

    private static C6825Wja3o2vx62 excludeOp(C6825Wja3o2vx62 wja3o2vx62) {
        C6825Wja3o2vx62 wja3o2vx622 = wja3o2vx62.DxDJysLV5r;
        wja3o2vx622.eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV;
        wja3o2vx62.eyd3OXAZgV.DxDJysLV5r = wja3o2vx622;
        wja3o2vx622.HISPj7KHQ7 = 0;
        return wja3o2vx622;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.o0ooo000.BsUTWEAMAI] */
    public Path TranslatePath(C6827eyd3OXAZgV eyd3oxazgv) {
        Path path = new Path(size());
        for (int i = 0; i < size(); i++) {
            long eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV() + ((C6827eyd3OXAZgV) get(i)).eyd3OXAZgV();
            long DxDJysLV5r = eyd3oxazgv.DxDJysLV5r() + ((C6827eyd3OXAZgV) get(i)).DxDJysLV5r();
            Long valueOf = Long.valueOf(eyd3OXAZgV);
            Long valueOf2 = Long.valueOf(DxDJysLV5r);
            ? obj = new Object();
            obj.HISPj7KHQ7 = valueOf;
            obj.Wja3o2vx62 = valueOf2;
            obj.eyd3OXAZgV = 0L;
            path.add(obj);
        }
        return path;
    }

    public double area() {
        int size = size();
        if (size < 3) {
            return 0.0d;
        }
        int i = size - 1;
        double d = 0.0d;
        for (int i2 = 0; i2 < size; i2++) {
            d += (((double) ((C6827eyd3OXAZgV) get(i)).DxDJysLV5r()) - ((double) ((C6827eyd3OXAZgV) get(i2)).DxDJysLV5r())) * (((double) ((C6827eyd3OXAZgV) get(i)).eyd3OXAZgV()) + ((double) ((C6827eyd3OXAZgV) get(i2)).eyd3OXAZgV()));
            i = i2;
        }
        return (-d) * 0.5d;
    }

    public Path cleanPolygon() {
        return cleanPolygon(1.415d);
    }

    public int isPointInPolygon(C6827eyd3OXAZgV eyd3oxazgv) {
        int size = size();
        int i = 0;
        if (size < 3) {
            return 0;
        }
        C6827eyd3OXAZgV eyd3oxazgv2 = (C6827eyd3OXAZgV) get(0);
        int i2 = 0;
        int i3 = 1;
        while (i3 <= size) {
            C6827eyd3OXAZgV eyd3oxazgv3 = (C6827eyd3OXAZgV) (i3 == size ? get(i) : get(i3));
            if (eyd3oxazgv3.DxDJysLV5r() == eyd3oxazgv.DxDJysLV5r()) {
                if (eyd3oxazgv3.eyd3OXAZgV() != eyd3oxazgv.eyd3OXAZgV()) {
                    if (eyd3oxazgv2.DxDJysLV5r() == eyd3oxazgv.DxDJysLV5r()) {
                        if ((eyd3oxazgv3.eyd3OXAZgV() > eyd3oxazgv.eyd3OXAZgV() ? 1 : i) == (eyd3oxazgv2.eyd3OXAZgV() < eyd3oxazgv.eyd3OXAZgV() ? 1 : i)) {
                        }
                    }
                }
                return -1;
            }
            if ((eyd3oxazgv2.DxDJysLV5r() < eyd3oxazgv.DxDJysLV5r() ? 1 : i) != (eyd3oxazgv3.DxDJysLV5r() < eyd3oxazgv.DxDJysLV5r() ? 1 : i)) {
                if (eyd3oxazgv2.eyd3OXAZgV() >= eyd3oxazgv.eyd3OXAZgV()) {
                    if (eyd3oxazgv3.eyd3OXAZgV() <= eyd3oxazgv.eyd3OXAZgV()) {
                        int i4 = (((((double) (eyd3oxazgv2.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv3.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r()))) - (((double) (eyd3oxazgv3.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv2.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r())))) > 0.0d ? 1 : (((((double) (eyd3oxazgv2.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv3.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r()))) - (((double) (eyd3oxazgv3.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv2.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r())))) == 0.0d ? 0 : -1));
                        if (i4 == 0) {
                            return -1;
                        }
                        if ((i4 > 0) != (eyd3oxazgv3.DxDJysLV5r() > eyd3oxazgv2.DxDJysLV5r())) {
                        }
                    }
                } else if (eyd3oxazgv3.eyd3OXAZgV() <= eyd3oxazgv.eyd3OXAZgV()) {
                    continue;
                } else {
                    int i5 = (((((double) (eyd3oxazgv2.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv3.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r()))) - (((double) (eyd3oxazgv3.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv2.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r())))) > 0.0d ? 1 : (((((double) (eyd3oxazgv2.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv3.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r()))) - (((double) (eyd3oxazgv3.eyd3OXAZgV() - eyd3oxazgv.eyd3OXAZgV())) * ((double) (eyd3oxazgv2.DxDJysLV5r() - eyd3oxazgv.DxDJysLV5r())))) == 0.0d ? 0 : -1));
                    if (i5 == 0) {
                        return -1;
                    }
                    if ((i5 > 0) != (eyd3oxazgv3.DxDJysLV5r() > eyd3oxazgv2.DxDJysLV5r())) {
                    }
                }
                i2 = 1 - i2;
            }
            i3++;
            eyd3oxazgv2 = eyd3oxazgv3;
            i = 0;
        }
        return i2;
    }

    public boolean orientation() {
        return area() >= 0.0d;
    }

    public void reverse() {
        Collections.reverse(this);
    }

    public Path(C6827eyd3OXAZgV[] eyd3oxazgvArr) {
        this();
        for (C6827eyd3OXAZgV add : eyd3oxazgvArr) {
            add(add);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00e0, code lost:
        if (oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r6, r7, r8) < r3) goto L_0x017e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0146, code lost:
        if (oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r6, r7, r8) < r3) goto L_0x017e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.itextpdf.text.pdf.parser.clipper.Path cleanPolygon(double r19) {
        /*
            r18 = this;
            int r0 = r18.size()
            if (r0 != 0) goto L_0x000c
            com.itextpdf.text.pdf.parser.clipper.Path r0 = new com.itextpdf.text.pdf.parser.clipper.Path
            r0.<init>()
            return r0
        L_0x000c:
            oOOO0O0O.o0ooo000.Wja3o2vx62[] r1 = new oOOO0O0O.o0ooo000.C6825Wja3o2vx62[r0]
            r2 = 0
            r3 = r2
        L_0x0010:
            if (r3 >= r0) goto L_0x001c
            oOOO0O0O.o0ooo000.Wja3o2vx62 r4 = new oOOO0O0O.o0ooo000.Wja3o2vx62
            r4.<init>()
            r1[r3] = r4
            int r3 = r3 + 1
            goto L_0x0010
        L_0x001c:
            r3 = r2
        L_0x001d:
            if (r3 >= r0) goto L_0x003a
            r4 = r1[r3]
            r5 = r18
            java.lang.Object r6 = r5.get(r3)
            oOOO0O0O.o0ooo000.eyd3OXAZgV r6 = (oOOO0O0O.o0ooo000.C6827eyd3OXAZgV) r6
            r4.Wja3o2vx62 = r6
            r4 = r1[r3]
            int r3 = r3 + 1
            int r6 = r3 % r0
            r6 = r1[r6]
            r4.eyd3OXAZgV = r6
            r6.DxDJysLV5r = r4
            r4.HISPj7KHQ7 = r2
            goto L_0x001d
        L_0x003a:
            r5 = r18
            double r3 = r19 * r19
            r1 = r1[r2]
        L_0x0040:
            int r6 = r1.HISPj7KHQ7
            if (r6 != 0) goto L_0x018a
            oOOO0O0O.o0ooo000.Wja3o2vx62 r6 = r1.eyd3OXAZgV
            oOOO0O0O.o0ooo000.Wja3o2vx62 r7 = r1.DxDJysLV5r
            if (r6 == r7) goto L_0x018a
            oOOO0O0O.o0ooo000.eyd3OXAZgV r6 = r1.Wja3o2vx62
            oOOO0O0O.o0ooo000.eyd3OXAZgV r7 = r7.Wja3o2vx62
            boolean r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.HISPj7KHQ7(r6, r7, r3)
            if (r6 == 0) goto L_0x005b
            oOOO0O0O.o0ooo000.Wja3o2vx62 r1 = excludeOp(r1)
        L_0x0058:
            int r0 = r0 + -1
            goto L_0x0040
        L_0x005b:
            oOOO0O0O.o0ooo000.Wja3o2vx62 r6 = r1.DxDJysLV5r
            oOOO0O0O.o0ooo000.eyd3OXAZgV r6 = r6.Wja3o2vx62
            oOOO0O0O.o0ooo000.Wja3o2vx62 r7 = r1.eyd3OXAZgV
            oOOO0O0O.o0ooo000.eyd3OXAZgV r7 = r7.Wja3o2vx62
            boolean r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.HISPj7KHQ7(r6, r7, r3)
            if (r6 == 0) goto L_0x0075
            oOOO0O0O.o0ooo000.Wja3o2vx62 r6 = r1.eyd3OXAZgV
            excludeOp(r6)
            oOOO0O0O.o0ooo000.Wja3o2vx62 r1 = excludeOp(r1)
            int r0 = r0 + -2
            goto L_0x0040
        L_0x0075:
            oOOO0O0O.o0ooo000.Wja3o2vx62 r6 = r1.DxDJysLV5r
            oOOO0O0O.o0ooo000.eyd3OXAZgV r6 = r6.Wja3o2vx62
            oOOO0O0O.o0ooo000.eyd3OXAZgV r7 = r1.Wja3o2vx62
            oOOO0O0O.o0ooo000.Wja3o2vx62 r8 = r1.eyd3OXAZgV
            oOOO0O0O.o0ooo000.eyd3OXAZgV r8 = r8.Wja3o2vx62
            java.lang.Number r9 = r6.HISPj7KHQ7
            java.lang.Long r9 = (java.lang.Long) r9
            long r9 = r9.longValue()
            java.lang.Number r11 = r7.HISPj7KHQ7
            java.lang.Long r11 = (java.lang.Long) r11
            long r11 = r11.longValue()
            long r9 = r9 - r11
            long r9 = java.lang.Math.abs(r9)
            java.lang.Number r11 = r6.Wja3o2vx62
            java.lang.Long r11 = (java.lang.Long) r11
            long r12 = r11.longValue()
            java.lang.Number r14 = r7.Wja3o2vx62
            java.lang.Long r14 = (java.lang.Long) r14
            long r15 = r14.longValue()
            long r12 = r12 - r15
            long r12 = java.lang.Math.abs(r12)
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            r10 = 1
            if (r9 <= 0) goto L_0x011c
            java.lang.Number r9 = r6.HISPj7KHQ7
            java.lang.Long r9 = (java.lang.Long) r9
            long r11 = r9.longValue()
            java.lang.Number r13 = r7.HISPj7KHQ7
            java.lang.Long r13 = (java.lang.Long) r13
            long r14 = r13.longValue()
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 <= 0) goto L_0x00c4
            r11 = r10
            goto L_0x00c5
        L_0x00c4:
            r11 = r2
        L_0x00c5:
            long r14 = r9.longValue()
            java.lang.Number r12 = r8.HISPj7KHQ7
            java.lang.Long r12 = (java.lang.Long) r12
            long r16 = r12.longValue()
            int r12 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r12 >= 0) goto L_0x00d7
            r12 = r10
            goto L_0x00d8
        L_0x00d7:
            r12 = r2
        L_0x00d8:
            if (r11 != r12) goto L_0x00e4
            double r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r6, r7, r8)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x0184
            goto L_0x017e
        L_0x00e4:
            long r11 = r13.longValue()
            long r14 = r9.longValue()
            int r9 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r9 <= 0) goto L_0x00f2
            r9 = r10
            goto L_0x00f3
        L_0x00f2:
            r9 = r2
        L_0x00f3:
            long r11 = r13.longValue()
            java.lang.Number r13 = r8.HISPj7KHQ7
            java.lang.Long r13 = (java.lang.Long) r13
            long r13 = r13.longValue()
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L_0x0105
            r11 = r10
            goto L_0x0106
        L_0x0105:
            r11 = r2
        L_0x0106:
            if (r9 != r11) goto L_0x0112
            double r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r7, r6, r8)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x0184
            goto L_0x017e
        L_0x0112:
            double r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r8, r6, r7)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x0184
            goto L_0x017e
        L_0x011c:
            long r12 = r11.longValue()
            long r15 = r14.longValue()
            int r9 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r9 <= 0) goto L_0x012a
            r9 = r10
            goto L_0x012b
        L_0x012a:
            r9 = r2
        L_0x012b:
            long r12 = r11.longValue()
            java.lang.Number r15 = r8.Wja3o2vx62
            java.lang.Long r15 = (java.lang.Long) r15
            long r15 = r15.longValue()
            int r12 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r12 >= 0) goto L_0x013d
            r12 = r10
            goto L_0x013e
        L_0x013d:
            r12 = r2
        L_0x013e:
            if (r9 != r12) goto L_0x0149
            double r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r6, r7, r8)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x0184
            goto L_0x017e
        L_0x0149:
            long r12 = r14.longValue()
            long r15 = r11.longValue()
            int r9 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r9 <= 0) goto L_0x0157
            r9 = r10
            goto L_0x0158
        L_0x0157:
            r9 = r2
        L_0x0158:
            long r11 = r14.longValue()
            java.lang.Number r13 = r8.Wja3o2vx62
            java.lang.Long r13 = (java.lang.Long) r13
            long r13 = r13.longValue()
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L_0x016a
            r11 = r10
            goto L_0x016b
        L_0x016a:
            r11 = r2
        L_0x016b:
            if (r9 != r11) goto L_0x0176
            double r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r7, r6, r8)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x0184
            goto L_0x017e
        L_0x0176:
            double r6 = oOOO0O0O.o0ooo000.C6821BsUTWEAMAI.Wja3o2vx62(r8, r6, r7)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 >= 0) goto L_0x0184
        L_0x017e:
            oOOO0O0O.o0ooo000.Wja3o2vx62 r1 = excludeOp(r1)
            goto L_0x0058
        L_0x0184:
            r1.HISPj7KHQ7 = r10
            oOOO0O0O.o0ooo000.Wja3o2vx62 r1 = r1.eyd3OXAZgV
            goto L_0x0040
        L_0x018a:
            r3 = 3
            if (r0 >= r3) goto L_0x018e
            r0 = r2
        L_0x018e:
            com.itextpdf.text.pdf.parser.clipper.Path r3 = new com.itextpdf.text.pdf.parser.clipper.Path
            r3.<init>((int) r0)
        L_0x0193:
            if (r2 >= r0) goto L_0x019f
            oOOO0O0O.o0ooo000.eyd3OXAZgV r4 = r1.Wja3o2vx62
            r3.add(r4)
            oOOO0O0O.o0ooo000.Wja3o2vx62 r1 = r1.eyd3OXAZgV
            int r2 = r2 + 1
            goto L_0x0193
        L_0x019f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.parser.clipper.Path.cleanPolygon(double):com.itextpdf.text.pdf.parser.clipper.Path");
    }

    public Path(int i) {
        super(i);
    }

    public Path(Collection<? extends C6827eyd3OXAZgV> collection) {
        super(collection);
    }
}
