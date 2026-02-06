package com.inmobi.media;

import java.util.ArrayList;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.f4  reason: case insensitive filesystem */
public final class C5809f4 {
    public final ArrayList a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4491b;

    public C5809f4(ArrayList arrayList, String str) {
        C8255OooO0o0.OooOOO0(arrayList, "eventIDs");
        C8255OooO0o0.OooOOO0(str, "payload");
        this.a = arrayList;
        this.f4491b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5809f4)) {
            return false;
        }
        C5809f4 f4Var = (C5809f4) obj;
        return C8255OooO0o0.OooO0o(this.a, f4Var.a) && C8255OooO0o0.OooO0o(this.f4491b, f4Var.f4491b);
    }

    public final int hashCode() {
        return OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f4491b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventPayload(eventIDs=");
        sb.append(this.a);
        sb.append(", payload=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f4491b, ", shouldFlushOnFailure=false)");
    }
}
