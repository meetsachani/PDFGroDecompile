package com.artifex.solib;

import com.artifex.mupdf.fitz.Cookie;

public class f extends SORender {
    private Cookie a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3675b = false;

    public f(Cookie cookie) {
        super(0);
        this.a = cookie;
    }

    public void abort() {
        Cookie cookie = this.a;
        if (cookie != null) {
            cookie.abort();
            this.f3675b = true;
        }
    }

    public void destroy() {
    }

    public void finalize() throws Throwable {
    }
}
