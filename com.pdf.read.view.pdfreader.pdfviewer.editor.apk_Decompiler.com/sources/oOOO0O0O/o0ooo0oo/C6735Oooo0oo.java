package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.exceptions.InvalidPdfException;
import com.itextpdf.text.pdf.PRTokeniser$TokenType;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooo0oo  reason: case insensitive filesystem */
public final class C6735Oooo0oo {
    public static final boolean[] R7N8DF4OVS = {true, true, false, false, false, false, false, false, false, false, true, true, false, true, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, false, false, false, true, false, false, true, true, false, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, false, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false};
    public boolean BsUTWEAMAI;
    public int DxDJysLV5r;
    public PRTokeniser$TokenType HISPj7KHQ7;
    public String Wja3o2vx62;
    public int eyd3OXAZgV;
    private final o0000 file;
    private final StringBuilder outBuf = new StringBuilder();

    public C6735Oooo0oo(o0000 o0000) {
        this.file = o0000;
    }

    public static final boolean OyIbF7L6XB(int i, boolean z) {
        return (z && i == 0) || i == 9 || i == 10 || i == 12 || i == 13 || i == 32;
    }

    public static int R7N8DF4OVS(int i) {
        if (i >= 48 && i <= 57) {
            return i - 48;
        }
        if (i >= 65 && i <= 70) {
            return i - 55;
        }
        if (i < 97 || i > 102) {
            return -1;
        }
        return i - 87;
    }

    public final long BsUTWEAMAI() {
        return this.file.HISPj7KHQ7();
    }

    public final o0000 DxDJysLV5r() {
        return this.file;
    }

    public final void HISPj7KHQ7(int i) {
        if (i != -1) {
            this.file.eyd3OXAZgV((byte) i);
        }
    }

    public final long OooO00o() {
        return this.file.Wja3o2vx62();
    }

