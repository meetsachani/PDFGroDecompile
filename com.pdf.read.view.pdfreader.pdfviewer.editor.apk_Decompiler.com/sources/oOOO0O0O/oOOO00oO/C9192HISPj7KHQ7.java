package oOOO0O0O.oOOO00oO;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.oOOO00oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9192HISPj7KHQ7 implements Iterator {
    private final Object[] dataArray;
    private int position = 0;

    public C9192HISPj7KHQ7(Object[] objArr) {
        this.dataArray = objArr;
    }

    public final boolean hasNext() {
        return this.position < this.dataArray.length;
    }

    public final Object next() {
        int i = this.position;
        Object[] objArr = this.dataArray;
        if (i != objArr.length) {
            this.position = i + 1;
            return objArr[i];
        }
        throw new NoSuchElementException("Out of elements: " + this.position);
    }

    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove element from an Array.");
    }
}
