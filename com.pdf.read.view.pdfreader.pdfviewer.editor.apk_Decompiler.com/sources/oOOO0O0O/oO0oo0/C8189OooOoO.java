package oOOO0O0O.oO0oO0;

import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;

/* renamed from: oOOO0O0O.oO0oO0.OooOoO  reason: case insensitive filesystem */
public final class C8189OooOoO implements ListIterator, C8271HISPj7KHQ7 {
    private final ListIterator<Object> delegateIterator;
    public final /* synthetic */ C8191OooOoOO o0000OO0;

    public C8189OooOoO(C8191OooOoOO oooOoOO, int i) {
        this.o0000OO0 = oooOoOO;
        List HISPj7KHQ7 = oooOoOO.delegate;
        if (i < 0 || i > oooOoOO.size()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Position index ", " must be in range [");
            OooOO0.append(new C8301R7N8DF4OVS(0, oooOoOO.size(), 1));
            OooOO0.append("].");
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        this.delegateIterator = HISPj7KHQ7.listIterator(oooOoOO.size() - i);
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean hasNext() {
        return this.delegateIterator.hasPrevious();
    }

    public final boolean hasPrevious() {
        return this.delegateIterator.hasNext();
    }

    public final Object next() {
        return this.delegateIterator.previous();
    }

    public final int nextIndex() {
        return OooOO0O.o00Oo0(this.o0000OO0) - this.delegateIterator.previousIndex();
    }

    public final Object previous() {
        return this.delegateIterator.next();
    }

    public final int previousIndex() {
        return OooOO0O.o00Oo0(this.o0000OO0) - this.delegateIterator.nextIndex();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
