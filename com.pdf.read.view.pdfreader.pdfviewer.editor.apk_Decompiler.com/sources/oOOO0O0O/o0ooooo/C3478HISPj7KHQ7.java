package oOOO0O0O.o0ooOoO;

import java.util.ListIterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C3478HISPj7KHQ7 implements ListIterator, C8271HISPj7KHQ7 {
    private int index;
    private int size;

    public C3478HISPj7KHQ7(int i, int i2) {
        this.index = i;
        this.size = i2;
    }

    public final void BsUTWEAMAI(int i) {
        this.index = i;
    }

    public final int DxDJysLV5r() {
        return this.size;
    }

    public final int HISPj7KHQ7() {
        return this.index;
    }

    public final void R7N8DF4OVS(int i) {
        this.size = i;
    }

    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean hasNext() {
        return this.index < this.size;
    }

    public final boolean hasPrevious() {
        return this.index > 0;
    }

    public final int nextIndex() {
        return this.index;
    }

    public final int previousIndex() {
        return this.index - 1;
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
