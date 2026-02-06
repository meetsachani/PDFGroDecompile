package com.ping.comed.collect;

import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public final class o00Ooo extends R7N8DF4OVS {
    public final Iterator o0000OO;
    public Iterator o0000OO0 = o0OOO0o.HISPj7KHQ7;
    public final Map o0000OOO;

    public o00Ooo(StandardTable standardTable) {
        this.o0000OOO = (Map) standardTable.factory.get();
        this.o0000OO = standardTable.backingMap.values().iterator();
    }

    public final Object HISPj7KHQ7() {
        while (true) {
            if (this.o0000OO0.hasNext()) {
                Map.Entry entry = (Map.Entry) this.o0000OO0.next();
                Object key = entry.getKey();
                Map map = this.o0000OOO;
                if (!map.containsKey(key)) {
                    map.put(entry.getKey(), entry.getValue());
                    return entry.getKey();
                }
            } else {
                Iterator it2 = this.o0000OO;
                if (it2.hasNext()) {
                    this.o0000OO0 = ((Map) it2.next()).entrySet().iterator();
                } else {
                    Wja3o2vx62();
                    return null;
                }
            }
        }
    }
}
