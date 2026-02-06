package oOOO0O0O.OoooOo0;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooOo0.OooOo0O  reason: case insensitive filesystem */
public final class C0792OooOo0O implements Iterator, C8271HISPj7KHQ7 {
    private int index;
    public final /* synthetic */ C0789OooOOoo o0000OO0;

    public C0792OooOo0O(C0789OooOOoo oooOOoo) {
        this.o0000OO0 = oooOOoo;
    }

    public final boolean hasNext() {
        return this.index < this.o0000OO0.cWbN6pumKk();
    }

    public final Object next() {
        int i = this.index;
        this.index = i + 1;
        return this.o0000OO0.SJowARcXwM(i);
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
