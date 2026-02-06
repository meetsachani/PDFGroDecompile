package com.artifex.mupdf.fitz;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Link {
    public Rect bounds;
    public int page;
    public String uri;

    public Link(Rect rect, int i, String str) {
        this.bounds = rect;
        this.page = i;
        this.uri = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Link(b=");
        sb.append(this.bounds);
        sb.append(",page=");
        sb.append(this.page);
        sb.append(",uri=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.uri, ")");
    }
}
