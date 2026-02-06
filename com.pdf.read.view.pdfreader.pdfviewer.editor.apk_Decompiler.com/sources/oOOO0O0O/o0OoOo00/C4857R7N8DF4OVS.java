package oOOO0O0O.o0oOoo00;

import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

/* renamed from: oOOO0O0O.o0oOoo00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4857R7N8DF4OVS implements Comparable {
    private final boolean isDefault;
    private final boolean isWithinRendererCapabilities;

    public C4857R7N8DF4OVS(Oooo000 oooo000, int i) {
        this.isDefault = (oooo000.o0000OOo & 1) == 0 ? false : true;
        this.isWithinRendererCapabilities = OooO0o.OooO0o(i, false);
    }

    /* renamed from: HISPj7KHQ7 */
    public final int compareTo(C4857R7N8DF4OVS r7n8df4ovs) {
        return C5193Oooo00o.OooO00o().cWbN6pumKk(this.isWithinRendererCapabilities, r7n8df4ovs.isWithinRendererCapabilities).cWbN6pumKk(this.isDefault, r7n8df4ovs.isDefault).OyIbF7L6XB();
    }
}
