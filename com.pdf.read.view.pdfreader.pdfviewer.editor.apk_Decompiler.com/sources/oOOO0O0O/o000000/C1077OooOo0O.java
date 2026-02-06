package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.DxDJysLV5r;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8186OooOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8274eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000000.OooOo0O  reason: case insensitive filesystem */
public final class C1077OooOo0O implements List, C8274eyd3OXAZgV {
    private final int offset;
    private final DxDJysLV5r parentList;
    private int size;
    private int structure;

    public C1077OooOo0O(DxDJysLV5r dxDJysLV5r, int i, int i2) {
        this.parentList = dxDJysLV5r;
        this.offset = i;
        this.structure = dxDJysLV5r.DxDJysLV5r();
        this.size = i2 - i;
    }

    public final void HISPj7KHQ7() {
        if (this.parentList.DxDJysLV5r() != this.structure) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean add(Object obj) {
        HISPj7KHQ7();
        this.parentList.add(this.offset + this.size, obj);
        this.size++;
        this.structure = this.parentList.DxDJysLV5r();
        return true;
    }

    public final boolean addAll(Collection collection) {
        return addAll(this.size, collection);
    }

    public final void clear() {
        if (this.size > 0) {
            HISPj7KHQ7();
            DxDJysLV5r dxDJysLV5r = this.parentList;
            int i = this.offset;
            dxDJysLV5r.OooO00o(i, this.size + i);
            this.size = 0;
            this.structure = this.parentList.DxDJysLV5r();
        }
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    public final boolean containsAll(Collection collection) {
        Iterable<Object> iterable = collection;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object contains : iterable) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        HISPj7KHQ7();
        C1069OooO0oO.Wja3o2vx62(i, this.size);
        return this.parentList.get(this.offset + i);
    }

    public final int indexOf(Object obj) {
        HISPj7KHQ7();
        int i = this.offset;
        Iterator it2 = C6676OooO0o.o0000oo(i, this.size + i).iterator();
        while (it2.hasNext()) {
            int HISPj7KHQ7 = ((C8186OooOo0) it2).HISPj7KHQ7();
            if (C8255OooO0o0.OooO0o(obj, this.parentList.get(HISPj7KHQ7))) {
                return HISPj7KHQ7 - this.offset;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.size == 0;
    }

    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int lastIndexOf(Object obj) {
        HISPj7KHQ7();
        int i = this.offset + this.size;
        while (true) {
            i--;
            if (i < this.offset) {
                return -1;
            }
            if (C8255OooO0o0.OooO0o(obj, this.parentList.get(i))) {
                return i - this.offset;
            }
        }
    }

    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        Iterator it2 = collection.iterator();
        while (true) {
            boolean z = false;
            while (true) {
                if (!it2.hasNext()) {
                    return z;
                }
                if (remove(it2.next()) || z) {
                    z = true;
                }
            }
        }
    }

    public final boolean retainAll(Collection collection) {
        HISPj7KHQ7();
        DxDJysLV5r dxDJysLV5r = this.parentList;
        int i = this.offset;
        int OooO0O0 = dxDJysLV5r.OooO0O0(i, collection, this.size + i);
        if (OooO0O0 > 0) {
            this.structure = this.parentList.DxDJysLV5r();
            this.size -= OooO0O0;
        }
        return OooO0O0 > 0;
    }

    public final Object set(int i, Object obj) {
        C1069OooO0oO.Wja3o2vx62(i, this.size);
        HISPj7KHQ7();
        Object obj2 = this.parentList.set(i + this.offset, obj);
        this.structure = this.parentList.DxDJysLV5r();
        return obj2;
    }

    public final int size() {
        return this.size;
    }

    public final List subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= this.size) {
            HISPj7KHQ7();
            DxDJysLV5r dxDJysLV5r = this.parentList;
            int i3 = this.offset;
            return new C1077OooOo0O(dxDJysLV5r, i + i3, i2 + i3);
        }
        SJowARcXwM.Oooo00O("fromIndex or toIndex are out of bounds");
        throw null;
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final ListIterator listIterator(int i) {
        HISPj7KHQ7();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i - 1;
        return new C1076OooOo0(ref$IntRef, this);
    }

    public final Object[] toArray(Object[] objArr) {
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }

    public final boolean addAll(int i, Collection collection) {
        HISPj7KHQ7();
        boolean addAll = this.parentList.addAll(i + this.offset, collection);
        if (addAll) {
            this.size = collection.size() + this.size;
            this.structure = this.parentList.DxDJysLV5r();
        }
        return addAll;
    }

    public final Object remove(int i) {
        HISPj7KHQ7();
        Object remove = this.parentList.remove(this.offset + i);
        this.size--;
        this.structure = this.parentList.DxDJysLV5r();
        return remove;
    }

    public final void add(int i, Object obj) {
        HISPj7KHQ7();
        this.parentList.add(this.offset + i, obj);
        this.size++;
        this.structure = this.parentList.DxDJysLV5r();
    }
}
