package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.pdf.HISPj7KHQ7;
import com.itextpdf.text.pdf.PRStream;
import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.PdfRectangle;
import com.itextpdf.text.pdf.PdfStream;
import oOOO0O0O.o0oo0ooo.C6641OooO0OO;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.Ooooooo  reason: case insensitive filesystem */
public final class C6754Ooooooo extends C6762o00000Oo {
    public boolean o000O0O;
    public C6761o000000o o000O0o;
    public int o000Ooo;

    public static void o0OOO0o() {
        throw new RuntimeException(C6665HISPj7KHQ7.Wja3o2vx62("content.can.not.be.added.to.a.pdfimportedpage", new Object[0]));
    }

    public final o000oOoO OooOOoo() {
        o0OOO0o();
        throw null;
    }

    public final void OoooO() {
        o0OOO0o();
        throw null;
    }

    public final void OoooOOo(HISPj7KHQ7 hISPj7KHQ7, float f) {
        o0OOO0o();
        throw null;
    }

    public final void cWbN6pumKk(C6641OooO0OO oooO0OO, float f, float f2, float f3, float f4, float f5, float f6) {
        o0OOO0o();
        throw null;
    }

    public final void o000oOoO() {
        o0OOO0o();
        throw null;
    }

    public final PdfStream o00oO0o(int i) {
        byte[] bArr;
        C6761o000000o o000000o = this.o000O0o;
        o000000O o000000o2 = o000000o.Wja3o2vx62;
        int i2 = this.o000Ooo;
        PdfDictionary OooO0OO = o000000o2.OooO0OO(i2);
        o000000o2.OyIbF7L6XB.BsUTWEAMAI(i2);
        PdfName pdfName = PdfName.CONTENTS;
        PdfObject OooO0oO = o000000O.OooO0oO(OooO0OO.get(pdfName));
        PdfDictionary pdfDictionary = new PdfDictionary();
        int i3 = 0;
        if (OooO0oO != null) {
            bArr = null;
            if (OooO0oO.isStream()) {
                pdfDictionary.putAll((PRStream) OooO0oO);
            } else {
                PdfDictionary OooO0OO2 = o000000o2.OooO0OO(i2);
                o000000o2.OyIbF7L6XB.BsUTWEAMAI(i2);
                if (OooO0OO2 != null) {
                    PdfObject OooO0oO2 = o000000O.OooO0oO(OooO0OO2.get(pdfName));
                    if (OooO0oO2 == null) {
                        bArr = new byte[0];
                    } else {
                        C6730Oooo0O0 oooo0O0 = o000000o2.OooOO0;
                        long DxDJysLV5r = oooo0O0 == null ? -1 : oooo0O0.DxDJysLV5r();
                        boolean isStream = OooO0oO2.isStream();
                        o0000 o0000 = o000000o.eyd3OXAZgV;
                        if (isStream) {
                            PRStream pRStream = (PRStream) OooO0oO2;
                            bArr = o000000O.cWbN6pumKk(o000000O.OooOO0(pRStream, o0000), pRStream, C6714OooOo0.Wja3o2vx62());
                        } else if (OooO0oO2.isArray()) {
                            PdfArray pdfArray = (PdfArray) OooO0oO2;
                            C6731Oooo0OO oooo0OO = new C6731Oooo0OO();
                            while (i3 < pdfArray.size()) {
                                PdfObject OooO0oO3 = o000000O.OooO0oO(pdfArray.getPdfObject(i3));
                                if (OooO0oO3 != null && OooO0oO3.isStream()) {
                                    PRStream pRStream2 = (PRStream) OooO0oO3;
                                    byte[] cWbN6pumKk = o000000O.cWbN6pumKk(o000000O.OooOO0(pRStream2, o0000), pRStream2, C6714OooOo0.Wja3o2vx62());
                                    if (oooo0O0 != null && DxDJysLV5r < oooo0O0.DxDJysLV5r()) {
                                        oooo0OO.Wja3o2vx62(oooo0O0.BsUTWEAMAI());
                                    }
                                    oooo0OO.write(cWbN6pumKk);
                                    if (i3 != pdfArray.size() - 1) {
                                        oooo0OO.write(10);
                                    }
                                }
                                i3++;
                            }
                            bArr = oooo0OO.toByteArray();
                        } else {
                            bArr = new byte[0];
                        }
                    }
                }
            }
        } else {
            bArr = new byte[0];
        }
        PdfName pdfName2 = PdfName.RESOURCES;
        pdfDictionary.put(pdfName2, o000000O.OooO0oO(OooO0OO.get(pdfName2)));
        pdfDictionary.put(PdfName.TYPE, PdfName.XOBJECT);
        pdfDictionary.put(PdfName.SUBTYPE, PdfName.FORM);
        C6754Ooooooo ooooooo = (C6754Ooooooo) o000000o.DxDJysLV5r.get(Integer.valueOf(i2));
        pdfDictionary.put(PdfName.BBOX, new PdfRectangle(ooooooo.o0000oO0));
        PdfArray pdfArray2 = ooooooo.o0000oOO;
        if (pdfArray2 == null) {
            pdfDictionary.put(PdfName.MATRIX, C6761o000000o.SJowARcXwM);
        } else {
            pdfDictionary.put(PdfName.MATRIX, pdfArray2);
        }
        pdfDictionary.put(PdfName.FORMTYPE, C6761o000000o.OyIbF7L6XB);
        if (bArr == null) {
            return new PRStream((PRStream) OooO0oO, pdfDictionary);
        }
        PRStream pRStream3 = new PRStream(o000000o2, bArr, i);
        pRStream3.putAll(pdfDictionary);
        return pRStream3;
    }

    public final PdfObject o0ooOO0() {
        o000000O o000000o = this.o000O0o.Wja3o2vx62;
        int i = this.o000Ooo;
        PdfDictionary OooO0OO = o000000o.OooO0OO(i);
        o000000o.OyIbF7L6XB.BsUTWEAMAI(i);
        return o000000O.OooO0oO(OooO0OO.get(PdfName.RESOURCES));
    }
}
