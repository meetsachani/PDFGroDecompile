package oOOO0O0O.o00oO0o;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00oO0o.OooOoO  reason: case insensitive filesystem */
public final class C3022OooOoO implements Iterator, C8271HISPj7KHQ7 {
    private final int end;
    private int index;
    private final o00O0O table;
    private final int version;

    public C3022OooOoO(o00O0O o00o0o, int i, int i2) {
        this.table = o00o0o;
        this.end = i2;
        this.index = i;
        this.version = o00o0o.OooO();
        if (o00o0o.OooOO0()) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean hasNext() {
        return this.index < this.end;
    }

    public final Object next() {
        if (this.table.OooO() == this.version) {
            int i = this.index;
            this.index = o00Ooo.eyd3OXAZgV(i, this.table.OooO0Oo()) + i;
            return new o00Oo0(this.table, i, this.version);
        }
        throw new ConcurrentModificationException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
