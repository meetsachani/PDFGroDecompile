package oOOO0O0O.o00o0O0;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0O0.OooO0o0  reason: case insensitive filesystem */
public abstract class C2774OooO0o0 {
    private final String tag;

    public C2774OooO0o0(String str) {
        this.tag = str;
    }

    public final String HISPj7KHQ7() {
        return this.tag;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2774OooO0o0)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.tag, ((C2774OooO0o0) obj).tag);
    }

    public int hashCode() {
        String str = this.tag;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
