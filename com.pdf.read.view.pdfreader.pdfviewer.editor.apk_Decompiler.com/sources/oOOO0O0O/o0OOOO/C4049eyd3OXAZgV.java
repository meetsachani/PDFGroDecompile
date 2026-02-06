package oOOO0O0O.o0OOOo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4049eyd3OXAZgV {
    private final String name;

    public C4049eyd3OXAZgV(String str) {
        if (str != null) {
            this.name = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    public final String HISPj7KHQ7() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4049eyd3OXAZgV)) {
            return false;
        }
        return this.name.equals(((C4049eyd3OXAZgV) obj).name);
    }

    public final int hashCode() {
        return this.name.hashCode() ^ 1000003;
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Encoding{name=\""), this.name, "\"}");
    }
}
