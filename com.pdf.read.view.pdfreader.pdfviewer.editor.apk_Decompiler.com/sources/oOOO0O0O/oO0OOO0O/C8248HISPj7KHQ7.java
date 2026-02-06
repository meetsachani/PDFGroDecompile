package oOOO0O0O.oO0oOO0O;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8248HISPj7KHQ7 implements Iterator, C8271HISPj7KHQ7 {
    @NotNull
    private final double[] array;
    private int index;

    public C8248HISPj7KHQ7(double[] dArr) {
        C8255OooO0o0.OooOOO0(dArr, "array");
        this.array = dArr;
    }

    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    public final Object next() {
        try {
            double[] dArr = this.array;
            int i = this.index;
            this.index = i + 1;
            return Double.valueOf(dArr[i]);
        } catch (ArrayIndexOutOfBoundsException e) {
            this.index--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
