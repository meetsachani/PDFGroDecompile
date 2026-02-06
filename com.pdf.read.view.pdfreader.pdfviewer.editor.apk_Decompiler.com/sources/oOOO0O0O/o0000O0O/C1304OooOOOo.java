package oOOO0O0O.o0000o0O;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o0O.OooOOOo  reason: case insensitive filesystem */
public final class C1304OooOOOo {
    private final String verbatim;

    public C1304OooOOOo(String str) {
        C8255OooO0o0.OooOOO0(str, "verbatim");
        this.verbatim = str;
    }

    public final String HISPj7KHQ7() {
        return this.verbatim;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1304OooOOOo) && C8255OooO0o0.OooO0o(this.verbatim, ((C1304OooOOOo) obj).verbatim);
    }

    public final int hashCode() {
        return this.verbatim.hashCode();
    }

    public final String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.verbatim, ')');
    }
}
