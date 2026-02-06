package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.EnumMap;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;

public final class HISPj7KHQ7 extends C6887OooO0oo {
    private static final int CODE_CODE_A = 101;
    private static final int CODE_CODE_B = 100;
    private static final int CODE_CODE_C = 99;
    private static final int CODE_FNC_1 = 102;
    private static final int CODE_FNC_2 = 97;
    private static final int CODE_FNC_3 = 96;
    private static final int CODE_FNC_4_A = 101;
    private static final int CODE_FNC_4_B = 100;
    private static final int CODE_START_A = 103;
    private static final int CODE_START_B = 104;
    private static final int CODE_START_C = 105;
    private static final int CODE_STOP = 106;
    private static final char ESCAPE_FNC_1 = 'ñ';
    private static final char ESCAPE_FNC_2 = 'ò';
    private static final char ESCAPE_FNC_3 = 'ó';
    private static final char ESCAPE_FNC_4 = 'ô';

    public static Code128Writer$CType OoooOoo(CharSequence charSequence, int i) {
        int length = charSequence.length();
        if (i >= length) {
            return Code128Writer$CType.UNCODABLE;
        }
        char charAt = charSequence.charAt(i);
        if (charAt == 241) {
            return Code128Writer$CType.FNC_1;
        }
        if (charAt < '0' || charAt > '9') {
            return Code128Writer$CType.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return Code128Writer$CType.ONE_DIGIT;
        }
        char charAt2 = charSequence.charAt(i2);
        return (charAt2 < '0' || charAt2 > '9') ? Code128Writer$CType.ONE_DIGIT : Code128Writer$CType.TWO_DIGITS;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0086, code lost:
        if (OoooOoo(r0, r5 + 3) == com.google.zxing.oned.Code128Writer$CType.TWO_DIGITS) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x009a, code lost:
        if (r11 == com.google.zxing.oned.Code128Writer$CType.ONE_DIGIT) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00a9, code lost:
        if (r11 == com.google.zxing.oned.Code128Writer$CType.TWO_DIGITS) goto L_0x0088;
     */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0038 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean[] OooOo0o(java.lang.String r17) {
        /*
            r16 = this;
            r0 = r17
            int r1 = r17.length()
            if (r1 <= 0) goto L_0x014b
            r2 = 80
            if (r1 > r2) goto L_0x014b
            r3 = 0
        L_0x000d:
            if (r3 >= r1) goto L_0x002e
            char r4 = r0.charAt(r3)
            switch(r4) {
                case 241: goto L_0x002b;
                case 242: goto L_0x002b;
                case 243: goto L_0x002b;
                case 244: goto L_0x002b;
                default: goto L_0x0016;
            }
        L_0x0016:
            r5 = 127(0x7f, float:1.78E-43)
            if (r4 > r5) goto L_0x001b
            goto L_0x002b
        L_0x001b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Bad character in input: "
            java.lang.String r2 = java.lang.String.valueOf(r4)
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
        L_0x002b:
            int r3 = r3 + 1
            goto L_0x000d
        L_0x002e:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 1
            r8 = r4
            r5 = 0
            r6 = 0
            r7 = 0
        L_0x0038:
            int[][] r9 = oOOO0O0O.o0o0O0o0.eyd3OXAZgV.HISPj7KHQ7
            if (r5 >= r1) goto L_0x0107
            com.google.zxing.oned.Code128Writer$CType r11 = OoooOoo(r0, r5)
            com.google.zxing.oned.Code128Writer$CType r12 = com.google.zxing.oned.Code128Writer$CType.ONE_DIGIT
            r13 = 96
            r14 = 32
            r15 = 100
            r2 = 101(0x65, float:1.42E-43)
            if (r11 != r12) goto L_0x004f
        L_0x004c:
            r13 = r15
            goto L_0x00ac
        L_0x004f:
            com.google.zxing.oned.Code128Writer$CType r10 = com.google.zxing.oned.Code128Writer$CType.UNCODABLE
            if (r11 != r10) goto L_0x0065
            int r10 = r17.length()
            if (r5 >= r10) goto L_0x004c
            char r10 = r0.charAt(r5)
            if (r10 < r14) goto L_0x0063
            if (r7 != r2) goto L_0x004c
            if (r10 >= r13) goto L_0x004c
        L_0x0063:
            r13 = r2
            goto L_0x00ac
        L_0x0065:
            r13 = 99
            if (r7 != r13) goto L_0x006a
            goto L_0x00ac
        L_0x006a:
            if (r7 != r15) goto L_0x009d
            com.google.zxing.oned.Code128Writer$CType r13 = com.google.zxing.oned.Code128Writer$CType.FNC_1
            if (r11 != r13) goto L_0x0071
            goto L_0x004c
        L_0x0071:
            int r11 = r5 + 2
            com.google.zxing.oned.Code128Writer$CType r11 = OoooOoo(r0, r11)
            if (r11 == r10) goto L_0x004c
            if (r11 != r12) goto L_0x007c
            goto L_0x004c
        L_0x007c:
            if (r11 != r13) goto L_0x008b
            int r10 = r5 + 3
            com.google.zxing.oned.Code128Writer$CType r10 = OoooOoo(r0, r10)
            com.google.zxing.oned.Code128Writer$CType r11 = com.google.zxing.oned.Code128Writer$CType.TWO_DIGITS
            if (r10 != r11) goto L_0x004c
        L_0x0088:
            r13 = 99
            goto L_0x00ac
        L_0x008b:
            int r10 = r5 + 4
        L_0x008d:
            com.google.zxing.oned.Code128Writer$CType r11 = OoooOoo(r0, r10)
            com.google.zxing.oned.Code128Writer$CType r12 = com.google.zxing.oned.Code128Writer$CType.TWO_DIGITS
            if (r11 != r12) goto L_0x0098
            int r10 = r10 + 2
            goto L_0x008d
        L_0x0098:
            com.google.zxing.oned.Code128Writer$CType r10 = com.google.zxing.oned.Code128Writer$CType.ONE_DIGIT
            if (r11 != r10) goto L_0x0088
            goto L_0x004c
        L_0x009d:
            com.google.zxing.oned.Code128Writer$CType r10 = com.google.zxing.oned.Code128Writer$CType.FNC_1
            if (r11 != r10) goto L_0x00a7
            int r10 = r5 + 1
            com.google.zxing.oned.Code128Writer$CType r11 = OoooOoo(r0, r10)
        L_0x00a7:
            com.google.zxing.oned.Code128Writer$CType r10 = com.google.zxing.oned.Code128Writer$CType.TWO_DIGITS
            if (r11 != r10) goto L_0x004c
            goto L_0x0088
        L_0x00ac:
            if (r13 != r7) goto L_0x00e8
            char r10 = r0.charAt(r5)
            switch(r10) {
                case 241: goto L_0x00e4;
                case 242: goto L_0x00e1;
                case 243: goto L_0x00de;
                case 244: goto L_0x00d8;
                default: goto L_0x00b5;
            }
        L_0x00b5:
            if (r7 == r15) goto L_0x00d1
            if (r7 == r2) goto L_0x00c6
            int r2 = r5 + 2
            java.lang.String r2 = r0.substring(r5, r2)
            int r13 = java.lang.Integer.parseInt(r2)
            int r5 = r5 + 1
            goto L_0x00e6
        L_0x00c6:
            char r2 = r0.charAt(r5)
            int r13 = r2 + -32
            if (r13 >= 0) goto L_0x00e6
            int r13 = r2 + 64
            goto L_0x00e6
        L_0x00d1:
            char r2 = r0.charAt(r5)
            int r13 = r2 + -32
            goto L_0x00e6
        L_0x00d8:
            if (r7 != r2) goto L_0x00dc
            r13 = r2
            goto L_0x00e6
        L_0x00dc:
            r13 = r15
            goto L_0x00e6
        L_0x00de:
            r13 = 96
            goto L_0x00e6
        L_0x00e1:
            r13 = 97
            goto L_0x00e6
        L_0x00e4:
            r13 = 102(0x66, float:1.43E-43)
        L_0x00e6:
            int r5 = r5 + r4
            goto L_0x00fa
        L_0x00e8:
            if (r7 != 0) goto L_0x00f7
            if (r13 == r15) goto L_0x00f4
            if (r13 == r2) goto L_0x00f1
            r10 = 105(0x69, float:1.47E-43)
            goto L_0x00f8
        L_0x00f1:
            r10 = 103(0x67, float:1.44E-43)
            goto L_0x00f8
        L_0x00f4:
            r10 = 104(0x68, float:1.46E-43)
            goto L_0x00f8
        L_0x00f7:
            r10 = r13
        L_0x00f8:
            r7 = r13
            r13 = r10
        L_0x00fa:
            r2 = r9[r13]
            r3.add(r2)
            int r13 = r13 * r8
            int r6 = r6 + r13
            if (r5 == 0) goto L_0x0038
            int r8 = r8 + 1
            goto L_0x0038
        L_0x0107:
            r2 = 103(0x67, float:1.44E-43)
            int r6 = r6 % r2
            r0 = r9[r6]
            r3.add(r0)
            r0 = 106(0x6a, float:1.49E-43)
            r0 = r9[r0]
            r3.add(r0)
            java.util.Iterator r0 = r3.iterator()
            r1 = 0
        L_0x011b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0131
            java.lang.Object r2 = r0.next()
            int[] r2 = (int[]) r2
            int r5 = r2.length
            r6 = 0
        L_0x0129:
            if (r6 >= r5) goto L_0x011b
            r7 = r2[r6]
            int r1 = r1 + r7
            int r6 = r6 + 1
            goto L_0x0129
        L_0x0131:
            boolean[] r0 = new boolean[r1]
            java.util.Iterator r1 = r3.iterator()
            r2 = 0
        L_0x0138:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x014a
            java.lang.Object r3 = r1.next()
            int[] r3 = (int[]) r3
            int r3 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0OO(r0, r2, r3, r4)
            int r2 = r2 + r3
            goto L_0x0138
        L_0x014a:
            return r0
        L_0x014b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Contents length should be between 1 and 80 characters, but got "
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.HISPj7KHQ7.OooOo0o(java.lang.String):boolean[]");
    }

    public final C6228Wja3o2vx62 cWbN6pumKk(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.cWbN6pumKk(str, barcodeFormat, enumMap);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
    }
}
