package oOOO0O0O.o00OoO;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.Comparator;

/* renamed from: oOOO0O0O.o00OoO.OooOo0O  reason: case insensitive filesystem */
public abstract class C2400OooOo0O {
    private static final Comparator<C2393OooOOOo> DIAGONAL_COMPARATOR = new OyIbF7L6XB(6);

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: oOOO0O0O.o00OoO.OooOo00} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v52, resolved type: oOOO0O0O.o00OoO.OooOo00} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v53, resolved type: oOOO0O0O.o00OoO.OooOo00} */
    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.o00OoO.OooOo00] */
    /* JADX WARNING: type inference failed for: r1v38, types: [java.lang.Object, oOOO0O0O.o00OoO.OooOo0] */
    /* JADX WARNING: type inference failed for: r4v28, types: [java.lang.Object, oOOO0O0O.o00OoO.OooOo0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o00OoO.C2395OooOOo0 HISPj7KHQ7(oOOO0O0O.o00OoO.C2375BsUTWEAMAI r19) {
        /*
            r0 = r19
            oOOO0O0O.o00OoO.R7N8DF4OVS r1 = r0.HISPj7KHQ7
            java.lang.Object r2 = r1.o0000OOO
            java.util.List r2 = (java.util.List) r2
            int r2 = r2.size()
            java.lang.Object r1 = r1.o0000OOo
            java.util.List r1 = (java.util.List) r1
            int r1 = r1.size()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            oOOO0O0O.o00OoO.OooOo00 r5 = new oOOO0O0O.o00OoO.OooOo00
            r5.<init>()
            r6 = 0
            r5.HISPj7KHQ7 = r6
            r5.Wja3o2vx62 = r2
            r5.eyd3OXAZgV = r6
            r5.DxDJysLV5r = r1
            r4.add(r5)
            int r2 = r2 + r1
            r1 = 1
            int r2 = r2 + r1
            int r2 = r2 / 2
            oOOO0O0O.o00OoO.OooOOOO r5 = new oOOO0O0O.o00OoO.OooOOOO
            int r2 = r2 * 2
            int r2 = r2 + r1
            r5.<init>(r2)
            oOOO0O0O.o00OoO.OooOOOO r7 = new oOOO0O0O.o00OoO.OooOOOO
            r7.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L_0x0046:
            boolean r8 = r4.isEmpty()
            if (r8 != 0) goto L_0x0273
            int r8 = r4.size()
            int r8 = r8 - r1
            java.lang.Object r8 = r4.remove(r8)
            oOOO0O0O.o00OoO.OooOo00 r8 = (oOOO0O0O.o00OoO.C2399OooOo00) r8
            int r9 = r8.Wja3o2vx62()
            if (r9 < r1) goto L_0x01d7
            int r9 = r8.HISPj7KHQ7()
            if (r9 >= r1) goto L_0x0065
            goto L_0x01d7
        L_0x0065:
            int r9 = r8.Wja3o2vx62()
            int r11 = r8.HISPj7KHQ7()
            int r11 = r11 + r9
            int r11 = r11 + r1
            int r11 = r11 / 2
            int r9 = r8.HISPj7KHQ7
            r5.eyd3OXAZgV(r1, r9)
            int r9 = r8.Wja3o2vx62
            r7.eyd3OXAZgV(r1, r9)
            r9 = r6
        L_0x007c:
            if (r9 >= r11) goto L_0x01d7
            int r12 = r8.Wja3o2vx62()
            int r13 = r8.HISPj7KHQ7()
            int r12 = r12 - r13
            int r12 = java.lang.Math.abs(r12)
            int r12 = r12 % 2
            if (r12 != r1) goto L_0x0091
            r12 = r1
            goto L_0x0092
        L_0x0091:
            r12 = r6
        L_0x0092:
            int r13 = r8.Wja3o2vx62()
            int r14 = r8.HISPj7KHQ7()
            int r13 = r13 - r14
            int r14 = -r9
            r15 = r14
        L_0x009d:
            if (r15 > r9) goto L_0x0123
            if (r15 == r14) goto L_0x00bb
            if (r15 == r9) goto L_0x00b2
            int r10 = r15 + 1
            int r10 = r5.Wja3o2vx62(r10)
            int r1 = r15 + -1
            int r1 = r5.Wja3o2vx62(r1)
            if (r10 <= r1) goto L_0x00b2
            goto L_0x00bb
        L_0x00b2:
            int r1 = r15 + -1
            int r1 = r5.Wja3o2vx62(r1)
            int r10 = r1 + 1
            goto L_0x00c2
        L_0x00bb:
            int r1 = r15 + 1
            int r1 = r5.Wja3o2vx62(r1)
            r10 = r1
        L_0x00c2:
            int r6 = r8.eyd3OXAZgV
            r16 = r11
            int r11 = r8.HISPj7KHQ7
            int r11 = r10 - r11
            int r11 = r11 + r6
            int r11 = r11 - r15
            if (r9 == 0) goto L_0x00d4
            if (r10 == r1) goto L_0x00d1
            goto L_0x00d4
        L_0x00d1:
            int r6 = r11 + -1
            goto L_0x00d5
        L_0x00d4:
            r6 = r11
        L_0x00d5:
            r17 = r4
        L_0x00d7:
            int r4 = r8.Wja3o2vx62
            if (r10 >= r4) goto L_0x00ea
            int r4 = r8.DxDJysLV5r
            if (r11 >= r4) goto L_0x00ea
            boolean r4 = r0.Wja3o2vx62(r10, r11)
            if (r4 == 0) goto L_0x00ea
            int r10 = r10 + 1
            int r11 = r11 + 1
            goto L_0x00d7
        L_0x00ea:
            r5.eyd3OXAZgV(r15, r10)
            if (r12 == 0) goto L_0x0114
            int r4 = r13 - r15
            r18 = r12
            int r12 = r14 + 1
            if (r4 < r12) goto L_0x0112
            int r12 = r9 + -1
            if (r4 > r12) goto L_0x0112
            int r4 = r7.Wja3o2vx62(r4)
            if (r4 > r10) goto L_0x0112
            oOOO0O0O.o00OoO.OooOo0 r4 = new oOOO0O0O.o00OoO.OooOo0
            r4.<init>()
            r4.HISPj7KHQ7 = r1
            r4.Wja3o2vx62 = r6
            r4.eyd3OXAZgV = r10
            r4.DxDJysLV5r = r11
            r1 = 0
            r4.BsUTWEAMAI = r1
            goto L_0x0129
        L_0x0112:
            r1 = 0
            goto L_0x0117
        L_0x0114:
            r18 = r12
            goto L_0x0112
        L_0x0117:
            int r15 = r15 + 2
            r6 = r1
            r11 = r16
            r4 = r17
            r12 = r18
            r1 = 1
            goto L_0x009d
        L_0x0123:
            r17 = r4
            r1 = r6
            r16 = r11
            r4 = 0
        L_0x0129:
            if (r4 == 0) goto L_0x0130
            r10 = r4
            r18 = r8
            goto L_0x01dc
        L_0x0130:
            int r4 = r8.Wja3o2vx62()
            int r6 = r8.HISPj7KHQ7()
            int r4 = r4 - r6
            int r4 = r4 % 2
            if (r4 != 0) goto L_0x013f
            r4 = 1
            goto L_0x0140
        L_0x013f:
            r4 = r1
        L_0x0140:
            int r6 = r8.Wja3o2vx62()
            int r10 = r8.HISPj7KHQ7()
            int r6 = r6 - r10
            r10 = r14
        L_0x014a:
            if (r10 > r9) goto L_0x01c4
            if (r10 == r14) goto L_0x0168
            if (r10 == r9) goto L_0x015f
            int r11 = r10 + 1
            int r11 = r7.Wja3o2vx62(r11)
            int r12 = r10 + -1
            int r12 = r7.Wja3o2vx62(r12)
            if (r11 >= r12) goto L_0x015f
            goto L_0x0168
        L_0x015f:
            int r11 = r10 + -1
            int r11 = r7.Wja3o2vx62(r11)
            int r12 = r11 + -1
            goto L_0x016f
        L_0x0168:
            int r11 = r10 + 1
            int r11 = r7.Wja3o2vx62(r11)
            r12 = r11
        L_0x016f:
            int r13 = r8.DxDJysLV5r
            int r15 = r8.Wja3o2vx62
            int r15 = r15 - r12
            int r15 = r15 - r10
            int r13 = r13 - r15
            if (r9 == 0) goto L_0x017e
            if (r12 == r11) goto L_0x017b
            goto L_0x017e
        L_0x017b:
            int r15 = r13 + 1
            goto L_0x017f
        L_0x017e:
            r15 = r13
        L_0x017f:
            int r1 = r8.HISPj7KHQ7
            if (r12 <= r1) goto L_0x019a
            int r1 = r8.eyd3OXAZgV
            if (r13 <= r1) goto L_0x019a
            int r1 = r12 + -1
            r18 = r8
            int r8 = r13 + -1
            boolean r1 = r0.Wja3o2vx62(r1, r8)
            if (r1 == 0) goto L_0x019c
            int r12 = r12 + -1
            int r13 = r13 + -1
            r8 = r18
            goto L_0x017f
        L_0x019a:
            r18 = r8
        L_0x019c:
            r7.eyd3OXAZgV(r10, r12)
            if (r4 == 0) goto L_0x01be
            int r1 = r6 - r10
            if (r1 < r14) goto L_0x01be
            if (r1 > r9) goto L_0x01be
            int r1 = r5.Wja3o2vx62(r1)
            if (r1 < r12) goto L_0x01be
            oOOO0O0O.o00OoO.OooOo0 r1 = new oOOO0O0O.o00OoO.OooOo0
            r1.<init>()
            r1.HISPj7KHQ7 = r12
            r1.Wja3o2vx62 = r13
            r1.eyd3OXAZgV = r11
            r1.DxDJysLV5r = r15
            r4 = 1
            r1.BsUTWEAMAI = r4
            goto L_0x01c7
        L_0x01be:
            int r10 = r10 + 2
            r8 = r18
            r1 = 0
            goto L_0x014a
        L_0x01c4:
            r18 = r8
            r1 = 0
        L_0x01c7:
            if (r1 == 0) goto L_0x01cb
            r10 = r1
            goto L_0x01dc
        L_0x01cb:
            int r9 = r9 + 1
            r11 = r16
            r4 = r17
            r8 = r18
            r1 = 1
            r6 = 0
            goto L_0x007c
        L_0x01d7:
            r17 = r4
            r18 = r8
            r10 = 0
        L_0x01dc:
            if (r10 == 0) goto L_0x0266
            int r1 = r10.HISPj7KHQ7()
            if (r1 <= 0) goto L_0x0220
            int r1 = r10.DxDJysLV5r
            int r4 = r10.Wja3o2vx62
            int r1 = r1 - r4
            int r6 = r10.eyd3OXAZgV
            int r8 = r10.HISPj7KHQ7
            int r6 = r6 - r8
            if (r1 == r6) goto L_0x0218
            boolean r9 = r10.BsUTWEAMAI
            if (r9 == 0) goto L_0x01fe
            oOOO0O0O.o00OoO.OooOOOo r1 = new oOOO0O0O.o00OoO.OooOOOo
            int r6 = r10.HISPj7KHQ7()
            r1.<init>(r8, r4, r6)
            goto L_0x021d
        L_0x01fe:
            if (r1 <= r6) goto L_0x020c
            oOOO0O0O.o00OoO.OooOOOo r1 = new oOOO0O0O.o00OoO.OooOOOo
            int r4 = r4 + 1
            int r6 = r10.HISPj7KHQ7()
            r1.<init>(r8, r4, r6)
            goto L_0x021d
        L_0x020c:
            oOOO0O0O.o00OoO.OooOOOo r1 = new oOOO0O0O.o00OoO.OooOOOo
            int r8 = r8 + 1
            int r6 = r10.HISPj7KHQ7()
            r1.<init>(r8, r4, r6)
            goto L_0x021d
        L_0x0218:
            oOOO0O0O.o00OoO.OooOOOo r1 = new oOOO0O0O.o00OoO.OooOOOo
            r1.<init>(r8, r4, r6)
        L_0x021d:
            r3.add(r1)
        L_0x0220:
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L_0x022f
            oOOO0O0O.o00OoO.OooOo00 r1 = new oOOO0O0O.o00OoO.OooOo00
            r1.<init>()
            r8 = r18
            r4 = 1
            goto L_0x023d
        L_0x022f:
            int r1 = r2.size()
            r4 = 1
            int r1 = r1 - r4
            java.lang.Object r1 = r2.remove(r1)
            oOOO0O0O.o00OoO.OooOo00 r1 = (oOOO0O0O.o00OoO.C2399OooOo00) r1
            r8 = r18
        L_0x023d:
            int r6 = r8.HISPj7KHQ7
            r1.HISPj7KHQ7 = r6
            int r6 = r8.eyd3OXAZgV
            r1.eyd3OXAZgV = r6
            int r6 = r10.HISPj7KHQ7
            r1.Wja3o2vx62 = r6
            int r6 = r10.Wja3o2vx62
            r1.DxDJysLV5r = r6
            r6 = r17
            r6.add(r1)
            int r1 = r8.Wja3o2vx62
            r8.Wja3o2vx62 = r1
            int r1 = r8.DxDJysLV5r
            r8.DxDJysLV5r = r1
            int r1 = r10.eyd3OXAZgV
            r8.HISPj7KHQ7 = r1
            int r1 = r10.DxDJysLV5r
            r8.eyd3OXAZgV = r1
            r6.add(r8)
            goto L_0x026e
        L_0x0266:
            r6 = r17
            r8 = r18
            r4 = 1
            r2.add(r8)
        L_0x026e:
            r1 = r4
            r4 = r6
            r6 = 0
            goto L_0x0046
        L_0x0273:
            java.util.Comparator<oOOO0O0O.o00OoO.OooOOOo> r1 = DIAGONAL_COMPARATOR
            java.util.Collections.sort(r3, r1)
            oOOO0O0O.o00OoO.OooOOo0 r1 = new oOOO0O0O.o00OoO.OooOOo0
            int[] r2 = r5.HISPj7KHQ7()
            int[] r4 = r7.HISPj7KHQ7()
            r1.<init>(r0, r3, r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OoO.C2400OooOo0O.HISPj7KHQ7(oOOO0O0O.o00OoO.BsUTWEAMAI):oOOO0O0O.o00OoO.OooOOo0");
    }
}
