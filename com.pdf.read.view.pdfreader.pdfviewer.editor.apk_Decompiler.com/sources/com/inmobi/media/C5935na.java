package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.na  reason: case insensitive filesystem */
public final class C5935na extends C5965pa {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4543b;

    public C5935na(String str, int i) {
        C8255OooO0o0.OooOOO0(str, "message");
        this.a = i;
        this.f4543b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5935na)) {
            return false;
        }
        C5935na naVar = (C5935na) obj;
        return this.a == naVar.a && C8255OooO0o0.OooO0o(this.f4543b, naVar.f4543b);
    }

    public final int hashCode() {
        return this.f4543b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failure(statusCode=");
        sb.append(this.a);
        sb.append(", message=");
        return OooOOO0.OooO0OO(sb, this.f4543b, ')');
    }
}
