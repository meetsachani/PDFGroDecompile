package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.ExceptionConverter;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6671HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6675OooO0Oo;
import oOOO0O0O.o0ooO0OO.C6718OooOoO;
import oOOO0O0O.o0ooO0OO.C6724OooOooo;
import oOOO0O0O.o0ooO0OO.o0000;
import oOOO0O0O.o0ooO0OO.o0000O;
import oOOO0O0O.o0ooO0OO.o0000OO;
import oOOO0O0O.o0ooO0OO.o0000OO0;
import oOOO0O0O.o0ooO0OO.o000OO;

public class OyIbF7L6XB extends HISPj7KHQ7 {
    public HashMap o000;
    public boolean o0000ooO;
    public HashMap o000O;
    public o000OO o000O0;
    public String o000O00;
    public o0000 o000O000;
    public String o000O00O;
    public int o000O0O;
    public int[] o000O0O0;
    public o0000O o000O0Oo;
    public boolean o000O0o;
    public int[][] o000O0o0;
    public HashMap o000O0oO;
    public HashMap o000O0oo;
    public C6724OooOooo o000OO00;
    public o0000OO0 o000OO0O;
    public String[][] o000OO0o;
    public double o000OOO;
    public boolean o000OOo0;
    public int o000OOoO;
    public int o000Oo0;
    public int o000Oo00;
    public String o000OoO;
    public int o000Ooo;
    public String o0OoO0o;

    public static int[] OooOO0() {
        new ArrayList();
        throw null;
    }

    public final void OooO(HashMap hashMap, boolean z) {
        int i;
        HashMap hashMap2;
        if (!z && (i = this.o000Oo0) > 0) {
            if (i > 0) {
                int[] iArr = {0, 65535};
                boolean z2 = this.o0000o0;
                if ((z2 || (hashMap2 = this.o000O0oo) == null) && ((!z2 || (hashMap2 = this.o000O0oO) == null) && (hashMap2 = this.o000O0oo) == null)) {
                    hashMap2 = this.o000O0oO;
                }
                for (Map.Entry entry : hashMap2.entrySet()) {
                    int[] iArr2 = (int[]) entry.getValue();
                    Integer valueOf = Integer.valueOf(iArr2[0]);
                    if (!hashMap.containsKey(valueOf)) {
                        int intValue = ((Integer) entry.getKey()).intValue();
                        int i2 = 0;
                        while (true) {
                            if (i2 < iArr.length) {
                                if (intValue >= iArr[i2] && intValue <= iArr[i2 + 1]) {
                                    hashMap.put(valueOf, new int[]{iArr2[0], iArr2[1], intValue});
                                    break;
                                }
                                i2 += 2;
                            } else {
                                break;
                            }
                        }
                    }
                }
                return;
            }
            OooOO0();
            throw null;
        }
    }

    public final int[] OooO00o(int i, String str) {
        HashMap hashMap;
        int[] iArr;
        int[][] iArr2;
        if (str == null || (hashMap = this.o000O0oo) == null) {
            hashMap = this.o000O0oO;
        }
        if (hashMap == null || (iArr = (int[]) hashMap.get(Integer.valueOf(i))) == null || (iArr2 = this.o000O0o0) == null) {
            return null;
        }
        return iArr2[iArr[0]];
    }

    public final int OooO0O0(int i, String str) {
        int[] OooOOo0 = OooOOo0(i);
        if (OooOOo0 == null) {
            return 0;
        }
        return OooOOo0[1];
    }

