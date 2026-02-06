package oOOO0O0O.o000OooO;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.o000OooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1506eyd3OXAZgV {
    public final Object HISPj7KHQ7;
    public final Object Wja3o2vx62;

    public C1506eyd3OXAZgV(Object obj, Object obj2) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1506eyd3OXAZgV)) {
            return false;
        }
        C1506eyd3OXAZgV eyd3oxazgv = (C1506eyd3OXAZgV) obj;
        return Objects.equals(eyd3oxazgv.HISPj7KHQ7, this.HISPj7KHQ7) && Objects.equals(eyd3oxazgv.Wja3o2vx62, this.Wja3o2vx62);
    }

    public final int hashCode() {
        int i = 0;
        Object obj = this.HISPj7KHQ7;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.Wja3o2vx62;
        if (obj2 != null) {
            i = obj2.hashCode();
        }
        return i ^ hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pair{");
        sb.append(this.HISPj7KHQ7);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return C0810OooO0o.OooOO0(sb, this.Wja3o2vx62, "}");
    }
}
