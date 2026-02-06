package oOOO0O0O.oO0oO00o;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO00o.OooOO0O  reason: case insensitive filesystem */
public final class C8210OooOO0O implements Iterator, C8271HISPj7KHQ7 {
    @NotNull
    private final long[] array;
    private int index;

    public C8210OooOO0O(long[] jArr) {
        C8255OooO0o0.OooOOO0(jArr, "array");
        this.array = jArr;
    }

    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    public final Object next() {
        int i = this.index;
        long[] jArr = this.array;
        if (i < jArr.length) {
            this.index = i + 1;
            return new C8209OooOO0(jArr[i]);
        }
        throw new NoSuchElementException(String.valueOf(this.index));
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
