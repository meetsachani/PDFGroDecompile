package oOOO0O0O.o0O00O0o;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooO00o {
    private static final R7N8DF4OVS DEFAULT_FACTORY = new SJowARcXwM(0);
    private final Map<Class<?>, R7N8DF4OVS> rewinders = new HashMap();

    public final synchronized cWbN6pumKk HISPj7KHQ7(Object obj) {
        R7N8DF4OVS r7n8df4ovs;
        try {
            C8368OooOo0o.OooOOOo(obj);
            r7n8df4ovs = this.rewinders.get(obj.getClass());
            if (r7n8df4ovs == null) {
                Iterator<R7N8DF4OVS> it2 = this.rewinders.values().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    R7N8DF4OVS next = it2.next();
                    if (next.HISPj7KHQ7().isAssignableFrom(obj.getClass())) {
                        r7n8df4ovs = next;
                        break;
                    }
                }
            }
            if (r7n8df4ovs == null) {
                r7n8df4ovs = DEFAULT_FACTORY;
            }
        } catch (Throwable th) {
            throw th;
        }
        return r7n8df4ovs.Wja3o2vx62(obj);
    }

    public final synchronized void Wja3o2vx62(R7N8DF4OVS r7n8df4ovs) {
        this.rewinders.put(r7n8df4ovs.HISPj7KHQ7(), r7n8df4ovs);
    }
}
