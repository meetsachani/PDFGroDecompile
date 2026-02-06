package oOOO0O0O.oO0o0oo;

import com.ironsource.d9;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0o0oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8160R7N8DF4OVS {
    public final Object HISPj7KHQ7;
    public final long Wja3o2vx62;
    public final TimeUnit eyd3OXAZgV;

    public C8160R7N8DF4OVS(Object obj, long j, TimeUnit timeUnit) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = j;
        C7880Wja3o2vx62.Wja3o2vx62(timeUnit, "unit is null");
        this.eyd3OXAZgV = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8160R7N8DF4OVS)) {
            return false;
        }
        C8160R7N8DF4OVS r7n8df4ovs = (C8160R7N8DF4OVS) obj;
        return C7880Wja3o2vx62.HISPj7KHQ7(this.HISPj7KHQ7, r7n8df4ovs.HISPj7KHQ7) && this.Wja3o2vx62 == r7n8df4ovs.Wja3o2vx62 && C7880Wja3o2vx62.HISPj7KHQ7(this.eyd3OXAZgV, r7n8df4ovs.eyd3OXAZgV);
    }

    public final int hashCode() {
        Object obj = this.HISPj7KHQ7;
        int hashCode = obj != null ? obj.hashCode() : 0;
        long j = this.Wja3o2vx62;
        return this.eyd3OXAZgV.hashCode() + (((hashCode * 31) + ((int) (j ^ (j >>> 31)))) * 31);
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
