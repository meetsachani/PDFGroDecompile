package oOOO0O0O.oO0oO0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oO0.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8195Wja3o2vx62 implements Iterator, C8271HISPj7KHQ7 {
    @Nullable
    private Object nextValue;
    private int state;

    public final void BsUTWEAMAI(Object obj) {
        this.nextValue = obj;
        this.state = 1;
    }

    public final void DxDJysLV5r() {
        this.state = 2;
    }

    public abstract void HISPj7KHQ7();

    public final boolean hasNext() {
        int i = this.state;
        if (i == 0) {
            this.state = 3;
            HISPj7KHQ7();
            if (this.state != 1) {
                return false;
            }
        } else if (i != 1) {
            if (i == 2) {
                return false;
            }
            throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
        }
        return true;
    }

    public final Object next() {
        int i = this.state;
        if (i == 1) {
            this.state = 0;
            return this.nextValue;
        }
        if (i != 2) {
            this.state = 3;
            HISPj7KHQ7();
            if (this.state == 1) {
                this.state = 0;
                return this.nextValue;
            }
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
