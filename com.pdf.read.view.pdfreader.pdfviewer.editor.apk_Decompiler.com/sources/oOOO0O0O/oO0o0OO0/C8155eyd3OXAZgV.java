package oOOO0O0O.oO0o0oO0;

import com.ironsource.d9;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: oOOO0O0O.oO0o0oO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8155eyd3OXAZgV {
    public final Object HISPj7KHQ7;
    public final long Wja3o2vx62 = Long.MAX_VALUE;
    public final TimeUnit eyd3OXAZgV;

    public C8155eyd3OXAZgV(Object obj, TimeUnit timeUnit) {
        Objects.requireNonNull(obj, "value is null");
        this.HISPj7KHQ7 = obj;
        Objects.requireNonNull(timeUnit, "unit is null");
        this.eyd3OXAZgV = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8155eyd3OXAZgV)) {
            return false;
        }
        C8155eyd3OXAZgV eyd3oxazgv = (C8155eyd3OXAZgV) obj;
        return Objects.equals(this.HISPj7KHQ7, eyd3oxazgv.HISPj7KHQ7) && this.Wja3o2vx62 == eyd3oxazgv.Wja3o2vx62 && Objects.equals(this.eyd3OXAZgV, eyd3oxazgv.eyd3OXAZgV);
    }

    public final int hashCode() {
        long j = this.Wja3o2vx62;
        return this.eyd3OXAZgV.hashCode() + (((this.HISPj7KHQ7.hashCode() * 31) + ((int) (j ^ (j >>> 31)))) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timed[time=");
        sb.append(this.Wja3o2vx62);
        sb.append(", unit=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", value=");
        return C0810OooO0o.OooOO0(sb, this.HISPj7KHQ7, d9.i.e);
    }
}
