package com.itextpdf.text.pdf.hyphenation;

import java.util.Enumeration;
import java.util.Stack;
import oOOO0O0O.o0ooO0oo.C6794DxDJysLV5r;

public final class HISPj7KHQ7 implements Enumeration {
    public final /* synthetic */ TernaryTree BsUTWEAMAI;
    public final StringBuffer DxDJysLV5r;
    public int HISPj7KHQ7 = -1;
    public String Wja3o2vx62;
    public final Stack eyd3OXAZgV;

    public HISPj7KHQ7(TernaryTree ternaryTree) {
        this.BsUTWEAMAI = ternaryTree;
        Stack stack = new Stack();
        this.eyd3OXAZgV = stack;
        StringBuffer stringBuffer = new StringBuffer();
        this.DxDJysLV5r = stringBuffer;
        stack.removeAllElements();
        stringBuffer.setLength(0);
        this.HISPj7KHQ7 = ternaryTree.root;
        HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [int] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r8 = this;
            int r0 = r8.HISPj7KHQ7
            r1 = -1
            if (r0 != r1) goto L_0x0006
            return
        L_0x0006:
            r0 = 0
            r2 = r0
        L_0x0008:
            int r3 = r8.HISPj7KHQ7
            r4 = 65535(0xffff, float:9.1834E-41)
            com.itextpdf.text.pdf.hyphenation.TernaryTree r5 = r8.BsUTWEAMAI
            if (r3 == 0) goto L_0x0035
            char[] r6 = r5.sc
            char r6 = r6[r3]
            r7 = 1
            if (r6 != r4) goto L_0x001a
        L_0x0018:
            r2 = r7
            goto L_0x0035
        L_0x001a:
            oOOO0O0O.o0ooO0oo.DxDJysLV5r r6 = new oOOO0O0O.o0ooO0oo.DxDJysLV5r
            char r3 = (char) r3
            r6.<init>(r8, r3, r0)
            java.util.Stack r3 = r8.eyd3OXAZgV
            r3.push(r6)
            char[] r3 = r5.sc
            int r6 = r8.HISPj7KHQ7
            char r3 = r3[r6]
            if (r3 != 0) goto L_0x002e
            goto L_0x0018
        L_0x002e:
            char[] r3 = r5.lo
            char r3 = r3[r6]
            r8.HISPj7KHQ7 = r3
            goto L_0x0008
        L_0x0035:
            if (r2 == 0) goto L_0x006a
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            java.lang.StringBuffer r1 = r8.DxDJysLV5r
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            char[] r1 = r5.sc
            int r2 = r8.HISPj7KHQ7
            char r1 = r1[r2]
            if (r1 != r4) goto L_0x0063
            char[] r1 = r5.lo
            char r1 = r1[r2]
        L_0x004e:
            com.itextpdf.text.pdf.hyphenation.CharVector r2 = r5.kv
            char r2 = r2.get(r1)
            if (r2 == 0) goto L_0x0063
            com.itextpdf.text.pdf.hyphenation.CharVector r2 = r5.kv
            int r3 = r1 + 1
            char r1 = r2.get(r1)
            r0.append(r1)
            r1 = r3
            goto L_0x004e
        L_0x0063:
            java.lang.String r0 = r0.toString()
            r8.Wja3o2vx62 = r0
            return
        L_0x006a:
            int r3 = r8.Wja3o2vx62()
            r8.HISPj7KHQ7 = r3
            if (r3 != r1) goto L_0x0008
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.hyphenation.HISPj7KHQ7.HISPj7KHQ7():void");
    }

    public final int Wja3o2vx62() {
        char c;
        Stack stack = this.eyd3OXAZgV;
        if (stack.empty()) {
            return -1;
        }
        int i = this.HISPj7KHQ7;
        TernaryTree ternaryTree = this.BsUTWEAMAI;
        if (i != 0 && ternaryTree.sc[i] == 0) {
            return ternaryTree.lo[i];
        }
        boolean z = true;
        char c2 = 0;
        while (z) {
            C6794DxDJysLV5r dxDJysLV5r = (C6794DxDJysLV5r) stack.pop();
            char c3 = (char) (dxDJysLV5r.o0000OO + 1);
            dxDJysLV5r.o0000OO = c3;
            StringBuffer stringBuffer = this.DxDJysLV5r;
            char c4 = dxDJysLV5r.o0000OO0;
            HISPj7KHQ7 hISPj7KHQ7 = dxDJysLV5r.o0000OOO;
            if (c3 == 1) {
                if (ternaryTree.sc[c4] != 0) {
                    c = ternaryTree.eq[c4];
                    stack.push(new C6794DxDJysLV5r(hISPj7KHQ7, c4, c3));
                    stringBuffer.append(ternaryTree.sc[c4]);
                } else {
                    char c5 = (char) (c3 + 1);
                    dxDJysLV5r.o0000OO = c5;
                    stack.push(new C6794DxDJysLV5r(hISPj7KHQ7, c4, c5));
                    c = ternaryTree.hi[c4];
                }
                c2 = c;
            } else if (c3 == 2) {
                c2 = ternaryTree.hi[c4];
                stack.push(new C6794DxDJysLV5r(hISPj7KHQ7, c4, c3));
                if (stringBuffer.length() > 0) {
                    stringBuffer.setLength(stringBuffer.length() - 1);
                }
            } else if (stack.empty()) {
                return -1;
            } else {
                z = true;
            }
            z = false;
        }
        return c2;
    }

    public final boolean hasMoreElements() {
        return this.HISPj7KHQ7 != -1;
    }

    public final Object nextElement() {
        String str = this.Wja3o2vx62;
        this.HISPj7KHQ7 = Wja3o2vx62();
        HISPj7KHQ7();
        return str;
    }
}
