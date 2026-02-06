package com.itextpdf.text.pdf;

import com.itextpdf.text.DocumentException;
import java.util.HashMap;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

public class PdfPage extends PdfDictionary {
    public static final PdfNumber INVERTEDPORTRAIT = new PdfNumber(180);
    public static final PdfNumber LANDSCAPE = new PdfNumber(90);
    public static final PdfNumber PORTRAIT = new PdfNumber(0);
    public static final PdfNumber SEASCAPE = new PdfNumber(270);
    private static final PdfName[] boxNames = {PdfName.CROPBOX, PdfName.TRIMBOX, PdfName.ARTBOX, PdfName.BLEEDBOX};
    private static final String[] boxStrings = {"crop", "trim", "art", "bleed"};
    PdfRectangle mediaBox;

    public PdfPage(PdfRectangle pdfRectangle, HashMap<String, PdfRectangle> hashMap, PdfDictionary pdfDictionary, int i) throws DocumentException {
        super(PdfDictionary.PAGE);
        this.mediaBox = pdfRectangle;
        if (pdfRectangle == null || (pdfRectangle.width() <= 14400.0f && pdfRectangle.height() <= 14400.0f)) {
            put(PdfName.MEDIABOX, pdfRectangle);
            put(PdfName.RESOURCES, pdfDictionary);
            if (i != 0) {
                put(PdfName.ROTATE, new PdfNumber(i));
            }
            int i2 = 0;
            while (true) {
                String[] strArr = boxStrings;
                if (i2 < strArr.length) {
                    PdfObject pdfObject = hashMap.get(strArr[i2]);
                    if (pdfObject != null) {
                        put(boxNames[i2], pdfObject);
                    }
                    i2++;
                } else {
                    return;
                }
            }
        } else {
            throw new DocumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.page.size.must.be.smaller.than.14400.by.14400.its.1.by.2", Float.valueOf(pdfRectangle.width()), Float.valueOf(pdfRectangle.height())));
        }
    }

    public void add(PdfIndirectReference pdfIndirectReference) {
        put(PdfName.CONTENTS, pdfIndirectReference);
    }

    public PdfRectangle getMediaBox() {
        return this.mediaBox;
    }

    public boolean isParent() {
        return false;
    }

    public PdfRectangle rotateMediaBox() {
        PdfRectangle rotate = this.mediaBox.rotate();
        this.mediaBox = rotate;
        put(PdfName.MEDIABOX, rotate);
        return this.mediaBox;
    }

    public PdfPage(PdfRectangle pdfRectangle, HashMap<String, PdfRectangle> hashMap, PdfDictionary pdfDictionary) throws DocumentException {
        this(pdfRectangle, hashMap, pdfDictionary, 0);
    }
}
