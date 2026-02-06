package com.inmobi.media;

import java.util.Map;

/* renamed from: com.inmobi.media.qb  reason: case insensitive filesystem */
public final class C5981qb {
    public C5859i9 a;

    /* renamed from: b  reason: collision with root package name */
    public Map f4559b;
    public byte[] c;
    public Integer d;
    public int e;

    public final String toString() {
        return "STATUS_CODE:" + this.d + " | ERROR:" + this.a + " | HEADERS:" + this.f4559b + " | RESPONSE: " + C5874j9.a(this.c);
    }
}
