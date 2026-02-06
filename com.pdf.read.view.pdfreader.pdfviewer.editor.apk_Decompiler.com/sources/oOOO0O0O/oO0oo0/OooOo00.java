package oOOO0O0O.oO0oO0;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class OooOo00 implements Iterator, C8271HISPj7KHQ7 {
    private int index;
    @NotNull
    private final Iterator<Object> iterator;

    public OooOo00(Iterator it2) {
        C8255OooO0o0.OooOOO0(it2, "iterator");
        this.iterator = it2;
    }

    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    public final Object next() {
        int i = this.index;
        this.index = i + 1;
        if (i >= 0) {
            return new C8183OooOOo(i, this.iterator.next());
        }
        OooOO0O.o00oO0O();
        throw null;
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
