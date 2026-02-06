package oOOO0O0O.o0Ooo;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class o000OOoO implements Iterator {
    private boolean canRemove;
    private C5250o000OO0o currentEntry;
    private final Iterator<C5250o000OO0o> entryIterator;
    private int laterCount;
    private final o000OOO multiset;
    private int totalCount;

    public o000OOoO(o000OOO o000ooo, Iterator it2) {
        this.multiset = o000ooo;
        this.entryIterator = it2;
    }

    public final boolean hasNext() {
        return this.laterCount > 0 || this.entryIterator.hasNext();
    }

    public final Object next() {
        if (hasNext()) {
            if (this.laterCount == 0) {
                C5250o000OO0o next = this.entryIterator.next();
                this.currentEntry = next;
                int count = next.getCount();
                this.laterCount = count;
                this.totalCount = count;
            }
            this.laterCount--;
            this.canRemove = true;
            C5250o000OO0o o000oo0o = this.currentEntry;
            Objects.requireNonNull(o000oo0o);
            return o000oo0o.getElement();
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        C8275HISPj7KHQ7.OooOO0o(this.canRemove);
        if (this.totalCount == 1) {
            this.entryIterator.remove();
        } else {
            o000OOO o000ooo = this.multiset;
            C5250o000OO0o o000oo0o = this.currentEntry;
            Objects.requireNonNull(o000oo0o);
            o000ooo.remove(o000oo0o.getElement());
        }
        this.totalCount--;
        this.canRemove = false;
    }
}
