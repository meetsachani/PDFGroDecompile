package oOOO0O0O.o0000o0o;

import android.text.Layout;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.o0000o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1317eyd3OXAZgV {
    private final boolean[] bidiProcessedParagraphs;
    private final Layout layout;
    private final List<Bidi> paragraphBidi;
    private final int paragraphCount;
    private final List<Integer> paragraphEnds;
    private char[] tmpBuffer;

    public C1317eyd3OXAZgV(Layout layout2) {
        C8255OooO0o0.OooOOO0(layout2, TtmlNode.TAG_LAYOUT);
        this.layout = layout2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            CharSequence text = this.layout.getText();
            C8255OooO0o0.OooOO0o(text, "layout.text");
            int o00000OO = OooOO0.o00000OO(text, 10, i, false, 4);
            i = o00000OO < 0 ? this.layout.getText().length() : o00000OO + 1;
            arrayList.add(Integer.valueOf(i));
        } while (i < this.layout.getText().length());
        this.paragraphEnds = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add((Object) null);
        }
        this.paragraphBidi = arrayList2;
        this.bidiProcessedParagraphs = new boolean[this.paragraphEnds.size()];
        this.paragraphCount = this.paragraphEnds.size();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0196, code lost:
        if (r14.getRunCount() == 1) goto L_0x0198;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float HISPj7KHQ7(int r22, boolean r23, boolean r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = r22
            if (r24 != 0) goto L_0x0016
            if (r23 == 0) goto L_0x000f
            android.text.Layout r2 = r0.layout
            float r1 = r2.getPrimaryHorizontal(r1)
            goto L_0x0015
        L_0x000f:
            android.text.Layout r2 = r0.layout
            float r1 = r2.getSecondaryHorizontal(r1)
        L_0x0015:
            return r1
        L_0x0016:
            android.text.Layout r2 = r0.layout
            java.lang.String r3 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r3)
            r3 = 0
            r4 = 1
            if (r1 > 0) goto L_0x0023
            r2 = r3
            goto L_0x0052
        L_0x0023:
            java.lang.CharSequence r5 = r2.getText()
            int r5 = r5.length()
            if (r1 < r5) goto L_0x0033
            int r2 = r2.getLineCount()
            int r2 = r2 - r4
            goto L_0x0052
        L_0x0033:
            int r5 = r2.getLineForOffset(r1)
            int r6 = r2.getLineStart(r5)
            int r2 = r2.getLineEnd(r5)
            if (r6 == r1) goto L_0x0045
            if (r2 == r1) goto L_0x0045
        L_0x0043:
            r2 = r5
            goto L_0x0052
        L_0x0045:
            if (r6 != r1) goto L_0x004c
            if (r24 == 0) goto L_0x0043
            int r5 = r5 + -1
            goto L_0x0043
        L_0x004c:
            if (r24 == 0) goto L_0x004f
            goto L_0x0043
        L_0x004f:
            int r5 = r5 + 1
            goto L_0x0043
        L_0x0052:
            android.text.Layout r5 = r0.layout
            int r5 = r5.getLineStart(r2)
            android.text.Layout r6 = r0.layout
            int r6 = r6.getLineEnd(r2)
            if (r1 == r5) goto L_0x0072
            if (r1 == r6) goto L_0x0072
            if (r23 == 0) goto L_0x006b
            android.text.Layout r2 = r0.layout
            float r1 = r2.getPrimaryHorizontal(r1)
            goto L_0x0071
        L_0x006b:
            android.text.Layout r2 = r0.layout
            float r1 = r2.getSecondaryHorizontal(r1)
        L_0x0071:
            return r1
        L_0x0072:
            if (r1 == 0) goto L_0x02ce
            android.text.Layout r7 = r0.layout
            java.lang.CharSequence r7 = r7.getText()
            int r7 = r7.length()
            if (r1 != r7) goto L_0x0082
            goto L_0x02ce
        L_0x0082:
            java.util.List<java.lang.Integer> r7 = r0.paragraphEnds
            java.lang.Integer r8 = java.lang.Integer.valueOf(r22)
            int r7 = oOOO0O0O.oO0oO0.OooOO0O.o00O0O(r7, r8)
            if (r7 >= 0) goto L_0x0091
            int r7 = r7 + r4
            int r7 = -r7
            goto L_0x0092
        L_0x0091:
            int r7 = r7 + r4
        L_0x0092:
            if (r24 == 0) goto L_0x00a7
            if (r7 <= 0) goto L_0x00a7
            java.util.List<java.lang.Integer> r8 = r0.paragraphEnds
            int r9 = r7 + -1
            java.lang.Object r8 = r8.get(r9)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r1 != r8) goto L_0x00a7
            r7 = r9
        L_0x00a7:
            android.text.Layout r8 = r0.layout
            if (r7 != 0) goto L_0x00ad
            r9 = r3
            goto L_0x00bb
        L_0x00ad:
            java.util.List<java.lang.Integer> r9 = r0.paragraphEnds
            int r10 = r7 + -1
            java.lang.Object r9 = r9.get(r10)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
        L_0x00bb:
            int r8 = r8.getLineForOffset(r9)
            android.text.Layout r9 = r0.layout
            int r8 = r9.getParagraphDirection(r8)
            r9 = -1
            if (r8 != r9) goto L_0x00ca
            r8 = r4
            goto L_0x00cb
        L_0x00ca:
            r8 = r3
        L_0x00cb:
            if (r6 <= 0) goto L_0x00fc
            android.text.Layout r10 = r0.layout
            java.lang.CharSequence r10 = r10.getText()
            int r11 = r6 + -1
            char r10 = r10.charAt(r11)
            r11 = 32
            if (r10 == r11) goto L_0x00f9
            r11 = 10
            if (r10 == r11) goto L_0x00f9
            r11 = 5760(0x1680, float:8.071E-42)
            if (r10 == r11) goto L_0x00f9
            r11 = 8192(0x2000, float:1.14794E-41)
            if (r11 > r10) goto L_0x00f1
            r11 = 8203(0x200b, float:1.1495E-41)
            if (r10 >= r11) goto L_0x00f1
            r11 = 8199(0x2007, float:1.1489E-41)
            if (r10 != r11) goto L_0x00f9
        L_0x00f1:
            r11 = 8287(0x205f, float:1.1613E-41)
            if (r10 == r11) goto L_0x00f9
            r11 = 12288(0x3000, float:1.7219E-41)
            if (r10 != r11) goto L_0x00fc
        L_0x00f9:
            int r6 = r6 + -1
            goto L_0x00cb
        L_0x00fc:
            if (r7 != 0) goto L_0x0100
            r10 = r3
            goto L_0x010e
        L_0x0100:
            java.util.List<java.lang.Integer> r10 = r0.paragraphEnds
            int r11 = r7 + -1
            java.lang.Object r10 = r10.get(r11)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
        L_0x010e:
            int r11 = r5 - r10
            int r6 = r6 - r10
            boolean[] r10 = r0.bidiProcessedParagraphs
            boolean r10 = r10[r7]
            if (r10 == 0) goto L_0x0121
            java.util.List<java.text.Bidi> r10 = r0.paragraphBidi
            java.lang.Object r7 = r10.get(r7)
            java.text.Bidi r7 = (java.text.Bidi) r7
            goto L_0x01ae
        L_0x0121:
            if (r7 != 0) goto L_0x0125
            r10 = r3
            goto L_0x0133
        L_0x0125:
            java.util.List<java.lang.Integer> r10 = r0.paragraphEnds
            int r13 = r7 + -1
            java.lang.Object r10 = r10.get(r13)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
        L_0x0133:
            java.util.List<java.lang.Integer> r13 = r0.paragraphEnds
            java.lang.Object r13 = r13.get(r7)
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            int r15 = r13 - r10
            char[] r14 = r0.tmpBuffer
            if (r14 == 0) goto L_0x014b
            int r12 = r14.length
            if (r12 >= r15) goto L_0x0149
            goto L_0x014b
        L_0x0149:
            r12 = r14
            goto L_0x014e
        L_0x014b:
            char[] r14 = new char[r15]
            goto L_0x0149
        L_0x014e:
            android.text.Layout r14 = r0.layout
            java.lang.CharSequence r14 = r14.getText()
            android.text.TextUtils.getChars(r14, r10, r13, r12, r3)
            boolean r10 = java.text.Bidi.requiresBidi(r12, r3, r15)
            if (r10 == 0) goto L_0x0198
            android.text.Layout r10 = r0.layout
            if (r7 != 0) goto L_0x0163
            r13 = r3
            goto L_0x0171
        L_0x0163:
            java.util.List<java.lang.Integer> r13 = r0.paragraphEnds
            int r14 = r7 + -1
            java.lang.Object r13 = r13.get(r14)
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
        L_0x0171:
            int r10 = r10.getLineForOffset(r13)
            android.text.Layout r13 = r0.layout
            int r10 = r13.getParagraphDirection(r10)
            if (r10 != r9) goto L_0x0180
            r20 = r4
            goto L_0x0182
        L_0x0180:
            r20 = r3
        L_0x0182:
            java.text.Bidi r10 = new java.text.Bidi
            r16 = 0
            r17 = 0
            r18 = 0
            r14 = r10
            r13 = r15
            r15 = r12
            r19 = r13
            r14.<init>(r15, r16, r17, r18, r19, r20)
            int r13 = r10.getRunCount()
            if (r13 != r4) goto L_0x0199
        L_0x0198:
            r10 = 0
        L_0x0199:
            java.util.List<java.text.Bidi> r13 = r0.paragraphBidi
            r13.set(r7, r10)
            boolean[] r13 = r0.bidiProcessedParagraphs
            r13[r7] = r4
            if (r10 == 0) goto L_0x01ab
            char[] r7 = r0.tmpBuffer
            if (r12 != r7) goto L_0x01aa
            r12 = 0
            goto L_0x01ab
        L_0x01aa:
            r12 = r7
        L_0x01ab:
            r0.tmpBuffer = r12
            r7 = r10
        L_0x01ae:
            if (r7 == 0) goto L_0x01b5
            java.text.Bidi r12 = r7.createLineBidi(r11, r6)
            goto L_0x01b6
        L_0x01b5:
            r12 = 0
        L_0x01b6:
            if (r12 == 0) goto L_0x02aa
            int r6 = r12.getRunCount()
            if (r6 != r4) goto L_0x01c0
            goto L_0x02aa
        L_0x01c0:
            int r6 = r12.getRunCount()
            oOOO0O0O.o0000o0o.Wja3o2vx62[] r7 = new oOOO0O0O.o0000o0o.C1315Wja3o2vx62[r6]
            r10 = r3
        L_0x01c7:
            if (r10 >= r6) goto L_0x01e8
            oOOO0O0O.o0000o0o.Wja3o2vx62 r11 = new oOOO0O0O.o0000o0o.Wja3o2vx62
            int r13 = r12.getRunStart(r10)
            int r13 = r13 + r5
            int r14 = r12.getRunLimit(r10)
            int r14 = r14 + r5
            int r15 = r12.getRunLevel(r10)
            int r15 = r15 % 2
            if (r15 != r4) goto L_0x01df
            r15 = r4
            goto L_0x01e0
        L_0x01df:
            r15 = r3
        L_0x01e0:
            r11.<init>(r13, r14, r15)
            r7[r10] = r11
            int r10 = r10 + 1
            goto L_0x01c7
        L_0x01e8:
            int r10 = r12.getRunCount()
            byte[] r11 = new byte[r10]
            r13 = r3
        L_0x01ef:
            if (r13 >= r10) goto L_0x01fb
            int r14 = r12.getRunLevel(r13)
            byte r14 = (byte) r14
            r11[r13] = r14
            int r13 = r13 + 1
            goto L_0x01ef
        L_0x01fb:
            java.text.Bidi.reorderVisually(r11, r3, r7, r3, r6)
            if (r1 != r5) goto L_0x0255
            r5 = r3
        L_0x0201:
            if (r5 >= r6) goto L_0x0210
            r10 = r7[r5]
            int r10 = r10.Wja3o2vx62()
            if (r10 != r1) goto L_0x020d
            r9 = r5
            goto L_0x0210
        L_0x020d:
            int r5 = r5 + 1
            goto L_0x0201
        L_0x0210:
            r1 = r7[r9]
            if (r23 != 0) goto L_0x021d
            boolean r1 = r1.eyd3OXAZgV()
            if (r8 != r1) goto L_0x021b
            goto L_0x021d
        L_0x021b:
            r3 = r8
            goto L_0x0220
        L_0x021d:
            if (r8 != 0) goto L_0x0220
            r3 = r4
        L_0x0220:
            if (r9 != 0) goto L_0x022b
            if (r3 == 0) goto L_0x022b
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineLeft(r2)
            return r1
        L_0x022b:
            int r6 = r6 - r4
            if (r9 != r6) goto L_0x0237
            if (r3 != 0) goto L_0x0237
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineRight(r2)
            return r1
        L_0x0237:
            if (r3 == 0) goto L_0x0247
            android.text.Layout r1 = r0.layout
            int r9 = r9 - r4
            r2 = r7[r9]
            int r2 = r2.Wja3o2vx62()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L_0x0247:
            android.text.Layout r1 = r0.layout
            int r9 = r9 + r4
            r2 = r7[r9]
            int r2 = r2.Wja3o2vx62()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L_0x0255:
            r5 = r3
        L_0x0256:
            if (r5 >= r6) goto L_0x0265
            r10 = r7[r5]
            int r10 = r10.HISPj7KHQ7()
            if (r10 != r1) goto L_0x0262
            r9 = r5
            goto L_0x0265
        L_0x0262:
            int r5 = r5 + 1
            goto L_0x0256
        L_0x0265:
            r1 = r7[r9]
            if (r23 != 0) goto L_0x0274
            boolean r1 = r1.eyd3OXAZgV()
            if (r8 != r1) goto L_0x0270
            goto L_0x0274
        L_0x0270:
            if (r8 != 0) goto L_0x0275
            r3 = r4
            goto L_0x0275
        L_0x0274:
            r3 = r8
        L_0x0275:
            if (r9 != 0) goto L_0x0280
            if (r3 == 0) goto L_0x0280
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineLeft(r2)
            return r1
        L_0x0280:
            int r6 = r6 - r4
            if (r9 != r6) goto L_0x028c
            if (r3 != 0) goto L_0x028c
            android.text.Layout r1 = r0.layout
            float r1 = r1.getLineRight(r2)
            return r1
        L_0x028c:
            if (r3 == 0) goto L_0x029c
            android.text.Layout r1 = r0.layout
            int r9 = r9 - r4
            r2 = r7[r9]
            int r2 = r2.HISPj7KHQ7()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L_0x029c:
            android.text.Layout r1 = r0.layout
            int r9 = r9 + r4
            r2 = r7[r9]
            int r2 = r2.HISPj7KHQ7()
            float r1 = r1.getPrimaryHorizontal(r2)
            return r1
        L_0x02aa:
            android.text.Layout r6 = r0.layout
            boolean r6 = r6.isRtlCharAt(r5)
            if (r23 != 0) goto L_0x02b4
            if (r8 != r6) goto L_0x02b9
        L_0x02b4:
            if (r8 != 0) goto L_0x02b8
            r8 = r4
            goto L_0x02b9
        L_0x02b8:
            r8 = r3
        L_0x02b9:
            if (r1 != r5) goto L_0x02bd
            r3 = r8
            goto L_0x02c0
        L_0x02bd:
            if (r8 != 0) goto L_0x02c0
            r3 = r4
        L_0x02c0:
            android.text.Layout r1 = r0.layout
            if (r3 == 0) goto L_0x02c9
            float r1 = r1.getLineLeft(r2)
            goto L_0x02cd
        L_0x02c9:
            float r1 = r1.getLineRight(r2)
        L_0x02cd:
            return r1
        L_0x02ce:
            if (r23 == 0) goto L_0x02d7
            android.text.Layout r2 = r0.layout
            float r1 = r2.getPrimaryHorizontal(r1)
            goto L_0x02dd
        L_0x02d7:
            android.text.Layout r2 = r0.layout
            float r1 = r2.getSecondaryHorizontal(r1)
        L_0x02dd:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000o0o.C1317eyd3OXAZgV.HISPj7KHQ7(int, boolean, boolean):float");
    }
}
