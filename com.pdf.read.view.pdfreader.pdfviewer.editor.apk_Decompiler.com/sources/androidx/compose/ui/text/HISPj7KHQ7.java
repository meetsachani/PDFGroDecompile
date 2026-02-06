package androidx.compose.ui.text;

import java.util.List;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooO00o;
import oOOO0O0O.o0000o0O.OyIbF7L6XB;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public final class HISPj7KHQ7 implements OooO00o {
    private final DxDJysLV5r annotatedString;
    private final List<OyIbF7L6XB> infoList;
    private final C8218SJowARcXwM maxIntrinsicWidth$delegate;
    private final C8218SJowARcXwM minIntrinsicWidth$delegate;
    private final List<eyd3OXAZgV> placeholders;

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0182  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x01ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HISPj7KHQ7(oOOO0O0O.o0000o0O.DxDJysLV5r r24, oOOO0O0O.o0000o0O.OooOOO r25, java.util.List r26, oOOO0O0O.o000Ooo.C1491Wja3o2vx62 r27, oOOO0O0O.o0000oOo.C1358OyIbF7L6XB r28) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r26
            java.lang.String r3 = "annotatedString"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            java.lang.String r3 = "placeholders"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            java.lang.String r3 = "density"
            r11 = r27
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r3)
            java.lang.String r3 = "fontFamilyResolver"
            r12 = r28
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r3)
            r23.<init>()
            r0.annotatedString = r1
            r0.placeholders = r2
            kotlin.LazyThreadSafetyMode r2 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2 r3 = new androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2
            r3.<init>(r0)
            oOOO0O0O.oO0oO00o.SJowARcXwM r3 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r2, r3)
            r0.minIntrinsicWidth$delegate = r3
            androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2 r3 = new androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            r3.<init>(r0)
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = kotlin.HISPj7KHQ7.HISPj7KHQ7(r2, r3)
            r0.maxIntrinsicWidth$delegate = r2
            oOOO0O0O.o0000o0O.OooO0O0 r2 = r25.OooOOO()
            int r3 = oOOO0O0O.o0000o0O.BsUTWEAMAI.HISPj7KHQ7
            java.lang.String r3 = "defaultParagraphStyle"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            java.lang.String r3 = r24.BsUTWEAMAI()
            int r3 = r3.length()
            java.util.List r4 = r24.Wja3o2vx62()
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            int r5 = r4.size()
            r14 = 0
            r6 = r14
            r7 = r6
        L_0x0060:
            if (r6 >= r5) goto L_0x0090
            java.lang.Object r8 = r4.get(r6)
            oOOO0O0O.o0000o0O.eyd3OXAZgV r8 = (oOOO0O0O.o0000o0O.eyd3OXAZgV) r8
            java.lang.Object r9 = r8.HISPj7KHQ7()
            oOOO0O0O.o0000o0O.OooO0O0 r9 = (oOOO0O0O.o0000o0O.OooO0O0) r9
            int r10 = r8.Wja3o2vx62()
            int r8 = r8.eyd3OXAZgV()
            if (r10 == r7) goto L_0x0080
            oOOO0O0O.o0000o0O.eyd3OXAZgV r15 = new oOOO0O0O.o0000o0O.eyd3OXAZgV
            r15.<init>(r2, r7, r10)
            r13.add(r15)
        L_0x0080:
            oOOO0O0O.o0000o0O.eyd3OXAZgV r7 = new oOOO0O0O.o0000o0O.eyd3OXAZgV
            oOOO0O0O.o0000o0O.OooO0O0 r9 = r2.SJowARcXwM(r9)
            r7.<init>(r9, r10, r8)
            r13.add(r7)
            int r6 = r6 + 1
            r7 = r8
            goto L_0x0060
        L_0x0090:
            if (r7 == r3) goto L_0x009a
            oOOO0O0O.o0000o0O.eyd3OXAZgV r4 = new oOOO0O0O.o0000o0O.eyd3OXAZgV
            r4.<init>(r2, r7, r3)
            r13.add(r4)
        L_0x009a:
            boolean r3 = r13.isEmpty()
            if (r3 == 0) goto L_0x00a8
            oOOO0O0O.o0000o0O.eyd3OXAZgV r3 = new oOOO0O0O.o0000o0O.eyd3OXAZgV
            r3.<init>(r2, r14, r14)
            r13.add(r3)
        L_0x00a8:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r13.size()
            r3.<init>(r4)
            int r15 = r13.size()
            r10 = r14
        L_0x00b6:
            if (r10 >= r15) goto L_0x0263
            java.lang.Object r4 = r13.get(r10)
            r16 = r4
            oOOO0O0O.o0000o0O.eyd3OXAZgV r16 = (oOOO0O0O.o0000o0O.eyd3OXAZgV) r16
            int r4 = r16.R7N8DF4OVS()
            int r5 = r16.DxDJysLV5r()
            oOOO0O0O.o0000o0O.DxDJysLV5r r6 = new oOOO0O0O.o0000o0O.DxDJysLV5r
            if (r4 == r5) goto L_0x00da
            java.lang.String r7 = r24.BsUTWEAMAI()
            java.lang.String r7 = r7.substring(r4, r5)
            java.lang.String r8 = "this as java.lang.String…ing(startIndex, endIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)
            goto L_0x00dc
        L_0x00da:
            java.lang.String r7 = ""
        L_0x00dc:
            if (r4 != r5) goto L_0x00e4
            kotlin.collections.EmptyList r4 = kotlin.collections.EmptyList.INSTANCE
        L_0x00e0:
            r17 = r10
            goto L_0x0171
        L_0x00e4:
            if (r4 != 0) goto L_0x00f5
            java.lang.String r8 = r24.BsUTWEAMAI()
            int r8 = r8.length()
            if (r5 < r8) goto L_0x00f5
            java.util.List r4 = r24.eyd3OXAZgV()
            goto L_0x00e0
        L_0x00f5:
            java.util.List r8 = r24.eyd3OXAZgV()
            java.util.ArrayList r9 = new java.util.ArrayList
            int r14 = r8.size()
            r9.<init>(r14)
            int r14 = r8.size()
            r1 = 0
        L_0x0107:
            if (r1 >= r14) goto L_0x012f
            r17 = r10
            java.lang.Object r10 = r8.get(r1)
            r18 = r10
            oOOO0O0O.o0000o0O.eyd3OXAZgV r18 = (oOOO0O0O.o0000o0O.eyd3OXAZgV) r18
            r19 = r8
            int r8 = r18.R7N8DF4OVS()
            int r11 = r18.DxDJysLV5r()
            boolean r8 = oOOO0O0O.o0000o0O.BsUTWEAMAI.eyd3OXAZgV(r4, r5, r8, r11)
            if (r8 == 0) goto L_0x0126
            r9.add(r10)
        L_0x0126:
            int r1 = r1 + 1
            r11 = r27
            r10 = r17
            r8 = r19
            goto L_0x0107
        L_0x012f:
            r17 = r10
            java.util.ArrayList r1 = new java.util.ArrayList
            int r8 = r9.size()
            r1.<init>(r8)
            int r8 = r9.size()
            r10 = 0
        L_0x013f:
            if (r10 >= r8) goto L_0x0170
            java.lang.Object r11 = r9.get(r10)
            oOOO0O0O.o0000o0O.eyd3OXAZgV r11 = (oOOO0O0O.o0000o0O.eyd3OXAZgV) r11
            oOOO0O0O.o0000o0O.eyd3OXAZgV r14 = new oOOO0O0O.o0000o0O.eyd3OXAZgV
            r18 = r8
            java.lang.Object r8 = r11.BsUTWEAMAI()
            r19 = r9
            int r9 = r11.R7N8DF4OVS()
            int r9 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r9, r4, r5)
            int r9 = r9 - r4
            int r11 = r11.DxDJysLV5r()
            int r11 = oOOO0O0O.o0ooO00o.C6676OooO0o.OoooO00(r11, r4, r5)
            int r11 = r11 - r4
            r14.<init>(r8, r9, r11)
            r1.add(r14)
            int r10 = r10 + 1
            r8 = r18
            r9 = r19
            goto L_0x013f
        L_0x0170:
            r4 = r1
        L_0x0171:
            r1 = 4
            r6.<init>(r7, r4, r1)
            java.lang.Object r1 = r16.BsUTWEAMAI()
            oOOO0O0O.o0000o0O.OooO0O0 r1 = (oOOO0O0O.o0000o0O.OooO0O0) r1
            oOOO0O0O.o000O0o.OyIbF7L6XB r4 = r1.R7N8DF4OVS()
            if (r4 == 0) goto L_0x0182
            goto L_0x018a
        L_0x0182:
            oOOO0O0O.o000O0o.OyIbF7L6XB r4 = r2.R7N8DF4OVS()
            oOOO0O0O.o0000o0O.OooO0O0 r1 = oOOO0O0O.o0000o0O.OooO0O0.HISPj7KHQ7(r1, r4)
        L_0x018a:
            oOOO0O0O.o0000o0O.OyIbF7L6XB r11 = new oOOO0O0O.o0000o0O.OyIbF7L6XB
            java.lang.String r5 = r6.BsUTWEAMAI()
            r14 = r25
            oOOO0O0O.o0000o0O.OooOOO r1 = r14.OooOO0o(r1)
            java.util.List r7 = r6.eyd3OXAZgV()
            java.util.List<oOOO0O0O.o0000o0O.eyd3OXAZgV> r4 = r0.placeholders
            int r6 = r16.R7N8DF4OVS()
            int r8 = r16.DxDJysLV5r()
            java.util.ArrayList r9 = new java.util.ArrayList
            int r10 = r4.size()
            r9.<init>(r10)
            int r10 = r4.size()
            r18 = r2
            r2 = 0
        L_0x01b4:
            if (r2 >= r10) goto L_0x01dc
            r19 = r10
            java.lang.Object r10 = r4.get(r2)
            r20 = r10
            oOOO0O0O.o0000o0O.eyd3OXAZgV r20 = (oOOO0O0O.o0000o0O.eyd3OXAZgV) r20
            r21 = r4
            int r4 = r20.R7N8DF4OVS()
            int r12 = r20.DxDJysLV5r()
            boolean r4 = oOOO0O0O.o0000o0O.BsUTWEAMAI.eyd3OXAZgV(r6, r8, r4, r12)
            if (r4 == 0) goto L_0x01d3
            r9.add(r10)
        L_0x01d3:
            int r2 = r2 + 1
            r12 = r28
            r10 = r19
            r4 = r21
            goto L_0x01b4
        L_0x01dc:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r9.size()
            r2.<init>(r4)
            int r4 = r9.size()
            r10 = 0
        L_0x01ea:
            if (r10 >= r4) goto L_0x0230
            java.lang.Object r12 = r9.get(r10)
            oOOO0O0O.o0000o0O.eyd3OXAZgV r12 = (oOOO0O0O.o0000o0O.eyd3OXAZgV) r12
            r19 = r4
            int r4 = r12.R7N8DF4OVS()
            if (r6 > r4) goto L_0x0224
            int r4 = r12.DxDJysLV5r()
            if (r4 > r8) goto L_0x0224
            oOOO0O0O.o0000o0O.eyd3OXAZgV r4 = new oOOO0O0O.o0000o0O.eyd3OXAZgV
            r20 = r8
            java.lang.Object r8 = r12.BsUTWEAMAI()
            int r21 = r12.R7N8DF4OVS()
            r22 = r9
            int r9 = r21 - r6
            int r12 = r12.DxDJysLV5r()
            int r12 = r12 - r6
            r4.<init>(r8, r9, r12)
            r2.add(r4)
            int r10 = r10 + 1
            r4 = r19
            r8 = r20
            r9 = r22
            goto L_0x01ea
        L_0x0224:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "placeholder can not overlap with paragraph."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0230:
            java.lang.String r4 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r4)
            java.lang.String r4 = "spanStyles"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r4)
            androidx.compose.ui.text.platform.Wja3o2vx62 r12 = new androidx.compose.ui.text.platform.Wja3o2vx62
            r4 = r12
            r6 = r1
            r8 = r2
            r9 = r28
            r1 = r17
            r10 = r27
            r4.<init>(r5, r6, r7, r8, r9, r10)
            int r2 = r16.R7N8DF4OVS()
            int r4 = r16.DxDJysLV5r()
            r11.<init>(r12, r2, r4)
            r3.add(r11)
            int r10 = r1 + 1
            r1 = r24
            r11 = r27
            r12 = r28
            r2 = r18
            r14 = 0
            goto L_0x00b6
        L_0x0263:
            r0.infoList = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.HISPj7KHQ7.<init>(oOOO0O0O.o0000o0O.DxDJysLV5r, oOOO0O0O.o0000o0O.OooOOO, java.util.List, oOOO0O0O.o000Ooo.Wja3o2vx62, oOOO0O0O.o0000oOo.OyIbF7L6XB):void");
    }

    public final List BsUTWEAMAI() {
        return this.infoList;
    }

    public final DxDJysLV5r DxDJysLV5r() {
        return this.annotatedString;
    }

    public final boolean HISPj7KHQ7() {
        List<OyIbF7L6XB> list = this.infoList;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).Wja3o2vx62().HISPj7KHQ7()) {
                return true;
            }
        }
        return false;
    }

    public final List R7N8DF4OVS() {
        return this.placeholders;
    }

    public final float Wja3o2vx62() {
        return ((Number) this.maxIntrinsicWidth$delegate.getValue()).floatValue();
    }

    public final float eyd3OXAZgV() {
        return ((Number) this.minIntrinsicWidth$delegate.getValue()).floatValue();
    }
}
