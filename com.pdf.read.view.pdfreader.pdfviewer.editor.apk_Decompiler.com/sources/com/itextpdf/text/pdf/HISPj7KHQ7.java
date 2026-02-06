package com.itextpdf.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0ooO0OO.C6718OooOoO;
import oOOO0O0O.o0ooO0OO.C6724OooOooo;
import oOOO0O0O.o0ooO0OO.C6752Oooooo0;
import org.slf4j.Marker;

public abstract class HISPj7KHQ7 {
    public static final ConcurrentHashMap o0000oOo = new ConcurrentHashMap();
    public static final HashMap o0000oo0;
    public final int[] o0000OO = new int[256];
    public int o0000OO0;
    public final String[] o0000OOO = new String[256];
    public final char[] o0000OOo = new char[256];
    public String o0000Oo;
    public final int[][] o0000Oo0 = new int[256][];
    public boolean o0000OoO;
    public boolean o0000o = false;
    public boolean o0000o0 = true;
    public boolean o0000o0O = false;
    public boolean o0000o0o = true;
    public C6724OooOooo o0000oO0;
    public boolean o0000oOO = false;

    static {
        HashMap hashMap = new HashMap();
        o0000oo0 = hashMap;
        hashMap.put("Courier", PdfName.COURIER);
        hashMap.put("Courier-Bold", PdfName.COURIER_BOLD);
        hashMap.put("Courier-BoldOblique", PdfName.COURIER_BOLDOBLIQUE);
        hashMap.put("Courier-Oblique", PdfName.COURIER_OBLIQUE);
        hashMap.put("Helvetica", PdfName.HELVETICA);
        hashMap.put("Helvetica-Bold", PdfName.HELVETICA_BOLD);
        hashMap.put("Helvetica-BoldOblique", PdfName.HELVETICA_BOLDOBLIQUE);
        hashMap.put("Helvetica-Oblique", PdfName.HELVETICA_OBLIQUE);
        hashMap.put("Symbol", PdfName.SYMBOL);
        hashMap.put("Times-Roman", PdfName.TIMES_ROMAN);
        hashMap.put("Times-Bold", PdfName.TIMES_BOLD);
        hashMap.put("Times-BoldItalic", PdfName.TIMES_BOLDITALIC);
        hashMap.put("Times-Italic", PdfName.TIMES_ITALIC);
        hashMap.put("ZapfDingbats", PdfName.ZAPFDINGBATS);
    }

