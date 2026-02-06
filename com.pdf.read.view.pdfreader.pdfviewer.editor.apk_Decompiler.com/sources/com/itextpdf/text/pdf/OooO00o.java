package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.fonts.otf.Language;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0oo0ooo.C6651OooOOO0;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.C6719OooOoO0;
import oOOO0O0O.o0ooO0OO.C6724OooOooo;
import oOOO0O0O.o0ooO0OO.o0000OO0;
import oOOO0O0O.o0ooOoo.C6804Wja3o2vx62;

public final class OooO00o extends OyIbF7L6XB implements Comparator {
    private static final List<Language> SUPPORTED_LANGUAGES_FOR_OTF = Arrays.asList(new Language[]{Language.BENGALI});
    private static final byte[] rotbits = {Byte.MIN_VALUE, 64, 32, 16, 8, 4, 2, 1};
    private Map<String, C6719OooOoO0> glyphSubstitutionMap;
    private Language supportedLanguage;

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Object, oOOO0O0O.o0ooO0OO.o000OO] */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.o0ooO0OO.o0000O] */
    public OooO00o(String str, String str2, boolean z, byte[] bArr) {
        this.o0000ooO = false;
        this.o000O0o = false;
        this.o000O00O = "";
        this.o000O0 = new Object();
        this.o000O0Oo = new Object();
        o0000OO0 o0000oo0 = new o0000OO0();
        this.o000OO0O = o0000oo0;
        this.o000OO00 = new C6724OooOooo();
        this.o000OOo0 = false;
        String R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS(str);
        int indexOf = R7N8DF4OVS.toLowerCase().indexOf(".ttc,");
        String substring = indexOf < 0 ? R7N8DF4OVS : R7N8DF4OVS.substring(0, indexOf + 4);
        if (R7N8DF4OVS.length() < str.length()) {
            this.o000O00O = str.substring(R7N8DF4OVS.length());
        }
        this.o0000Oo = str2;
        this.o0000OoO = z;
        this.o000OoO = substring;
        this.o000O00 = "";
        if (substring.length() < R7N8DF4OVS.length()) {
            this.o000O00 = R7N8DF4OVS.substring(substring.length() + 1);
        }
        this.o0000OO0 = 3;
        if ((this.o000OoO.toLowerCase().endsWith(".ttf") || this.o000OoO.toLowerCase().endsWith(".otf") || this.o000OoO.toLowerCase().endsWith(".ttc")) && ((str2.equals("Identity-H") || str2.equals("Identity-V")) && z)) {
            super.OooOOoo(bArr);
            if (o0000oo0.eyd3OXAZgV != 2) {
                if ((this.o000O0oo == null && !this.o0000o0) || (this.o000O0oO == null && this.o0000o0)) {
                    this.o0000o0O = true;
                }
                if (this.o0000o0) {
                    this.o0000o0 = false;
                    String str3 = this.o0000Oo;
                    this.o0000Oo = "";
                    eyd3OXAZgV();
                    this.o0000Oo = str3;
                    this.o0000o0 = true;
                }
                this.o0000oOO = str2.endsWith("V");
                return;
            }
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("1.cannot.be.embedded.due.to.licensing.restrictions", this.o000OoO + this.o000O00O));
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("1.2.is.not.a.ttf.font.file", this.o000OoO, this.o000O00O));
    }

    public static String Oooo000(int i) {
        if (i < 65536) {
            return "<" + Oooo00O(i) + ">";
        }
        int i2 = i - 65536;
        return "[<" + Oooo00O((i2 / 1024) + 55296) + Oooo00O((i2 % 1024) + 56320) + ">]";
    }

    public static String Oooo00O(int i) {
        String OyIbF7L6XB = C0810OooO0o.OyIbF7L6XB(i, new StringBuilder("0000"));
        return OyIbF7L6XB.substring(OyIbF7L6XB.length() - 4);
    }

    public final byte[] HISPj7KHQ7(int i) {
        return null;
    }

    public final int OooO0Oo(int i) {
        if (this.o0000oOO) {
            return 1000;
        }
        if (!this.o0000o0) {
            return OooO0O0(i, this.o0000Oo);
        }
        int i2 = 65280 & i;
        if (i2 == 0 || i2 == 61440) {
            return OooO0O0(i & 255, (String) null);
        }
        return 0;
    }

    public final int OooO0o0(String str) {
        int i;
        int OooO0O0;
        if (this.o0000oOO) {
            return str.length() * 1000;
        }
        int i2 = 0;
        if (this.o0000o0) {
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            i = 0;
            while (i2 < length) {
                char c = charArray[i2];
                char c2 = 65280 & c;
                if (c2 == 0 || c2 == 61440) {
                    i = OooO0O0(c & 255, (String) null) + i;
                }
                i2++;
            }
        } else {
            int length2 = str.length();
            i = 0;
            while (i2 < length2) {
                if (C6651OooOOO0.DxDJysLV5r(i2, str)) {
                    OooO0O0 = OooO0O0(C6651OooOOO0.HISPj7KHQ7(i2, str), this.o0000Oo) + i;
                    i2++;
                } else {
                    OooO0O0 = OooO0O0(str.charAt(i2), this.o0000Oo) + i;
                }
                i = OooO0O0;
                i2++;
            }
        }
        return i;
    }

    /* JADX WARNING: type inference failed for: r9v34, types: [oOOO0O0O.o0ooO0OO.OooOO0O, oOOO0O0O.o0ooO0OO.OooOO0] */
    /* JADX WARNING: type inference failed for: r3v31, types: [java.lang.Object[]] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oo(com.itextpdf.text.pdf.SJowARcXwM r20, com.itextpdf.text.pdf.PdfIndirectReference r21, java.lang.Object[] r22) {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            oOOO0O0O.o0OO.SJowARcXwM r2 = r0.o000Oo
            if (r2 != 0) goto L_0x0011
            oOOO0O0O.o0OO.SJowARcXwM r2 = new oOOO0O0O.o0OO.SJowARcXwM
            r2.<init>()
            r2.o0000OO = r0
            r0.o000Oo = r2
        L_0x0011:
            oOOO0O0O.o0OO.SJowARcXwM r0 = r0.o000Oo
            r0.getClass()
            r2 = 0
            r3 = r22[r2]
            java.util.HashMap r3 = (java.util.HashMap) r3
            boolean r4 = r1.o0000o0o
            r1.OooO(r3, r4)
            java.util.Collection r4 = r3.values()
            int[][] r5 = new int[r2][]
            java.lang.Object[] r4 = r4.toArray(r5)
            int[][] r4 = (int[][]) r4
            java.util.Arrays.sort(r4, r1)
            boolean r5 = r1.o000O0o
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L_0x0200
            byte[] r5 = r19.OooOo0O()
            boolean r9 = r1.o0000o0o
            if (r9 != 0) goto L_0x003f
            goto L_0x01eb
        L_0x003f:
            oOOO0O0O.o0ooO0OO.OooOO0O r9 = new oOOO0O0O.o0ooO0OO.OooOO0O
            oOOO0O0O.o0ooO0OO.o0000 r10 = new oOOO0O0O.o0ooO0OO.o0000
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r11 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7
            r11.<init>(r5)
            r10.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r11)
            r9.<init>(r10)
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>()
            r9.OooO0oO = r10
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            r9.OooOO0 = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r9.OooOO0O = r10
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            r9.OooOO0o = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r9.OooOOO0 = r10
            r9.OooOOo = r2
            r9.OooOo00 = r2
            r9.OooO0o0 = r3
            java.util.ArrayList r10 = new java.util.ArrayList
            java.util.Set r11 = r3.keySet()
            r10.<init>(r11)
            r9.OooO0o = r10
            r10 = r2
        L_0x0083:
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r11 = r9.OooO0O0
            int r12 = r11.length
            if (r10 >= r12) goto L_0x01bc
            r11 = r11[r10]
            int r11 = r11.R7N8DF4OVS
            r9.R7N8DF4OVS(r11)
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r11 = r9.OooO0O0
            r11 = r11[r10]
            char r12 = r9.HISPj7KHQ7()
            r11.OooO0OO = r12
            int r11 = r9.BsUTWEAMAI
            r9.R7N8DF4OVS(r11)
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r11 = r9.OooO0O0
            r11 = r11[r10]
            char r12 = r9.HISPj7KHQ7()
            int r12 = r12 + 391
            r11.OooO0Oo = r12
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r11 = r9.OooO0O0
            r11 = r11[r10]
            int r12 = r11.R7N8DF4OVS
            int[] r12 = r9.DxDJysLV5r(r12)
            r11.OooO0o = r12
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r11 = r9.OooO0O0
            r12 = r11[r10]
            int r13 = r12.OyIbF7L6XB
            if (r13 < 0) goto L_0x0144
            int r12 = r12.OooO0OO
            int[] r14 = new int[r12]
            r9.R7N8DF4OVS(r13)
            r13 = r11[r10]
            char r15 = r9.Wja3o2vx62()
            r13.OooO = r15
            r13 = r11[r10]
            int r13 = r13.OooO
            if (r13 == 0) goto L_0x0106
            r12 = 3
            if (r13 == r12) goto L_0x00d7
            goto L_0x0119
        L_0x00d7:
            char r12 = r9.HISPj7KHQ7()
            char r13 = r9.HISPj7KHQ7()
            r15 = r2
            r16 = r15
        L_0x00e2:
            if (r15 >= r12) goto L_0x00fd
            char r17 = r9.Wja3o2vx62()
            char r18 = r9.HISPj7KHQ7()
            int r13 = r18 - r13
            r8 = r2
        L_0x00ef:
            if (r8 >= r13) goto L_0x00f8
            r14[r16] = r17
            int r16 = r16 + 1
            int r8 = r8 + 1
            goto L_0x00ef
        L_0x00f8:
            int r15 = r15 + 1
            r13 = r18
            goto L_0x00e2
        L_0x00fd:
            r8 = r11[r10]
            int r12 = r12 * 3
            int r12 = r12 + 5
            r8.OooO0oo = r12
            goto L_0x0119
        L_0x0106:
            r8 = r2
        L_0x0107:
            if (r8 >= r12) goto L_0x0112
            char r13 = r9.Wja3o2vx62()
            r14[r8] = r13
            int r8 = r8 + 1
            goto L_0x0107
        L_0x0112:
            r8 = r11[r10]
            int r12 = r8.OooO0OO
            int r12 = r12 + r7
            r8.OooO0oo = r12
        L_0x0119:
            r8 = r11[r10]
            r8.OooO0oO = r14
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r8 = r9.OooO0O0
            r8 = r8[r10]
            int[] r8 = r8.OooO0oO
            r11 = r2
        L_0x0124:
            java.util.ArrayList r12 = r9.OooO0o
            int r13 = r12.size()
            if (r11 >= r13) goto L_0x0144
            java.lang.Object r12 = r12.get(r11)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r12 = r8[r12]
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.util.HashSet r13 = r9.OooO0oO
            r13.add(r12)
            int r11 = r11 + 1
            goto L_0x0124
        L_0x0144:
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r8 = r9.OooO0O0
            r11 = r8[r10]
            boolean r12 = r11.Wja3o2vx62
            if (r12 == 0) goto L_0x0174
            int r11 = r11.SJowARcXwM
            r9.R7N8DF4OVS(r11)
            r11 = r8[r10]
            char r12 = r9.HISPj7KHQ7()
            r11.OooOO0O = r12
            r11 = r8[r10]
            char r12 = r9.Wja3o2vx62()
            r11.OooOO0o = r12
            r8 = r8[r10]
            int r11 = r8.OooOO0o
            r12 = 4
            if (r11 >= r12) goto L_0x016c
            int r11 = r11 + 1
            r8.OooOO0o = r11
        L_0x016c:
            int r11 = r8.SJowARcXwM
            int[] r11 = r9.DxDJysLV5r(r11)
            r8.OooOOO0 = r11
        L_0x0174:
            oOOO0O0O.o0ooO0OO.OyIbF7L6XB[] r8 = r9.OooO0O0
            r8 = r8[r10]
            int r11 = r8.cWbN6pumKk
            int r12 = r8.OooO0OO
            r9.R7N8DF4OVS(r11)
            char r11 = r9.Wja3o2vx62()
            if (r11 == 0) goto L_0x01b2
            if (r11 == r7) goto L_0x019f
            if (r11 == r6) goto L_0x018b
            r13 = r2
            goto L_0x01b6
        L_0x018b:
            r13 = r2
            r11 = r7
        L_0x018d:
            if (r11 >= r12) goto L_0x019b
            int r13 = r13 + 1
            r9.HISPj7KHQ7()
            char r14 = r9.HISPj7KHQ7()
            int r14 = r14 + r7
            int r11 = r11 + r14
            goto L_0x018d
        L_0x019b:
            int r13 = r13 * 4
        L_0x019d:
            int r13 = r13 + r7
            goto L_0x01b6
        L_0x019f:
            r13 = r2
            r11 = r7
        L_0x01a1:
            if (r11 >= r12) goto L_0x01af
            int r13 = r13 + 1
            r9.HISPj7KHQ7()
            char r14 = r9.Wja3o2vx62()
            int r14 = r14 + r7
            int r11 = r11 + r14
            goto L_0x01a1
        L_0x01af:
            int r13 = r13 * 3
            goto L_0x019d
        L_0x01b2:
            int r12 = r12 * 2
            int r13 = r12 + 1
        L_0x01b6:
            r8.OooO0o0 = r13
            int r10 = r10 + 1
            goto L_0x0083
        L_0x01bc:
            int r8 = r11.length     // Catch:{ Exception -> 0x01d3 }
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch:{ Exception -> 0x01d3 }
            r10 = r2
        L_0x01c0:
            int r12 = r11.length     // Catch:{ Exception -> 0x01d3 }
            if (r10 >= r12) goto L_0x01cc
            r12 = r11[r10]     // Catch:{ Exception -> 0x01d3 }
            java.lang.String r12 = r12.HISPj7KHQ7     // Catch:{ Exception -> 0x01d3 }
            r8[r10] = r12     // Catch:{ Exception -> 0x01d3 }
            int r10 = r10 + 1
            goto L_0x01c0
        L_0x01cc:
            r8 = r8[r2]     // Catch:{ Exception -> 0x01d3 }
            byte[] r5 = r9.OooOO0O(r8)     // Catch:{ Exception -> 0x01d3 }
            goto L_0x01eb
        L_0x01d3:
            oOOO0O0O.o0ooO0O.C6686BsUTWEAMAI.HISPj7KHQ7()
            r1.o0000o0o = r2
            r1.OooO(r3, r2)
            java.util.Collection r3 = r3.values()
            int[][] r4 = new int[r2][]
            java.lang.Object[] r3 = r3.toArray(r4)
            r4 = r3
            int[][] r4 = (int[][]) r4
            java.util.Arrays.sort(r4, r1)
        L_0x01eb:
            com.itextpdf.text.pdf.BaseFont$StreamFont r3 = new com.itextpdf.text.pdf.BaseFont$StreamFont
            java.lang.String r8 = "CIDFontType0C"
            r9 = -1
            r3.<init>((byte[]) r5, (java.lang.String) r8, (int) r9)
            java.lang.Object r5 = r0.o0000OO
            com.itextpdf.text.pdf.SJowARcXwM r5 = (com.itextpdf.text.pdf.SJowARcXwM) r5
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = r5.OooO(r3)
            com.itextpdf.text.pdf.PdfIndirectReference r3 = r3.HISPj7KHQ7()
            goto L_0x0248
        L_0x0200:
            boolean r5 = r1.o0000o0o
            if (r5 != 0) goto L_0x020e
            int r5 = r1.o000Oo0
            if (r5 == 0) goto L_0x0209
            goto L_0x020e
        L_0x0209:
            byte[] r3 = r19.OooOOOO()
            goto L_0x0231
        L_0x020e:
            oOOO0O0O.o0ooO0OO.o0000 r5 = r1.o000O000
            monitor-enter(r5)
            oOOO0O0O.o0ooO0OO.o0000OO r14 = new oOOO0O0O.o0ooO0OO.o0000OO     // Catch:{ all -> 0x0441 }
            java.lang.String r9 = r1.o000OoO     // Catch:{ all -> 0x0441 }
            oOOO0O0O.o0ooO0OO.o0000 r10 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x0441 }
            oOOO0O0O.o0ooO0OO.o0000 r8 = r1.o000O000     // Catch:{ all -> 0x0441 }
            r10.<init>((oOOO0O0O.o0ooO0OO.o0000) r8)     // Catch:{ all -> 0x0441 }
            java.util.HashSet r11 = new java.util.HashSet     // Catch:{ all -> 0x0441 }
            java.util.Set r3 = r3.keySet()     // Catch:{ all -> 0x0441 }
            r11.<init>(r3)     // Catch:{ all -> 0x0441 }
            int r12 = r1.o000Oo0     // Catch:{ all -> 0x0441 }
            r13 = 0
            r8 = r14
            r8.<init>(r9, r10, r11, r12, r13)     // Catch:{ all -> 0x0441 }
            byte[] r3 = r14.cWbN6pumKk()     // Catch:{ all -> 0x0441 }
            monitor-exit(r5)     // Catch:{ all -> 0x0441 }
        L_0x0231:
            int r5 = r3.length
            int[] r5 = new int[]{r5}
            com.itextpdf.text.pdf.BaseFont$StreamFont r8 = new com.itextpdf.text.pdf.BaseFont$StreamFont
            r9 = -1
            r8.<init>((byte[]) r3, (int[]) r5, (int) r9)
            java.lang.Object r3 = r0.o0000OO
            com.itextpdf.text.pdf.SJowARcXwM r3 = (com.itextpdf.text.pdf.SJowARcXwM) r3
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = r3.OooO(r8)
            com.itextpdf.text.pdf.PdfIndirectReference r3 = r3.HISPj7KHQ7()
        L_0x0248:
            java.lang.String r5 = ""
            boolean r8 = r1.o0000o0o
            if (r8 == 0) goto L_0x0252
            java.lang.String r5 = com.itextpdf.text.pdf.HISPj7KHQ7.BsUTWEAMAI()
        L_0x0252:
            com.itextpdf.text.pdf.PdfDictionary r3 = r1.OooOOO(r3, r5)
            java.lang.Object r8 = r0.o0000OO
            com.itextpdf.text.pdf.SJowARcXwM r8 = (com.itextpdf.text.pdf.SJowARcXwM) r8
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = r8.OooO(r3)
            com.itextpdf.text.pdf.PdfIndirectReference r3 = r3.HISPj7KHQ7()
            com.itextpdf.text.pdf.PdfDictionary r8 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.FONT
            r8.<init>((com.itextpdf.text.pdf.PdfName) r9)
            boolean r9 = r1.o000O0o
            if (r9 == 0) goto L_0x0296
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.CIDFONTTYPE0
            r8.put(r9, r10)
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r10 = new com.itextpdf.text.pdf.PdfName
            java.lang.StringBuilder r11 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r5)
            java.lang.String r12 = r1.o0OoO0o
            r11.append(r12)
            java.lang.String r12 = "-"
            r11.append(r12)
            java.lang.String r12 = r1.o0000Oo
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>((java.lang.String) r11)
            r8.put(r9, r10)
            goto L_0x02b4
        L_0x0296:
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.CIDFONTTYPE2
            r8.put(r9, r10)
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r10 = new com.itextpdf.text.pdf.PdfName
            java.lang.StringBuilder r11 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r5)
            java.lang.String r12 = r1.o0OoO0o
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>((java.lang.String) r11)
            r8.put(r9, r10)
        L_0x02b4:
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.FONTDESCRIPTOR
            r8.put(r9, r3)
            boolean r3 = r1.o000O0o
            if (r3 != 0) goto L_0x02c4
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.CIDTOGIDMAP
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.IDENTITY
            r8.put(r3, r9)
        L_0x02c4:
            com.itextpdf.text.pdf.PdfDictionary r3 = new com.itextpdf.text.pdf.PdfDictionary
            r3.<init>()
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.REGISTRY
            com.itextpdf.text.pdf.PdfString r10 = new com.itextpdf.text.pdf.PdfString
            java.lang.String r11 = "Adobe"
            r10.<init>((java.lang.String) r11)
            r3.put(r9, r10)
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.ORDERING
            com.itextpdf.text.pdf.PdfString r10 = new com.itextpdf.text.pdf.PdfString
            java.lang.String r11 = "Identity"
            r10.<init>((java.lang.String) r11)
            r3.put(r9, r10)
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.SUPPLEMENT
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooO0o0(r2, r3, r9)
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.CIDSYSTEMINFO
            r8.put(r9, r3)
            boolean r3 = r1.o0000oOO
            if (r3 != 0) goto L_0x0353
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.DW
            com.itextpdf.text.pdf.PdfNumber r9 = new com.itextpdf.text.pdf.PdfNumber
            r10 = 1000(0x3e8, float:1.401E-42)
            r9.<init>((int) r10)
            r8.put(r3, r9)
            java.lang.StringBuffer r3 = new java.lang.StringBuffer
            java.lang.String r9 = "["
            r3.<init>(r9)
            r9 = -10
            r11 = r2
            r12 = r7
        L_0x0306:
            int r13 = r4.length
            if (r11 >= r13) goto L_0x033a
            r13 = r4[r11]
            r14 = r13[r7]
            if (r14 != r10) goto L_0x0310
            goto L_0x0337
        L_0x0310:
            r14 = r13[r2]
            int r9 = r9 + 1
            if (r14 != r9) goto L_0x0321
            r9 = 32
            r3.append(r9)
            r9 = r13[r7]
            r3.append(r9)
            goto L_0x0336
        L_0x0321:
            if (r12 != 0) goto L_0x0328
            r9 = 93
            r3.append(r9)
        L_0x0328:
            r3.append(r14)
            r9 = 91
            r3.append(r9)
            r9 = r13[r7]
            r3.append(r9)
            r12 = r2
        L_0x0336:
            r9 = r14
        L_0x0337:
            int r11 = r11 + 1
            goto L_0x0306
        L_0x033a:
            int r9 = r3.length()
            if (r9 <= r7) goto L_0x0353
            java.lang.String r7 = "]]"
            r3.append(r7)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.W
            com.itextpdf.text.pdf.PdfLiteral r9 = new com.itextpdf.text.pdf.PdfLiteral
            java.lang.String r3 = r3.toString()
            r9.<init>((java.lang.String) r3)
            r8.put(r7, r9)
        L_0x0353:
            java.lang.Object r3 = r0.o0000OO
            com.itextpdf.text.pdf.SJowARcXwM r3 = (com.itextpdf.text.pdf.SJowARcXwM) r3
            oOOO0O0O.o0ooO0OO.o0OoOo0 r3 = r3.OooO(r8)
            com.itextpdf.text.pdf.PdfIndirectReference r3 = r3.HISPj7KHQ7()
            int r7 = r4.length
            r8 = 0
            if (r7 != 0) goto L_0x0365
            r4 = r8
            goto L_0x03c1
        L_0x0365:
            java.lang.StringBuffer r7 = new java.lang.StringBuffer
            java.lang.String r9 = "/CIDInit /ProcSet findresource begin\n12 dict begin\nbegincmap\n/CIDSystemInfo\n<< /Registry (TTX+0)\n/Ordering (T42UV)\n/Supplement 0\n>> def\n/CMapName /TTX+0 def\n/CMapType 2 def\n1 begincodespacerange\n<0000><FFFF>\nendcodespacerange\n"
            r7.<init>(r9)
            r9 = r2
            r10 = r9
        L_0x036e:
            int r11 = r4.length
            if (r9 >= r11) goto L_0x03ab
            if (r10 != 0) goto L_0x038a
            if (r9 == 0) goto L_0x037a
            java.lang.String r10 = "endbfrange\n"
            r7.append(r10)
        L_0x037a:
            int r10 = r4.length
            int r10 = r10 - r9
            r11 = 100
            int r10 = java.lang.Math.min(r11, r10)
            r7.append(r10)
            java.lang.String r11 = " beginbfrange\n"
            r7.append(r11)
        L_0x038a:
            r11 = -1
            int r10 = r10 + r11
            r11 = r4[r9]
            r12 = r11[r2]
            java.lang.String r12 = Oooo000(r12)
            r7.append(r12)
            r7.append(r12)
            r11 = r11[r6]
            java.lang.String r11 = Oooo000(r11)
            r7.append(r11)
            r11 = 10
            r7.append(r11)
            int r9 = r9 + 1
            goto L_0x036e
        L_0x03ab:
            java.lang.String r2 = "endbfrange\nendcmap\nCMapName currentdict /CMap defineresource pop\nend end\n"
            r7.append(r2)
            java.lang.String r2 = r7.toString()
            com.itextpdf.text.pdf.PdfStream r4 = new com.itextpdf.text.pdf.PdfStream
            byte[] r2 = oOOO0O0O.o0ooO0OO.C6752Oooooo0.eyd3OXAZgV(r2, r8)
            r4.<init>(r2)
            r2 = -1
            r4.flateCompress(r2)
        L_0x03c1:
            if (r4 == 0) goto L_0x03cf
            java.lang.Object r2 = r0.o0000OO
            com.itextpdf.text.pdf.SJowARcXwM r2 = (com.itextpdf.text.pdf.SJowARcXwM) r2
            oOOO0O0O.o0ooO0OO.o0OoOo0 r2 = r2.OooO(r4)
            com.itextpdf.text.pdf.PdfIndirectReference r8 = r2.HISPj7KHQ7()
        L_0x03cf:
            com.itextpdf.text.pdf.PdfDictionary r2 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.FONT
            r2.<init>((com.itextpdf.text.pdf.PdfName) r4)
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.TYPE0
            r2.put(r4, r6)
            boolean r4 = r1.o000O0o
            if (r4 == 0) goto L_0x0403
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r6 = new com.itextpdf.text.pdf.PdfName
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r5)
            java.lang.String r7 = r1.o0OoO0o
            r5.append(r7)
            java.lang.String r7 = "-"
            r5.append(r7)
            java.lang.String r7 = r1.o0000Oo
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r6.<init>((java.lang.String) r5)
            r2.put(r4, r6)
            goto L_0x041a
        L_0x0403:
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r6 = new com.itextpdf.text.pdf.PdfName
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r5)
            java.lang.String r7 = r1.o0OoO0o
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r6.<init>((java.lang.String) r5)
            r2.put(r4, r6)
        L_0x041a:
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.ENCODING
            com.itextpdf.text.pdf.PdfName r5 = new com.itextpdf.text.pdf.PdfName
            java.lang.String r6 = r1.o0000Oo
            r5.<init>((java.lang.String) r6)
            r2.put(r4, r5)
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.DESCENDANTFONTS
            com.itextpdf.text.pdf.PdfArray r5 = new com.itextpdf.text.pdf.PdfArray
            r5.<init>((com.itextpdf.text.pdf.PdfObject) r3)
            r2.put(r4, r5)
            if (r8 == 0) goto L_0x0437
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.TOUNICODE
            r2.put(r3, r8)
        L_0x0437:
            java.lang.Object r0 = r0.o0000OO
            com.itextpdf.text.pdf.SJowARcXwM r0 = (com.itextpdf.text.pdf.SJowARcXwM) r0
            r3 = r21
            r0.OooOO0(r2, r3)
            return
        L_0x0441:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x0441 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.OooO00o.OooO0oo(com.itextpdf.text.pdf.SJowARcXwM, com.itextpdf.text.pdf.PdfIndirectReference, java.lang.Object[]):void");
    }

    public final int[] OooOOo0(int i) {
        Character eyd3OXAZgV;
        HashMap hashMap = this.o000O;
        if (hashMap != null) {
            return (int[]) hashMap.get(Integer.valueOf(i));
        }
        boolean z = this.o0000o0;
        HashMap hashMap2 = z ? this.o000O0oO : this.o000O0oo;
        if (hashMap2 == null) {
            return null;
        }
        if (z) {
            int i2 = i & -256;
            if (i2 == 0 || i2 == 61440) {
                return (int[]) hashMap2.get(Integer.valueOf(i & 255));
            }
            return null;
        }
        int[] iArr = (int[]) hashMap2.get(Integer.valueOf(i));
        return (iArr != null || (eyd3OXAZgV = C6804Wja3o2vx62.eyd3OXAZgV((char) i)) == null) ? iArr : (int[]) hashMap2.get(Integer.valueOf(eyd3OXAZgV.charValue()));
    }

    public final void OooOOoo(byte[] bArr) {
        throw null;
    }

    public final Map OooOooO() {
        return this.glyphSubstitutionMap;
    }

    public final Language OooOooo() {
        return this.supportedLanguage;
    }

    public final byte[] Wja3o2vx62(String str) {
        return null;
    }

    public final int compare(Object obj, Object obj2) {
        int i = ((int[]) obj)[0];
        int i2 = ((int[]) obj2)[0];
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }
}
