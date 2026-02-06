package androidx.collection;

import java.util.Iterator;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8315OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements Iterator, C8271HISPj7KHQ7 {
    private int current = -1;
    private final Iterator<Object> iterator;
    public final /* synthetic */ C0781OooOO0O o0000OO0;

    public HISPj7KHQ7(C0781OooOO0O oooOO0O) {
        this.o0000OO0 = oooOO0O;
        this.iterator = C8315OooO0o0.HISPj7KHQ7(new MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1(oooOO0O, this, (C9872eyd3OXAZgV) null));
    }

    public final void HISPj7KHQ7(int i) {
        this.current = i;
    }

    public final boolean hasNext() {
        return this.iterator.hasNext();
    }

    public final Object next() {
        return this.iterator.next();
    }

    public final void remove() {
        int i = this.current;
        if (i != -1) {
            this.o0000OO0.OooO0O0(i);
            this.current = -1;
        }
    }
}
