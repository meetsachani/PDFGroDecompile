package com.itextpdf.text.pdf;

import oOOO0O0O.o0oo0ooo.C6637HISPj7KHQ7;

class PdfColor extends PdfArray {
    public PdfColor(int i, int i2, int i3) {
        super((PdfObject) new PdfNumber(((double) (i & 255)) / 255.0d));
        add((PdfObject) new PdfNumber(((double) (i2 & 255)) / 255.0d));
        add((PdfObject) new PdfNumber(((double) (i3 & 255)) / 255.0d));
    }

    public PdfColor(C6637HISPj7KHQ7 hISPj7KHQ7) {
        this(hISPj7KHQ7.DxDJysLV5r(), hISPj7KHQ7.eyd3OXAZgV(), hISPj7KHQ7.Wja3o2vx62());
    }
}
