package com.itextpdf.text.pdf;

import oOOO0O0O.o0ooO00.C6665HISPj7KHQ7;

public class PdfVisibilityExpression extends PdfArray {
    public static final int AND = 1;
    public static final int NOT = -1;
    public static final int OR = 0;

    public PdfVisibilityExpression(int i) {
        if (i == -1) {
            super.add((PdfObject) PdfName.NOT);
        } else if (i == 0) {
            super.add((PdfObject) PdfName.OR);
        } else if (i == 1) {
            super.add((PdfObject) PdfName.AND);
        } else {
            throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.ve.value", new Object[0]));
        }
    }

    public void add(int i, PdfObject pdfObject) {
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.ve.value", new Object[0]));
    }

    public void addFirst(PdfObject pdfObject) {
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.ve.value", new Object[0]));
    }

    public boolean add(PdfObject pdfObject) {
        if (pdfObject instanceof PdfLayer) {
            return super.add((PdfObject) ((PdfLayer) pdfObject).getRef());
        }
        if (pdfObject instanceof PdfVisibilityExpression) {
            return super.add(pdfObject);
        }
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.ve.value", new Object[0]));
    }

    public boolean add(float[] fArr) {
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.ve.value", new Object[0]));
    }

    public boolean add(int[] iArr) {
        throw new IllegalArgumentException(C6665HISPj7KHQ7.Wja3o2vx62("illegal.ve.value", new Object[0]));
    }
}
