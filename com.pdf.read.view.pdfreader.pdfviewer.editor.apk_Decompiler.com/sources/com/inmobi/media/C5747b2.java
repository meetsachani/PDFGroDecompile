package com.inmobi.media;

import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.b2  reason: case insensitive filesystem */
public final class C5747b2 {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4463b;
    public final Map c;

    public C5747b2(int i, int i2, String str) {
        str = (i2 & 2) != 0 ? null : str;
        this.a = i;
        this.f4463b = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5747b2)) {
            return false;
        }
        C5747b2 b2Var = (C5747b2) obj;
        return this.a == b2Var.a && C8255OooO0o0.OooO0o(this.f4463b, b2Var.f4463b) && C8255OooO0o0.OooO0o(this.c, b2Var.c);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        String str = this.f4463b;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.c;
        if (map != null) {
            i = map.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BusEvent(eventId=");
        sb.append(this.a);
        sb.append(", eventMessage=");
        sb.append(this.f4463b);
        sb.append(", eventData=");
        return C3038OoooO.OooO0oO(sb, this.c, ')');
    }

    public C5747b2(int i, String str, Map map) {
        this.a = i;
        this.f4463b = str;
        this.c = map;
    }
}
