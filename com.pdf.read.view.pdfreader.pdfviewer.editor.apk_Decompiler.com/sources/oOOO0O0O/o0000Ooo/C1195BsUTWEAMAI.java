package oOOO0O0O.o0000OOo;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000OOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1195BsUTWEAMAI implements List, C8271HISPj7KHQ7 {
    private final int maxIndex;
    private final int minIndex;
    public final /* synthetic */ R7N8DF4OVS o0000OO0;

    public C1195BsUTWEAMAI(R7N8DF4OVS r7n8df4ovs, int i, int i2) {
        this.o0000OO0 = r7n8df4ovs;
        this.minIndex = i;
        this.maxIndex = i2;
    }

    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        return this.o0000OO0.values[i + this.minIndex];
    }

    public final int indexOf(Object obj) {
        int i = this.minIndex;
        int i2 = this.maxIndex;
        if (i > i2) {
            return -1;
        }
        while (!C8255OooO0o0.OooO0o(this.o0000OO0.values[i], obj)) {
            if (i == i2) {
                return -1;
            }
            i++;
        }
        return i - this.minIndex;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Iterator iterator() {
        int i = this.minIndex;
        return new C1196DxDJysLV5r(this.o0000OO0, i, i, this.maxIndex);
    }

    public final int lastIndexOf(Object obj) {
        int i = this.maxIndex;
        int i2 = this.minIndex;
        if (i2 > i) {
            return -1;
        }
        while (!C8255OooO0o0.OooO0o(this.o0000OO0.values[i], obj)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - this.minIndex;
    }

    public final ListIterator listIterator() {
        int i = this.minIndex;
        return new C1196DxDJysLV5r(this.o0000OO0, i, i, this.maxIndex);
    }

    public final Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.maxIndex - this.minIndex;
    }

    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final List subList(int i, int i2) {
        int i3 = this.minIndex;
        return new C1195BsUTWEAMAI(this.o0000OO0, i + i3, i3 + i2);
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final ListIterator listIterator(int i) {
        int i2 = this.minIndex;
        int i3 = this.maxIndex;
        return new C1196DxDJysLV5r(this.o0000OO0, i + i2, i2, i3);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
