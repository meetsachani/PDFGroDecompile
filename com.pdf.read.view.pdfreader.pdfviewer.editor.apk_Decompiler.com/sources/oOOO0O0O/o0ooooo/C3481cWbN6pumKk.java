package oOOO0O0O.o0ooOoO;

import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.o0ooOoO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3481cWbN6pumKk extends C3478HISPj7KHQ7 {
    private final Object element;

    public C3481cWbN6pumKk(Object obj, int i) {
        super(i, 1);
        this.element = obj;
    }

    public final Object next() {
        if (hasNext()) {
            BsUTWEAMAI(HISPj7KHQ7() + 1);
            return this.element;
        }
        throw new NoSuchElementException();
    }

    public final Object previous() {
        if (hasPrevious()) {
            BsUTWEAMAI(HISPj7KHQ7() - 1);
            return this.element;
        }
        throw new NoSuchElementException();
    }
}
