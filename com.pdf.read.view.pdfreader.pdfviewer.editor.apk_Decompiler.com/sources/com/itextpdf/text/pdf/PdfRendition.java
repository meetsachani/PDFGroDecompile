package com.itextpdf.text.pdf;

import java.io.IOException;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class PdfRendition extends PdfDictionary {
    public PdfRendition(String str, PdfFileSpecification pdfFileSpecification, String str2) throws IOException {
        put(PdfName.S, new PdfName("MR"));
        put(PdfName.N, new PdfString(C0810OooO0o.OooO0o("Rendition for ", str)));
        put(PdfName.C, new PdfMediaClipData(str, pdfFileSpecification, str2));
    }
}
