package com.google.common.collect;

import java.util.Iterator;
import java.util.Map;

public final class HISPj7KHQ7 implements Iterator {
    public final /* synthetic */ Iterator o0000OO;
    public Map.Entry o0000OO0;
    public final /* synthetic */ AbstractBiMap o0000OOO;

    public HISPj7KHQ7(AbstractBiMap abstractBiMap, Iterator it2) {
        this.o0000OOO = abstractBiMap;
        this.o0000OO = it2;
    }

    public final boolean hasNext() {
        return this.o0000OO.hasNext();
    }

    public final Object next() {
        Map.Entry entry = (Map.Entry) this.o0000OO.next();
        this.o0000OO0 = entry;
        return new Wja3o2vx62(this.o0000OOO, entry);
    }

    public final void remove() {
        Map.Entry entry = this.o0000OO0;
        if (entry != null) {
            Object value = entry.getValue();
            this.o0000OO.remove();
            this.o0000OOO.removeFromInverseMap(value);
            this.o0000OO0 = null;
            return;
        }
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}
