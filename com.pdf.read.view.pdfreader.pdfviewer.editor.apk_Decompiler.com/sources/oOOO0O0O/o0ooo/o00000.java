package oOOO0O0O.o0Ooo;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class o00000 implements Iterator {
    private Iterator<Object> iterator = C5225o000000o.o0000OO0;
    private Deque<Iterator<? extends Iterator<Object>>> metaIterators;
    private Iterator<Object> toRemove;
    private Iterator<? extends Iterator<Object>> topMetaIterator;

    public o00000(C5176OooOO0o oooOO0o) {
        this.topMetaIterator = oooOO0o;
    }

    public final boolean hasNext() {
        Iterator<? extends Iterator<Object>> it2;
        while (true) {
            Iterator<Object> it3 = this.iterator;
            it3.getClass();
            if (it3.hasNext()) {
                return true;
            }
            while (true) {
                Iterator<? extends Iterator<Object>> it4 = this.topMetaIterator;
                if (it4 != null && it4.hasNext()) {
                    it2 = this.topMetaIterator;
                    break;
                }
                Deque<Iterator<? extends Iterator<Object>>> deque = this.metaIterators;
                if (deque == null || deque.isEmpty()) {
                    it2 = null;
                } else {
                    this.topMetaIterator = this.metaIterators.removeFirst();
                }
            }
            it2 = null;
            this.topMetaIterator = it2;
            if (it2 == null) {
                return false;
            }
            Iterator<Object> it5 = (Iterator) it2.next();
            this.iterator = it5;
            if (it5 instanceof o00000) {
                o00000 o00000 = (o00000) it5;
                this.iterator = o00000.iterator;
                if (this.metaIterators == null) {
                    this.metaIterators = new ArrayDeque();
                }
                this.metaIterators.addFirst(this.topMetaIterator);
                if (o00000.metaIterators != null) {
                    while (!o00000.metaIterators.isEmpty()) {
                        this.metaIterators.addFirst(o00000.metaIterators.removeLast());
                    }
                }
                this.topMetaIterator = o00000.topMetaIterator;
            }
        }
    }

    public final Object next() {
        if (hasNext()) {
            Iterator<Object> it2 = this.iterator;
            this.toRemove = it2;
            return it2.next();
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        Iterator<Object> it2 = this.toRemove;
        if (it2 != null) {
            it2.remove();
            this.toRemove = null;
            return;
        }
        throw new IllegalStateException("no calls to next() since the last call to remove()");
    }
}
