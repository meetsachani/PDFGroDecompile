package com.mbridge.msdk.dycreator.error;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class a {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private String f5508b;

    public a(b bVar) {
        if (bVar != null) {
            this.a = bVar.b();
            this.f5508b = bVar.c();
        }
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("DyError{errorCode="), this.a, '}');
    }

    public a(int i, String str) {
        this.a = i;
        this.f5508b = str;
    }
}
