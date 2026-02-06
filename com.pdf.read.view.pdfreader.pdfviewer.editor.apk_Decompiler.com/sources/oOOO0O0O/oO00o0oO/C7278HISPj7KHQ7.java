package oOOO0O0O.oO00O0oo;

import java.util.Iterator;

/* renamed from: oOOO0O0O.oO00O0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7278HISPj7KHQ7 implements Iterator {
    private final Iterator<Object> fromIterator;
    public final /* synthetic */ C7280Wja3o2vx62 o0000OO0;

    public C7278HISPj7KHQ7(C7280Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = wja3o2vx62;
        this.fromIterator = wja3o2vx62.o0000OO.iterator();
    }

    public final boolean hasNext() {
        return this.fromIterator.hasNext();
    }

    public final Object next() {
        return this.o0000OO0.o0000OO0.convert(this.fromIterator.next());
    }

    public final void remove() {
        this.fromIterator.remove();
    }
}