    public static String BsUTWEAMAI() {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < 6; i++) {
            sb.append((char) ((int) ((Math.random() * 26.0d) + 65.0d)));
        }
        return sb + Marker.ANY_NON_NULL_MARKER;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v7, resolved type: com.itextpdf.text.pdf.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: com.itextpdf.text.pdf.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: com.itextpdf.text.pdf.OooO00o} */
    /* JADX WARNING: type inference failed for: r3v6, types: [com.itextpdf.text.pdf.HISPj7KHQ7, com.itextpdf.text.pdf.OyIbF7L6XB] */
    /* JADX WARNING: type inference failed for: r4v11, types: [java.lang.Object, oOOO0O0O.o0ooO0OO.o000OO] */
    /* JADX WARNING: type inference failed for: r4v12, types: [java.lang.Object, oOOO0O0O.o0ooO0OO.o0000O] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.itextpdf.text.pdf.HISPj7KHQ7 DxDJysLV5r(java.lang.String r16, java.lang.String r17, boolean r18, boolean r19, byte[] r20, boolean r21) {
        /*
            r0 = r16
            r1 = r17
            r2 = r20
            java.lang.String r3 = R7N8DF4OVS(r16)
            java.lang.String r4 = "winansi"
            boolean r4 = r1.equals(r4)
            java.lang.String r5 = ""
            java.lang.String r6 = "Cp1252"
            if (r4 != 0) goto L_0x0028
            boolean r4 = r1.equals(r5)
            if (r4 == 0) goto L_0x001d
            goto L_0x0028
        L_0x001d:
            java.lang.String r4 = "macroman"
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x0029
            java.lang.String r1 = "MacRoman"
            goto L_0x0029
        L_0x0028:
            r1 = r6
        L_0x0029:
            java.util.HashMap r4 = o0000oo0
            boolean r4 = r4.containsKey(r0)
            if (r4 == 0) goto L_0x0033
            r8 = 0
            goto L_0x0037
        L_0x0033:
            boolean r8 = com.itextpdf.text.pdf.Wja3o2vx62.OooOO0o(r3, r1)
        L_0x0037:
            java.lang.String r10 = "Identity-V"
            java.lang.String r11 = "Identity-H"
            if (r4 != 0) goto L_0x0052
            if (r8 == 0) goto L_0x0040
            goto L_0x0052
        L_0x0040:
            boolean r12 = r1.equals(r11)
            if (r12 != 0) goto L_0x0050
            boolean r12 = r1.equals(r10)
            if (r12 == 0) goto L_0x004d
            goto L_0x0050
        L_0x004d:
            r12 = r18
            goto L_0x0053
        L_0x0050:
            r12 = 1
            goto L_0x0053
        L_0x0052:
            r12 = 0
        L_0x0053:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r0)
            java.lang.String r14 = "\n"
            r13.append(r14)
            r13.append(r1)
            r13.append(r14)
            r13.append(r12)
            java.lang.String r13 = r13.toString()
            java.util.concurrent.ConcurrentHashMap r14 = o0000oOo
            if (r19 == 0) goto L_0x007b
            java.lang.Object r15 = r14.get(r13)
            com.itextpdf.text.pdf.HISPj7KHQ7 r15 = (com.itextpdf.text.pdf.HISPj7KHQ7) r15
            if (r15 == 0) goto L_0x007b
            goto L_0x0215
        L_0x007b:
            if (r4 != 0) goto L_0x01fa
            java.lang.String r4 = r16.toLowerCase()
            java.lang.String r15 = ".afm"
            boolean r4 = r4.endsWith(r15)
            if (r4 != 0) goto L_0x01fa
            java.lang.String r4 = r16.toLowerCase()
            java.lang.String r15 = ".pfm"
            boolean r4 = r4.endsWith(r15)
            if (r4 == 0) goto L_0x0097
            goto L_0x01fa
        L_0x0097:
            java.lang.String r4 = r3.toLowerCase()
            java.lang.String r15 = ".ttf"
            boolean r4 = r4.endsWith(r15)
            java.lang.String r9 = ".ttc,"
            java.lang.String r7 = ".otf"
            if (r4 != 0) goto L_0x00db
            java.lang.String r4 = r3.toLowerCase()
            boolean r4 = r4.endsWith(r7)
            if (r4 != 0) goto L_0x00db
            java.lang.String r3 = r3.toLowerCase()
            int r3 = r3.indexOf(r9)
            if (r3 <= 0) goto L_0x00bc
            goto L_0x00db
        L_0x00bc:
            if (r8 == 0) goto L_0x00c6
            com.itextpdf.text.pdf.Wja3o2vx62 r2 = new com.itextpdf.text.pdf.Wja3o2vx62
            r2.<init>(r0, r1)
            r15 = r2
            goto L_0x0206
        L_0x00c6:
            if (r21 == 0) goto L_0x00cb
            r15 = 0
            goto L_0x0215
        L_0x00cb:
            com.itextpdf.text.DocumentException r2 = new com.itextpdf.text.DocumentException
            java.lang.String r3 = "font.1.with.2.is.not.recognized"
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r0 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r3, r0)
            r2.<init>((java.lang.String) r0)
            throw r2
        L_0x00db:
            boolean r3 = r1.equals(r11)
            if (r3 != 0) goto L_0x01f4
            boolean r3 = r1.equals(r10)
            if (r3 == 0) goto L_0x00e9
            goto L_0x01f4
        L_0x00e9:
            com.itextpdf.text.pdf.OyIbF7L6XB r3 = new com.itextpdf.text.pdf.OyIbF7L6XB
            r3.<init>()
            r4 = 0
            r3.o0000ooO = r4
            r3.o000O0o = r4
            r3.o000O00O = r5
            oOOO0O0O.o0ooO0OO.o000OO r4 = new oOOO0O0O.o0ooO0OO.o000OO
            r4.<init>()
            r3.o000O0 = r4
            oOOO0O0O.o0ooO0OO.o0000O r4 = new oOOO0O0O.o0ooO0OO.o0000O
            r4.<init>()
            r3.o000O0Oo = r4
            oOOO0O0O.o0ooO0OO.o0000OO0 r4 = new oOOO0O0O.o0ooO0OO.o0000OO0
            r4.<init>()
            r3.o000OO0O = r4
            oOOO0O0O.o0ooO0OO.OooOooo r8 = new oOOO0O0O.o0ooO0OO.OooOooo
            r8.<init>()
            r3.o000OO00 = r8
            r8 = 0
            r3.o000OOo0 = r8
            r3.o0000ooO = r8
            java.lang.String r10 = R7N8DF4OVS(r16)
            java.lang.String r11 = r10.toLowerCase()
            int r9 = r11.indexOf(r9)
            if (r9 >= 0) goto L_0x0126
            r8 = r10
            goto L_0x012c
        L_0x0126:
            int r9 = r9 + 4
            java.lang.String r8 = r10.substring(r8, r9)
        L_0x012c:
            int r9 = r10.length()
            int r11 = r16.length()
            if (r9 >= r11) goto L_0x0140
            int r9 = r10.length()
            java.lang.String r0 = r0.substring(r9)
            r3.o000O00O = r0
        L_0x0140:
            r3.o0000Oo = r1
            r3.o0000OoO = r12
            r3.o000OoO = r8
            r0 = 1
            r3.o0000OO0 = r0
            r3.o000O00 = r5
            int r5 = r8.length()
            int r9 = r10.length()
            if (r5 >= r9) goto L_0x0160
            int r5 = r8.length()
            int r5 = r5 + r0
            java.lang.String r0 = r10.substring(r5)
            r3.o000O00 = r0
        L_0x0160:
            java.lang.String r0 = r3.o000OoO
            java.lang.String r0 = r0.toLowerCase()
            boolean r0 = r0.endsWith(r15)
            if (r0 != 0) goto L_0x01aa
            java.lang.String r0 = r3.o000OoO
            java.lang.String r0 = r0.toLowerCase()
            boolean r0 = r0.endsWith(r7)
            if (r0 != 0) goto L_0x01aa
            java.lang.String r0 = r3.o000OoO
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r5 = ".ttc"
            boolean r0 = r0.endsWith(r5)
            if (r0 == 0) goto L_0x0187
            goto L_0x01aa
        L_0x0187:
            com.itextpdf.text.DocumentException r0 = new com.itextpdf.text.DocumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.o000OoO
            r1.append(r2)
            java.lang.String r2 = r3.o000O00O
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "1.is.not.a.ttf.otf.or.ttc.font.file"
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x01aa:
            r3.OooOOoo(r2)
            boolean r0 = r3.o0000OoO
            if (r0 == 0) goto L_0x01da
            short r0 = r4.eyd3OXAZgV
            r2 = 2
            if (r0 == r2) goto L_0x01b7
            goto L_0x01da
        L_0x01b7:
            com.itextpdf.text.DocumentException r0 = new com.itextpdf.text.DocumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.o000OoO
            r1.append(r2)
            java.lang.String r2 = r3.o000O00O
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "1.cannot.be.embedded.due.to.licensing.restrictions"
            java.lang.String r1 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r1)
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x01da:
            java.lang.String r0 = r3.o0000Oo
            java.lang.String r2 = "#"
            boolean r0 = r0.startsWith(r2)
            if (r0 != 0) goto L_0x01e9
            java.lang.String r0 = " "
            oOOO0O0O.o0ooO0OO.C6752Oooooo0.eyd3OXAZgV(r0, r1)
        L_0x01e9:
            r3.eyd3OXAZgV()
            boolean r0 = r1.equals(r6)
            r3.o0000o = r0
        L_0x01f2:
            r15 = r3
            goto L_0x0206
        L_0x01f4:
            com.itextpdf.text.pdf.OooO00o r3 = new com.itextpdf.text.pdf.OooO00o
            r3.<init>(r0, r1, r12, r2)
            goto L_0x01f2
        L_0x01fa:
            com.itextpdf.text.pdf.OooO0O0 r3 = new com.itextpdf.text.pdf.OooO0O0
            r3.<init>(r0, r1, r12, r2)
            boolean r0 = r1.equals(r6)
            r3.o0000o = r0
            goto L_0x01f2
        L_0x0206:
            if (r19 == 0) goto L_0x0215
            java.lang.Object r0 = r14.get(r13)
            com.itextpdf.text.pdf.HISPj7KHQ7 r0 = (com.itextpdf.text.pdf.HISPj7KHQ7) r0
            if (r0 == 0) goto L_0x0212
            r15 = r0
            goto L_0x0215
        L_0x0212:
            r14.putIfAbsent(r13, r15)
        L_0x0215:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.HISPj7KHQ7.DxDJysLV5r(java.lang.String, java.lang.String, boolean, boolean, byte[], boolean):com.itextpdf.text.pdf.HISPj7KHQ7");
    }

    public static String R7N8DF4OVS(String str) {
        return str.endsWith(",Bold") ? C0810OooO0o.SJowARcXwM(5, 0, str) : str.endsWith(",Italic") ? C0810OooO0o.SJowARcXwM(7, 0, str) : str.endsWith(",BoldItalic") ? C0810OooO0o.SJowARcXwM(11, 0, str) : str;
    }

    public byte[] HISPj7KHQ7(int i) {
        if (this.o0000o0O) {
            return C6752Oooooo0.Wja3o2vx62((String) null, (char) i);
        }
        C6724OooOooo oooOooo = this.o0000oO0;
        if (oooOooo == null) {
            return C6752Oooooo0.Wja3o2vx62(this.o0000Oo, (char) i);
        } else if (!oooOooo.Wja3o2vx62(i)) {
            return new byte[0];
        } else {
            return new byte[]{(byte) this.o0000oO0.eyd3OXAZgV(i)};
        }
    }

    public abstract int[] OooO00o(int i, String str);

    public abstract int OooO0O0(int i, String str);

    public int OooO0OO(int i) {
        return i;
    }

    public int OooO0Oo(int i) {
        if (this.o0000o) {
            return (i < 128 || (i >= 160 && i <= 255)) ? this.o0000OO[i] : this.o0000OO[C6752Oooooo0.eyd3OXAZgV.eyd3OXAZgV(i)];
        }
        byte[] HISPj7KHQ7 = HISPj7KHQ7(i);
        int i2 = 0;
        for (byte b2 : HISPj7KHQ7) {
            i2 += this.o0000OO[b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
        }
        return i2;
    }

    public final float OooO0o(String str, float f) {
        return ((float) OooO0o0(str)) * 0.001f * f;
    }

    public int OooO0o0(String str) {
        int i = 0;
        if (this.o0000o) {
            int length = str.length();
            int i2 = 0;
            while (i < length) {
                char charAt = str.charAt(i);
                i2 += (charAt < 128 || (charAt >= 160 && charAt <= 255)) ? this.o0000OO[charAt] : this.o0000OO[C6752Oooooo0.eyd3OXAZgV.eyd3OXAZgV(charAt)];
                i++;
            }
            return i2;
        }
        byte[] Wja3o2vx62 = Wja3o2vx62(str);
        int i3 = 0;
        while (i < Wja3o2vx62.length) {
            i3 += this.o0000OO[Wja3o2vx62[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
            i++;
        }
        return i3;
    }

    public boolean OooO0oO() {
        return this.o0000oOO;
    }

    public abstract void OooO0oo(SJowARcXwM sJowARcXwM, PdfIndirectReference pdfIndirectReference, Object[] objArr);

    public abstract String OyIbF7L6XB();

    public abstract float SJowARcXwM(float f, int i);

    public byte[] Wja3o2vx62(String str) {
        if (this.o0000o0O) {
            return C6752Oooooo0.eyd3OXAZgV(str, (String) null);
        }
        if (this.o0000oO0 == null) {
            return C6752Oooooo0.eyd3OXAZgV(str, this.o0000Oo);
        }
        byte[] bArr = new byte[str.length()];
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (this.o0000oO0.Wja3o2vx62(charAt)) {
                bArr[i] = (byte) this.o0000oO0.eyd3OXAZgV(charAt);
                i++;
            }
        }
        if (i >= length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i];
        System.arraycopy(bArr, 0, bArr2, 0, i);
        return bArr2;
    }

    public abstract String[][] cWbN6pumKk();

    public final void eyd3OXAZgV() {
        int[] iArr = this.o0000OO;
        boolean startsWith = this.o0000Oo.startsWith("#");
        char[] cArr = this.o0000OOo;
        int[][] iArr2 = this.o0000Oo0;
        String[] strArr = this.o0000OOO;
        int i = 0;
        if (startsWith) {
            this.o0000oO0 = new C6724OooOooo();
            StringTokenizer stringTokenizer = new StringTokenizer(this.o0000Oo.substring(1), " ,\t\n\r\f");
            if (stringTokenizer.nextToken().equals("full")) {
                while (stringTokenizer.hasMoreTokens()) {
                    String nextToken = stringTokenizer.nextToken();
                    String nextToken2 = stringTokenizer.nextToken();
                    char parseInt = (char) Integer.parseInt(stringTokenizer.nextToken(), 16);
                    int charAt = (nextToken.startsWith("'") ? nextToken.charAt(1) : Integer.parseInt(nextToken)) % 256;
                    this.o0000oO0.BsUTWEAMAI(parseInt, charAt);
                    strArr[charAt] = nextToken2;
                    cArr[charAt] = parseInt;
                    iArr[charAt] = OooO0O0(parseInt, nextToken2);
                    iArr2[charAt] = OooO00o(parseInt, nextToken2);
                }
            } else {
                int parseInt2 = stringTokenizer.hasMoreTokens() ? Integer.parseInt(stringTokenizer.nextToken()) : 0;
                while (stringTokenizer.hasMoreTokens() && parseInt2 < 256) {
                    int parseInt3 = Integer.parseInt(stringTokenizer.nextToken(), 16) % 65536;
                    String Wja3o2vx62 = C6718OooOoO.Wja3o2vx62(parseInt3);
                    if (Wja3o2vx62 != null) {
                        this.o0000oO0.BsUTWEAMAI(parseInt3, parseInt2);
                        strArr[parseInt2] = Wja3o2vx62;
                        cArr[parseInt2] = (char) parseInt3;
                        iArr[parseInt2] = OooO0O0(parseInt3, Wja3o2vx62);
                        iArr2[parseInt2] = OooO00o(parseInt3, Wja3o2vx62);
                        parseInt2++;
                    }
                }
            }
            while (i < 256) {
                if (strArr[i] == null) {
                    strArr[i] = ".notdef";
                }
                i++;
            }
        } else if (this.o0000o0) {
            while (i < 256) {
                iArr[i] = OooO0O0(i, (String) null);
                iArr2[i] = OooO00o(i, (String) null);
                i++;
            }
        } else {
            for (int i2 = 0; i2 < 256; i2++) {
                String DxDJysLV5r = C6752Oooooo0.DxDJysLV5r(this.o0000Oo, new byte[]{(byte) i2});
                char charAt2 = DxDJysLV5r.length() > 0 ? DxDJysLV5r.charAt(0) : '?';
                String Wja3o2vx622 = C6718OooOoO.Wja3o2vx62(charAt2);
                if (Wja3o2vx622 == null) {
                    Wja3o2vx622 = ".notdef";
                }
                strArr[i2] = Wja3o2vx622;
                cArr[i2] = charAt2;
                iArr[i2] = OooO0O0(charAt2, Wja3o2vx622);
                iArr2[i2] = OooO00o(charAt2, Wja3o2vx622);
            }
        }
    }
}
