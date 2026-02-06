package oOOO0O0O.o00oO0o;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.OooOooo  reason: case insensitive filesystem */
public final class C3028OooOooo {
    private final Object left;
    private final Object right;

    public C3028OooOooo(Integer num, Object obj) {
        this.left = num;
        this.right = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3028OooOooo)) {
            return false;
        }
        C3028OooOooo oooOooo = (C3028OooOooo) obj;
        return C8255OooO0o0.OooO0o(this.left, oooOooo.left) && C8255OooO0o0.OooO0o(this.right, oooOooo.right);
    }

    public final int hashCode() {
        Object obj = this.left;
        int i = 0;
        int ordinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.right;
        if (obj2 instanceof Enum) {
            i = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            i = obj2.hashCode();
        }
        return i + ordinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.left + ", right=" + this.right + ')';
    }
}
