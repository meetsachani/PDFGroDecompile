package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public abstract class OooO00o implements Iterator {
    public Object o0000OO = null;
    public Collection o0000OO0 = null;
    public final Iterator o0000OOO;
    public final /* synthetic */ AbstractMapBasedMultimap o0000OOo;
    public Iterator o0000Oo0 = o0OOO0o.DxDJysLV5r();

    public OooO00o(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        this.o0000OOo = abstractMapBasedMultimap;
        this.o0000OOO = abstractMapBasedMultimap.map.entrySet().iterator();
    }

    public abstract Object HISPj7KHQ7(Object obj, Object obj2);

    public final boolean hasNext() {
        return this.o0000OOO.hasNext() || this.o0000Oo0.hasNext();
    }

    public final Object next() {
        if (!this.o0000Oo0.hasNext()) {
            Map.Entry entry = (Map.Entry) this.o0000OOO.next();
            this.o0000OO = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.o0000OO0 = collection;
            this.o0000Oo0 = collection.iterator();
        }
        return HISPj7KHQ7(this.o0000OO, this.o0000Oo0.next());
    }

    public final void remove() {
        this.o0000Oo0.remove();
        if (this.o0000OO0.isEmpty()) {
            this.o0000OOO.remove();
        }
        AbstractMapBasedMultimap.access$210(this.o0000OOo);
    }
}
