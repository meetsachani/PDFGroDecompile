package oOOO0O0O.oO00O;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.oO00O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7273Wja3o2vx62 implements Iterator {
    private int nextIndex;
    public final /* synthetic */ C7275eyd3OXAZgV o0000OO0;
    private boolean removed;

    public C7273Wja3o2vx62(C7275eyd3OXAZgV eyd3oxazgv) {
        this.o0000OO0 = eyd3oxazgv;
    }

    public final boolean hasNext() {
        return this.nextIndex < this.o0000OO0.o0000OO0;
    }

    public final Object next() {
        int i = this.nextIndex;
        C7275eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        if (i != eyd3oxazgv.o0000OO0) {
            this.nextIndex = i + 1;
            return new C7258HISPj7KHQ7(eyd3oxazgv, i);
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        int i = this.nextIndex - 1;
        if (this.removed || i < 0) {
            throw new IllegalArgumentException();
        }
        this.o0000OO0.SJowARcXwM(i << 1);
        this.removed = true;
    }
}
