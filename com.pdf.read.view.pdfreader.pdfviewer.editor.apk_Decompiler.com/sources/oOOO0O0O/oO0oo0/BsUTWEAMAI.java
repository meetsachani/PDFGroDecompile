package oOOO0O0O.oO0oO0;

import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class BsUTWEAMAI extends DxDJysLV5r implements ListIterator {
    public final /* synthetic */ cWbN6pumKk o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(cWbN6pumKk cwbn6pumkk, int i) {
        super(cwbn6pumkk);
        this.o0000OO = cwbn6pumkk;
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size = cwbn6pumkk.size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.Wja3o2vx62(i, size);
        DxDJysLV5r(i);
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean hasPrevious() {
        return HISPj7KHQ7() > 0;
    }

    public final Object previous() {
        if (hasPrevious()) {
            DxDJysLV5r(HISPj7KHQ7() - 1);
            return this.o0000OO.get(HISPj7KHQ7());
        }
        throw new NoSuchElementException();
    }

    public final int previousIndex() {
        return HISPj7KHQ7() - 1;
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
