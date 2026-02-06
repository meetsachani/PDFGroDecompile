package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoo.OooO0oO  reason: case insensitive filesystem */
public final class C8316OooO0oO implements Iterator, C8271HISPj7KHQ7 {
    private final Iterator<Object> iterator;
    private Object nextItem;
    private int nextState = -1;
    public final /* synthetic */ C8317OooO0oo o0000OO0;

    public C8316OooO0oO(C8317OooO0oo oooO0oo) {
        this.o0000OO0 = oooO0oo;
        this.iterator = oooO0oo.sequence.iterator();
    }

    public final void HISPj7KHQ7() {
        if (this.iterator.hasNext()) {
            Object next = this.iterator.next();
            if (((Boolean) this.o0000OO0.predicate.invoke(next)).booleanValue()) {
                this.nextState = 1;
                this.nextItem = next;
                return;
            }
        }
        this.nextState = 0;
    }

    public final boolean hasNext() {
        if (this.nextState == -1) {
            HISPj7KHQ7();
        }
        return this.nextState == 1;
    }

    public final Object next() {
        if (this.nextState == -1) {
            HISPj7KHQ7();
        }
        if (this.nextState != 0) {
            Object obj = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
