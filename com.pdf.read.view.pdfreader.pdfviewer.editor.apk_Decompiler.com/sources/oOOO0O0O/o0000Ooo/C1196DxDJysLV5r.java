package oOOO0O0O.o0000OOo;

import java.util.ListIterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000OOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1196DxDJysLV5r implements ListIterator, C8271HISPj7KHQ7 {
    private int index;
    private final int maxIndex;
    private final int minIndex;
    public final /* synthetic */ R7N8DF4OVS o0000OO0;

    public C1196DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, int i, int i2, int i3) {
        this.o0000OO0 = r7n8df4ovs;
        this.index = i;
        this.minIndex = i2;
        this.maxIndex = i3;
    }

    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean hasNext() {
        return this.index < this.maxIndex;
    }

    public final boolean hasPrevious() {
        return this.index > this.minIndex;
    }

    public final Object next() {
        Object[] BsUTWEAMAI = this.o0000OO0.values;
        int i = this.index;
        this.index = i + 1;
        return BsUTWEAMAI[i];
    }

    public final int nextIndex() {
        return this.index - this.minIndex;
    }

    public final Object previous() {
        Object[] BsUTWEAMAI = this.o0000OO0.values;
        int i = this.index - 1;
        this.index = i;
        return BsUTWEAMAI[i];
    }

    public final int previousIndex() {
        return (this.index - this.minIndex) - 1;
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1196DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, int i, int i2) {
        this(r7n8df4ovs, (i2 & 1) != 0 ? 0 : i, 0, r7n8df4ovs.size());
    }
}
