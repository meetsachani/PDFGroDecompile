package oOOO0O0O.OoooOo0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooOo0.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C0794R7N8DF4OVS implements Iterator, C8271HISPj7KHQ7 {
    private boolean canRemove;
    private int index;
    private int size;

    public C0794R7N8DF4OVS(int i) {
        this.size = i;
    }

    public abstract void DxDJysLV5r(int i);

    public abstract Object HISPj7KHQ7(int i);

    public final boolean hasNext() {
        return this.index < this.size;
    }

    public final Object next() {
        if (hasNext()) {
            Object HISPj7KHQ7 = HISPj7KHQ7(this.index);
            this.index++;
            this.canRemove = true;
            return HISPj7KHQ7;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.canRemove) {
            int i = this.index - 1;
            this.index = i;
            DxDJysLV5r(i);
            this.size--;
            this.canRemove = false;
            return;
        }
        throw new IllegalStateException("Call next() before removing an element.".toString());
    }
}
