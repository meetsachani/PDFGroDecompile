package com.mbridge.msdk.click.entity;

import androidx.annotation.NonNull;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class a {
    public String a;

    /* renamed from: b  reason: collision with root package name */
    public String f5437b;
    public String c;
    public String d;
    public int e;
    public int f;
    public String g;
    public String h;

    public String a() {
        return "statusCode=" + this.f + ", location=" + this.a + ", contentType=" + this.f5437b + ", contentLength=" + this.e + ", contentEncoding=" + this.c + ", referer=" + this.d;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ClickResponseHeader{location='");
        sb.append(this.a);
        sb.append("', contentType='");
        sb.append(this.f5437b);
        sb.append("', contentEncoding='");
        sb.append(this.c);
        sb.append("', referer='");
        sb.append(this.d);
        sb.append("', contentLength=");
        sb.append(this.e);
        sb.append(", statusCode=");
        sb.append(this.f);
        sb.append(", url='");
        sb.append(this.g);
        sb.append("', exception='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.h, "'}");
    }
}
