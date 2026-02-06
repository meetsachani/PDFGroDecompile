package com.inmobi.media;

import java.util.HashMap;

/* renamed from: com.inmobi.media.mb  reason: case insensitive filesystem */
public final class C5921mb {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final C5876jb f4535b;
    public final HashMap c;
    public final HashMap d;
    public final String e;
    public final C5891kb f;
    public final boolean g;
    public final C5906lb h;
    public final int i;
    public final int j;
    public final boolean k;
    public C5889k9 l;
    public int m;

    public C5921mb(C5861ib ibVar) {
        this.a = ibVar.a;
        this.f4535b = ibVar.f4513b;
        this.c = ibVar.c;
        this.d = ibVar.d;
        String str = ibVar.e;
        this.e = str == null ? "" : str;
        this.f = C5891kb.a;
        Boolean bool = ibVar.f;
        this.g = bool != null ? bool.booleanValue() : true;
        this.h = ibVar.g;
        Integer num = ibVar.h;
        int i2 = 60000;
        this.i = num != null ? num.intValue() : 60000;
        Integer num2 = ibVar.i;
        this.j = num2 != null ? num2.intValue() : i2;
        Boolean bool2 = ibVar.j;
        this.k = bool2 != null ? bool2.booleanValue() : false;
    }

    public final String toString() {
        return "URL:" + C5874j9.a(this.a, this.d) + " | TAG:null | METHOD:" + this.f4535b + " | PAYLOAD:" + this.e + " | HEADERS:" + this.c + " | RETRY_POLICY:" + this.h;
    }
}
