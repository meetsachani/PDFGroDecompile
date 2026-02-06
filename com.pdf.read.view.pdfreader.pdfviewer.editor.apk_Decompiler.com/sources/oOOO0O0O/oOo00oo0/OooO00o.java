package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C7001Ooooo00;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public abstract class OooO00o extends AbstractCollection implements o000 {
    private transient Set<Object> elementSet;
    private transient Set<C9836o0000ooO> entrySet;

    public int add(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean addAll(Collection<Object> collection) {
        return C7001Ooooo00.HISPj7KHQ7(this, collection);
    }

    public void clear() {
        o0OOO0o.Wja3o2vx62(entryIterator());
    }

    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new SJowARcXwM(this);
    }

    public Set<C9836o0000ooO> createEntrySet() {
        return new OyIbF7L6XB(this, 0);
    }

    public abstract int distinctElements();

    public Set<Object> elementSet() {
        Set<Object> set = this.elementSet;
        if (set != null) {
            return set;
        }
        Set<Object> createElementSet = createElementSet();
        this.elementSet = createElementSet;
        return createElementSet;
    }

    public abstract Iterator entryIterator();

    public Set entrySet() {
        Set<C9836o0000ooO> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<C9836o0000ooO> createEntrySet = createEntrySet();
        this.entrySet = createEntrySet;
        return createEntrySet;
    }

    public boolean equals(Object obj) {
        return C7001Ooooo00.Wja3o2vx62(this, obj);
    }

    public int hashCode() {
        return entrySet().hashCode();
    }

    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    public boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    public boolean removeAll(Collection<?> collection) {
        int i = C7001Ooooo00.HISPj7KHQ7;
        if (collection instanceof o000) {
            collection = ((o000) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        int i = C7001Ooooo00.HISPj7KHQ7;
        collection.getClass();
        if (collection instanceof o000) {
            collection = ((o000) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public int setCount(Object obj, int i) {
        int i2 = C7001Ooooo00.HISPj7KHQ7;
        C9850o000Ooo.OyIbF7L6XB(i, "count");
        int count = count(obj);
        int i3 = i - count;
        if (i3 > 0) {
            add(obj, i3);
        } else if (i3 < 0) {
            remove(obj, -i3);
        }
        return count;
    }

    public int size() {
        return C7001Ooooo00.BsUTWEAMAI(this);
    }

    public String toString() {
        return entrySet().toString();
    }

    public boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    public boolean setCount(Object obj, int i, int i2) {
        int i3 = C7001Ooooo00.HISPj7KHQ7;
        C9850o000Ooo.OyIbF7L6XB(i, "oldCount");
        C9850o000Ooo.OyIbF7L6XB(i2, "newCount");
        if (count(obj) != i) {
            return false;
        }
        setCount(obj, i2);
        return true;
    }
}
