package com.itextpdf.text.pdf;

import oOOO0O0O.o0ooO0OO.C6762o00000Oo;
import oOOO0O0O.o0ooO0OO.o00Oo0;

public class PdfFormXObject extends PdfStream {
    public static final PdfLiteral MATRIX = new PdfLiteral("[1 0 0 1 0 0]");
    public static final PdfNumber ONE = new PdfNumber(1);
    public static final PdfNumber ZERO = new PdfNumber(0);

    public PdfFormXObject(C6762o00000Oo o00000oo, int i) {
        put(PdfName.TYPE, PdfName.XOBJECT);
        put(PdfName.SUBTYPE, PdfName.FORM);
        put(PdfName.RESOURCES, o00000oo.o0ooOO0());
        put(PdfName.BBOX, new PdfRectangle(o00000oo.o0000oO0));
        put(PdfName.FORMTYPE, ONE);
        o00Oo0 o00oo0 = o00000oo.o0000oo0;
        if (o00oo0 != null) {
            put(PdfName.OC, o00oo0.getRef());
        }
        PdfTransparencyGroup pdfTransparencyGroup = o00000oo.o0000oOo;
        if (pdfTransparencyGroup != null) {
            put(PdfName.GROUP, pdfTransparencyGroup);
        }
        PdfArray pdfArray = o00000oo.o0000oOO;
        if (pdfArray == null) {
            put(PdfName.MATRIX, MATRIX);
        } else {
            put(PdfName.MATRIX, pdfArray);
        }
        o00000oo.Oooo0oo();
        byte[] OooOOOo = o00000oo.o0000OO0.OooOOOo();
        this.bytes = OooOOOo;
        put(PdfName.LENGTH, new PdfNumber(OooOOOo.length));
        if (o00000oo.oo000o() != null) {
            putAll(o00000oo.oo000o());
        }
        flateCompress(i);
    }
}
