package oOOO0O0O.oO0oOo00;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class OooO00o {
    @NotNull
    private final C8302SJowARcXwM range;
    @NotNull
    private final String value;

    public OooO00o(String str, C8302SJowARcXwM sJowARcXwM) {
        this.value = str;
        this.range = sJowARcXwM;
    }

    public final String HISPj7KHQ7() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return C8255OooO0o0.OooO0o(this.value, oooO00o.value) && C8255OooO0o0.OooO0o(this.range, oooO00o.range);
    }

    public final int hashCode() {
        return this.range.hashCode() + (this.value.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.value + ", range=" + this.range + ')';
    }
}
