package com.inmobi.media;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public final class A5 {
    private final boolean GPID;

    public A5() {
        this(false, 1, (C8263OyIbF7L6XB) null);
    }

    public final boolean a() {
        return this.GPID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A5) && this.GPID == ((A5) obj).GPID;
    }

    public final int hashCode() {
        boolean z = this.GPID;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("IncludeIdParams(GPID="), this.GPID, ')');
    }

    public A5(boolean z) {
        this.GPID = z;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A5(boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? true : z);
    }
}
