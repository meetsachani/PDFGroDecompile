package com.itextpdf.text.pdf;

class PdfResources extends PdfDictionary {
    public void add(PdfName pdfName, PdfDictionary pdfDictionary) {
        if (pdfDictionary.size() != 0) {
            PdfDictionary asDict = getAsDict(pdfName);
            if (asDict == null) {
                put(pdfName, pdfDictionary);
            } else {
                asDict.putAll(pdfDictionary);
            }
        }
    }
}
