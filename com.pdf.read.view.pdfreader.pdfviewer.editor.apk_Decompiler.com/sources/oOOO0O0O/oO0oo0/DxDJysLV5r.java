package oOOO0O0O.oO0oO0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public class DxDJysLV5r implements Iterator, C8271HISPj7KHQ7 {
    private int index;
    public final /* synthetic */ cWbN6pumKk o0000OO0;

    public DxDJysLV5r(cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = cwbn6pumkk;
    }

    public final void DxDJysLV5r(int i) {
        this.index = i;
    }

    public final int HISPj7KHQ7() {
        return this.index;
    }

    public final boolean hasNext() {
        return this.index < this.o0000OO0.size();
    }

    public final Object next() {
        if (hasNext()) {
            int i = this.index;
            this.index = i + 1;
            return this.o0000OO0.get(i);
        }
        throw new NoSuchElementException();
    }

    public int nextIndex() {
        return HISPj7KHQ7();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
