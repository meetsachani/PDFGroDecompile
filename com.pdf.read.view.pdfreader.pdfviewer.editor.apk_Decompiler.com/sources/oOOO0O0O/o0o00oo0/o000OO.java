package oOOO0O0O.o0o00oo0;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class o000OO implements Iterator {
    public boolean hasNext() {
        return false;
    }

    public Object next() {
        throw new NoSuchElementException();
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}
