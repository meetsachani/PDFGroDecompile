package com.inmobi.media;

import java.util.Map;

/* renamed from: com.inmobi.media.m9  reason: case insensitive filesystem */
public final class C5919m9 {
    public String a;

    /* renamed from: b  reason: collision with root package name */
    public byte[] f4534b;
    public C5859i9 c;
    public int d;
    public Map e;

    public final String a() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        String a2 = C5874j9.a(this.f4534b);
        this.a = a2;
        return a2;
    }

    public final boolean b() {
        return this.c != null;
    }
}
