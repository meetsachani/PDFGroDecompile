package com.mbridge.msdk.advanced.request;

import androidx.annotation.NonNull;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class f {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private String f5424b;
    private int c;
    private int d;
    private int e;

    public void a(String str) {
        this.f5424b = str;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }

    public String e() {
        return this.f5424b;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("NativeAdvancedV3ParamsEntity{reqType=");
        sb.append(this.a);
        sb.append(", session_id='");
        sb.append(this.f5424b);
        sb.append("', offset=");
        sb.append(this.c);
        sb.append(", expectWidth=");
        sb.append(this.d);
        sb.append(", expectHeight=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.e, '}');
    }

    public int a() {
        return this.e;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(int i) {
        this.c = i;
    }

    public void d(int i) {
        this.a = i;
    }

    public void a(int i) {
        this.e = i;
    }
}