    public void OooO0oo(SJowARcXwM sJowARcXwM, PdfIndirectReference pdfIndirectReference, Object[] objArr) {
        String[] strArr;
        byte[] bArr;
        int i;
        HashMap hashMap;
        int[] iArr;
        SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        int i2 = 0;
        int intValue = objArr[0].intValue();
        int intValue2 = objArr[1].intValue();
        byte[] bArr2 = objArr[2];
        boolean z = objArr[3].booleanValue() && this.o0000o0o;
        if (!z) {
            intValue2 = bArr2.length - 1;
            for (int i3 = 0; i3 < bArr2.length; i3++) {
                bArr2[i3] = 1;
            }
            intValue = 0;
        }
        String str = "";
        PdfIndirectReference pdfIndirectReference2 = null;
        if (this.o0000OoO) {
            if (this.o000O0o) {
                pdfIndirectReference2 = sJowARcXwM2.OooO(new BaseFont$StreamFont(OooOo0O(), "Type1C", -1)).HISPj7KHQ7();
            } else {
                if (z) {
                    str = HISPj7KHQ7.BsUTWEAMAI();
                }
                HashSet hashSet = new HashSet();
                for (int i4 = intValue; i4 <= intValue2; i4++) {
                    if (bArr2[i4] != 0) {
                        if (this.o0000oO0 != null) {
                            int[] HISPj7KHQ7 = C6718OooOoO.HISPj7KHQ7(this.o0000OOO[i4]);
                            iArr = HISPj7KHQ7 != null ? OooOOo0(HISPj7KHQ7[0]) : null;
                        } else {
                            iArr = this.o0000o0 ? OooOOo0(i4) : OooOOo0(this.o0000OOo[i4]);
                        }
                        if (iArr != null) {
                            hashSet.add(Integer.valueOf(iArr[0]));
                        }
                    }
                }
                if (!z && (i = this.o000Oo0) > 0) {
                    if (i > 0) {
                        int[] iArr2 = {0, 65535};
                        boolean z2 = this.o0000o0;
                        if ((z2 || (hashMap = this.o000O0oo) == null) && ((!z2 || (hashMap = this.o000O0oO) == null) && (hashMap = this.o000O0oo) == null)) {
                            hashMap = this.o000O0oO;
                        }
                        for (Map.Entry entry : hashMap.entrySet()) {
                            Integer valueOf = Integer.valueOf(((int[]) entry.getValue())[i2]);
                            if (!hashSet.contains(valueOf)) {
                                int intValue3 = ((Integer) entry.getKey()).intValue();
                                int i5 = i2;
                                while (true) {
                                    if (i5 < iArr2.length) {
                                        if (intValue3 >= iArr2[i5] && intValue3 <= iArr2[i5 + 1]) {
                                            hashSet.add(valueOf);
                                            break;
                                        }
                                        i5 += 2;
                                    } else {
                                        break;
                                    }
                                }
                                i2 = 0;
                            }
                        }
                    } else {
                        OooOO0();
                        throw null;
                    }
                }
                if (z || this.o000Oo0 != 0) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    synchronized (this) {
                        bArr = new o0000OO(this.o000OoO, new o0000(this.o000O000), hashSet2, this.o000Oo0, !z).cWbN6pumKk();
                    }
                } else {
                    bArr = OooOOOO();
                }
                pdfIndirectReference2 = sJowARcXwM2.OooO(new BaseFont$StreamFont(bArr, new int[]{bArr.length}, -1)).HISPj7KHQ7();
            }
        }
        PdfIndirectReference HISPj7KHQ72 = sJowARcXwM2.OooO(OooOOO(pdfIndirectReference2, str)).HISPj7KHQ7();
        PdfDictionary pdfDictionary = new PdfDictionary(PdfName.FONT);
        if (this.o000O0o) {
            pdfDictionary.put(PdfName.SUBTYPE, PdfName.TYPE1);
            pdfDictionary.put(PdfName.BASEFONT, new PdfName(this.o0OoO0o + this.o000O00O));
        } else {
            pdfDictionary.put(PdfName.SUBTYPE, PdfName.TRUETYPE);
            PdfName pdfName = PdfName.BASEFONT;
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(this.o0OoO0o);
            OooOO0O.append(this.o000O00O);
            pdfDictionary.put(pdfName, new PdfName(OooOO0O.toString()));
        }
        if (!this.o0000o0) {
            int i6 = intValue;
            while (true) {
                strArr = this.o0000OOO;
                if (i6 > intValue2) {
                    break;
                } else if (!strArr[i6].equals(".notdef")) {
                    intValue = i6;
                    break;
                } else {
                    i6++;
                }
            }
            if (this.o0000Oo.equals("Cp1252") || this.o0000Oo.equals("MacRoman")) {
                pdfDictionary.put(PdfName.ENCODING, this.o0000Oo.equals("Cp1252") ? PdfName.WIN_ANSI_ENCODING : PdfName.MAC_ROMAN_ENCODING);
            } else {
                PdfDictionary pdfDictionary2 = new PdfDictionary(PdfName.ENCODING);
                PdfArray pdfArray = new PdfArray();
                boolean z3 = true;
                for (int i7 = intValue; i7 <= intValue2; i7++) {
                    if (bArr2[i7] != 0) {
                        if (z3) {
                            pdfArray.add((PdfObject) new PdfNumber(i7));
                            z3 = false;
                        }
                        pdfArray.add((PdfObject) new PdfName(strArr[i7]));
                    } else {
                        z3 = true;
                    }
                }
                pdfDictionary2.put(PdfName.DIFFERENCES, pdfArray);
                pdfDictionary.put(PdfName.ENCODING, pdfDictionary2);
            }
        }
        C5436HISPj7KHQ7.OooO0o0(intValue, pdfDictionary, PdfName.FIRSTCHAR);
        pdfDictionary.put(PdfName.LASTCHAR, new PdfNumber(intValue2));
        PdfArray pdfArray2 = new PdfArray();
        while (intValue <= intValue2) {
            if (bArr2[intValue] == 0) {
                pdfArray2.add((PdfObject) new PdfNumber(0));
            } else {
                pdfArray2.add((PdfObject) new PdfNumber(this.o0000OO[intValue]));
            }
            intValue++;
        }
        pdfDictionary.put(PdfName.WIDTHS, pdfArray2);
        pdfDictionary.put(PdfName.FONTDESCRIPTOR, HISPj7KHQ72);
        sJowARcXwM2.OooOO0(pdfDictionary, pdfIndirectReference);
    }

    public final void OooOO0O() {
        int[] iArr = (int[]) this.o000.get(TtmlNode.TAG_HEAD);
        if (iArr != null) {
            this.o000O000.OooO00o((long) (iArr[0] + 16));
            this.o000O000.readUnsignedShort();
            o000OO o000oo = this.o000O0;
            o000oo.getClass();
            o000oo.HISPj7KHQ7 = this.o000O000.readUnsignedShort();
            this.o000O000.skipBytes(16);
            o000oo.Wja3o2vx62 = this.o000O000.readShort();
            o000oo.eyd3OXAZgV = this.o000O000.readShort();
            o000oo.DxDJysLV5r = this.o000O000.readShort();
            o000oo.BsUTWEAMAI = this.o000O000.readShort();
            o000oo.R7N8DF4OVS = this.o000O000.readUnsignedShort();
            int[] iArr2 = (int[]) this.o000.get("hhea");
            if (iArr2 != null) {
                this.o000O000.OooO00o((long) (iArr2[0] + 4));
                short readShort = this.o000O000.readShort();
                o0000O o0000o = this.o000O0Oo;
                o0000o.HISPj7KHQ7 = readShort;
                o0000o.Wja3o2vx62 = this.o000O000.readShort();
                o0000o.eyd3OXAZgV = this.o000O000.readShort();
                o0000o.DxDJysLV5r = this.o000O000.readUnsignedShort();
                this.o000O000.readShort();
                o0000o.getClass();
                this.o000O000.readShort();
                o0000o.getClass();
                this.o000O000.readShort();
                o0000o.getClass();
                o0000o.BsUTWEAMAI = this.o000O000.readShort();
                o0000o.R7N8DF4OVS = this.o000O000.readShort();
                this.o000O000.skipBytes(12);
                o0000o.cWbN6pumKk = this.o000O000.readUnsignedShort();
                int[] iArr3 = (int[]) this.o000.get("OS/2");
                boolean z = true;
                o0000OO0 o0000oo0 = this.o000OO0O;
                if (iArr3 != null) {
                    this.o000O000.OooO00o((long) iArr3[0]);
                    int readUnsignedShort = this.o000O000.readUnsignedShort();
                    this.o000O000.readShort();
                    o0000oo0.getClass();
                    o0000oo0.HISPj7KHQ7 = this.o000O000.readUnsignedShort();
                    o0000oo0.Wja3o2vx62 = this.o000O000.readUnsignedShort();
                    o0000oo0.eyd3OXAZgV = this.o000O000.readShort();
                    this.o000O000.readShort();
                    o0000oo0.getClass();
                    o0000oo0.DxDJysLV5r = this.o000O000.readShort();
                    this.o000O000.readShort();
                    o0000oo0.getClass();
                    o0000oo0.BsUTWEAMAI = this.o000O000.readShort();
                    this.o000O000.readShort();
                    o0000oo0.getClass();
                    o0000oo0.R7N8DF4OVS = this.o000O000.readShort();
                    this.o000O000.readShort();
                    o0000oo0.getClass();
                    o0000oo0.cWbN6pumKk = this.o000O000.readShort();
                    o0000oo0.SJowARcXwM = this.o000O000.readShort();
                    o0000oo0.OyIbF7L6XB = this.o000O000.readShort();
                    this.o000O000.readShort();
                    o0000oo0.getClass();
                    this.o000O000.readFully(o0000oo0.OooO00o);
                    this.o000O000.skipBytes(16);
                    this.o000O000.readFully(o0000oo0.OooO0O0);
                    this.o000O000.readUnsignedShort();
                    o0000oo0.getClass();
                    this.o000O000.readUnsignedShort();
                    o0000oo0.getClass();
                    this.o000O000.readUnsignedShort();
                    o0000oo0.getClass();
                    o0000oo0.OooO0OO = this.o000O000.readShort();
                    o0000oo0.OooO0Oo = this.o000O000.readShort();
                    short s = o0000oo0.OooO0Oo;
                    if (s > 0) {
                        o0000oo0.OooO0Oo = (short) (-s);
                    }
                    this.o000O000.readShort();
                    o0000oo0.getClass();
                    this.o000O000.readUnsignedShort();
                    o0000oo0.getClass();
                    this.o000O000.readUnsignedShort();
                    o0000oo0.getClass();
                    o0000oo0.getClass();
                    o0000oo0.getClass();
                    if (readUnsignedShort > 0) {
                        this.o000O000.readInt();
                        o0000oo0.getClass();
                        this.o000O000.readInt();
                        o0000oo0.getClass();
                    }
                    if (readUnsignedShort > 1) {
                        this.o000O000.skipBytes(2);
                        o0000oo0.OooO0o0 = this.o000O000.readShort();
                    } else {
                        o0000oo0.OooO0o0 = (int) (((double) o000oo.HISPj7KHQ7) * 0.7d);
                    }
                } else if (!(this.o000.get("hhea") == null || this.o000.get(TtmlNode.TAG_HEAD) == null)) {
                    int i = o000oo.R7N8DF4OVS;
                    if (i == 0) {
                        o0000oo0.HISPj7KHQ7 = 700;
                        o0000oo0.Wja3o2vx62 = 5;
                    } else if (i == 5) {
                        o0000oo0.HISPj7KHQ7 = 400;
                        o0000oo0.Wja3o2vx62 = 3;
                    } else if (i == 6) {
                        o0000oo0.HISPj7KHQ7 = 400;
                        o0000oo0.Wja3o2vx62 = 7;
                    } else {
                        o0000oo0.HISPj7KHQ7 = 400;
                        o0000oo0.Wja3o2vx62 = 5;
                    }
                    o0000oo0.eyd3OXAZgV = 0;
                    o0000oo0.DxDJysLV5r = 0;
                    o0000oo0.BsUTWEAMAI = 0;
                    o0000oo0.R7N8DF4OVS = 0;
                    o0000oo0.cWbN6pumKk = 0;
                    o0000oo0.SJowARcXwM = 0;
                    o0000oo0.OyIbF7L6XB = 0;
                    short s2 = o0000o.HISPj7KHQ7;
                    o0000oo0.OooO0OO = (short) ((int) (((double) s2) - (((double) s2) * 0.21d)));
                    o0000oo0.OooO0Oo = (short) ((int) (-(((double) Math.abs(o0000o.Wja3o2vx62)) - (((double) Math.abs(o0000o.Wja3o2vx62)) * 0.07d))));
                    short s3 = o0000o.eyd3OXAZgV;
                    o0000oo0.getClass();
                    short s4 = o0000o.HISPj7KHQ7;
                    o0000oo0.getClass();
                    short s5 = o0000o.Wja3o2vx62;
                    o0000oo0.getClass();
                    o0000oo0.getClass();
                    o0000oo0.getClass();
                    o0000oo0.OooO0o0 = (int) (((double) o000oo.HISPj7KHQ7) * 0.7d);
                }
                int[] iArr4 = (int[]) this.o000.get("post");
                if (iArr4 == null) {
                    this.o000OOO = ((-Math.atan2((double) o0000o.R7N8DF4OVS, (double) o0000o.BsUTWEAMAI)) * 180.0d) / 3.141592653589793d;
                } else {
                    this.o000O000.OooO00o((long) (iArr4[0] + 4));
                    this.o000OOO = (((double) this.o000O000.readUnsignedShort()) / 16384.0d) + ((double) this.o000O000.readShort());
                    this.o000OOoO = this.o000O000.readShort();
                    this.o000Oo00 = this.o000O000.readShort();
                    if (this.o000O000.readInt() == 0) {
                        z = false;
                    }
                    this.o000OOo0 = z;
                }
                int[] iArr5 = (int[]) this.o000.get("maxp");
                if (iArr5 != null) {
                    this.o000O000.OooO00o((long) (iArr5[0] + 4));
                    this.o000O000.readUnsignedShort();
                    return;
                }
                return;
            }
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "hhea", this.o000OoO + this.o000O00O));
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", TtmlNode.TAG_HEAD, this.o000OoO + this.o000O00O));
    }

    public final void OooOO0o() {
        int[] iArr = (int[]) this.o000.get("name");
        if (iArr != null) {
            char c = 0;
            this.o000O000.OooO00o((long) (iArr[0] + 2));
            int readUnsignedShort = this.o000O000.readUnsignedShort();
            int readUnsignedShort2 = this.o000O000.readUnsignedShort();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < readUnsignedShort) {
                int readUnsignedShort3 = this.o000O000.readUnsignedShort();
                int readUnsignedShort4 = this.o000O000.readUnsignedShort();
                int readUnsignedShort5 = this.o000O000.readUnsignedShort();
                int readUnsignedShort6 = this.o000O000.readUnsignedShort();
                int readUnsignedShort7 = this.o000O000.readUnsignedShort();
                int readUnsignedShort8 = this.o000O000.readUnsignedShort();
                int HISPj7KHQ7 = (int) this.o000O000.HISPj7KHQ7();
                int i2 = readUnsignedShort2;
                this.o000O000.OooO00o((long) (iArr[c] + readUnsignedShort2 + readUnsignedShort8));
                arrayList.add(new String[]{String.valueOf(readUnsignedShort6), String.valueOf(readUnsignedShort3), String.valueOf(readUnsignedShort4), String.valueOf(readUnsignedShort5), (readUnsignedShort3 == 0 || readUnsignedShort3 == 3 || (readUnsignedShort3 == 2 && readUnsignedShort4 == 1)) ? OooOoo(readUnsignedShort7) : OooOoo0(readUnsignedShort7)});
                this.o000O000.OooO00o((long) HISPj7KHQ7);
                i++;
                readUnsignedShort2 = i2;
                c = 0;
            }
            String[][] strArr = new String[arrayList.size()][];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                strArr[i3] = (String[]) arrayList.get(i3);
            }
            return;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "name", this.o000OoO + this.o000O00O));
    }

    public final PdfDictionary OooOOO(PdfIndirectReference pdfIndirectReference, String str) {
        PdfDictionary pdfDictionary = new PdfDictionary(PdfName.FONTDESCRIPTOR);
        PdfName pdfName = PdfName.ASCENT;
        o0000OO0 o0000oo0 = this.o000OO0O;
        o000OO o000oo = this.o000O0;
        pdfDictionary.put(pdfName, new PdfNumber((o0000oo0.OooO0OO * 1000) / o000oo.HISPj7KHQ7));
        pdfDictionary.put(PdfName.CAPHEIGHT, new PdfNumber((o0000oo0.OooO0o0 * 1000) / o000oo.HISPj7KHQ7));
        pdfDictionary.put(PdfName.DESCENT, new PdfNumber((o0000oo0.OooO0Oo * 1000) / o000oo.HISPj7KHQ7));
        PdfName pdfName2 = PdfName.FONTBBOX;
        int i = o000oo.HISPj7KHQ7;
        pdfDictionary.put(pdfName2, new PdfRectangle((float) ((o000oo.Wja3o2vx62 * 1000) / i), (float) ((o000oo.eyd3OXAZgV * 1000) / i), (float) ((o000oo.DxDJysLV5r * 1000) / i), (float) ((o000oo.BsUTWEAMAI * 1000) / i)));
        if (!this.o000O0o) {
            PdfName pdfName3 = PdfName.FONTNAME;
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(this.o0OoO0o);
            OooOO0O.append(this.o000O00O);
            pdfDictionary.put(pdfName3, new PdfName(OooOO0O.toString()));
        } else if (this.o0000Oo.startsWith("Identity-")) {
            PdfName pdfName4 = PdfName.FONTNAME;
            StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O2.append(this.o0OoO0o);
            OooOO0O2.append("-");
            OooOO0O2.append(this.o0000Oo);
            pdfDictionary.put(pdfName4, new PdfName(OooOO0O2.toString()));
        } else {
            PdfName pdfName5 = PdfName.FONTNAME;
            StringBuilder OooOO0O3 = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O3.append(this.o0OoO0o);
            OooOO0O3.append(this.o000O00O);
            pdfDictionary.put(pdfName5, new PdfName(OooOO0O3.toString()));
        }
        pdfDictionary.put(PdfName.ITALICANGLE, new PdfNumber(this.o000OOO));
        C5436HISPj7KHQ7.OooO0o0(80, pdfDictionary, PdfName.STEMV);
        if (pdfIndirectReference != null) {
            if (this.o000O0o) {
                pdfDictionary.put(PdfName.FONTFILE3, pdfIndirectReference);
            } else {
                pdfDictionary.put(PdfName.FONTFILE2, pdfIndirectReference);
            }
        }
        boolean z = this.o000OOo0 | (this.o0000o0 ? 4 : ' ');
        int i2 = o000oo.R7N8DF4OVS;
        if ((i2 & 2) != 0) {
            z |= true;
        }
        if ((i2 & 1) != 0) {
            z |= true;
        }
        C5436HISPj7KHQ7.OooO0o0(z ? 1 : 0, pdfDictionary, PdfName.FLAGS);
        return pdfDictionary;
    }

    public final String OooOOO0() {
        int[] iArr = (int[]) this.o000.get("name");
        if (iArr != null) {
            this.o000O000.OooO00o((long) (iArr[0] + 2));
            int readUnsignedShort = this.o000O000.readUnsignedShort();
            int readUnsignedShort2 = this.o000O000.readUnsignedShort();
            for (int i = 0; i < readUnsignedShort; i++) {
                int readUnsignedShort3 = this.o000O000.readUnsignedShort();
                this.o000O000.readUnsignedShort();
                this.o000O000.readUnsignedShort();
                int readUnsignedShort4 = this.o000O000.readUnsignedShort();
                int readUnsignedShort5 = this.o000O000.readUnsignedShort();
                int readUnsignedShort6 = this.o000O000.readUnsignedShort();
                if (readUnsignedShort4 == 6) {
                    this.o000O000.OooO00o((long) (iArr[0] + readUnsignedShort2 + readUnsignedShort6));
                    return (readUnsignedShort3 == 0 || readUnsignedShort3 == 3) ? OooOoo(readUnsignedShort5) : OooOoo0(readUnsignedShort5);
                }
            }
            return new File(this.o000OoO).getName().replace(' ', '-');
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "name", this.o000OoO + this.o000O00O));
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0022 A[SYNTHETIC, Splitter:B:13:0x0022] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] OooOOOO() {
        /*
            r5 = this;
            r0 = 0
            oOOO0O0O.o0ooO0OO.o0000 r1 = new oOOO0O0O.o0ooO0OO.o0000     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0ooO0OO.o0000 r2 = r5.o000O000     // Catch:{ all -> 0x001c }
            r1.<init>((oOOO0O0O.o0ooO0OO.o0000) r2)     // Catch:{ all -> 0x001c }
            r1.DxDJysLV5r()     // Catch:{ all -> 0x001a }
            long r2 = r1.Wja3o2vx62()     // Catch:{ all -> 0x001a }
            int r0 = (int) r2     // Catch:{ all -> 0x001a }
            byte[] r2 = new byte[r0]     // Catch:{ all -> 0x001a }
            r3 = 0
            r1.readFully(r2, r3, r0)     // Catch:{ all -> 0x001a }
            r1.close()     // Catch:{ Exception -> 0x0019 }
        L_0x0019:
            return r2
        L_0x001a:
            r0 = move-exception
            goto L_0x0020
        L_0x001c:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
        L_0x0020:
            if (r1 == 0) goto L_0x0025
            r1.close()     // Catch:{ Exception -> 0x0025 }
        L_0x0025:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.itextpdf.text.pdf.OyIbF7L6XB.OooOOOO():byte[]");
    }

    public final int OooOOOo(int i) {
        int[] iArr = this.o000O0O0;
        if (i >= iArr.length) {
            i = iArr.length - 1;
        }
        return iArr[i];
    }

    public final String[][] OooOOo(int i) {
        int i2;
        char c;
        String str;
        int[] iArr = (int[]) this.o000.get("name");
        if (iArr != null) {
            char c2 = 0;
            char c3 = 2;
            this.o000O000.OooO00o((long) (iArr[0] + 2));
            int readUnsignedShort = this.o000O000.readUnsignedShort();
            int readUnsignedShort2 = this.o000O000.readUnsignedShort();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 < readUnsignedShort) {
                int readUnsignedShort3 = this.o000O000.readUnsignedShort();
                int readUnsignedShort4 = this.o000O000.readUnsignedShort();
                int readUnsignedShort5 = this.o000O000.readUnsignedShort();
                int readUnsignedShort6 = this.o000O000.readUnsignedShort();
                int readUnsignedShort7 = this.o000O000.readUnsignedShort();
                int readUnsignedShort8 = this.o000O000.readUnsignedShort();
                if (readUnsignedShort6 == i) {
                    ArrayList arrayList2 = arrayList;
                    int HISPj7KHQ7 = (int) this.o000O000.HISPj7KHQ7();
                    i2 = readUnsignedShort2;
                    this.o000O000.OooO00o((long) (iArr[c2] + readUnsignedShort2 + readUnsignedShort8));
                    if (readUnsignedShort3 == 0 || readUnsignedShort3 == 3) {
                        c = 2;
                    } else {
                        c = 2;
                        if (!(readUnsignedShort3 == 2 && readUnsignedShort4 == 1)) {
                            str = OooOoo0(readUnsignedShort7);
                            arrayList = arrayList2;
                            arrayList.add(new String[]{String.valueOf(readUnsignedShort3), String.valueOf(readUnsignedShort4), String.valueOf(readUnsignedShort5), str});
                            this.o000O000.OooO00o((long) HISPj7KHQ7);
                        }
                    }
                    str = OooOoo(readUnsignedShort7);
                    arrayList = arrayList2;
                    arrayList.add(new String[]{String.valueOf(readUnsignedShort3), String.valueOf(readUnsignedShort4), String.valueOf(readUnsignedShort5), str});
                    this.o000O000.OooO00o((long) HISPj7KHQ7);
                } else {
                    i2 = readUnsignedShort2;
                    c = c3;
                }
                i3++;
                c3 = c;
                readUnsignedShort2 = i2;
                c2 = 0;
            }
            String[][] strArr = new String[arrayList.size()][];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                strArr[i4] = (String[]) arrayList.get(i4);
            }
            return strArr;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "name", this.o000OoO + this.o000O00O));
    }

    public int[] OooOOo0(int i) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3 = this.o000O;
        if (hashMap3 != null) {
            return (int[]) hashMap3.get(Integer.valueOf(i));
        }
        boolean z = this.o0000o0;
        if (!z && (hashMap2 = this.o000O0oo) != null) {
            return (int[]) hashMap2.get(Integer.valueOf(i));
        }
        if (z && (hashMap = this.o000O0oO) != null) {
            return (int[]) hashMap.get(Integer.valueOf(i));
        }
        HashMap hashMap4 = this.o000O0oo;
        if (hashMap4 != null) {
            return (int[]) hashMap4.get(Integer.valueOf(i));
        }
        HashMap hashMap5 = this.o000O0oO;
        if (hashMap5 != null) {
            return (int[]) hashMap5.get(Integer.valueOf(i));
        }
        return null;
    }

    public void OooOOoo(byte[] bArr) {
        this.o000 = new HashMap();
        if (bArr == null) {
            this.o000O000 = new o0000(this.o000OoO, false);
        } else {
            this.o000O000 = new o0000((C6675OooO0Oo) new C6671HISPj7KHQ7(bArr));
        }
        try {
            if (this.o000O00.length() > 0) {
                int parseInt = Integer.parseInt(this.o000O00);
                if (parseInt < 0) {
                    throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.font.index.for.1.must.be.positive", this.o000OoO));
                } else if (OooOoo0(4).equals("ttcf")) {
                    this.o000O000.skipBytes(4);
                    int readInt = this.o000O000.readInt();
                    if (parseInt < readInt) {
                        this.o000O000.skipBytes(parseInt * 4);
                        this.o000Oo0 = this.o000O000.readInt();
                    } else {
                        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.font.index.for.1.must.be.between.0.and.2.it.was.3", this.o000OoO, String.valueOf(readInt - 1), String.valueOf(parseInt)));
                    }
                } else {
                    throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("1.is.not.a.valid.ttc.file", this.o000OoO));
                }
            }
            this.o000O000.OooO00o((long) this.o000Oo0);
            int readInt2 = this.o000O000.readInt();
            if (readInt2 != 65536) {
                if (readInt2 != 1330926671) {
                    throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("1.is.not.a.valid.ttf.or.otf.file", this.o000OoO));
                }
            }
            int readUnsignedShort = this.o000O000.readUnsignedShort();
            this.o000O000.skipBytes(6);
            for (int i = 0; i < readUnsignedShort; i++) {
                String OooOoo0 = OooOoo0(4);
                this.o000O000.skipBytes(4);
                this.o000.put(OooOoo0, new int[]{this.o000O000.readInt(), this.o000O000.readInt()});
            }
            int[] iArr = (int[]) this.o000.get("CFF ");
            if (iArr != null) {
                this.o000O0o = true;
                this.o000Ooo = iArr[0];
                this.o000O0O = iArr[1];
            }
            this.o0OoO0o = OooOOO0();
            OooOOo(4);
            String[][] OooOOo = OooOOo(16);
            if (OooOOo.length > 0) {
                this.o000OO0o = OooOOo;
            } else {
                this.o000OO0o = OooOOo(1);
            }
            OooOOo(17);
            if (OooOOo.length <= 0) {
                OooOOo(2);
            }
            OooOO0o();
            if (!this.o0000ooO) {
                OooOO0O();
                OooOoO();
                OooOo0();
                OooOoOO();
                OooOo00();
            }
            if (!this.o0000OoO) {
                this.o000O000.close();
                this.o000O000 = null;
            }
        } catch (Throwable th) {
            if (!this.o0000OoO) {
                this.o000O000.close();
                this.o000O000 = null;
            }
            throw th;
        }
    }

    public final HashMap OooOo() {
        int i;
        HashMap hashMap = new HashMap();
        int readUnsignedShort = this.o000O000.readUnsignedShort();
        this.o000O000.skipBytes(2);
        int readUnsignedShort2 = this.o000O000.readUnsignedShort() / 2;
        this.o000O000.skipBytes(6);
        int[] iArr = new int[readUnsignedShort2];
        for (int i2 = 0; i2 < readUnsignedShort2; i2++) {
            iArr[i2] = this.o000O000.readUnsignedShort();
        }
        this.o000O000.skipBytes(2);
        int[] iArr2 = new int[readUnsignedShort2];
        for (int i3 = 0; i3 < readUnsignedShort2; i3++) {
            iArr2[i3] = this.o000O000.readUnsignedShort();
        }
        int[] iArr3 = new int[readUnsignedShort2];
        for (int i4 = 0; i4 < readUnsignedShort2; i4++) {
            iArr3[i4] = this.o000O000.readUnsignedShort();
        }
        int[] iArr4 = new int[readUnsignedShort2];
        for (int i5 = 0; i5 < readUnsignedShort2; i5++) {
            iArr4[i5] = this.o000O000.readUnsignedShort();
        }
        int i6 = ((readUnsignedShort / 2) - 8) - (readUnsignedShort2 * 4);
        int[] iArr5 = new int[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            iArr5[i7] = this.o000O000.readUnsignedShort();
        }
        for (int i8 = 0; i8 < readUnsignedShort2; i8++) {
            int i9 = iArr2[i8];
            while (i9 <= iArr[i8] && i9 != 65535) {
                int i10 = iArr4[i8];
                if (i10 == 0) {
                    i = iArr3[i8] + i9;
                } else {
                    int i11 = ((((i10 / 2) + i8) - readUnsignedShort2) + i9) - iArr2[i8];
                    if (i11 >= i6) {
                        i9++;
                    } else {
                        i = iArr5[i11] + iArr3[i8];
                    }
                }
                int i12 = 65535 & i;
                hashMap.put(Integer.valueOf((!this.o0000o0 || (65280 & i9) != 61440) ? i9 : i9 & 255), new int[]{i12, OooOOOo(i12)});
                i9++;
            }
        }
        return hashMap;
    }

    public final void OooOo0() {
        int[] iArr = (int[]) this.o000.get("cmap");
        if (iArr != null) {
            this.o000O000.OooO00o((long) iArr[0]);
            this.o000O000.skipBytes(2);
            int readUnsignedShort = this.o000O000.readUnsignedShort();
            this.o0000o0 = false;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < readUnsignedShort; i5++) {
                int readUnsignedShort2 = this.o000O000.readUnsignedShort();
                int readUnsignedShort3 = this.o000O000.readUnsignedShort();
                int readInt = this.o000O000.readInt();
                if (readUnsignedShort2 == 3 && readUnsignedShort3 == 0) {
                    this.o0000o0 = true;
                    i3 = readInt;
                } else if (readUnsignedShort2 == 3 && readUnsignedShort3 == 1) {
                    i2 = readInt;
                } else if (readUnsignedShort2 == 3 && readUnsignedShort3 == 10) {
                    i4 = readInt;
                }
                if (readUnsignedShort2 == 1 && readUnsignedShort3 == 0) {
                    i = readInt;
                }
            }
            if (i > 0) {
                this.o000O000.OooO00o((long) (iArr[0] + i));
                int readUnsignedShort4 = this.o000O000.readUnsignedShort();
                if (readUnsignedShort4 == 0) {
                    this.o000O0oO = OooOo0o();
                } else if (readUnsignedShort4 == 4) {
                    this.o000O0oO = OooOo();
                } else if (readUnsignedShort4 == 6) {
                    this.o000O0oO = OooOoO0();
                }
            }
            if (i2 > 0) {
                this.o000O000.OooO00o((long) (iArr[0] + i2));
                if (this.o000O000.readUnsignedShort() == 4) {
                    this.o000O0oo = OooOo();
                }
            }
            if (i3 > 0) {
                this.o000O000.OooO00o((long) (iArr[0] + i3));
                if (this.o000O000.readUnsignedShort() == 4) {
                    this.o000O0oO = OooOo();
                }
            }
            if (i4 > 0) {
                this.o000O000.OooO00o((long) (iArr[0] + i4));
                int readUnsignedShort5 = this.o000O000.readUnsignedShort();
                if (readUnsignedShort5 == 0) {
                    this.o000O = OooOo0o();
                } else if (readUnsignedShort5 == 4) {
                    this.o000O = OooOo();
                } else if (readUnsignedShort5 == 6) {
                    this.o000O = OooOoO0();
                } else if (readUnsignedShort5 == 12) {
                    HashMap hashMap = new HashMap();
                    this.o000O000.skipBytes(2);
                    this.o000O000.readInt();
                    this.o000O000.skipBytes(4);
                    int readInt2 = this.o000O000.readInt();
                    for (int i6 = 0; i6 < readInt2; i6++) {
                        int readInt3 = this.o000O000.readInt();
                        int readInt4 = this.o000O000.readInt();
                        for (int readInt5 = this.o000O000.readInt(); readInt5 <= readInt3; readInt5++) {
                            hashMap.put(Integer.valueOf(readInt5), new int[]{readInt4, OooOOOo(readInt4)});
                            readInt4++;
                        }
                    }
                    this.o000O = hashMap;
                }
            }
        } else {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "cmap", this.o000OoO + this.o000O00O));
        }
    }

    public final void OooOo00() {
        int[] iArr;
        int[] iArr2 = (int[]) this.o000.get(TtmlNode.TAG_HEAD);
        if (iArr2 != null) {
            int i = 0;
            this.o000O000.OooO00o((long) (iArr2[0] + 51));
            boolean z = this.o000O000.readUnsignedShort() == 0;
            int[] iArr3 = (int[]) this.o000.get("loca");
            if (iArr3 != null) {
                this.o000O000.OooO00o((long) iArr3[0]);
                if (z) {
                    int i2 = iArr3[1] / 2;
                    iArr = new int[i2];
                    for (int i3 = 0; i3 < i2; i3++) {
                        iArr[i3] = this.o000O000.readUnsignedShort() * 2;
                    }
                } else {
                    int i4 = iArr3[1] / 4;
                    iArr = new int[i4];
                    for (int i5 = 0; i5 < i4; i5++) {
                        iArr[i5] = this.o000O000.readInt();
                    }
                }
                int[] iArr4 = (int[]) this.o000.get("glyf");
                if (iArr4 != null) {
                    int i6 = iArr4[0];
                    this.o000O0o0 = new int[(iArr.length - 1)][];
                    while (i < iArr.length - 1) {
                        int i7 = iArr[i];
                        int i8 = i + 1;
                        if (i7 != iArr[i8]) {
                            this.o000O000.OooO00o((long) (i7 + i6 + 2));
                            int[][] iArr5 = this.o000O0o0;
                            o000OO o000oo = this.o000O0;
                            iArr5[i] = new int[]{(this.o000O000.readShort() * 1000) / o000oo.HISPj7KHQ7, (this.o000O000.readShort() * 1000) / o000oo.HISPj7KHQ7, (this.o000O000.readShort() * 1000) / o000oo.HISPj7KHQ7, (this.o000O000.readShort() * 1000) / o000oo.HISPj7KHQ7};
                        }
                        i = i8;
                    }
                    return;
                }
                throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "glyf", this.o000OoO + this.o000O00O));
            }
            return;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", TtmlNode.TAG_HEAD, this.o000OoO + this.o000O00O));
    }

    public final byte[] OooOo0O() {
        o0000 o0000 = new o0000(this.o000O000);
        int i = this.o000O0O;
        byte[] bArr = new byte[i];
        try {
            o0000.DxDJysLV5r();
            o0000.OooO00o((long) this.o000Ooo);
            o0000.readFully(bArr, 0, i);
            return bArr;
        } finally {
            try {
                o0000.close();
            } catch (Exception unused) {
            }
        }
    }

    public final HashMap OooOo0o() {
        HashMap hashMap = new HashMap();
        this.o000O000.skipBytes(4);
        for (int i = 0; i < 256; i++) {
            int readUnsignedByte = this.o000O000.readUnsignedByte();
            hashMap.put(Integer.valueOf(i), new int[]{readUnsignedByte, OooOOOo(readUnsignedByte)});
        }
        return hashMap;
    }

    public final void OooOoO() {
        int[] iArr = (int[]) this.o000.get("hmtx");
        if (iArr != null) {
            this.o000O000.OooO00o((long) iArr[0]);
            o0000O o0000o = this.o000O0Oo;
            this.o000O0O0 = new int[o0000o.cWbN6pumKk];
            for (int i = 0; i < o0000o.cWbN6pumKk; i++) {
                int[] iArr2 = this.o000O0O0;
                o000OO o000oo = this.o000O0;
                iArr2[i] = (this.o000O000.readUnsignedShort() * 1000) / o000oo.HISPj7KHQ7;
                int readShort = (this.o000O000.readShort() * 1000) / o000oo.HISPj7KHQ7;
            }
            return;
        }
        throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("table.1.does.not.exist.in.2", "hmtx", this.o000OoO + this.o000O00O));
    }

    public final HashMap OooOoO0() {
        HashMap hashMap = new HashMap();
        this.o000O000.skipBytes(4);
        int readUnsignedShort = this.o000O000.readUnsignedShort();
        int readUnsignedShort2 = this.o000O000.readUnsignedShort();
        for (int i = 0; i < readUnsignedShort2; i++) {
            int readUnsignedShort3 = this.o000O000.readUnsignedShort();
            hashMap.put(Integer.valueOf(i + readUnsignedShort), new int[]{readUnsignedShort3, OooOOOo(readUnsignedShort3)});
        }
        return hashMap;
    }

    public final void OooOoOO() {
        int[] iArr = (int[]) this.o000.get("kern");
        if (iArr != null) {
            this.o000O000.OooO00o((long) (iArr[0] + 2));
            int readUnsignedShort = this.o000O000.readUnsignedShort();
            int i = iArr[0] + 4;
            int i2 = 0;
            for (int i3 = 0; i3 < readUnsignedShort; i3++) {
                i += i2;
                this.o000O000.OooO00o((long) i);
                this.o000O000.skipBytes(2);
                i2 = this.o000O000.readUnsignedShort();
                if ((this.o000O000.readUnsignedShort() & 65527) == 1) {
                    int readUnsignedShort2 = this.o000O000.readUnsignedShort();
                    this.o000O000.skipBytes(6);
                    for (int i4 = 0; i4 < readUnsignedShort2; i4++) {
                        this.o000OO00.BsUTWEAMAI(this.o000O000.readInt(), (this.o000O000.readShort() * 1000) / this.o000O0.HISPj7KHQ7);
                    }
                }
            }
        }
    }

    public final String OooOoo(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = i / 2;
        for (int i3 = 0; i3 < i2; i3++) {
            stringBuffer.append(this.o000O000.readChar());
        }
        return stringBuffer.toString();
    }

    public final String OooOoo0(int i) {
        o0000 o0000 = this.o000O000;
        o0000.getClass();
        byte[] bArr = new byte[i];
        o0000.readFully(bArr, 0, i);
        try {
            return new String(bArr, "Cp1252");
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final String OyIbF7L6XB() {
        return this.o0OoO0o;
    }

    public final float SJowARcXwM(float f, int i) {
        float f2;
        int i2;
        o0000O o0000o = this.o000O0Oo;
        o0000OO0 o0000oo0 = this.o000OO0O;
        o000OO o000oo = this.o000O0;
        switch (i) {
            case 1:
                f2 = ((float) o0000oo0.OooO0OO) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 2:
                f2 = ((float) o0000oo0.OooO0o0) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 3:
                f2 = ((float) o0000oo0.OooO0Oo) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 4:
                return (float) this.o000OOO;
            case 5:
                return (f * ((float) o000oo.Wja3o2vx62)) / ((float) o000oo.HISPj7KHQ7);
            case 6:
                return (f * ((float) o000oo.eyd3OXAZgV)) / ((float) o000oo.HISPj7KHQ7);
            case 7:
                return (f * ((float) o000oo.DxDJysLV5r)) / ((float) o000oo.HISPj7KHQ7);
            case 8:
                return (f * ((float) o000oo.BsUTWEAMAI)) / ((float) o000oo.HISPj7KHQ7);
            case 9:
                return (f * ((float) o0000o.HISPj7KHQ7)) / ((float) o000oo.HISPj7KHQ7);
            case 10:
                return (f * ((float) o0000o.Wja3o2vx62)) / ((float) o000oo.HISPj7KHQ7);
            case 11:
                return (f * ((float) o0000o.eyd3OXAZgV)) / ((float) o000oo.HISPj7KHQ7);
            case 12:
                return (f * ((float) o0000o.DxDJysLV5r)) / ((float) o000oo.HISPj7KHQ7);
            case 13:
                f2 = ((float) (this.o000OOoO - (this.o000Oo00 / 2))) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 14:
                f2 = ((float) this.o000Oo00) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 15:
                f2 = ((float) o0000oo0.OyIbF7L6XB) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 16:
                f2 = ((float) o0000oo0.SJowARcXwM) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 17:
                f2 = ((float) o0000oo0.DxDJysLV5r) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 18:
                f2 = ((float) (-o0000oo0.BsUTWEAMAI)) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 19:
                f2 = ((float) o0000oo0.R7N8DF4OVS) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 20:
                f2 = ((float) o0000oo0.cWbN6pumKk) * f;
                i2 = o000oo.HISPj7KHQ7;
                break;
            case 21:
                return (float) o0000oo0.HISPj7KHQ7;
            case 22:
                return (float) o0000oo0.Wja3o2vx62;
            default:
                return 0.0f;
        }
        return f2 / ((float) i2);
    }

    public final String[][] cWbN6pumKk() {
        return this.o000OO0o;
    }
}
