package oOOO0O0O.o00oO0o;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.Oooo  reason: case insensitive filesystem */
public final class C3029Oooo {
    private final String key;

    public C3029Oooo(String str) {
        this.key = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3029Oooo) && C8255OooO0o0.OooO0o(this.key, ((C3029Oooo) obj).key);
    }

    public final int hashCode() {
        return this.key.hashCode();
    }

    public final String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("OpaqueKey(key="), this.key, ')');
    }
}
