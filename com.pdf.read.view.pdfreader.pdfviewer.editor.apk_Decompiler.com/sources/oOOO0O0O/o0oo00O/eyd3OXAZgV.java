package oOOO0O0O.o0OO00O;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class eyd3OXAZgV implements Iterator, C8271HISPj7KHQ7 {
    private int index;
    private final Map<Object, HISPj7KHQ7> map;
    private Object nextElement;

    public eyd3OXAZgV(Object obj, Map map2) {
        this.nextElement = obj;
        this.map = map2;
    }

    public final boolean hasNext() {
        return this.index < this.map.size();
    }

    public final Object next() {
        if (hasNext()) {
            Object obj = this.nextElement;
            this.index++;
            HISPj7KHQ7 hISPj7KHQ7 = this.map.get(obj);
            if (hISPj7KHQ7 != null) {
                this.nextElement = hISPj7KHQ7.eyd3OXAZgV();
                return obj;
            }
            throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
