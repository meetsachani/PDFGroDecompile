package oOOO0O0O.oo00o;

import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Set;
import oOOO0O0O.o0Ooo.oOO00O;

public final class OooO00o implements HISPj7KHQ7 {
    private R7N8DF4OVS provisioningSession;
    private final Set<R7N8DF4OVS> sessionsAwaitingProvisioning = new HashSet();

    public final void DxDJysLV5r(R7N8DF4OVS r7n8df4ovs) {
        this.sessionsAwaitingProvisioning.add(r7n8df4ovs);
        if (this.provisioningSession == null) {
            this.provisioningSession = r7n8df4ovs;
            r7n8df4ovs.OooOO0o();
        }
    }

    public final void HISPj7KHQ7() {
        this.provisioningSession = null;
        ImmutableList<R7N8DF4OVS> copyOf = ImmutableList.copyOf(this.sessionsAwaitingProvisioning);
        this.sessionsAwaitingProvisioning.clear();
        oOO00O it2 = copyOf.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            if (r7n8df4ovs.OooOO0()) {
                r7n8df4ovs.OooO0Oo(true);
            }
        }
    }

    public final void Wja3o2vx62(Exception exc, boolean z) {
        this.provisioningSession = null;
        ImmutableList<R7N8DF4OVS> copyOf = ImmutableList.copyOf(this.sessionsAwaitingProvisioning);
        this.sessionsAwaitingProvisioning.clear();
        oOO00O it2 = copyOf.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            r7n8df4ovs.getClass();
            r7n8df4ovs.OooO0oO(exc, z ? 1 : 3);
        }
    }

    public final void eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs) {
        this.sessionsAwaitingProvisioning.remove(r7n8df4ovs);
        if (this.provisioningSession == r7n8df4ovs) {
            this.provisioningSession = null;
            if (!this.sessionsAwaitingProvisioning.isEmpty()) {
                R7N8DF4OVS next = this.sessionsAwaitingProvisioning.iterator().next();
                this.provisioningSession = next;
                next.OooOO0o();
            }
        }
    }
}
