package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public abstract class OooO0O0 implements Iterator {
    public Object o0000OO = null;
    public final Iterator o0000OO0;
    public Collection o0000OOO = null;
    public Iterator o0000OOo = Iterators$EmptyModifiableIterator.INSTANCE;
    public final /* synthetic */ AbstractMapBasedMultimap o0000Oo0;

    public OooO0O0(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        this.o0000Oo0 = abstractMapBasedMultimap;
        this.o0000OO0 = abstractMapBasedMultimap.map.entrySet().iterator();
    }

    public abstract Object HISPj7KHQ7(Object obj, Object obj2);

    public final boolean hasNext() {
        return this.o0000OO0.hasNext() || this.o0000OOo.hasNext();
    }

    public final Object next() {
        if (!this.o0000OOo.hasNext()) {
            Map.Entry entry = (Map.Entry) this.o0000OO0.next();
            this.o0000OO = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.o0000OOO = collection;
            this.o0000OOo = collection.iterator();
        }
        return HISPj7KHQ7(this.o0000OO, this.o0000OOo.next());
    }

    public final void remove() {
        this.o0000OOo.remove();
        Collection collection = this.o0000OOO;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.o0000OO0.remove();
        }
        AbstractMapBasedMultimap.access$210(this.o0000Oo0);
    }
}
