package oOOO0O0O.o0Ooo;

import java.util.Iterator;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class oo0o0Oo implements Iterator {
    public final /* synthetic */ Iterator o0000OO;
    public boolean o0000OO0 = true;

    public oo0o0Oo(Iterator it2) {
        this.o0000OO = it2;
    }

    public final boolean hasNext() {
        return this.o0000OO.hasNext();
    }

    public final Object next() {
        Object next = this.o0000OO.next();
        this.o0000OO0 = false;
        return next;
    }

    public final void remove() {
        C8275HISPj7KHQ7.OooOO0o(!this.o0000OO0);
        this.o0000OO.remove();
    }
}
