package com.itextpdf.text.pdf;

import java.io.IOException;
import java.io.OutputStream;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;

public class PdfWriter$PdfTrailer extends PdfDictionary {
    long offset;

    public PdfWriter$PdfTrailer(int i, long j, PdfIndirectReference pdfIndirectReference, PdfIndirectReference pdfIndirectReference2, PdfIndirectReference pdfIndirectReference3, PdfObject pdfObject, long j2) {
        this.offset = j;
        put(PdfName.SIZE, new PdfNumber(i));
        put(PdfName.ROOT, pdfIndirectReference);
        if (pdfIndirectReference2 != null) {
            put(PdfName.INFO, pdfIndirectReference2);
        }
        if (pdfIndirectReference3 != null) {
            put(PdfName.ENCRYPT, pdfIndirectReference3);
        }
        if (pdfObject != null) {
            put(PdfName.ID, pdfObject);
        }
        if (j2 > 0) {
            put(PdfName.PREV, new PdfNumber(j2));
        }
    }

    public void toPdf(SJowARcXwM sJowARcXwM, OutputStream outputStream) throws IOException {
        SJowARcXwM.OooOOOO(sJowARcXwM, 8, this);
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS("trailer\n"));
        super.toPdf((SJowARcXwM) null, outputStream);
        outputStream.write(10);
        SJowARcXwM.Oooo0O0(outputStream);
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS("startxref\n"));
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(String.valueOf(this.offset)));
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS("\n%%EOF\n"));
    }
}
