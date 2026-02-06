package oOOO0O0O.OoooooO;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o0000OO.C1193Oooo00O;
import oOOO0O0O.o0000OO.Oooo000;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooooO.SJowARcXwM  reason: case insensitive filesystem */
public final class C1057SJowARcXwM implements C1193Oooo00O {
    private final Map<Object, Integer> countPerType = new LinkedHashMap();
    private final C1056R7N8DF4OVS factory;

    public C1057SJowARcXwM(C1056R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "factory");
        this.factory = r7n8df4ovs;
    }

    public final void Wja3o2vx62(Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "slotIds");
        this.countPerType.clear();
        Iterator it2 = oooo000.iterator();
        while (it2.hasNext()) {
            Object HISPj7KHQ7 = this.factory.HISPj7KHQ7(it2.next());
            Integer num = this.countPerType.get(HISPj7KHQ7);
            int intValue = num != null ? num.intValue() : 0;
            if (intValue == 7) {
                it2.remove();
            } else {
                this.countPerType.put(HISPj7KHQ7, Integer.valueOf(intValue + 1));
            }
        }
    }

    public final boolean eyd3OXAZgV(Object obj, Object obj2) {
        return C8255OooO0o0.OooO0o(this.factory.HISPj7KHQ7(obj), this.factory.HISPj7KHQ7(obj2));
    }
}
