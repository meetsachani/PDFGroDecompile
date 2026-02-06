package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.x5  reason: case insensitive filesystem */
public class C6072x5 extends S1 {
    public final String e;
    public final String f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6072x5(String str, String str2, String str3, String str4) {
        super(str3, str4);
        C8255OooO0o0.OooOOO0(str, "eventId");
        C8255OooO0o0.OooOOO0(str2, "componentType");
        C8255OooO0o0.OooOOO0(str3, "eventType");
        this.e = str;
        this.f = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('@');
        return OooOOO0.OooO0OO(sb, this.f, ' ');
    }

    public C6072x5(String str, String str2, String str3) {
        this(OooOOO0.cWbN6pumKk("toString(...)"), str, str2, str3);
    }
}
