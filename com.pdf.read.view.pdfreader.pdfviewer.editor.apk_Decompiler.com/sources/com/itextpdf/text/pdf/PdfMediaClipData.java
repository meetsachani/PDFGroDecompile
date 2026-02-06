package com.itextpdf.text.pdf;

import java.io.IOException;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;

public class PdfMediaClipData extends PdfDictionary {
    public PdfMediaClipData(String str, PdfFileSpecification pdfFileSpecification, String str2) throws IOException {
        put(PdfName.TYPE, new PdfName("MediaClip"));
        put(PdfName.S, new PdfName("MCD"));
        put(PdfName.N, new PdfString(C0810OooO0o.OooO0o("Media clip for ", str)));
        put(new PdfName("CT"), new PdfString(str2));
        PdfDictionary pdfDictionary = new PdfDictionary();
        pdfDictionary.put(new PdfName("TF"), new PdfString("TEMPACCESS"));
        put(new PdfName(C8026OyIbF7L6XB.OooO0Oo), pdfDictionary);
        put(PdfName.D, pdfFileSpecification.getReference());
    }
}
