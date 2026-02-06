package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.o000O0Oo;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

public final class o00000O0 extends o000O0Oo {
    public final /* synthetic */ StandardTable o0000OO;
    public final Object o0000OO0;

    public o00000O0(StandardTable standardTable, Object obj) {
        this.o0000OO = standardTable;
        obj.getClass();
        this.o0000OO0 = obj;
    }

    public final Collection BsUTWEAMAI() {
        return new o00000(this, 0);
    }

    public final Set DxDJysLV5r() {
        return new OooO0OO(this);
    }

    public final Set HISPj7KHQ7() {
        return new o000000O(this);
    }

    public final boolean R7N8DF4OVS(C5380OooOOo0 oooOOo0) {
        Iterator<Map.Entry<R, Map<C, V>>> it2 = this.o0000OO.backingMap.entrySet().iterator();
        boolean z = false;
        while (it2.hasNext()) {
            Map.Entry next = it2.next();
            Map map = (Map) next.getValue();
            Object obj = this.o0000OO0;
            Object obj2 = map.get(obj);
            if (obj2 != null && oooOOo0.apply(new ImmutableEntry(next.getKey(), obj2))) {
                map.remove(obj);
                if (map.isEmpty()) {
                    it2.remove();
                }
                z = true;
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
