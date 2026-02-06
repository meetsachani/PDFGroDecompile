package com.mbridge.msdk.mbsignalcommon.windvane;

public enum d {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    PNG("png", "image/png"),
    WEBP("webp", "image/webp"),
    GIF("gif", "image/gif"),
    HTM("htm", "text/html"),
    HTML("html", "text/html");
    
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f5751b;

    private d(String str, String str2) {
        this.a = str;
        this.f5751b = str2;
    }

    public String b() {
        return this.f5751b;
    }

    public String c() {
        return this.a;
    }
}
