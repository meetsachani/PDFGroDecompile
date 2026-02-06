package oOOO0O0O.OoooOoo;

import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1185OooOo0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C0830eyd3OXAZgV implements C1185OooOo0o {
    private boolean isTarget;

    public C0830eyd3OXAZgV(boolean z) {
        this.isTarget = z;
    }

    public final Object OooO0oO(C1179OooOOOo oooOOOo, Object obj) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return this;
    }

    public final boolean R7N8DF4OVS() {
        return this.isTarget;
    }

    public final void SJowARcXwM(boolean z) {
        this.isTarget = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0830eyd3OXAZgV) && this.isTarget == ((C0830eyd3OXAZgV) obj).isTarget;
    }

    public final int hashCode() {
        boolean z = this.isTarget;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0oo(new StringBuilder("ChildData(isTarget="), this.isTarget, ')');
    }
}
