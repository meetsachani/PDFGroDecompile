package oOOO0O0O.oOo00Oo0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.oOo00Oo0.o000O0o  reason: case insensitive filesystem */
public final class C9837o000O0o implements Iterator {
    private boolean canRemove;
    private C9836o0000ooO currentEntry;
    private final Iterator<C9836o0000ooO> entryIterator;
    private int laterCount;
    private final o000 multiset;
    private int totalCount;

    public C9837o000O0o(o000 o000, Iterator it2) {
        this.multiset = o000;
        this.entryIterator = it2;
    }

    public final boolean hasNext() {
        return this.laterCount > 0 || this.entryIterator.hasNext();
    }

    public final Object next() {
        if (hasNext()) {
            if (this.laterCount == 0) {
                C9836o0000ooO next = this.entryIterator.next();
                this.currentEntry = next;
                int count = next.getCount();
                this.laterCount = count;
                this.totalCount = count;
            }
            this.laterCount--;
            this.canRemove = true;
            return this.currentEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        C9850o000Ooo.OooO00o(this.canRemove);
        if (this.totalCount == 1) {
            this.entryIterator.remove();
        } else {
            this.multiset.remove(this.currentEntry.getElement());
        }
        this.totalCount--;
        this.canRemove = false;
    }
}
