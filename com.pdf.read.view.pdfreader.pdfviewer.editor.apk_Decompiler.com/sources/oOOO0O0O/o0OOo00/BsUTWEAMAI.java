package oOOO0O0O.o0OOo00;

import com.google.android.datatransport.Priority;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;

public final class BsUTWEAMAI {
    private C4214HISPj7KHQ7 clock;
    private Map<Priority, eyd3OXAZgV> values = new HashMap();

    public final void HISPj7KHQ7(Priority priority, eyd3OXAZgV eyd3oxazgv) {
        this.values.put(priority, eyd3oxazgv);
    }

    public final C4127HISPj7KHQ7 Wja3o2vx62() {
        if (this.clock == null) {
            throw new NullPointerException("missing required property: clock");
        } else if (this.values.keySet().size() >= Priority.values().length) {
            Map<Priority, eyd3OXAZgV> map = this.values;
            this.values = new HashMap();
            return new C4127HISPj7KHQ7(this.clock, map);
        } else {
            throw new IllegalStateException("Not all priorities have been configured");
        }
    }

    public final void eyd3OXAZgV(C4214HISPj7KHQ7 hISPj7KHQ7) {
        this.clock = hISPj7KHQ7;
    }
}
