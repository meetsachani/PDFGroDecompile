package oOOO0O0O.o00OoOoO;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2531HISPj7KHQ7 {
    private final String id;
    private final int scope;

    public C2531HISPj7KHQ7(String str, int i) {
        this.id = str;
        this.scope = i;
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException("Scope undefined.".toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2531HISPj7KHQ7)) {
            return false;
        }
        C2531HISPj7KHQ7 hISPj7KHQ7 = (C2531HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.id, hISPj7KHQ7.id) && this.scope == hISPj7KHQ7.scope;
    }

    public final int hashCode() {
        return Integer.hashCode(this.scope) + (this.id.hashCode() * 31);
    }

    public final String toString() {
        return C0810OooO0o.OooOO0O(new StringBuilder("AppSetId: id="), this.id, ", scope=", this.scope == 1 ? "SCOPE_APP" : "SCOPE_DEVELOPER");
    }
}
