package oOOO0O0O.oOOO0Oo;

import java.util.Iterator;

/* renamed from: oOOO0O0O.oOOO0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9224eyd3OXAZgV implements Iterator {
    private Iterator<Object> values;

    public C9224eyd3OXAZgV(C9222HISPj7KHQ7 hISPj7KHQ7) {
        this.values = hISPj7KHQ7;
    }

    public final boolean hasNext() {
        return this.values.hasNext();
    }

    public final Object next() {
        return new C9223Wja3o2vx62(this.values.next());
    }

    public final void remove() {
        this.values.remove();
    }
}
