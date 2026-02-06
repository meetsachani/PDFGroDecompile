package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8322Wja3o2vx62 implements Iterator, C8271HISPj7KHQ7 {
    private final Iterator<Object> iterator;
    private int left;

    public C8322Wja3o2vx62(C8324eyd3OXAZgV eyd3oxazgv) {
        this.iterator = eyd3oxazgv.sequence.iterator();
        this.left = eyd3oxazgv.count;
    }

    public final boolean hasNext() {
        while (this.left > 0 && this.iterator.hasNext()) {
            this.iterator.next();
            this.left--;
        }
        return this.iterator.hasNext();
    }

    public final Object next() {
        while (this.left > 0 && this.iterator.hasNext()) {
            this.iterator.next();
            this.left--;
        }
        return this.iterator.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
