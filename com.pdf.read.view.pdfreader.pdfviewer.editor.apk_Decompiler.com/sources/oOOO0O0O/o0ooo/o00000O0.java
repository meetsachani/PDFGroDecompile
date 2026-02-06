package oOOO0O0O.o0Ooo;

import java.util.Iterator;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class o00000O0 implements Iterator {
    private boolean hasPeeked;
    private final Iterator<Object> iterator;
    private Object peekedElement;

    public o00000O0(Iterator it2) {
        it2.getClass();
        this.iterator = it2;
    }

    public final Object HISPj7KHQ7() {
        if (!this.hasPeeked) {
            this.peekedElement = this.iterator.next();
            this.hasPeeked = true;
        }
        return this.peekedElement;
    }

    public final boolean hasNext() {
        return this.hasPeeked || this.iterator.hasNext();
    }

    public final Object next() {
        if (!this.hasPeeked) {
            return this.iterator.next();
        }
        Object obj = this.peekedElement;
        this.hasPeeked = false;
        this.peekedElement = null;
        return obj;
    }

    public final void remove() {
        C5505OooOOO0.OoooOoO(!this.hasPeeked, "Can't remove after you've peeked at next");
        this.iterator.remove();
    }
}
