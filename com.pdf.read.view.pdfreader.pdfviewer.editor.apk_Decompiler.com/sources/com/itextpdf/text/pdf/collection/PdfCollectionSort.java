package com.itextpdf.text.pdf.collection;

import com.itextpdf.text.pdf.PdfArray;
import com.itextpdf.text.pdf.PdfBoolean;
import com.itextpdf.text.pdf.PdfDictionary;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

public class PdfCollectionSort extends PdfDictionary {
    public PdfCollectionSort(String str) {
        super(PdfName.COLLECTIONSORT);
        put(PdfName.S, new PdfName(str));
    }

    public void setSortOrder(boolean z) {
        if (get(PdfName.S) instanceof PdfName) {
            put(PdfName.A, new PdfBoolean(z));
            return;
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("you.have.to.define.a.boolean.array.for.this.collection.sort.dictionary", new Object[0]));
    }

    public PdfCollectionSort(String[] strArr) {
        super(PdfName.COLLECTIONSORT);
        PdfArray pdfArray = new PdfArray();
        for (String pdfName : strArr) {
            pdfArray.add((PdfObject) new PdfName(pdfName));
        }
        put(PdfName.S, pdfArray);
    }

    public void setSortOrder(boolean[] zArr) {
        PdfObject pdfObject = get(PdfName.S);
        if (!(pdfObject instanceof PdfArray)) {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("you.need.a.single.boolean.for.this.collection.sort.dictionary", new Object[0]));
        } else if (((PdfArray) pdfObject).size() == zArr.length) {
            PdfArray pdfArray = new PdfArray();
            for (boolean pdfBoolean : zArr) {
                pdfArray.add((PdfObject) new PdfBoolean(pdfBoolean));
            }
            put(PdfName.A, pdfArray);
        } else {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("the.number.of.booleans.in.this.array.doesn.t.correspond.with.the.number.of.fields", new Object[0]));
        }
    }
}
