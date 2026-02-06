package com.ping.comed.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOO.OooOO0O;
import oOOO0O0O.oOo00Oo0.C9824o0000OoO;

public final class o00Oo0 extends C9824o0000OoO {
    public final /* synthetic */ StandardTable o0000OO;
    public final Object o0000OO0;

    public o00Oo0(StandardTable standardTable, Object obj) {
        this.o0000OO = standardTable;
        obj.getClass();
        this.o0000OO0 = obj;
    }

    public final Collection BsUTWEAMAI() {
        return new o00O0O(this, 0);
    }

    public final Set DxDJysLV5r() {
        return new OooO0O0((AbstractMap) this, 2);
    }

    public final Set HISPj7KHQ7() {
        return new C6996OoooOOO(this);
    }

    public final boolean R7N8DF4OVS(OooOO0O oooOO0O) {
        Iterator<Map.Entry<R, Map<C, V>>> it2 = this.o0000OO.backingMap.entrySet().iterator();
        boolean z = false;
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            Map map = (Map) next.getValue();
            Object obj = this.o0000OO0;
            Object obj2 = map.get(obj);
            if (obj2 != null) {
                Object key = next.getKey();
                OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                if (oooOO0O.apply(new ImmutableEntry(key, obj2))) {
                    map.remove(obj);
                    if (map.isEmpty()) {
                        it2.remove();
                    }
                    z = true;
                }
            }
        }
        return z;
    }

    public final boolean containsKey(Object obj) {
        return this.o0000OO.contains(obj, this.o0000OO0);
    }

    public final Object get(Object obj) {
        return this.o0000OO.get(obj, this.o0000OO0);
    }

    public final Object put(Object obj, Object obj2) {
        return this.o0000OO.put(obj, this.o0000OO0, obj2);
    }

    public final Object remove(Object obj) {
        return this.o0000OO.remove(obj, this.o0000OO0);
    }
}
