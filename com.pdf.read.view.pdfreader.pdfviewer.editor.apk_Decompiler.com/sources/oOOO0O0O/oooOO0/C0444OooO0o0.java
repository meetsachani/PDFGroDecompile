package oOOO0O0O.OooOo0;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Objects;

/* renamed from: oOOO0O0O.OooOo0.OooO0o0  reason: case insensitive filesystem */
public final class C0444OooO0o0 {
    public final Object HISPj7KHQ7;
    public final Object Wja3o2vx62;

    public C0444OooO0o0(Object obj, Object obj2) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0444OooO0o0)) {
            return false;
        }
        C0444OooO0o0 oooO0o0 = (C0444OooO0o0) obj;
        return Objects.equals(oooO0o0.HISPj7KHQ7, this.HISPj7KHQ7) && Objects.equals(oooO0o0.Wja3o2vx62, this.Wja3o2vx62);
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
        return "Pair{" + String.valueOf(this.HISPj7KHQ7) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + String.valueOf(this.Wja3o2vx62) + "}";
    }
}
