package oOOO0O0O.o0OOOooO;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: oOOO0O0O.o0OOOooO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4124cWbN6pumKk {
    private List<C4121R7N8DF4OVS> log_event_dropped_ = new ArrayList();
    private String log_source_ = "";

    public final C4122SJowARcXwM HISPj7KHQ7() {
        return new C4122SJowARcXwM(this.log_source_, Collections.unmodifiableList(this.log_event_dropped_));
    }

    public final void Wja3o2vx62(List list) {
        this.log_event_dropped_ = list;
    }

    public final void eyd3OXAZgV(String str) {
        this.log_source_ = str;
    }
}
