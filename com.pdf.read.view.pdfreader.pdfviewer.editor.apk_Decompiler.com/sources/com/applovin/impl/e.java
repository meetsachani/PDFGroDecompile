package com.applovin.impl;

import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class e {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3299b;
    private final Map c;
    private final boolean d;

    public e(String str, String str2) {
        this(str, str2, (Map) null, false);
    }

    public String a() {
        return this.f3299b;
    }

    public Map b() {
        return this.c;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AdEventPostback{url='");
        sb.append(this.a);
        sb.append("', backupUrl='");
        sb.append(this.f3299b);
        sb.append("', headers='");
        sb.append(this.c);
        sb.append("', shouldFireInWebView='");
        return C2371HISPj7KHQ7.OooO0O0("'}", sb, this.d);
    }

    public e(String str, String str2, Map map, boolean z) {
        this.a = str;
        this.f3299b = str2;
        this.c = map;
        this.d = z;
    }
}
