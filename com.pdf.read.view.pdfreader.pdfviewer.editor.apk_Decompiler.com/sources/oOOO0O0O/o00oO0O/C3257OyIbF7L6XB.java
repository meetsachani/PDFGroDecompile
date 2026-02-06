package oOOO0O0O.o00oo0O;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00oo0O.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C3257OyIbF7L6XB {
    public Object HISPj7KHQ7;
    public Object Wja3o2vx62;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1506eyd3OXAZgV)) {
            return false;
        }
        C1506eyd3OXAZgV eyd3oxazgv = (C1506eyd3OXAZgV) obj;
        Object obj2 = eyd3oxazgv.HISPj7KHQ7;
        String str = (String) this.HISPj7KHQ7;
        if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
            return false;
        }
        String str2 = (String) this.Wja3o2vx62;
        Object obj3 = eyd3oxazgv.Wja3o2vx62;
        return obj3 == str2 || (obj3 != null && obj3.equals(str2));
    }

    public final int hashCode() {
        Object obj = this.HISPj7KHQ7;
        int i = 0;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.Wja3o2vx62;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return hashCode ^ i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pair{");
        sb.append(this.HISPj7KHQ7);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return C0810OooO0o.OooOO0(sb, this.Wja3o2vx62, "}");
    }
}
