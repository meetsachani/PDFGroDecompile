package oOOO0O0O.o0OOo00;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import java.util.Set;

public final class eyd3OXAZgV {
    private final long delta;
    private final Set<SchedulerConfig$Flag> flags;
    private final long maxAllowedDelay;

    public eyd3OXAZgV(long j, long j2, Set set) {
        this.delta = j;
        this.maxAllowedDelay = j2;
        this.flags = set;
    }

    public final long HISPj7KHQ7() {
        return this.delta;
    }

    public final Set Wja3o2vx62() {
        return this.flags;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return this.delta == eyd3oxazgv.delta && this.maxAllowedDelay == eyd3oxazgv.maxAllowedDelay && this.flags.equals(eyd3oxazgv.flags);
    }

    public final long eyd3OXAZgV() {
        return this.maxAllowedDelay;
    }

    public final int hashCode() {
        long j = this.delta;
        long j2 = this.maxAllowedDelay;
        return ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ this.flags.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.delta + ", maxAllowedDelay=" + this.maxAllowedDelay + ", flags=" + this.flags + "}";
    }
}
