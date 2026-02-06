package oOOO0O0O.oO0oOOoO;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8303Wja3o2vx62 implements Iterator, C8271HISPj7KHQ7 {
    private final int finalElement;
    private boolean hasNext;
    private int next;
    private final int step;

    public C8303Wja3o2vx62(char c, char c2, int i) {
        this.step = i;
        this.finalElement = c2;
        boolean z = false;
        if (i <= 0 ? C8255OooO0o0.OooOOo(c, c2) >= 0 : C8255OooO0o0.OooOOo(c, c2) <= 0) {
            z = true;
        }
        this.hasNext = z;
        this.next = !z ? c2 : c;
    }

    public final boolean hasNext() {
        return this.hasNext;
    }

    public final Object next() {
        int i = this.next;
        if (i != this.finalElement) {
            this.next = this.step + i;
        } else if (this.hasNext) {
            this.hasNext = false;
        } else {
            throw new NoSuchElementException();
        }
        return Character.valueOf((char) i);
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
