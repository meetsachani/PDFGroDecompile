package com.itextpdf.text.pdf;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0ooo.C6651OooOOO0;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.o0ooO0OO.C6724OooOooo;
import oOOO0O0O.o0ooO0oO.C6789DxDJysLV5r;
import oOOO0O0O.o0ooO0oO.C6791R7N8DF4OVS;
import oOOO0O0O.o0ooO0oO.C6792Wja3o2vx62;
import oOOO0O0O.o0ooO0oO.C6793eyd3OXAZgV;

public final class Wja3o2vx62 extends HISPj7KHQ7 {
    private static final int BRACKET = 1;
    private static final int FIRST = 0;
    private static final int SERIAL = 2;
    private static final int V1Y = 880;
    private static final HashMap<String, HashMap<String, Object>> allFonts = new HashMap<>();
    private static boolean propertiesLoaded = false;
    private static final HashMap<String, Set<String>> registryNames = new HashMap<>();
    private String CMap;
    private C6793eyd3OXAZgV cidByte;
    private boolean cidDirect = false;
    private C6789DxDJysLV5r cidUni;
    private HashMap<String, Object> fontDesc;
    private String fontName;
    private C6724OooOooo hMetrics;
    private String style = "";
    private C6791R7N8DF4OVS uniCid;
    private String uniMap;
    private C6724OooOooo vMetrics;

    static {
        new Properties();
        new Properties();
    }

    public Wja3o2vx62(String str, String str2) {
        OooOOO();
        this.o0000OO0 = 2;
        String R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS(str);
        if (OooOO0o(R7N8DF4OVS, str2)) {
            if (R7N8DF4OVS.length() < str.length()) {
                this.style = str.substring(R7N8DF4OVS.length());
                str = R7N8DF4OVS;
            }
            this.fontName = str;
            this.o0000Oo = "UnicodeBigUnmarked";
            this.o0000oOO = str2.endsWith("V");
            this.CMap = str2;
            if (str2.equals("Identity-H") || str2.equals("Identity-V")) {
                this.cidDirect = true;
            }
            try {
                HashMap<String, Object> hashMap = allFonts.get(this.fontName);
                this.fontDesc = hashMap;
                this.hMetrics = (C6724OooOooo) hashMap.get("W");
                this.vMetrics = (C6724OooOooo) this.fontDesc.get("W2");
                this.uniMap = "";
                HashMap<String, Set<String>> hashMap2 = registryNames;
                Iterator it2 = hashMap2.get(((String) this.fontDesc.get("Registry")) + "_Uni").iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String str3 = (String) it2.next();
                    this.uniMap = str3;
                    if (!str3.endsWith("V") || !this.o0000oOO) {
                        if (!str3.endsWith("V") && !this.o0000oOO) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (this.cidDirect) {
                    this.cidUni = C6792Wja3o2vx62.Wja3o2vx62(this.uniMap);
                    return;
                }
                this.uniCid = C6792Wja3o2vx62.eyd3OXAZgV(this.uniMap);
                this.cidByte = C6792Wja3o2vx62.HISPj7KHQ7(this.CMap);
            } catch (Exception e) {
                throw new DocumentException(e);
            }
        } else {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("font.1.with.2.encoding.is.not.a.cjk.font", str, str2));
        }
    }

    public static C6724OooOooo OooO(String str) {
        C6724OooOooo oooOooo = new C6724OooOooo();
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        while (stringTokenizer.hasMoreTokens()) {
            oooOooo.BsUTWEAMAI(Integer.parseInt(stringTokenizer.nextToken()), Integer.parseInt(stringTokenizer.nextToken()));
        }
        return oooOooo;
    }

    public static boolean OooOO0o(String str, String str2) {
        OooOOO();
        HashMap<String, Set<String>> hashMap = registryNames;
        if (!hashMap.containsKey("fonts") || !hashMap.get("fonts").contains(str)) {
            return false;
        }
        if (str2.equals("Identity-H") || str2.equals("Identity-V")) {
            return true;
        }
        Set set = hashMap.get((String) allFonts.get(str).get("Registry"));
        return set != null && set.contains(str2);
    }

