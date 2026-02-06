package com.inmobi.media;

import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r9  reason: case insensitive filesystem */
public final class C5992r9 {
    public final Map a;

    public C5992r9(Map map) {
        C8255OooO0o0.OooOOO0(map, "requestParams");
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5992r9) && C8255OooO0o0.OooO0o(this.a, ((C5992r9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return C3038OoooO.OooO0oO(new StringBuilder("NovatiqAdData(requestParams="), this.a, ')');
    }
}
