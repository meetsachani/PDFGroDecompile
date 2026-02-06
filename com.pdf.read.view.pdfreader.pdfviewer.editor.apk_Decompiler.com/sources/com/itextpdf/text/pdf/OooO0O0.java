package com.itextpdf.text.pdf;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.applovin.sdk.AppLovinErrorCodes;
import com.google.logging.type.LogSeverity;
import com.itextpdf.text.DocumentException;
import java.util.HashMap;
import java.util.StringTokenizer;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO0OO.o0000;
import oOOO0O0O.o0ooO0o.C6783HISPj7KHQ7;

public final class OooO0O0 extends HISPj7KHQ7 {
    private static final int[] PFB_TYPES = {1, 2, 1};
    private static C6783HISPj7KHQ7 resourceAnchor;
    private int Ascender = LogSeverity.EMERGENCY_VALUE;
    private int CapHeight = 700;
    private HashMap<Object, Object[]> CharMetrics = new HashMap<>();
    private String CharacterSet;
    private int Descender = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private String EncodingScheme = "FontSpecific";
    private String FamilyName;
    private String FontName;
    private String FullName;
    private boolean IsFixedPitch = false;
    private float ItalicAngle = 0.0f;
    private HashMap<String, Object[]> KernPairs = new HashMap<>();
    private int StdHW;
    private int StdVW = 80;
    private int UnderlinePosition = -100;
    private int UnderlineThickness = 50;
    private String Weight = "";
    private int XHeight = 480;
    private boolean builtinFont = false;
    private String fileName;
    private int llx = -50;
    private int lly = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    public final byte[] o0000ooO;
    private int urx = 1000;
    private int ury = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX WARNING: type inference failed for: r2v5, types: [oOOO0O0O.o0ooO0OO.o0000, byte[]] */
    /* JADX WARNING: type inference failed for: r2v8 */
    /* JADX WARNING: type inference failed for: r2v14, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r2v15 */
    /* JADX WARNING: type inference failed for: r2v17 */
    /* JADX WARNING: type inference failed for: r8v6, types: [java.lang.Object, oOOO0O0O.o0ooO0o.HISPj7KHQ7] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x00c1 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d4 A[SYNTHETIC, Splitter:B:37:0x00d4] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f6 A[SYNTHETIC, Splitter:B:48:0x00f6] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0197 A[SYNTHETIC, Splitter:B:96:0x0197] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooO0O0(java.lang.String r5, java.lang.String r6, boolean r7, byte[] r8) {
        /*
            r4 = this;
            java.lang.String r0 = "com/itextpdf/text/pdf/fonts/"
            r4.<init>()
            java.lang.String r1 = ""
            r4.Weight = r1
            r1 = 0
            r4.ItalicAngle = r1
            r1 = 0
            r4.IsFixedPitch = r1
            r2 = -50
            r4.llx = r2
            r2 = -200(0xffffffffffffff38, float:NaN)
            r4.lly = r2
            r3 = 1000(0x3e8, float:1.401E-42)
            r4.urx = r3
            r3 = 900(0x384, float:1.261E-42)
            r4.ury = r3
            r3 = -100
            r4.UnderlinePosition = r3
            r3 = 50
            r4.UnderlineThickness = r3
            java.lang.String r3 = "FontSpecific"
            r4.EncodingScheme = r3
            r3 = 700(0x2bc, float:9.81E-43)
            r4.CapHeight = r3
            r3 = 480(0x1e0, float:6.73E-43)
            r4.XHeight = r3
            r3 = 800(0x320, float:1.121E-42)
            r4.Ascender = r3
            r4.Descender = r2
            r2 = 80
            r4.StdVW = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r4.CharMetrics = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r4.KernPairs = r2
            r4.builtinFont = r1
            if (r7 == 0) goto L_0x0060
            if (r8 != 0) goto L_0x0052
            goto L_0x0060
        L_0x0052:
            com.itextpdf.text.DocumentException r5 = new com.itextpdf.text.DocumentException
            java.lang.String r6 = "two.byte.arrays.are.needed.if.the.type1.font.is.embedded"
            java.lang.Object[] r7 = new java.lang.Object[r1]
            java.lang.String r6 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r6, r7)
            r5.<init>((java.lang.String) r6)
            throw r5
        L_0x0060:
            r2 = 0
            if (r7 == 0) goto L_0x0067
            if (r8 == 0) goto L_0x0067
            r4.o0000ooO = r2
        L_0x0067:
            r4.o0000Oo = r6
            r4.o0000OoO = r7
            r4.fileName = r5
            r4.o0000OO0 = r1
            java.util.HashMap r7 = com.itextpdf.text.pdf.HISPj7KHQ7.o0000oo0
            boolean r7 = r7.containsKey(r5)
            java.lang.String r3 = ".afm"
            if (r7 == 0) goto L_0x00fa
            r4.o0000OoO = r1
            r7 = 1
            r4.builtinFont = r7
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]
            oOOO0O0O.o0ooO0o.HISPj7KHQ7 r8 = resourceAnchor     // Catch:{ all -> 0x008e }
            if (r8 != 0) goto L_0x0090
            oOOO0O0O.o0ooO0o.HISPj7KHQ7 r8 = new oOOO0O0O.o0ooO0o.HISPj7KHQ7     // Catch:{ all -> 0x008e }
            r8.<init>()     // Catch:{ all -> 0x008e }
            resourceAnchor = r8     // Catch:{ all -> 0x008e }
            goto L_0x0090
        L_0x008e:
            r5 = move-exception
            goto L_0x00f4
        L_0x0090:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x008e }
            r8.<init>(r0)     // Catch:{ all -> 0x008e }
            r8.append(r5)     // Catch:{ all -> 0x008e }
            r8.append(r3)     // Catch:{ all -> 0x008e }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x008e }
            oOOO0O0O.o0ooO0o.HISPj7KHQ7 r0 = resourceAnchor     // Catch:{ all -> 0x008e }
            java.lang.Class r0 = r0.getClass()     // Catch:{ all -> 0x008e }
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch:{ all -> 0x008e }
            java.io.InputStream r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.o00oO0O(r0, r8)     // Catch:{ all -> 0x008e }
            if (r8 == 0) goto L_0x00df
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x00d8 }
            r5.<init>()     // Catch:{ all -> 0x00d8 }
        L_0x00b4:
            int r0 = r8.read(r7)     // Catch:{ all -> 0x00d8 }
            if (r0 >= 0) goto L_0x00db
            byte[] r5 = r5.toByteArray()     // Catch:{ all -> 0x00d8 }
            r8.close()     // Catch:{ Exception -> 0x00c1 }
        L_0x00c1:
            oOOO0O0O.o0ooO0OO.o0000 r7 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x00d1 }
            r7.<init>((byte[]) r5)     // Catch:{ all -> 0x00d1 }
            r4.OooO(r7)     // Catch:{ all -> 0x00ce }
            r7.close()     // Catch:{ Exception -> 0x0163 }
            goto L_0x0163
        L_0x00ce:
            r5 = move-exception
            r2 = r7
            goto L_0x00d2
        L_0x00d1:
            r5 = move-exception
        L_0x00d2:
            if (r2 == 0) goto L_0x00d7
            r2.close()     // Catch:{ Exception -> 0x00d7 }
        L_0x00d7:
            throw r5
        L_0x00d8:
            r5 = move-exception
            r2 = r8
            goto L_0x00f4
        L_0x00db:
            r5.write(r7, r1, r0)     // Catch:{ all -> 0x00d8 }
            goto L_0x00b4
        L_0x00df:
            java.lang.String r6 = "1.not.found.as.resource"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch:{ all -> 0x00d8 }
            java.lang.String r5 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r6, r5)     // Catch:{ all -> 0x00d8 }
            java.io.PrintStream r6 = java.lang.System.err     // Catch:{ all -> 0x00d8 }
            r6.println(r5)     // Catch:{ all -> 0x00d8 }
            com.itextpdf.text.DocumentException r6 = new com.itextpdf.text.DocumentException     // Catch:{ all -> 0x00d8 }
            r6.<init>((java.lang.String) r5)     // Catch:{ all -> 0x00d8 }
            throw r6     // Catch:{ all -> 0x00d8 }
        L_0x00f4:
            if (r2 == 0) goto L_0x00f9
            r2.close()     // Catch:{ Exception -> 0x00f9 }
        L_0x00f9:
            throw r5
        L_0x00fa:
            java.lang.String r7 = r5.toLowerCase()
            boolean r7 = r7.endsWith(r3)
            if (r7 == 0) goto L_0x0127
            if (r8 != 0) goto L_0x010f
            oOOO0O0O.o0ooO0OO.o0000 r7 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x010d }
            r7.<init>(r5, r1)     // Catch:{ all -> 0x010d }
            r2 = r7
            goto L_0x011a
        L_0x010d:
            r5 = move-exception
            goto L_0x0121
        L_0x010f:
            oOOO0O0O.o0ooO0OO.o0000 r5 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x010d }
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r7 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7     // Catch:{ all -> 0x010d }
            r7.<init>(r8)     // Catch:{ all -> 0x010d }
            r5.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r7)     // Catch:{ all -> 0x010d }
            r2 = r5
        L_0x011a:
            r4.OooO(r2)     // Catch:{ all -> 0x010d }
            r2.close()     // Catch:{ Exception -> 0x0163 }
            goto L_0x0163
        L_0x0121:
            if (r2 == 0) goto L_0x0126
            r2.close()     // Catch:{ Exception -> 0x0126 }
        L_0x0126:
            throw r5
        L_0x0127:
            java.lang.String r7 = r5.toLowerCase()
            java.lang.String r0 = ".pfm"
            boolean r7 = r7.endsWith(r0)
            if (r7 == 0) goto L_0x019b
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream     // Catch:{ all -> 0x0141 }
            r7.<init>()     // Catch:{ all -> 0x0141 }
            if (r8 != 0) goto L_0x0143
            oOOO0O0O.o0ooO0OO.o0000 r8 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x0141 }
            r8.<init>(r5, r1)     // Catch:{ all -> 0x0141 }
            r2 = r8
            goto L_0x014e
        L_0x0141:
            r5 = move-exception
            goto L_0x0195
        L_0x0143:
            oOOO0O0O.o0ooO0OO.o0000 r5 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x0141 }
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r0 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7     // Catch:{ all -> 0x0141 }
            r0.<init>(r8)     // Catch:{ all -> 0x0141 }
            r5.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r0)     // Catch:{ all -> 0x0141 }
            r2 = r5
        L_0x014e:
            oOOO0O0O.o0ooO0OO.C6765o00000oo.HISPj7KHQ7(r2, r7)     // Catch:{ all -> 0x0141 }
            r2.close()     // Catch:{ all -> 0x0141 }
            oOOO0O0O.o0ooO0OO.o0000 r5 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x0141 }
            byte[] r7 = r7.toByteArray()     // Catch:{ all -> 0x0141 }
            r5.<init>((byte[]) r7)     // Catch:{ all -> 0x0141 }
            r4.OooO(r5)     // Catch:{ all -> 0x0192 }
            r5.close()     // Catch:{ Exception -> 0x0163 }
        L_0x0163:
            java.lang.String r5 = r4.EncodingScheme
            java.lang.String r5 = r5.trim()
            r4.EncodingScheme = r5
            java.lang.String r7 = "AdobeStandardEncoding"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x017d
            java.lang.String r5 = r4.EncodingScheme
            java.lang.String r7 = "StandardEncoding"
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L_0x017f
        L_0x017d:
            r4.o0000o0 = r1
        L_0x017f:
            java.lang.String r5 = r4.o0000Oo
            java.lang.String r7 = "#"
            boolean r5 = r5.startsWith(r7)
            if (r5 != 0) goto L_0x018e
            java.lang.String r5 = " "
            oOOO0O0O.o0ooO0OO.C6752Oooooo0.eyd3OXAZgV(r5, r6)
        L_0x018e:
            r4.eyd3OXAZgV()
            return
        L_0x0192:
            r6 = move-exception
            r2 = r5
            r5 = r6
        L_0x0195:
            if (r2 == 0) goto L_0x019a
            r2.close()     // Catch:{ Exception -> 0x019a }
        L_0x019a:
            throw r5
        L_0x019b:
            com.itextpdf.text.DocumentException r6 = new com.itextpdf.text.DocumentException
            java.lang.String r7 = "1.is.not.an.afm.or.pfm.font.file"
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r5 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r7, r5)
            r6.<init>((java.lang.String) r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.OooO0O0.<init>(java.lang.String, java.lang.String, boolean, byte[]):void");
    }

    public final void OooO(o0000 o0000) {
        boolean z;
        boolean z2;
        Object[] objArr;
        while (true) {
            String readLine = o0000.readLine();
            z = false;
            if (readLine == null) {
                z2 = false;
                break;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(readLine, " ,\n\r\t\f");
            if (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                if (nextToken.equals("FontName")) {
                    this.FontName = stringTokenizer.nextToken("ÿ").substring(1);
                } else if (nextToken.equals("FullName")) {
                    this.FullName = stringTokenizer.nextToken("ÿ").substring(1);
                } else if (nextToken.equals("FamilyName")) {
                    this.FamilyName = stringTokenizer.nextToken("ÿ").substring(1);
                } else if (nextToken.equals("Weight")) {
                    this.Weight = stringTokenizer.nextToken("ÿ").substring(1);
                } else if (nextToken.equals("ItalicAngle")) {
                    this.ItalicAngle = Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("IsFixedPitch")) {
                    this.IsFixedPitch = stringTokenizer.nextToken().equals("true");
                } else if (nextToken.equals("CharacterSet")) {
                    this.CharacterSet = stringTokenizer.nextToken("ÿ").substring(1);
                } else if (nextToken.equals("FontBBox")) {
                    this.llx = (int) Float.parseFloat(stringTokenizer.nextToken());
                    this.lly = (int) Float.parseFloat(stringTokenizer.nextToken());
                    this.urx = (int) Float.parseFloat(stringTokenizer.nextToken());
                    this.ury = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("UnderlinePosition")) {
                    this.UnderlinePosition = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("UnderlineThickness")) {
                    this.UnderlineThickness = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("EncodingScheme")) {
                    this.EncodingScheme = stringTokenizer.nextToken("ÿ").substring(1);
                } else if (nextToken.equals("CapHeight")) {
                    this.CapHeight = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("XHeight")) {
                    this.XHeight = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("Ascender")) {
                    this.Ascender = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("Descender")) {
                    this.Descender = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("StdHW")) {
                    this.StdHW = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("StdVW")) {
                    this.StdVW = (int) Float.parseFloat(stringTokenizer.nextToken());
                } else if (nextToken.equals("StartCharMetrics")) {
                    z2 = true;
                    break;
                }
            }
        }
        if (z2) {
            while (true) {
                String readLine2 = o0000.readLine();
                if (readLine2 == null) {
                    break;
                }
                StringTokenizer stringTokenizer2 = new StringTokenizer(readLine2);
                if (stringTokenizer2.hasMoreTokens()) {
                    if (stringTokenizer2.nextToken().equals("EndCharMetrics")) {
                        z2 = false;
                        break;
                    }
                    Integer num = -1;
                    int i = 250;
                    StringTokenizer stringTokenizer3 = new StringTokenizer(readLine2, ";");
                    String str = "";
                    int[] iArr = null;
                    while (stringTokenizer3.hasMoreTokens()) {
                        StringTokenizer stringTokenizer4 = new StringTokenizer(stringTokenizer3.nextToken());
                        if (stringTokenizer4.hasMoreTokens()) {
                            String nextToken2 = stringTokenizer4.nextToken();
                            if (nextToken2.equals("C")) {
                                num = Integer.valueOf(stringTokenizer4.nextToken());
                            } else if (nextToken2.equals("WX")) {
                                i = Integer.valueOf((int) Float.parseFloat(stringTokenizer4.nextToken()));
                            } else if (nextToken2.equals("N")) {
                                str = stringTokenizer4.nextToken();
                            } else if (nextToken2.equals("B")) {
                                iArr = new int[]{Integer.parseInt(stringTokenizer4.nextToken()), Integer.parseInt(stringTokenizer4.nextToken()), Integer.parseInt(stringTokenizer4.nextToken()), Integer.parseInt(stringTokenizer4.nextToken())};
                            }
                        }
                    }
                    Object[] objArr2 = {num, i, str, iArr};
                    if (num.intValue() >= 0) {
                        this.CharMetrics.put(num, objArr2);
                    }
                    this.CharMetrics.put(str, objArr2);
                }
            }
            if (!z2) {
                if (!this.CharMetrics.containsKey("nonbreakingspace") && (objArr = this.CharMetrics.get("space")) != null) {
                    this.CharMetrics.put("nonbreakingspace", objArr);
                }
                while (true) {
                    String readLine3 = o0000.readLine();
                    if (readLine3 == null) {
                        break;
                    }
                    StringTokenizer stringTokenizer5 = new StringTokenizer(readLine3);
                    if (stringTokenizer5.hasMoreTokens()) {
                        String nextToken3 = stringTokenizer5.nextToken();
                        if (!nextToken3.equals("EndFontMetrics")) {
                            if (nextToken3.equals("StartKernPairs")) {
                                z2 = true;
                                break;
                            }
                        } else {
                            return;
                        }
                    }
                }
                if (z2) {
                    while (true) {
                        String readLine4 = o0000.readLine();
                        if (readLine4 == null) {
                            z = z2;
                            break;
                        }
                        StringTokenizer stringTokenizer6 = new StringTokenizer(readLine4);
                        if (stringTokenizer6.hasMoreTokens()) {
                            String nextToken4 = stringTokenizer6.nextToken();
                            if (nextToken4.equals("KPX")) {
                                String nextToken5 = stringTokenizer6.nextToken();
                                String nextToken6 = stringTokenizer6.nextToken();
                                Integer valueOf = Integer.valueOf((int) Float.parseFloat(stringTokenizer6.nextToken()));
                                Object[] objArr3 = this.KernPairs.get(nextToken5);
                                if (objArr3 == null) {
                                    this.KernPairs.put(nextToken5, new Object[]{nextToken6, valueOf});
                                } else {
                                    int length = objArr3.length;
                                    Object[] objArr4 = new Object[(length + 2)];
                                    System.arraycopy(objArr3, 0, objArr4, 0, length);
                                    objArr4[length] = nextToken6;
                                    objArr4[length + 1] = valueOf;
                                    this.KernPairs.put(nextToken5, objArr4);
                                }
                            } else if (nextToken4.equals("EndKernPairs")) {
                                break;
                            }
                        }
                    }
                    if (!z) {
                        o0000.close();
                        return;
                    }
                    throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("missing.endkernpairs.in.1", this.fileName));
                }
                throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("missing.endfontmetrics.in.1", this.fileName));
            }
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("missing.endcharmetrics.in.1", this.fileName));
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("missing.startcharmetrics.in.1", this.fileName));
    }

    public final int[] OooO00o(int i, String str) {
        Object[] objArr;
        if (str == null) {
            objArr = this.CharMetrics.get(Integer.valueOf(i));
        } else if (str.equals(".notdef")) {
            return null;
        } else {
            objArr = this.CharMetrics.get(str);
        }
        if (objArr != null) {
            return (int[]) objArr[3];
        }
        return null;
    }

    public final int OooO0O0(int i, String str) {
        Object[] objArr;
        if (str == null) {
            objArr = this.CharMetrics.get(Integer.valueOf(i));
        } else if (str.equals(".notdef")) {
            return 0;
        } else {
            objArr = this.CharMetrics.get(str);
        }
        if (objArr != null) {
            return ((Integer) objArr[1]).intValue();
        }
        return 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v18, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v19, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v29, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v20, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v21, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v30, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v31, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v22, resolved type: com.itextpdf.text.pdf.PdfDictionary} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v23, resolved type: oOOO0O0O.o0ooO0OO.o0000} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0110 A[SYNTHETIC, Splitter:B:55:0x0110] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oo(com.itextpdf.text.pdf.SJowARcXwM r17, com.itextpdf.text.pdf.PdfIndirectReference r18, java.lang.Object[] r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = 0
            r3 = r19[r2]
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r4 = 1
            r5 = r19[r4]
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r6 = 2
            r6 = r19[r6]
            byte[] r6 = (byte[]) r6
            r7 = 3
            r8 = r19[r7]
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x002e
            boolean r8 = r1.o0000o0o
            if (r8 == 0) goto L_0x002e
            boolean r8 = r1.o0000OoO
            if (r8 != 0) goto L_0x003b
        L_0x002e:
            int r3 = r6.length
            int r5 = r3 + -1
            r3 = r2
        L_0x0032:
            int r8 = r6.length
            if (r3 >= r8) goto L_0x003a
            r6[r3] = r4
            int r3 = r3 + 1
            goto L_0x0032
        L_0x003a:
            r3 = r2
        L_0x003b:
            boolean r8 = r1.builtinFont
            r9 = 0
            if (r8 != 0) goto L_0x0114
            boolean r8 = r1.o0000OoO
            if (r8 != 0) goto L_0x0046
            goto L_0x0114
        L_0x0046:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x006f }
            r8.<init>()     // Catch:{ Exception -> 0x006f }
            java.lang.String r10 = r1.fileName     // Catch:{ Exception -> 0x006f }
            int r11 = r10.length()     // Catch:{ Exception -> 0x006f }
            int r11 = r11 - r7
            java.lang.String r10 = r10.substring(r2, r11)     // Catch:{ Exception -> 0x006f }
            r8.append(r10)     // Catch:{ Exception -> 0x006f }
            java.lang.String r10 = "pfb"
            r8.append(r10)     // Catch:{ Exception -> 0x006f }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x006f }
            byte[] r10 = r1.o0000ooO     // Catch:{ Exception -> 0x006f }
            if (r10 != 0) goto L_0x0072
            oOOO0O0O.o0ooO0OO.o0000 r10 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ Exception -> 0x006f }
            r10.<init>(r8, r4)     // Catch:{ Exception -> 0x006f }
            goto L_0x007d
        L_0x006c:
            r0 = move-exception
            goto L_0x010e
        L_0x006f:
            r0 = move-exception
            goto L_0x0108
        L_0x0072:
            oOOO0O0O.o0ooO0OO.o0000 r11 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ Exception -> 0x006f }
            oOOO0O0O.o0ooO00o.HISPj7KHQ7 r12 = new oOOO0O0O.o0ooO00o.HISPj7KHQ7     // Catch:{ Exception -> 0x006f }
            r12.<init>(r10)     // Catch:{ Exception -> 0x006f }
            r11.<init>((oOOO0O0O.o0ooO00o.C6675OooO0Oo) r12)     // Catch:{ Exception -> 0x006f }
            r10 = r11
        L_0x007d:
            long r11 = r10.Wja3o2vx62()     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int r11 = (int) r11     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int r11 = r11 + -18
            byte[] r11 = new byte[r11]     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int[] r12 = new int[r7]     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r13 = r2
            r14 = r13
        L_0x008a:
            if (r13 >= r7) goto L_0x00fe
            int r15 = r10.read()     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r4 = 128(0x80, float:1.794E-43)
            if (r15 != r4) goto L_0x00ee
            int r4 = r10.read()     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int[] r15 = PFB_TYPES     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r15 = r15[r13]     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            if (r4 != r15) goto L_0x00de
            int r4 = r10.read()     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int r15 = r10.read()     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int r15 = r15 << 8
            int r4 = r4 + r15
            int r15 = r10.read()     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int r15 = r15 << 16
            int r4 = r4 + r15
            int r15 = r10.read()     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            int r15 = r15 << 24
            int r4 = r4 + r15
            r12[r13] = r4     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
        L_0x00b9:
            if (r4 == 0) goto L_0x00da
            int r15 = r10.read(r11, r14, r4)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            if (r15 < 0) goto L_0x00c4
            int r14 = r14 + r15
            int r4 = r4 - r15
            goto L_0x00b9
        L_0x00c4:
            com.itextpdf.text.DocumentException r0 = new com.itextpdf.text.DocumentException     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            java.lang.String r2 = "premature.end.in.1"
            java.lang.Object[] r3 = new java.lang.Object[]{r8}     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r0.<init>((java.lang.String) r2)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            throw r0     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
        L_0x00d4:
            r0 = move-exception
            r9 = r10
            goto L_0x010e
        L_0x00d7:
            r0 = move-exception
            r9 = r10
            goto L_0x0108
        L_0x00da:
            int r13 = r13 + 1
            r4 = 1
            goto L_0x008a
        L_0x00de:
            com.itextpdf.text.DocumentException r0 = new com.itextpdf.text.DocumentException     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            java.lang.String r2 = "incorrect.segment.type.in.1"
            java.lang.Object[] r3 = new java.lang.Object[]{r8}     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r0.<init>((java.lang.String) r2)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            throw r0     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
        L_0x00ee:
            com.itextpdf.text.DocumentException r0 = new com.itextpdf.text.DocumentException     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            java.lang.String r2 = "start.marker.missing.in.1"
            java.lang.Object[] r3 = new java.lang.Object[]{r8}     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            java.lang.String r2 = oOOO0O0O.o0ooO00.C6665HISPj7KHQ7.Wja3o2vx62(r2, r3)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r0.<init>((java.lang.String) r2)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            throw r0     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
        L_0x00fe:
            com.itextpdf.text.pdf.BaseFont$StreamFont r4 = new com.itextpdf.text.pdf.BaseFont$StreamFont     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r7 = -1
            r4.<init>((byte[]) r11, (int[]) r12, (int) r7)     // Catch:{ Exception -> 0x00d7, all -> 0x00d4 }
            r10.close()     // Catch:{ Exception -> 0x0115 }
            goto L_0x0115
        L_0x0108:
            com.itextpdf.text.DocumentException r2 = new com.itextpdf.text.DocumentException     // Catch:{ all -> 0x006c }
            r2.<init>((java.lang.Exception) r0)     // Catch:{ all -> 0x006c }
            throw r2     // Catch:{ all -> 0x006c }
        L_0x010e:
            if (r9 == 0) goto L_0x0113
            r9.close()     // Catch:{ Exception -> 0x0113 }
        L_0x0113:
            throw r0
        L_0x0114:
            r4 = r9
        L_0x0115:
            if (r4 == 0) goto L_0x0120
            oOOO0O0O.o0ooO0OO.o0OoOo0 r4 = r0.OooO(r4)
            com.itextpdf.text.pdf.PdfIndirectReference r4 = r4.HISPj7KHQ7()
            goto L_0x0121
        L_0x0120:
            r4 = r9
        L_0x0121:
            boolean r7 = r1.builtinFont
            if (r7 == 0) goto L_0x0127
            goto L_0x01d0
        L_0x0127:
            com.itextpdf.text.pdf.PdfDictionary r9 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.FONTDESCRIPTOR
            r9.<init>((com.itextpdf.text.pdf.PdfName) r7)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.ASCENT
            com.itextpdf.text.pdf.PdfNumber r8 = new com.itextpdf.text.pdf.PdfNumber
            int r10 = r1.Ascender
            r8.<init>((int) r10)
            r9.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.CAPHEIGHT
            com.itextpdf.text.pdf.PdfNumber r8 = new com.itextpdf.text.pdf.PdfNumber
            int r10 = r1.CapHeight
            r8.<init>((int) r10)
            r9.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.DESCENT
            com.itextpdf.text.pdf.PdfNumber r8 = new com.itextpdf.text.pdf.PdfNumber
            int r10 = r1.Descender
            r8.<init>((int) r10)
            r9.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.FONTBBOX
            com.itextpdf.text.pdf.PdfRectangle r8 = new com.itextpdf.text.pdf.PdfRectangle
            int r10 = r1.llx
            float r10 = (float) r10
            int r11 = r1.lly
            float r11 = (float) r11
            int r12 = r1.urx
            float r12 = (float) r12
            int r13 = r1.ury
            float r13 = (float) r13
            r8.<init>(r10, r11, r12, r13)
            r9.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.FONTNAME
            com.itextpdf.text.pdf.PdfName r8 = new com.itextpdf.text.pdf.PdfName
            java.lang.String r10 = r1.FontName
            r8.<init>((java.lang.String) r10)
            r9.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.ITALICANGLE
            com.itextpdf.text.pdf.PdfNumber r8 = new com.itextpdf.text.pdf.PdfNumber
            float r10 = r1.ItalicAngle
            r8.<init>((float) r10)
            r9.put(r7, r8)
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.STEMV
            com.itextpdf.text.pdf.PdfNumber r8 = new com.itextpdf.text.pdf.PdfNumber
            int r10 = r1.StdVW
            r8.<init>((int) r10)
            r9.put(r7, r8)
            if (r4 == 0) goto L_0x0193
            com.itextpdf.text.pdf.PdfName r7 = com.itextpdf.text.pdf.PdfName.FONTFILE
            r9.put(r7, r4)
        L_0x0193:
            boolean r7 = r1.IsFixedPitch
            boolean r8 = r1.o0000o0
            if (r8 == 0) goto L_0x019b
            r8 = 4
            goto L_0x019d
        L_0x019b:
            r8 = 32
        L_0x019d:
            r7 = r7 | r8
            float r8 = r1.ItalicAngle
            r10 = 0
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L_0x01a7
            r7 = r7 | 64
        L_0x01a7:
            java.lang.String r8 = r1.FontName
            java.lang.String r10 = "Caps"
            int r8 = r8.indexOf(r10)
            if (r8 >= 0) goto L_0x01bb
            java.lang.String r8 = r1.FontName
            java.lang.String r10 = "SC"
            boolean r8 = r8.endsWith(r10)
            if (r8 == 0) goto L_0x01be
        L_0x01bb:
            r8 = 131072(0x20000, float:1.83671E-40)
            r7 = r7 | r8
        L_0x01be:
            java.lang.String r8 = r1.Weight
            java.lang.String r10 = "Bold"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L_0x01cb
            r8 = 262144(0x40000, float:3.67342E-40)
            r7 = r7 | r8
        L_0x01cb:
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.FLAGS
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooO0o0(r7, r9, r8)
        L_0x01d0:
            if (r9 == 0) goto L_0x01da
            oOOO0O0O.o0ooO0OO.o0OoOo0 r4 = r0.OooO(r9)
            com.itextpdf.text.pdf.PdfIndirectReference r4 = r4.HISPj7KHQ7()
        L_0x01da:
            com.itextpdf.text.pdf.PdfDictionary r7 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.FONT
            r7.<init>((com.itextpdf.text.pdf.PdfName) r8)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.SUBTYPE
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.TYPE1
            r7.put(r8, r9)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.BASEFONT
            com.itextpdf.text.pdf.PdfName r9 = new com.itextpdf.text.pdf.PdfName
            java.lang.String r10 = r1.FontName
            r9.<init>((java.lang.String) r10)
            r7.put(r8, r9)
            java.lang.String r8 = r1.o0000Oo
            java.lang.String r9 = "Cp1252"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x020b
            java.lang.String r8 = r1.o0000Oo
            java.lang.String r10 = "MacRoman"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L_0x0209
            goto L_0x020b
        L_0x0209:
            r8 = r2
            goto L_0x020c
        L_0x020b:
            r8 = 1
        L_0x020c:
            boolean r10 = r1.o0000o0
            if (r10 == 0) goto L_0x0214
            oOOO0O0O.o0ooO0OO.OooOooo r10 = r1.o0000oO0
            if (r10 == 0) goto L_0x0275
        L_0x0214:
            r10 = r3
        L_0x0215:
            java.lang.String[] r11 = r1.o0000OOO
            if (r10 > r5) goto L_0x0228
            r12 = r11[r10]
            java.lang.String r13 = ".notdef"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L_0x0225
            r3 = r10
            goto L_0x0228
        L_0x0225:
            int r10 = r10 + 1
            goto L_0x0215
        L_0x0228:
            if (r8 == 0) goto L_0x023d
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.ENCODING
            java.lang.String r11 = r1.o0000Oo
            boolean r9 = r11.equals(r9)
            if (r9 == 0) goto L_0x0237
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.WIN_ANSI_ENCODING
            goto L_0x0239
        L_0x0237:
            com.itextpdf.text.pdf.PdfName r9 = com.itextpdf.text.pdf.PdfName.MAC_ROMAN_ENCODING
        L_0x0239:
            r7.put(r10, r9)
            goto L_0x0275
        L_0x023d:
            com.itextpdf.text.pdf.PdfDictionary r9 = new com.itextpdf.text.pdf.PdfDictionary
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.ENCODING
            r9.<init>((com.itextpdf.text.pdf.PdfName) r10)
            com.itextpdf.text.pdf.PdfArray r10 = new com.itextpdf.text.pdf.PdfArray
            r10.<init>()
            r12 = r3
            r13 = 1
        L_0x024b:
            if (r12 > r5) goto L_0x026b
            byte r14 = r6[r12]
            if (r14 == 0) goto L_0x0267
            if (r13 == 0) goto L_0x025c
            com.itextpdf.text.pdf.PdfNumber r13 = new com.itextpdf.text.pdf.PdfNumber
            r13.<init>((int) r12)
            r10.add((com.itextpdf.text.pdf.PdfObject) r13)
            r13 = r2
        L_0x025c:
            com.itextpdf.text.pdf.PdfName r14 = new com.itextpdf.text.pdf.PdfName
            r15 = r11[r12]
            r14.<init>((java.lang.String) r15)
            r10.add((com.itextpdf.text.pdf.PdfObject) r14)
            goto L_0x0268
        L_0x0267:
            r13 = 1
        L_0x0268:
            int r12 = r12 + 1
            goto L_0x024b
        L_0x026b:
            com.itextpdf.text.pdf.PdfName r11 = com.itextpdf.text.pdf.PdfName.DIFFERENCES
            r9.put(r11, r10)
            com.itextpdf.text.pdf.PdfName r10 = com.itextpdf.text.pdf.PdfName.ENCODING
            r7.put(r10, r9)
        L_0x0275:
            oOOO0O0O.o0ooO0OO.OooOooo r9 = r1.o0000oO0
            if (r9 != 0) goto L_0x0283
            boolean r9 = r1.builtinFont
            if (r9 == 0) goto L_0x0283
            boolean r9 = r1.o0000o0
            if (r9 != 0) goto L_0x02ba
            if (r8 != 0) goto L_0x02ba
        L_0x0283:
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.FIRSTCHAR
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooO0o0(r3, r7, r8)
            com.itextpdf.text.pdf.PdfName r8 = com.itextpdf.text.pdf.PdfName.LASTCHAR
            com.itextpdf.text.pdf.PdfNumber r9 = new com.itextpdf.text.pdf.PdfNumber
            r9.<init>((int) r5)
            r7.put(r8, r9)
            com.itextpdf.text.pdf.PdfArray r8 = new com.itextpdf.text.pdf.PdfArray
            r8.<init>()
        L_0x0297:
            if (r3 > r5) goto L_0x02b5
            byte r9 = r6[r3]
            if (r9 != 0) goto L_0x02a6
            com.itextpdf.text.pdf.PdfNumber r9 = new com.itextpdf.text.pdf.PdfNumber
            r9.<init>((int) r2)
            r8.add((com.itextpdf.text.pdf.PdfObject) r9)
            goto L_0x02b2
        L_0x02a6:
            com.itextpdf.text.pdf.PdfNumber r9 = new com.itextpdf.text.pdf.PdfNumber
            int[] r10 = r1.o0000OO
            r10 = r10[r3]
            r9.<init>((int) r10)
            r8.add((com.itextpdf.text.pdf.PdfObject) r9)
        L_0x02b2:
            int r3 = r3 + 1
            goto L_0x0297
        L_0x02b5:
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.WIDTHS
            r7.put(r2, r8)
        L_0x02ba:
            boolean r2 = r1.builtinFont
            if (r2 != 0) goto L_0x02c5
            if (r4 == 0) goto L_0x02c5
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.FONTDESCRIPTOR
            r7.put(r2, r4)
        L_0x02c5:
            r2 = r18
            r0.OooOO0(r7, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.OooO0O0.OooO0oo(com.itextpdf.text.pdf.SJowARcXwM, com.itextpdf.text.pdf.PdfIndirectReference, java.lang.Object[]):void");
    }

    public final String OyIbF7L6XB() {
        return this.FontName;
    }

    public final float SJowARcXwM(float f, int i) {
        int i2;
        switch (i) {
            case 1:
            case 9:
                i2 = this.Ascender;
                break;
            case 2:
                i2 = this.CapHeight;
                break;
            case 3:
            case 10:
                i2 = this.Descender;
                break;
            case 4:
                return this.ItalicAngle;
            case 5:
                i2 = this.llx;
                break;
            case 6:
                i2 = this.lly;
                break;
            case 7:
                i2 = this.urx;
                break;
            case 8:
                i2 = this.ury;
                break;
            case 12:
                i2 = this.urx - this.llx;
                break;
            case 13:
                i2 = this.UnderlinePosition;
                break;
            case 14:
                i2 = this.UnderlineThickness;
                break;
            default:
                return 0.0f;
        }
        return (((float) i2) * f) / 1000.0f;
    }

    public final String[][] cWbN6pumKk() {
        return new String[][]{new String[]{"", "", "", this.FamilyName}};
    }
}