    public static void OooOOO() {
        if (!propertiesLoaded) {
            synchronized (allFonts) {
                if (!propertiesLoaded) {
                    try {
                        OooOOOO();
                        for (String str : registryNames.get("fonts")) {
                            allFonts.put(str, OooOOOo(str));
                        }
                    } catch (Exception unused) {
                    }
                    propertiesLoaded = true;
                }
            }
        }
    }

    public static void OooOOOO() {
        InputStream o00oO0O = C6676OooO0o.o00oO0O((ClassLoader) null, "com/itextpdf/text/pdf/fonts/cmaps/cjk_registry.properties");
        Properties properties = new Properties();
        properties.load(o00oO0O);
        o00oO0O.close();
        for (String str : properties.keySet()) {
            String[] split = properties.getProperty(str).split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            HashSet hashSet = new HashSet();
            for (String str2 : split) {
                if (str2.length() > 0) {
                    hashSet.add(str2);
                }
            }
            registryNames.put(str, hashSet);
        }
    }

    public static HashMap OooOOOo(String str) {
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, ".properties");
        InputStream o00oO0O = C6676OooO0o.o00oO0O((ClassLoader) null, "com/itextpdf/text/pdf/fonts/cmaps/" + OyIbF7L6XB);
        Properties properties = new Properties();
        properties.load(o00oO0O);
        o00oO0O.close();
        C6724OooOooo OooO = OooO(properties.getProperty("W"));
        properties.remove("W");
        C6724OooOooo OooO2 = OooO(properties.getProperty("W2"));
        properties.remove("W2");
        HashMap hashMap = new HashMap();
        Enumeration keys = properties.keys();
        while (keys.hasMoreElements()) {
            String str2 = (String) keys.nextElement();
            hashMap.put(str2, properties.getProperty(str2));
        }
        hashMap.put("W", OooO);
        hashMap.put("W2", OooO2);
        return hashMap;
    }

    public final byte[] HISPj7KHQ7(int i) {
        return this.cidDirect ? super.HISPj7KHQ7(i) : this.cidByte.OooO00o(this.uniCid.OooO00o(i));
    }

    public final int[] OooO00o(int i, String str) {
        return null;
    }

    public final int OooO0O0(int i, String str) {
        return 0;
    }

    public final int OooO0OO(int i) {
        if (!this.cidDirect) {
            return i;
        }
        if (i == 32767) {
            return 10;
        }
        return this.cidUni.OooO00o(i);
    }

    public final int OooO0Oo(int i) {
        if (!this.cidDirect) {
            i = this.uniCid.OooO00o(i);
        }
        int eyd3OXAZgV = this.o0000oOO ? this.vMetrics.eyd3OXAZgV(i) : this.hMetrics.eyd3OXAZgV(i);
        if (eyd3OXAZgV > 0) {
            return eyd3OXAZgV;
        }
        return 1000;
    }

    public final int OooO0o0(String str) {
        int i;
        int i2;
        int i3 = 0;
        if (this.cidDirect) {
            i = 0;
            while (i3 < str.length()) {
                i += OooO0Oo(str.charAt(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < str.length()) {
                if (C6651OooOOO0.DxDJysLV5r(i3, str)) {
                    i2 = C6651OooOOO0.HISPj7KHQ7(i3, str);
                    i3++;
                } else {
                    i2 = str.charAt(i3);
                }
                i4 = i + OooO0Oo(i2);
                i3++;
            }
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:96:0x02da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oo(com.itextpdf.text.pdf.SJowARcXwM r19, com.itextpdf.text.pdf.PdfIndirectReference r20, java.lang.Object[] r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 0
            r3 = r21[r2]
            oOOO0O0O.o0ooO0OO.OooOooo r3 = (oOOO0O0O.o0ooO0OO.C6724OooOooo) r3
            com.itextpdf.text.pdf.PdfDictionary r4 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.FONTDESCRIPTOR
            r4.<init>((com.itextpdf.text.pdf.PdfName) r5)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.ASCENT
            com.itextpdf.text.pdf.PdfLiteral r7 = new com.itextpdf.text.pdf.PdfLiteral
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r0.fontDesc
            java.lang.String r9 = "Ascent"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.CAPHEIGHT
            com.itextpdf.text.pdf.PdfLiteral r7 = new com.itextpdf.text.pdf.PdfLiteral
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r0.fontDesc
            java.lang.String r9 = "CapHeight"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.DESCENT
            com.itextpdf.text.pdf.PdfLiteral r7 = new com.itextpdf.text.pdf.PdfLiteral
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r0.fontDesc
            java.lang.String r9 = "Descent"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.FLAGS
            com.itextpdf.text.pdf.PdfLiteral r7 = new com.itextpdf.text.pdf.PdfLiteral
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r0.fontDesc
            java.lang.String r9 = "Flags"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.FONTBBOX
            com.itextpdf.text.pdf.PdfLiteral r7 = new com.itextpdf.text.pdf.PdfLiteral
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r0.fontDesc
            java.lang.String r9 = "FontBBox"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.FONTNAME
            com.itextpdf.text.pdf.PdfName r7 = new com.itextpdf.text.pdf.PdfName
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r0.fontName
            r8.append(r9)
            java.lang.String r9 = r0.style
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.ITALICANGLE
            com.itextpdf.text.pdf.PdfLiteral r7 = new com.itextpdf.text.pdf.PdfLiteral
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r0.fontDesc
            java.lang.String r9 = "ItalicAngle"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfName r6 = com.itextpdf.text.pdf.PdfName.STEMV
            com.itextpdf.text.pdf.PdfLiteral r7 = new com.itextpdf.text.pdf.PdfLiteral
            java.util.HashMap<java.lang.String, java.lang.Object> r8 = r0.fontDesc
            java.lang.String r9 = "StemV"
            java.lang.Object r8 = r8.get(r9)
            java.lang.String r8 = (java.lang.String) r8
            r7.<init>((java.lang.String) r8)
            r4.put(r6, r7)
            com.itextpdf.text.pdf.PdfDictionary r6 = new com.itextpdf.text.pdf.PdfDictionary
            r6.<init>()
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.PANOSE
            com.itextpdf.text.pdf.PdfString r8 = new com.itextpdf.text.pdf.PdfString
            java.util.HashMap<java.lang.String, java.lang.Object> r9 = r0.fontDesc
            java.lang.String r10 = "Panose"
            java.lang.Object r9 = r9.get(r10)
            java.lang.String r9 = (java.lang.String) r9
            r10 = 0
            r8.<init>(r9, r10)
            r6.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.STYLE
            r4.put(r7, r6)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r4 = r1.OooO(r4)
            com.itextpdf.text.pdf.PdfIndirectReference r4 = r4.HISPj7KHQ7()
            com.itextpdf.text.pdf.PdfDictionary r6 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.FONT
            r6.<init>((com.itextpdf.text.pdf.PdfName) r7)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.CIDFONTTYPE0
            r6.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r8 = new com.itextpdf.text.pdf.PdfName
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r11 = r0.fontName
            r9.append(r11)
            java.lang.String r11 = r0.style
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            r8.<init>((java.lang.String) r9)
            r6.put(r7, r8)
            r6.put(r5, r4)
            int[] r3 = r3.DxDJysLV5r()
            java.util.Arrays.sort(r3)
            oOOO0O0O.o0ooO0OO.OooOooo r4 = r0.hMetrics
            int r5 = r3.length
            r7 = 2
            r8 = 1
            r9 = 32
            java.lang.String r11 = "["
            if (r5 != 0) goto L_0x0122
            goto L_0x01f8
        L_0x0122:
            r5 = r2
            r12 = r5
            r13 = r12
        L_0x0125:
            int r14 = r3.length
            if (r5 >= r14) goto L_0x0136
            r12 = r3[r5]
            int r13 = r4.eyd3OXAZgV(r12)
            if (r13 == 0) goto L_0x0133
            int r5 = r5 + 1
            goto L_0x0136
        L_0x0133:
            int r5 = r5 + 1
            goto L_0x0125
        L_0x0136:
            if (r13 != 0) goto L_0x013a
            goto L_0x01f8
        L_0x013a:
            java.lang.StringBuilder r14 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO(r12, r11)
            r15 = r2
        L_0x013f:
            int r2 = r3.length
            if (r5 >= r2) goto L_0x01c1
            r2 = r3[r5]
            int r10 = r4.eyd3OXAZgV(r2)
            if (r10 != 0) goto L_0x014c
            goto L_0x01ba
        L_0x014c:
            if (r15 == 0) goto L_0x0195
            if (r15 == r8) goto L_0x016d
            if (r15 == r7) goto L_0x0153
            goto L_0x01b8
        L_0x0153:
            int r7 = r12 + 1
            if (r2 != r7) goto L_0x0159
            if (r10 == r13) goto L_0x01b8
        L_0x0159:
            r14.append(r9)
            r14.append(r12)
            r14.append(r9)
            r14.append(r13)
            r14.append(r9)
            r14.append(r2)
        L_0x016b:
            r15 = 0
            goto L_0x01b8
        L_0x016d:
            int r7 = r12 + 1
            if (r2 != r7) goto L_0x017d
            if (r10 != r13) goto L_0x017d
            r8 = 93
            r14.append(r8)
            r14.append(r12)
        L_0x017b:
            r15 = 2
            goto L_0x01b8
        L_0x017d:
            r8 = 93
            if (r2 != r7) goto L_0x0188
            r14.append(r9)
            r14.append(r13)
            goto L_0x01b8
        L_0x0188:
            r14.append(r9)
            r14.append(r13)
            r14.append(r8)
            r14.append(r2)
            goto L_0x016b
        L_0x0195:
            int r12 = r12 + 1
            if (r2 != r12) goto L_0x019c
            if (r10 != r13) goto L_0x019c
            goto L_0x017b
        L_0x019c:
            if (r2 != r12) goto L_0x01a8
            r7 = 91
            r14.append(r7)
            r14.append(r13)
            r15 = 1
            goto L_0x01b8
        L_0x01a8:
            r7 = 91
            r14.append(r7)
            r14.append(r13)
            r7 = 93
            r14.append(r7)
            r14.append(r2)
        L_0x01b8:
            r12 = r2
            r13 = r10
        L_0x01ba:
            int r5 = r5 + 1
            r7 = 2
            r8 = 1
            r10 = 0
            goto L_0x013f
        L_0x01c1:
            java.lang.String r2 = "]]"
            if (r15 == 0) goto L_0x01e8
            r4 = 1
            if (r15 == r4) goto L_0x01de
            r4 = 2
            if (r15 == r4) goto L_0x01cc
            goto L_0x01f3
        L_0x01cc:
            r14.append(r9)
            r14.append(r12)
            r14.append(r9)
            r14.append(r13)
            r2 = 93
            r14.append(r2)
            goto L_0x01f3
        L_0x01de:
            r14.append(r9)
            r14.append(r13)
            r14.append(r2)
            goto L_0x01f3
        L_0x01e8:
            r4 = 91
            r14.append(r4)
            r14.append(r13)
            r14.append(r2)
        L_0x01f3:
            java.lang.String r2 = r14.toString()
            r10 = r2
        L_0x01f8:
            if (r10 == 0) goto L_0x0204
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.W
            com.itextpdf.text.pdf.PdfLiteral r4 = new com.itextpdf.text.pdf.PdfLiteral
            r4.<init>((java.lang.String) r10)
            r6.put(r2, r4)
        L_0x0204:
            boolean r2 = r0.o0000oOO
            if (r2 == 0) goto L_0x02e5
            oOOO0O0O.o0ooO0OO.OooOooo r2 = r0.vMetrics
            oOOO0O0O.o0ooO0OO.OooOooo r5 = r0.hMetrics
            int r7 = r3.length
            if (r7 != 0) goto L_0x0212
        L_0x020f:
            r2 = 0
            goto L_0x02d8
        L_0x0212:
            r7 = 0
            r8 = 0
            r10 = 0
            r12 = 0
        L_0x0216:
            int r13 = r3.length
            if (r7 >= r13) goto L_0x022b
            r12 = r3[r7]
            int r8 = r2.eyd3OXAZgV(r12)
            if (r8 == 0) goto L_0x0224
            int r7 = r7 + 1
            goto L_0x022b
        L_0x0224:
            int r10 = r5.eyd3OXAZgV(r12)
            int r7 = r7 + 1
            goto L_0x0216
        L_0x022b:
            if (r8 != 0) goto L_0x022e
            goto L_0x020f
        L_0x022e:
            if (r10 != 0) goto L_0x0232
            r10 = 1000(0x3e8, float:1.401E-42)
        L_0x0232:
            java.lang.StringBuilder r11 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO(r12, r11)
            r13 = r12
            r12 = r10
            r10 = r8
            r8 = r7
            r7 = 0
        L_0x023b:
            int r14 = r3.length
            if (r8 >= r14) goto L_0x02b9
            r14 = r3[r8]
            int r15 = r2.eyd3OXAZgV(r14)
            if (r15 != 0) goto L_0x024a
            r17 = r2
            goto L_0x02b2
        L_0x024a:
            int r16 = r5.eyd3OXAZgV(r13)
            if (r16 != 0) goto L_0x0253
            r4 = 1000(0x3e8, float:1.401E-42)
            goto L_0x0255
        L_0x0253:
            r4 = r16
        L_0x0255:
            java.lang.String r9 = " 880 "
            if (r7 == 0) goto L_0x0286
            r17 = r2
            r2 = 2
            if (r7 == r2) goto L_0x025f
            goto L_0x02af
        L_0x025f:
            int r2 = r13 + 1
            if (r14 != r2) goto L_0x0267
            if (r15 != r10) goto L_0x0267
            if (r4 == r12) goto L_0x02af
        L_0x0267:
            r2 = 32
            r11.append(r2)
            r11.append(r13)
            r11.append(r2)
            int r7 = -r10
            r11.append(r7)
            r11.append(r2)
            int r12 = r12 / 2
            r11.append(r12)
            r11.append(r9)
            r11.append(r14)
            r7 = 0
            goto L_0x02af
        L_0x0286:
            r17 = r2
            int r2 = r13 + 1
            if (r14 != r2) goto L_0x0292
            if (r15 != r10) goto L_0x0292
            if (r4 != r12) goto L_0x0292
            r7 = 2
            goto L_0x02af
        L_0x0292:
            r2 = 32
            r11.append(r2)
            r11.append(r13)
            r11.append(r2)
            int r10 = -r10
            r11.append(r10)
            r11.append(r2)
            int r12 = r12 / 2
            r11.append(r12)
            r11.append(r9)
            r11.append(r14)
        L_0x02af:
            r12 = r4
            r13 = r14
            r10 = r15
        L_0x02b2:
            int r8 = r8 + 1
            r2 = r17
            r9 = 32
            goto L_0x023b
        L_0x02b9:
            r2 = r9
            r11.append(r2)
            r11.append(r13)
            r11.append(r2)
            int r3 = -r10
            r11.append(r3)
            r11.append(r2)
            r2 = 2
            int r12 = r12 / r2
            r11.append(r12)
            java.lang.String r2 = " 880 ]"
            r11.append(r2)
            java.lang.String r2 = r11.toString()
        L_0x02d8:
            if (r2 == 0) goto L_0x02ec
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.W2
            com.itextpdf.text.pdf.PdfLiteral r4 = new com.itextpdf.text.pdf.PdfLiteral
            r4.<init>((java.lang.String) r2)
            r6.put(r3, r4)
            goto L_0x02ec
        L_0x02e5:
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.DW
            r3 = 1000(0x3e8, float:1.401E-42)
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooO0o0(r3, r6, r2)
        L_0x02ec:
            com.itextpdf.text.pdf.PdfDictionary r2 = new com.itextpdf.text.pdf.PdfDictionary
            r2.<init>()
            boolean r3 = r0.cidDirect
            if (r3 == 0) goto L_0x0327
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.REGISTRY
            com.itextpdf.text.pdf.PdfString r4 = new com.itextpdf.text.pdf.PdfString
            oOOO0O0O.o0ooO0oO.DxDJysLV5r r5 = r0.cidUni
            java.lang.String r5 = r5.DxDJysLV5r()
            r7 = 0
            r4.<init>(r5, r7)
            r2.put(r3, r4)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.ORDERING
            com.itextpdf.text.pdf.PdfString r4 = new com.itextpdf.text.pdf.PdfString
            oOOO0O0O.o0ooO0oO.DxDJysLV5r r5 = r0.cidUni
            java.lang.String r5 = r5.eyd3OXAZgV()
            r4.<init>(r5, r7)
            r2.put(r3, r4)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.SUPPLEMENT
            com.itextpdf.text.pdf.PdfNumber r4 = new com.itextpdf.text.pdf.PdfNumber
            oOOO0O0O.o0ooO0oO.DxDJysLV5r r5 = r0.cidUni
            int r5 = r5.BsUTWEAMAI()
            r4.<init>((int) r5)
            r2.put(r3, r4)
            goto L_0x0358
        L_0x0327:
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.REGISTRY
            com.itextpdf.text.pdf.PdfString r4 = new com.itextpdf.text.pdf.PdfString
            oOOO0O0O.o0ooO0oO.eyd3OXAZgV r5 = r0.cidByte
            java.lang.String r5 = r5.DxDJysLV5r()
            r7 = 0
            r4.<init>(r5, r7)
            r2.put(r3, r4)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.ORDERING
            com.itextpdf.text.pdf.PdfString r4 = new com.itextpdf.text.pdf.PdfString
            oOOO0O0O.o0ooO0oO.eyd3OXAZgV r5 = r0.cidByte
            java.lang.String r5 = r5.eyd3OXAZgV()
            r4.<init>(r5, r7)
            r2.put(r3, r4)
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.SUPPLEMENT
            com.itextpdf.text.pdf.PdfNumber r4 = new com.itextpdf.text.pdf.PdfNumber
            oOOO0O0O.o0ooO0oO.eyd3OXAZgV r5 = r0.cidByte
            int r5 = r5.BsUTWEAMAI()
            r4.<init>((int) r5)
            r2.put(r3, r4)
        L_0x0358:
            com.itextpdf.text.pdf.PdfName r3 = com.itextpdf.text.pdf.PdfName.CIDSYSTEMINFO
            r6.put(r3, r2)
            oOOO0O0O.o0ooO0OO.o0OoOo0 r2 = r1.OooO(r6)
            com.itextpdf.text.pdf.PdfIndirectReference r2 = r2.HISPj7KHQ7()
            com.itextpdf.text.pdf.PdfDictionary r3 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.FONT
            r3.<init>((com.itextpdf.text.pdf.PdfName) r4)
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.TYPE0
            r3.put(r4, r5)
            java.lang.String r4 = r0.fontName
            java.lang.String r5 = r0.style
            int r5 = r5.length()
            java.lang.String r6 = "-"
            if (r5 <= 0) goto L_0x0391
            java.lang.StringBuilder r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r4, r6)
            java.lang.String r5 = r0.style
            r7 = 1
            java.lang.String r5 = r5.substring(r7)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
        L_0x0391:
            java.lang.StringBuilder r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0o(r4, r6)
            java.lang.String r5 = r0.CMap
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.itextpdf.text.pdf.PdfName r5 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r6 = new com.itextpdf.text.pdf.PdfName
            r6.<init>((java.lang.String) r4)
            r3.put(r5, r6)
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.ENCODING
            com.itextpdf.text.pdf.PdfName r5 = new com.itextpdf.text.pdf.PdfName
            java.lang.String r6 = r0.CMap
            r5.<init>((java.lang.String) r6)
            r3.put(r4, r5)
            com.itextpdf.text.pdf.PdfName r4 = com.itextpdf.text.pdf.PdfName.DESCENDANTFONTS
            com.itextpdf.text.pdf.PdfArray r5 = new com.itextpdf.text.pdf.PdfArray
            r5.<init>((com.itextpdf.text.pdf.PdfObject) r2)
            r3.put(r4, r5)
            r2 = r20
            r1.OooOO0(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.Wja3o2vx62.OooO0oo(com.itextpdf.text.pdf.SJowARcXwM, com.itextpdf.text.pdf.PdfIndirectReference, java.lang.Object[]):void");
    }

    public final float OooOO0(int i) {
        StringTokenizer stringTokenizer = new StringTokenizer((String) this.fontDesc.get("FontBBox"), " []\r\n\t\f");
        String nextToken = stringTokenizer.nextToken();
        for (int i2 = 0; i2 < i; i2++) {
            nextToken = stringTokenizer.nextToken();
        }
        return (float) Integer.parseInt(nextToken);
    }

    public final int OooOO0O(int i) {
        return this.cidDirect ? i : this.uniCid.OooO00o(i);
    }

    public final boolean OooOOO0() {
        return this.cidDirect;
    }

    public final String OyIbF7L6XB() {
        return this.fontName;
    }

    public final float SJowARcXwM(float f, int i) {
        int parseInt;
        float f2;
        switch (i) {
            case 1:
            case 9:
                parseInt = Integer.parseInt((String) this.fontDesc.get("Ascent"));
                break;
            case 2:
                parseInt = Integer.parseInt((String) this.fontDesc.get("CapHeight"));
                break;
            case 3:
            case 10:
                parseInt = Integer.parseInt((String) this.fontDesc.get("Descent"));
                break;
            case 4:
                return (float) Integer.parseInt((String) this.fontDesc.get("ItalicAngle"));
            case 5:
                f2 = OooOO0(0);
                break;
            case 6:
                f2 = OooOO0(1);
                break;
            case 7:
                f2 = OooOO0(2);
                break;
            case 8:
                f2 = OooOO0(3);
                break;
            case 12:
                f2 = OooOO0(2) - OooOO0(0);
                break;
            default:
                return 0.0f;
        }
        f2 = (float) parseInt;
        return (f2 * f) / 1000.0f;
    }

    public final byte[] Wja3o2vx62(String str) {
        int i;
        if (this.cidDirect) {
            return super.Wja3o2vx62(str);
        }
        try {
            int i2 = 0;
            if (str.length() == 1) {
                return HISPj7KHQ7(str.charAt(0));
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (i2 < str.length()) {
                if (C6651OooOOO0.DxDJysLV5r(i2, str)) {
                    i = C6651OooOOO0.HISPj7KHQ7(i2, str);
                    i2++;
                } else {
                    i = str.charAt(i2);
                }
                byteArrayOutputStream.write(HISPj7KHQ7(i));
                i2++;
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final String[][] cWbN6pumKk() {
        return new String[][]{new String[]{"", "", "", this.fontName}};
    }
}
