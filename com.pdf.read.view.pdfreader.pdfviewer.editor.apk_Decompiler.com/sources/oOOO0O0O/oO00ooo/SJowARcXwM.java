package oOOO0O0O.oO00OOO;

import java.util.Iterator;

public final class SJowARcXwM implements Iterator {
    private final Iterator<Object> fromIterator;
    public final /* synthetic */ OyIbF7L6XB o0000OO0;

    public SJowARcXwM(OyIbF7L6XB oyIbF7L6XB) {
        this.o0000OO0 = oyIbF7L6XB;
        this.fromIterator = oyIbF7L6XB.o0000OO.iterator();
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
