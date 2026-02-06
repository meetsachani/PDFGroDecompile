package oOOO0O0O.oOOOo00;

import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.oOo000Oo.C9739R7N8DF4OVS;

/* renamed from: oOOO0O0O.oOOOo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5663HISPj7KHQ7 {
    private Set<C9739R7N8DF4OVS> zendeskCallbacks = new HashSet();

    public final void HISPj7KHQ7(C9739R7N8DF4OVS r7n8df4ovs) {
        this.zendeskCallbacks.add(r7n8df4ovs);
    }

    public final void Wja3o2vx62() {
        for (C9739R7N8DF4OVS eyd3OXAZgV : this.zendeskCallbacks) {
            eyd3OXAZgV.eyd3OXAZgV();
        }
        this.zendeskCallbacks.clear();
    }
}
