package oOOO0O0O.oO0oOOoo;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoo.OooO  reason: case insensitive filesystem */
public final class C8309OooO implements Iterator, C8271HISPj7KHQ7 {
    private final Iterator<Object> iterator;
    public final /* synthetic */ C8318OooOO0 o0000OO0;

    public C8309OooO(C8318OooOO0 oooOO0) {
        this.o0000OO0 = oooOO0;
        this.iterator = oooOO0.sequence.iterator();
    }

    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    public final Object next() {
        return this.o0000OO0.transformer.invoke(this.iterator.next());
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
