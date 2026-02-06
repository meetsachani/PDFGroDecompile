package oOOO0O0O.o0Ooo0oO;

import java.util.Iterator;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooO0OO  reason: case insensitive filesystem */
public final class C5366OooO0OO implements Iterator {
    private final Iterator<Object> fromIterator;
    public final /* synthetic */ C5367OooO0Oo o0000OO0;

    public C5366OooO0OO(C5367OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooO0Oo;
        this.fromIterator = oooO0Oo.o0000OO0.iterator();
    }

    public final boolean hasNext() {
        return this.fromIterator.hasNext();
    }

    public final Object next() {
        return this.o0000OO0.o0000OO.convert(this.fromIterator.next());
    }

    public final void remove() {
        this.fromIterator.remove();
    }
}
