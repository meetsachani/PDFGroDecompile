package com.moloco.sdk.internal.ilrd;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.ilrd.OooO0o0  reason: case insensitive filesystem */
public final class C6863OooO0o0 extends C6865OooO0oo {
    public final String HISPj7KHQ7;

    public C6863OooO0o0(String str) {
        C8255OooO0o0.OooOOO0(str, "reason");
        this.HISPj7KHQ7 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6863OooO0o0) && C8255OooO0o0.OooO0o(this.HISPj7KHQ7, ((C6863OooO0o0) obj).HISPj7KHQ7);
    }

    public final int hashCode() {
        return this.HISPj7KHQ7.hashCode();
    }

    public final String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("Error(reason="), this.HISPj7KHQ7, ')');
    }
}
