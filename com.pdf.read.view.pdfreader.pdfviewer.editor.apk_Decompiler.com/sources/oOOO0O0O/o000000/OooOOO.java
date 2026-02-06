package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.DxDJysLV5r;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class OooOOO implements ListIterator, C8271HISPj7KHQ7 {
    private int index;
    private int lastRequested = -1;
    private final DxDJysLV5r list;
    private int structure;

    public OooOOO(DxDJysLV5r dxDJysLV5r, int i) {
        this.list = dxDJysLV5r;
        this.index = i - 1;
        this.structure = dxDJysLV5r.DxDJysLV5r();
    }

    public final void HISPj7KHQ7() {
        if (this.list.DxDJysLV5r() != this.structure) {
            throw new ConcurrentModificationException();
        }
    }

    public final void add(Object obj) {
        HISPj7KHQ7();
        this.list.add(this.index + 1, obj);
        this.lastRequested = -1;
        this.index++;
        this.structure = this.list.DxDJysLV5r();
    }

    public final boolean hasNext() {
        return this.index < this.list.size() - 1;
    }

    public final boolean hasPrevious() {
        return this.index >= 0;
    }

    public final Object next() {
        HISPj7KHQ7();
        int i = this.index + 1;
        this.lastRequested = i;
        C1069OooO0oO.Wja3o2vx62(i, this.list.size());
        Object obj = this.list.get(i);
        this.index = i;
        return obj;
    }

    public final int nextIndex() {
        return this.index + 1;
    }

    public final Object previous() {
        HISPj7KHQ7();
        C1069OooO0oO.Wja3o2vx62(this.index, this.list.size());
        int i = this.index;
        this.lastRequested = i;
        this.index--;
        return this.list.get(i);
    }

    public final int previousIndex() {
        return this.index;
    }

    public final void remove() {
        HISPj7KHQ7();
        this.list.remove(this.index);
        this.index--;
        this.lastRequested = -1;
        this.structure = this.list.DxDJysLV5r();
    }

    public final void set(Object obj) {
        HISPj7KHQ7();
        int i = this.lastRequested;
        if (i >= 0) {
            this.list.set(i, obj);
            this.structure = this.list.DxDJysLV5r();
            return;
        }
        throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString());
    }
}
