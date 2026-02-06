package com.artifex.mupdf.fitz;

public class PDFGraftMap {
    private long pointer;

    static {
        Context.init();
    }

    private PDFGraftMap(long j) {
        this.pointer = j;
    }

    public void destroy() {
        finalize();
        this.pointer = 0;
    }

    public native void finalize();

    public native PDFObject graftObject(PDFObject pDFObject);
}
