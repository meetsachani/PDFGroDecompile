package oOOO0O0O.o0ooOO0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8274eyd3OXAZgV;

public final class eyd3OXAZgV implements List, C8274eyd3OXAZgV {
    private int end;
    private final List<Object> list;
    private final int start;

    public eyd3OXAZgV(int i, int i2, List list2) {
        this.list = list2;
        this.start = i;
        this.end = i2;
    }

    public final boolean add(Object obj) {
        List<Object> list2 = this.list;
        int i = this.end;
        this.end = i + 1;
        list2.add(i, obj);
        return true;
    }

    public final boolean addAll(int i, Collection collection) {
        this.list.addAll(i + this.start, collection);
        this.end = collection.size() + this.end;
        return collection.size() > 0;
    }

    public final void clear() {
        int i = this.end - 1;
        int i2 = this.start;
        if (i2 <= i) {
            while (true) {
                this.list.remove(i);
                if (i == i2) {
                    break;
                }
                i--;
            }
        }
        this.end = this.start;
    }

    public final boolean contains(Object obj) {
        int i = this.end;
        for (int i2 = this.start; i2 < i; i2++) {
            if (C8255OooO0o0.OooO0o(this.list.get(i2), obj)) {
                return true;
            }
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.R7N8DF4OVS(i, this);
        return this.list.get(i + this.start);
    }

    public final int indexOf(Object obj) {
        int i = this.end;
        for (int i2 = this.start; i2 < i; i2++) {
            if (C8255OooO0o0.OooO0o(this.list.get(i2), obj)) {
                return i2 - this.start;
            }
        }
        return -1;
    }

    public final boolean isEmpty() {
        return this.end == this.start;
    }

    public final Iterator iterator() {
        return new DxDJysLV5r(this, 0);
    }

    public final int lastIndexOf(Object obj) {
        int i = this.end - 1;
        int i2 = this.start;
        if (i2 > i) {
            return -1;
        }
        while (!C8255OooO0o0.OooO0o(this.list.get(i), obj)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - this.start;
    }

    public final ListIterator listIterator() {
        return new DxDJysLV5r(this, 0);
    }

    public final boolean remove(Object obj) {
        int i = this.end;
        for (int i2 = this.start; i2 < i; i2++) {
            if (C8255OooO0o0.OooO0o(this.list.get(i2), obj)) {
                this.list.remove(i2);
                this.end--;
                return true;
            }
        }
        return false;
    }

    public final boolean removeAll(Collection collection) {
        int i = this.end;
        for (Object remove : collection) {
            remove(remove);
        }
        return i != this.end;
    }

    public final boolean retainAll(Collection collection) {
        int i = this.end;
        int i2 = i - 1;
        int i3 = this.start;
        if (i3 <= i2) {
            while (true) {
                if (!collection.contains(this.list.get(i2))) {
                    this.list.remove(i2);
                    this.end--;
                }
                if (i2 == i3) {
                    break;
                }
                i2--;
            }
        }
        return i != this.end;
    }

    public final Object set(int i, Object obj) {
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.R7N8DF4OVS(i, this);
        return this.list.set(i + this.start, obj);
    }

    public final int size() {
        return this.end - this.start;
    }

    public final List subList(int i, int i2) {
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.cWbN6pumKk(i, i2, this);
        return new eyd3OXAZgV(i, i2, this);
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final void add(int i, Object obj) {
        this.list.add(i + this.start, obj);
        this.end++;
    }

    public final ListIterator listIterator(int i) {
        return new DxDJysLV5r(this, i);
    }

    public final Object[] toArray(Object[] objArr) {
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }

    public final boolean addAll(Collection collection) {
        this.list.addAll(this.end, collection);
        this.end = collection.size() + this.end;
        return collection.size() > 0;
    }

    public final Object remove(int i) {
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.R7N8DF4OVS(i, this);
        this.end--;
        return this.list.remove(i + this.start);
    }
}