    /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public final boolean OooO0O0() {
        /*
            r13 = this;
        L_0x0000:
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            r1 = -1
            r2 = 1
            if (r0 == r1) goto L_0x0010
            boolean r3 = OyIbF7L6XB(r0, r2)
            if (r3 != 0) goto L_0x0000
        L_0x0010:
            r3 = 0
            if (r0 != r1) goto L_0x0018
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.ENDOFFILE
            r13.HISPj7KHQ7 = r0
            return r3
        L_0x0018:
            java.lang.StringBuilder r4 = r13.outBuf
            r4.setLength(r3)
            java.lang.String r4 = ""
            r13.Wja3o2vx62 = r4
            r4 = 37
            r5 = 13
            r6 = 10
            if (r0 == r4) goto L_0x026b
            java.lang.String r4 = "error.reading.string"
            r7 = 0
            r8 = 40
            r9 = 48
            if (r0 == r8) goto L_0x01a2
            r5 = 47
            boolean[] r10 = R7N8DF4OVS
            if (r0 == r5) goto L_0x0166
            r5 = 60
            r6 = 62
            if (r0 == r5) goto L_0x00f1
            if (r0 == r6) goto L_0x00d7
            r4 = 91
            if (r0 == r4) goto L_0x00d1
            r4 = 93
            if (r0 == r4) goto L_0x00cb
            java.lang.StringBuilder r4 = r13.outBuf
            r4.setLength(r3)
            r4 = 57
            r5 = 46
            r6 = 45
            if (r0 == r6) goto L_0x0077
            r7 = 43
            if (r0 == r7) goto L_0x0077
            if (r0 == r5) goto L_0x0077
            if (r0 < r9) goto L_0x0060
            if (r0 > r4) goto L_0x0060
            goto L_0x0077
        L_0x0060:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r3 = com.itextpdf.text.pdf.PRTokeniser$TokenType.OTHER
            r13.HISPj7KHQ7 = r3
        L_0x0064:
            java.lang.StringBuilder r3 = r13.outBuf
            char r0 = (char) r0
            r3.append(r0)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            int r3 = r0 + 1
            boolean r3 = r10[r3]
            if (r3 == 0) goto L_0x0064
            goto L_0x00c4
        L_0x0077:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r7 = com.itextpdf.text.pdf.PRTokeniser$TokenType.NUMBER
            r13.HISPj7KHQ7 = r7
            if (r0 != r6) goto L_0x0090
            r0 = r3
        L_0x007e:
            int r0 = r0 + r2
            oOOO0O0O.o0ooO0OO.o0000 r7 = r13.file
            int r7 = r7.read()
            if (r7 == r6) goto L_0x007e
            java.lang.StringBuilder r8 = r13.outBuf
            r8.append(r6)
            r6 = r0
            r0 = r7
            r7 = r3
            goto L_0x009e
        L_0x0090:
            java.lang.StringBuilder r6 = r13.outBuf
            char r0 = (char) r0
            r6.append(r0)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            r6 = r3
            r7 = r6
        L_0x009e:
            if (r0 == r1) goto L_0x00b6
            if (r0 < r9) goto L_0x00a4
            if (r0 <= r4) goto L_0x00a6
        L_0x00a4:
            if (r0 != r5) goto L_0x00b6
        L_0x00a6:
            if (r0 != r5) goto L_0x00a9
            r7 = r2
        L_0x00a9:
            java.lang.StringBuilder r8 = r13.outBuf
            char r0 = (char) r0
            r8.append(r0)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            goto L_0x009e
        L_0x00b6:
            if (r6 <= r2) goto L_0x00c4
            if (r7 != 0) goto L_0x00c4
            java.lang.StringBuilder r4 = r13.outBuf
            r4.setLength(r3)
            java.lang.StringBuilder r3 = r13.outBuf
            r3.append(r9)
        L_0x00c4:
            if (r0 == r1) goto L_0x027b
            r13.HISPj7KHQ7(r0)
            goto L_0x027b
        L_0x00cb:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_ARRAY
            r13.HISPj7KHQ7 = r0
            goto L_0x027b
        L_0x00d1:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.START_ARRAY
            r13.HISPj7KHQ7 = r0
            goto L_0x027b
        L_0x00d7:
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            if (r0 != r6) goto L_0x00e5
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.END_DIC
            r13.HISPj7KHQ7 = r0
            goto L_0x027b
        L_0x00e5:
            java.lang.String r0 = "greaterthan.not.expected"
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r0, r1)
            r13.OooO0oo(r0)
            throw r7
        L_0x00f1:
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            if (r0 != r5) goto L_0x00ff
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.START_DIC
            r13.HISPj7KHQ7 = r0
            goto L_0x027b
        L_0x00ff:
            java.lang.StringBuilder r1 = r13.outBuf
            r1.setLength(r3)
            com.itextpdf.text.pdf.PRTokeniser$TokenType r1 = com.itextpdf.text.pdf.PRTokeniser$TokenType.STRING
            r13.HISPj7KHQ7 = r1
            r13.BsUTWEAMAI = r2
            r1 = r3
        L_0x010b:
            boolean r5 = OyIbF7L6XB(r0, r2)
            if (r5 == 0) goto L_0x0118
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            goto L_0x010b
        L_0x0118:
            if (r0 != r6) goto L_0x011b
            goto L_0x0146
        L_0x011b:
            int r0 = R7N8DF4OVS(r0)
            if (r0 >= 0) goto L_0x0122
            goto L_0x0146
        L_0x0122:
            oOOO0O0O.o0ooO0OO.o0000 r1 = r13.file
            int r1 = r1.read()
        L_0x0128:
            boolean r5 = OyIbF7L6XB(r1, r2)
            if (r5 == 0) goto L_0x0135
            oOOO0O0O.o0ooO0OO.o0000 r1 = r13.file
            int r1 = r1.read()
            goto L_0x0128
        L_0x0135:
            if (r1 != r6) goto L_0x0140
            int r5 = r0 << 4
            java.lang.StringBuilder r6 = r13.outBuf
            char r5 = (char) r5
            r6.append(r5)
            goto L_0x0146
        L_0x0140:
            int r1 = R7N8DF4OVS(r1)
            if (r1 >= 0) goto L_0x0156
        L_0x0146:
            if (r0 < 0) goto L_0x014c
            if (r1 < 0) goto L_0x014c
            goto L_0x027b
        L_0x014c:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r4, r0)
            r13.OooO0oo(r0)
            throw r7
        L_0x0156:
            int r0 = r0 << 4
            int r0 = r0 + r1
            java.lang.StringBuilder r5 = r13.outBuf
            char r0 = (char) r0
            r5.append(r0)
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            goto L_0x010b
        L_0x0166:
            java.lang.StringBuilder r0 = r13.outBuf
            r0.setLength(r3)
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.NAME
            r13.HISPj7KHQ7 = r0
        L_0x016f:
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            int r1 = r0 + 1
            boolean r1 = r10[r1]
            if (r1 == 0) goto L_0x0180
            r13.HISPj7KHQ7(r0)
            goto L_0x027b
        L_0x0180:
            r1 = 35
            if (r0 != r1) goto L_0x019b
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            int r0 = R7N8DF4OVS(r0)
            int r0 = r0 << 4
            oOOO0O0O.o0ooO0OO.o0000 r1 = r13.file
            int r1 = r1.read()
            int r1 = R7N8DF4OVS(r1)
            int r0 = r0 + r1
        L_0x019b:
            java.lang.StringBuilder r1 = r13.outBuf
            char r0 = (char) r0
            r1.append(r0)
            goto L_0x016f
        L_0x01a2:
            java.lang.StringBuilder r0 = r13.outBuf
            r0.setLength(r3)
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.STRING
            r13.HISPj7KHQ7 = r0
            r13.BsUTWEAMAI = r3
            r0 = r3
        L_0x01ae:
            oOOO0O0O.o0ooO0OO.o0000 r10 = r13.file
            int r10 = r10.read()
            if (r10 != r1) goto L_0x01b8
            goto L_0x0256
        L_0x01b8:
            if (r10 != r8) goto L_0x01be
            int r0 = r0 + 1
            goto L_0x0254
        L_0x01be:
            r11 = 41
            if (r10 != r11) goto L_0x01c6
            int r0 = r0 + -1
            goto L_0x0254
        L_0x01c6:
            r12 = 92
            if (r10 != r12) goto L_0x0243
            oOOO0O0O.o0ooO0OO.o0000 r10 = r13.file
            int r10 = r10.read()
            if (r10 == r6) goto L_0x023b
            if (r10 == r5) goto L_0x0230
            if (r10 == r12) goto L_0x0217
            r12 = 98
            if (r10 == r12) goto L_0x022d
            r12 = 102(0x66, float:1.43E-43)
            if (r10 == r12) goto L_0x022a
            r12 = 110(0x6e, float:1.54E-43)
            if (r10 == r12) goto L_0x0227
            r12 = 114(0x72, float:1.6E-43)
            if (r10 == r12) goto L_0x0224
            r12 = 116(0x74, float:1.63E-43)
            if (r10 == r12) goto L_0x0221
            if (r10 == r8) goto L_0x0217
            if (r10 == r11) goto L_0x0217
            if (r10 < r9) goto L_0x0217
            r11 = 55
            if (r10 <= r11) goto L_0x01f5
            goto L_0x0217
        L_0x01f5:
            int r10 = r10 + -48
            oOOO0O0O.o0ooO0OO.o0000 r12 = r13.file
            int r12 = r12.read()
            if (r12 < r9) goto L_0x021d
            if (r12 <= r11) goto L_0x0202
            goto L_0x021d
        L_0x0202:
            int r10 = r10 << 3
            int r10 = r10 + r12
            int r10 = r10 - r9
            oOOO0O0O.o0ooO0OO.o0000 r12 = r13.file
            int r12 = r12.read()
            if (r12 < r9) goto L_0x0219
            if (r12 <= r11) goto L_0x0211
            goto L_0x0219
        L_0x0211:
            int r10 = r10 << 3
            int r10 = r10 + r12
            int r10 = r10 - r9
            r10 = r10 & 255(0xff, float:3.57E-43)
        L_0x0217:
            r11 = r3
            goto L_0x023c
        L_0x0219:
            r13.HISPj7KHQ7(r12)
            goto L_0x0217
        L_0x021d:
            r13.HISPj7KHQ7(r12)
            goto L_0x0217
        L_0x0221:
            r10 = 9
            goto L_0x0217
        L_0x0224:
            r11 = r3
            r10 = r5
            goto L_0x023c
        L_0x0227:
            r11 = r3
            r10 = r6
            goto L_0x023c
        L_0x022a:
            r10 = 12
            goto L_0x0217
        L_0x022d:
            r10 = 8
            goto L_0x0217
        L_0x0230:
            oOOO0O0O.o0ooO0OO.o0000 r10 = r13.file
            int r10 = r10.read()
            if (r10 == r6) goto L_0x023b
            r13.HISPj7KHQ7(r10)
        L_0x023b:
            r11 = r2
        L_0x023c:
            if (r11 == 0) goto L_0x0240
            goto L_0x01ae
        L_0x0240:
            if (r10 >= 0) goto L_0x0254
            goto L_0x0256
        L_0x0243:
            if (r10 != r5) goto L_0x0254
            oOOO0O0O.o0ooO0OO.o0000 r10 = r13.file
            int r10 = r10.read()
            if (r10 >= 0) goto L_0x024e
            goto L_0x0256
        L_0x024e:
            if (r10 == r6) goto L_0x0254
            r13.HISPj7KHQ7(r10)
            r10 = r6
        L_0x0254:
            if (r0 != r1) goto L_0x0263
        L_0x0256:
            if (r10 == r1) goto L_0x0259
            goto L_0x027b
        L_0x0259:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r4, r0)
            r13.OooO0oo(r0)
            throw r7
        L_0x0263:
            java.lang.StringBuilder r11 = r13.outBuf
            char r10 = (char) r10
            r11.append(r10)
            goto L_0x01ae
        L_0x026b:
            com.itextpdf.text.pdf.PRTokeniser$TokenType r0 = com.itextpdf.text.pdf.PRTokeniser$TokenType.COMMENT
            r13.HISPj7KHQ7 = r0
        L_0x026f:
            oOOO0O0O.o0ooO0OO.o0000 r0 = r13.file
            int r0 = r0.read()
            if (r0 == r1) goto L_0x027b
            if (r0 == r5) goto L_0x027b
            if (r0 != r6) goto L_0x026f
        L_0x027b:
            java.lang.StringBuilder r0 = r13.outBuf
            if (r0 == 0) goto L_0x0285
            java.lang.String r0 = r0.toString()
            r13.Wja3o2vx62 = r0
        L_0x0285:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6735Oooo0oo.OooO0O0():boolean");
    }

    public final void OooO0OO() {
        String str = null;
        int i = 0;
        long j = 0;
        String str2 = null;
        while (OooO0O0()) {
            PRTokeniser$TokenType pRTokeniser$TokenType = this.HISPj7KHQ7;
            if (pRTokeniser$TokenType != PRTokeniser$TokenType.COMMENT) {
                if (i != 0) {
                    if (i == 1) {
                        PRTokeniser$TokenType pRTokeniser$TokenType2 = PRTokeniser$TokenType.NUMBER;
                        if (pRTokeniser$TokenType != pRTokeniser$TokenType2) {
                            this.file.OooO00o(j);
                            this.HISPj7KHQ7 = pRTokeniser$TokenType2;
                            this.Wja3o2vx62 = str;
                            return;
                        }
                        str2 = this.Wja3o2vx62;
                    } else if (pRTokeniser$TokenType != PRTokeniser$TokenType.OTHER || !this.Wja3o2vx62.equals("R")) {
                        this.file.OooO00o(j);
                        this.HISPj7KHQ7 = PRTokeniser$TokenType.NUMBER;
                        this.Wja3o2vx62 = str;
                        return;
                    } else {
                        this.HISPj7KHQ7 = PRTokeniser$TokenType.REF;
                        try {
                            this.eyd3OXAZgV = Integer.parseInt(str);
                            this.DxDJysLV5r = Integer.parseInt(str2);
                            return;
                        } catch (NumberFormatException unused) {
                            this.eyd3OXAZgV = -1;
                            this.DxDJysLV5r = 0;
                            return;
                        }
                    }
                } else if (pRTokeniser$TokenType == PRTokeniser$TokenType.NUMBER) {
                    j = this.file.HISPj7KHQ7();
                    str = this.Wja3o2vx62;
                } else {
                    return;
                }
                i++;
            }
        }
        if (i == 1) {
            this.HISPj7KHQ7 = PRTokeniser$TokenType.NUMBER;
        }
    }

    public final int OooO0Oo() {
        return this.file.read();
    }

    public final String OooO0o(int i) {
        int read;
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i2 = i - 1;
            if (i > 0 && (read = this.file.read()) != -1) {
                sb.append((char) read);
                i = i2;
            }
        }
        return sb.toString();
    }

    public final boolean OooO0o0(boolean z, byte[] bArr) {
        int i;
        int length = bArr.length;
        if (length > 0) {
            do {
                i = this.file.read();
            } while (OyIbF7L6XB(i, z));
        } else {
            i = -1;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2 && i2 < length) {
            if (!(i == -1 || i == 10)) {
                if (i != 13) {
                    bArr[i2] = (byte) i;
                    i2++;
                    if (z2 || length <= i2) {
                        break;
                    }
                    i = this.file.read();
                } else {
                    long HISPj7KHQ72 = this.file.HISPj7KHQ7();
                    if (this.file.read() != 10) {
                        OooO0oO(HISPj7KHQ72);
                    }
                }
            }
            z2 = true;
            i = this.file.read();
        }
        if (i2 >= length) {
            boolean z3 = false;
            while (!z3) {
                i = this.file.read();
                if (!(i == -1 || i == 10)) {
                    if (i == 13) {
                        long HISPj7KHQ73 = this.file.HISPj7KHQ7();
                        if (this.file.read() != 10) {
                            OooO0oO(HISPj7KHQ73);
                        }
                    }
                }
                z3 = true;
            }
        }
        if (i == -1 && i2 == 0) {
            return false;
        }
        if (i2 + 2 <= length) {
            bArr[i2] = 32;
            bArr[i2 + 1] = 88;
        }
        return true;
    }

    public final void OooO0oO(long j) {
        this.file.OooO00o(j);
    }

    public final void OooO0oo(String str) {
        throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("1.at.file.pointer.2", str, String.valueOf(this.file.HISPj7KHQ7())));
    }

    public final long SJowARcXwM() {
        long j = (long) 1024;
        long Wja3o2vx622 = this.file.Wja3o2vx62() - j;
        if (Wja3o2vx622 < 1) {
            Wja3o2vx622 = 1;
        }
        while (Wja3o2vx622 > 0) {
            this.file.OooO00o(Wja3o2vx622);
            int lastIndexOf = OooO0o(1024).lastIndexOf("startxref");
            if (lastIndexOf >= 0) {
                return Wja3o2vx622 + ((long) lastIndexOf);
            }
            Wja3o2vx622 = (Wja3o2vx622 - j) + 9;
        }
        throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("pdf.startxref.not.found", new Object[0]));
    }

    public final char Wja3o2vx62() {
        this.file.OooO00o(0);
        String OooO0o = OooO0o(1024);
        if (OooO0o.indexOf("%PDF-") == 0) {
            return OooO0o.charAt(7);
        }
        throw new InvalidPdfException(C6665HISPj7KHQ7.Wja3o2vx62("pdf.header.not.found", new Object[0]));
    }

    public final o0000 cWbN6pumKk() {
        return new o0000(this.file);
    }

    public final void eyd3OXAZgV() {
        this.file.close();
    }
}
