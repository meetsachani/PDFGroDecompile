package oOOO0O0O.o00o0O0;

import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0O0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2782eyd3OXAZgV extends C2774OooO0o0 {
    private final boolean alwaysExpand;
    private final Set<C2772HISPj7KHQ7> filters;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2782eyd3OXAZgV(String str, Set set, boolean z) {
        super(str);
        C8255OooO0o0.OooOOO0(set, "filters");
        this.filters = set;
        this.alwaysExpand = z;
    }

    public final boolean Wja3o2vx62() {
        return this.alwaysExpand;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2782eyd3OXAZgV) || !super.equals(obj)) {
            return false;
        }
        C2782eyd3OXAZgV eyd3oxazgv = (C2782eyd3OXAZgV) obj;
        return C8255OooO0o0.OooO0o(this.filters, eyd3oxazgv.filters) && this.alwaysExpand == eyd3oxazgv.alwaysExpand;
    }

    public final Set eyd3OXAZgV() {
        return this.filters;
    }

    public final int hashCode() {
        int hashCode = this.filters.hashCode();
        return Boolean.hashCode(this.alwaysExpand) + ((hashCode + (super.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityRule:{tag={");
        sb.append(HISPj7KHQ7());
        sb.append("},filters={");
        sb.append(this.filters);
        sb.append("}, alwaysExpand={");
        return C2371HISPj7KHQ7.OooO0O0("}}", sb, this.alwaysExpand);
    }
}
