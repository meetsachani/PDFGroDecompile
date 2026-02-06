package oOOO0O0O.oOo0000O;

import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.Set;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;

public final class o00oO0O {
    public final int HISPj7KHQ7;
    public final long Wja3o2vx62;
    public final ImmutableSet eyd3OXAZgV;

    public o00oO0O(int i, long j, Set set) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = j;
        this.eyd3OXAZgV = ImmutableSet.copyOf(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o00oO0O.class != obj.getClass()) {
            return false;
        }
        o00oO0O o00oo0o = (o00oO0O) obj;
        return this.HISPj7KHQ7 == o00oo0o.HISPj7KHQ7 && this.Wja3o2vx62 == o00oo0o.Wja3o2vx62 && C4651Wja3o2vx62.OooOo00(this.eyd3OXAZgV, o00oo0o.eyd3OXAZgV);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.HISPj7KHQ7), Long.valueOf(this.Wja3o2vx62), this.eyd3OXAZgV});
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.HISPj7KHQ7(this.HISPj7KHQ7, "maxAttempts");
        o000oOoO.Wja3o2vx62(this.Wja3o2vx62, "hedgingDelayNanos");
        o000oOoO.eyd3OXAZgV(this.eyd3OXAZgV, "nonFatalStatusCodes");
        return o000oOoO.toString();
    }
}
