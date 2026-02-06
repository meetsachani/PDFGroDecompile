package oOOO0O0O.o0ooOO0;

import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class DxDJysLV5r implements ListIterator, C8271HISPj7KHQ7 {
    private int index;
    private final List<Object> list;

    public DxDJysLV5r(List list2, int i) {
        this.list = list2;
        this.index = i;
    }

    public final void add(Object obj) {
        this.list.add(this.index, obj);
        this.index++;
    }

    public final boolean hasNext() {
        return this.index < this.list.size();
    }

    public final boolean hasPrevious() {
        return this.index > 0;
    }

    public final Object next() {
        List<Object> list2 = this.list;
        int i = this.index;
        this.index = i + 1;
        return list2.get(i);
    }

    public final int nextIndex() {
        return this.index;
    }

    public final Object previous() {
        int i = this.index - 1;
        this.index = i;
        return this.list.get(i);
    }

    public final int previousIndex() {
        return this.index - 1;
    }

    public final void remove() {
        int i = this.index - 1;
        this.index = i;
        this.list.remove(i);
    }

    public final void set(Object obj) {
        this.list.set(this.index, obj);
    }
}
