package oOOO0O0O.o0ooOO0o;

import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;

/* renamed from: oOOO0O0O.o0ooOO0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6801Wja3o2vx62 {
    private static final int viewerPreferencesMask = 16773120;
    private int pageLayoutAndMode = 0;
    private PdfDictionary viewerPreferences = new PdfDictionary();

    static {
        PdfName pdfName = PdfName._3D;
        PdfName pdfName2 = PdfName._3D;
        PdfName pdfName3 = PdfName._3D;
        PdfName pdfName4 = PdfName._3D;
        PdfName pdfName5 = PdfName._3D;
        PdfName pdfName6 = PdfName._3D;
        PdfName pdfName7 = PdfName._3D;
        PdfName pdfName8 = PdfName._3D;
        PdfName pdfName9 = PdfName._3D;
        PdfName pdfName10 = PdfName._3D;
        PdfName pdfName11 = PdfName._3D;
        PdfName pdfName12 = PdfName._3D;
        PdfName pdfName13 = PdfName._3D;
        PdfName pdfName14 = PdfName._3D;
        PdfName pdfName15 = PdfName._3D;
        PdfName pdfName16 = PdfName._3D;
        PdfName pdfName17 = PdfName._3D;
        PdfName pdfName18 = PdfName._3D;
        PdfName pdfName19 = PdfName._3D;
        PdfName pdfName20 = PdfName._3D;
        PdfName pdfName21 = PdfName._3D;
        PdfName pdfName22 = PdfName._3D;
        PdfName pdfName23 = PdfName._3D;
        PdfName pdfName24 = PdfName._3D;
        PdfName pdfName25 = PdfName._3D;
        PdfName pdfName26 = PdfName._3D;
        PdfName pdfName27 = PdfName._3D;
        PdfName pdfName28 = PdfName._3D;
        PdfName pdfName29 = PdfName._3D;
        PdfName pdfName30 = PdfName._3D;
        PdfName pdfName31 = PdfName._3D;
        PdfName pdfName32 = PdfName._3D;
        PdfName pdfName33 = PdfName._3D;
    }

    public final void HISPj7KHQ7(PdfDictionary pdfDictionary) {
        PdfName pdfName = PdfName.PAGELAYOUT;
        pdfDictionary.remove(pdfName);
        int i = this.pageLayoutAndMode;
        if ((i & 1) != 0) {
            pdfDictionary.put(pdfName, PdfName.SINGLEPAGE);
        } else if ((i & 2) != 0) {
            pdfDictionary.put(pdfName, PdfName.ONECOLUMN);
        } else if ((i & 4) != 0) {
            pdfDictionary.put(pdfName, PdfName.TWOCOLUMNLEFT);
        } else if ((i & 8) != 0) {
            pdfDictionary.put(pdfName, PdfName.TWOCOLUMNRIGHT);
        } else if ((i & 16) != 0) {
            pdfDictionary.put(pdfName, PdfName.TWOPAGELEFT);
        } else if ((i & 32) != 0) {
            pdfDictionary.put(pdfName, PdfName.TWOPAGERIGHT);
        }
        PdfName pdfName2 = PdfName.PAGEMODE;
        pdfDictionary.remove(pdfName2);
        int i2 = this.pageLayoutAndMode;
        if ((i2 & 64) != 0) {
            pdfDictionary.put(pdfName2, PdfName.USENONE);
        } else if ((i2 & 128) != 0) {
            pdfDictionary.put(pdfName2, PdfName.USEOUTLINES);
        } else if ((i2 & 256) != 0) {
            pdfDictionary.put(pdfName2, PdfName.USETHUMBS);
        } else if ((i2 & 512) != 0) {
            pdfDictionary.put(pdfName2, PdfName.FULLSCREEN);
        } else if ((i2 & 1024) != 0) {
            pdfDictionary.put(pdfName2, PdfName.USEOC);
        } else if ((i2 & 2048) != 0) {
            pdfDictionary.put(pdfName2, PdfName.USEATTACHMENTS);
        }
        PdfName pdfName3 = PdfName.VIEWERPREFERENCES;
        pdfDictionary.remove(pdfName3);
        if (this.viewerPreferences.size() > 0) {
            pdfDictionary.put(pdfName3, this.viewerPreferences);
        }
    }
}
