package oOOO0O0O.o0Ooo;

import java.util.Iterator;
import java.util.Objects;

public final class o00oO0O extends oOO00O {
    public Object o0000OO;
    public int o0000OO0;
    public final /* synthetic */ Iterator o0000OOO;

    public o00oO0O(oOO00O ooo00o) {
        this.o0000OOO = ooo00o;
    }

    public final boolean hasNext() {
        return this.o0000OO0 > 0 || this.o0000OOO.hasNext();
    }

    public final Object next() {
        if (this.o0000OO0 <= 0) {
            C5250o000OO0o o000oo0o = (C5250o000OO0o) this.o0000OOO.next();
            this.o0000OO = o000oo0o.getElement();
            this.o0000OO0 = o000oo0o.getCount();
        }
        this.o0000OO0--;
        Object obj = this.o0000OO;
        Objects.requireNonNull(obj);
        return obj;
    }
}
