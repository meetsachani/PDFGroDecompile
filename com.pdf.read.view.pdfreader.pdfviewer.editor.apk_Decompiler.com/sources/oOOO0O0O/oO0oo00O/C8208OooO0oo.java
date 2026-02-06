package oOOO0O0O.oO0oO00o;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO00o.OooO0oo  reason: case insensitive filesystem */
public final class C8208OooO0oo implements Iterator, C8271HISPj7KHQ7 {
    @NotNull
    private final int[] array;
    private int index;

    public C8208OooO0oo(int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "array");
        this.array = iArr;
    }

    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    public final Object next() {
        int i = this.index;
        int[] iArr = this.array;
        if (i < iArr.length) {
            this.index = i + 1;
            return new C8207OooO0oO(iArr[i]);
        }
        throw new NoSuchElementException(String.valueOf(this.index));
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
