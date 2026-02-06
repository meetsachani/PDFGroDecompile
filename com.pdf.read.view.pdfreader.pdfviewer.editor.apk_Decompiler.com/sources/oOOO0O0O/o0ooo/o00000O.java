package oOOO0O0O.o0Ooo;

import java.util.NoSuchElementException;

public final class o00000O extends oOO00O {
    private static final Object SENTINEL = new Object();
    private Object valueOrSentinel;

    public o00000O(Object obj) {
        this.valueOrSentinel = obj;
    }

    public final boolean hasNext() {
        return this.valueOrSentinel != SENTINEL;
    }

    public final Object next() {
        Object obj = this.valueOrSentinel;
        Object obj2 = SENTINEL;
        if (obj != obj2) {
            this.valueOrSentinel = obj2;
            return obj;
        }
        throw new NoSuchElementException();
    }
}
