package com.google.common.collect;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: com.google.common.collect.Oooo0o0  reason: case insensitive filesystem */
public class C4913Oooo0o0 {
    public final Map HISPj7KHQ7 = CompactHashMap.create();

    public void BsUTWEAMAI(Iterable iterable, Object obj) {
        if (obj != null) {
            Map map = this.HISPj7KHQ7;
            Collection collection = (Collection) map.get(obj);
            if (collection != null) {
                for (Object next : iterable) {
                    C8275HISPj7KHQ7.OooO0oo(obj, next);
                    collection.add(next);
                }
                return;
            }
            Iterator it2 = iterable.iterator();
            if (it2.hasNext()) {
                Collection Wja3o2vx62 = Wja3o2vx62();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    C8275HISPj7KHQ7.OooO0oo(obj, next2);
                    Wja3o2vx62.add(next2);
                }
                map.put(obj, Wja3o2vx62);
                return;
            }
            return;
        }
        throw new NullPointerException("null key in entry: null=" + C9591OooOO0o.Oooo(iterable));
    }

    public void DxDJysLV5r(Map.Entry entry) {
        eyd3OXAZgV(entry.getKey(), entry.getValue());
    }

    public final void HISPj7KHQ7(C4913Oooo0o0 oooo0o0) {
        for (Map.Entry entry : oooo0o0.HISPj7KHQ7.entrySet()) {
            BsUTWEAMAI((Iterable) entry.getValue(), entry.getKey());
        }
    }

    public Collection Wja3o2vx62() {
        return new ArrayList();
    }

    public C4913Oooo0o0 eyd3OXAZgV(Object obj, Object obj2) {
        C8275HISPj7KHQ7.OooO0oo(obj, obj2);
        Map map = this.HISPj7KHQ7;
        Collection collection = (Collection) map.get(obj);
        if (collection == null) {
            collection = Wja3o2vx62();
            map.put(obj, collection);
        }
        collection.add(obj2);
        return this;
    }
}
