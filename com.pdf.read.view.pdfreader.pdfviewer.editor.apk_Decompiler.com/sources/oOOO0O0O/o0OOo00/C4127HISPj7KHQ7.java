package oOOO0O0O.o0OOo00;

import com.google.android.datatransport.Priority;
import java.util.Map;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4127HISPj7KHQ7 extends R7N8DF4OVS {
    private final C4214HISPj7KHQ7 clock;
    private final Map<Priority, eyd3OXAZgV> values;

    public C4127HISPj7KHQ7(C4214HISPj7KHQ7 hISPj7KHQ7, Map map) {
        if (hISPj7KHQ7 != null) {
            this.clock = hISPj7KHQ7;
            if (map != null) {
                this.values = map;
                return;
            }
            throw new NullPointerException("Null values");
        }
        throw new NullPointerException("Null clock");
    }

    public final C4214HISPj7KHQ7 HISPj7KHQ7() {
        return this.clock;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return this.clock.equals(((C4127HISPj7KHQ7) r7n8df4ovs).clock) && this.values.equals(((C4127HISPj7KHQ7) r7n8df4ovs).values);
    }

    public final Map eyd3OXAZgV() {
        return this.values;
    }

    public final int hashCode() {
        return ((this.clock.hashCode() ^ 1000003) * 1000003) ^ this.values.hashCode();
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.clock + ", values=" + this.values + "}";
    }
}
