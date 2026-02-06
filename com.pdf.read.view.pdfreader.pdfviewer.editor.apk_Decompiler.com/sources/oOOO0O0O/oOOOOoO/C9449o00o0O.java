package oOOO0O0O.oOOOOoo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.o00o0O  reason: case insensitive filesystem */
public final class C9449o00o0O implements C9384cWbN6pumKk {
    private static final Comparator<C9381R7N8DF4OVS> PRIORITY_ACTION_HANDLER_COMPARATOR = new C9448o00Ooo(0);
    private List<C9381R7N8DF4OVS> registry = new ArrayList();

    public final void DxDJysLV5r(Map map) {
        for (C9381R7N8DF4OVS next : this.registry) {
        }
    }

    public final void HISPj7KHQ7(C9381R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs != null) {
            this.registry.add(r7n8df4ovs);
        }
    }

    public final C9381R7N8DF4OVS Wja3o2vx62(String str) {
        if (C7545DxDJysLV5r.eyd3OXAZgV(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.registry);
        Collections.sort(arrayList, PRIORITY_ACTION_HANDLER_COMPARATOR);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C9381R7N8DF4OVS r7n8df4ovs = (C9381R7N8DF4OVS) it2.next();
            if (r7n8df4ovs.HISPj7KHQ7(str)) {
                return r7n8df4ovs;
            }
        }
        return null;
    }

    public final void eyd3OXAZgV(C9381R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs != null) {
            this.registry.remove(r7n8df4ovs);
        }
    }
}
