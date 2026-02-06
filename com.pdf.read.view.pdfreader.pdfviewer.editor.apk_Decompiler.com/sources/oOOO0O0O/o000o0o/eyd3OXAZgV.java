package oOOO0O0O.o000O0o;

import androidx.compose.ui.text.style.HISPj7KHQ7;
import oOOO0O0O.o00000Oo.OooOO0O;

public final class eyd3OXAZgV implements HISPj7KHQ7 {
    private final long value;

    public eyd3OXAZgV(long j) {
        this.value = j;
        if (j == OooOO0O.Unspecified) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextDrawStyle.Unspecified instead.".toString());
        }
    }

    public final long HISPj7KHQ7() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof eyd3OXAZgV) && OooOO0O.OooO00o(this.value, ((eyd3OXAZgV) obj).value);
    }

    public final int hashCode() {
        long j = this.value;
        int i = OooOO0O.HISPj7KHQ7;
        return Long.hashCode(j);
    }

    public final String toString() {
        return "ColorStyle(value=" + OooOO0O.OooO0oO(this.value) + ')';
    }
}
