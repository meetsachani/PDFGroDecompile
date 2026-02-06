package com.itextpdf.text.pdf.parser;

import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import java.util.ArrayList;
import java.util.List;

class PdfContentStreamProcessor$ResourceDictionary extends PdfDictionary {
    private final List<PdfDictionary> resourcesStack = new ArrayList();

    public PdfObject getDirectObject(PdfName pdfName) {
        PdfObject directObject;
        for (int size = this.resourcesStack.size() - 1; size >= 0; size--) {
            PdfDictionary pdfDictionary = this.resourcesStack.get(size);
            if (pdfDictionary != null && (directObject = pdfDictionary.getDirectObject(pdfName)) != null) {
                return directObject;
            }
        }
        return super.getDirectObject(pdfName);
    }

    public void pop() {
        List<PdfDictionary> list = this.resourcesStack;
        list.remove(list.size() - 1);
    }

    public void push(PdfDictionary pdfDictionary) {
        this.resourcesStack.add(pdfDictionary);
    }
}
