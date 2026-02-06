package oOOO0O0O.oO0oO00o;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO00o.OooOOOO  reason: case insensitive filesystem */
public final class C8214OooOOOO implements Iterator, C8271HISPj7KHQ7 {
    @NotNull
    private final short[] array;
    private int index;

    public C8214OooOOOO(short[] sArr) {
        C8255OooO0o0.OooOOO0(sArr, "array");
        this.array = sArr;
    }

    public final boolean hasNext() {
        return this.index < this.array.length;
    }

    public final Object next() {
        int i = this.index;
        short[] sArr = this.array;
        if (i < sArr.length) {
            this.index = i + 1;
            return new C8212OooOOO(sArr[i]);
        }
        throw new NoSuchElementException(String.valueOf(this.index));
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
