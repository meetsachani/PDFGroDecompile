package oOOO0O0O.oOOO0Oo;

import java.lang.reflect.Array;
import java.util.Iterator;

/* renamed from: oOOO0O0O.oOOO0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9222HISPj7KHQ7 implements Iterator {
    private final Object array;
    private int currentIndex = 0;

    public C9222HISPj7KHQ7(Object obj) {
        if (obj.getClass().isArray()) {
            this.array = obj;
            return;
        }
        throw new IllegalArgumentException("not an array");
    }

    public final boolean hasNext() {
        return this.currentIndex < Array.getLength(this.array);
    }

    public final Object next() {
        Object obj = this.array;
        int i = this.currentIndex;
        this.currentIndex = i + 1;
        return Array.get(obj, i);
    }

    public final void remove() {
        throw new UnsupportedOperationException("cannot remove items from an array");
    }
}
