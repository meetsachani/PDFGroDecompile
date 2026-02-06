package com.artifex.mupdf.fitz;

public class DisplayList {
    private long pointer;

    static {
        Context.init();
    }

    private DisplayList(long j) {
        this.pointer = j;
    }

    private native long newNative(Rect rect);

    public void destroy() {
        finalize();
        this.pointer = 0;
    }

    public native void finalize();

    public void run(Device device, Matrix matrix, Cookie cookie) {
        run(device, matrix, (Rect) null, cookie);
    }

    public native void run(Device device, Matrix matrix, Rect rect, Cookie cookie);

    public native Quad[] search(String str);

    public native Pixmap toPixmap(Matrix matrix, ColorSpace colorSpace, boolean z);

    public StructuredText toStructuredText() {
        return toStructuredText((String) null);
    }

    public native StructuredText toStructuredText(String str);

    public DisplayList(Rect rect) {
        this.pointer = newNative(rect);
    }
}
