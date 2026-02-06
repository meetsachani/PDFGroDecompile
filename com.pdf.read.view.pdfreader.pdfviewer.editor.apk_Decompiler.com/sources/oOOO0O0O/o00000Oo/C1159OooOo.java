package oOOO0O0O.o00000oo;

import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00000oo.OooOo  reason: case insensitive filesystem */
public final class C1159OooOo implements Iterator, C8271HISPj7KHQ7 {

    /* renamed from: it  reason: collision with root package name */
    private final Iterator<C1166OooOoOO> f3638it;

    public C1159OooOo(C1165OooOoO0 oooOoO0) {
        this.f3638it = oooOoO0.children.iterator();
    }

    public final boolean hasNext() {
        return this.f3638it.hasNext();
    }

    public final Object next() {
        return this.f3638it.next();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
