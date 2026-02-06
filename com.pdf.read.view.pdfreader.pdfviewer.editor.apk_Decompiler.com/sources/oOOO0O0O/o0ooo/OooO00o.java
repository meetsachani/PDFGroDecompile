package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public abstract class OooO00o extends AbstractCollection implements o000OOO {
    private transient Set<Object> elementSet;
    private transient Set<C5250o000OO0o> entrySet;

    public final boolean add(Object obj) {
        add(obj, 1);
        return true;
    }

    public final boolean addAll(Collection<Object> collection) {
        return C4924OoooOoO.BsUTWEAMAI(this, collection);
    }

    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public Set<Object> createElementSet() {
        return new C5221SJowARcXwM(this);
    }

    public Set<C5250o000OO0o> createEntrySet() {
        return new C5219OyIbF7L6XB(this, 0);
    }

    public abstract int distinctElements();

    public abstract Iterator elementIterator();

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

    public Set<C5250o000OO0o> entrySet() {
        Set<C5250o000OO0o> set = this.entrySet;
        if (set != null) {
            return set;
        }
        Set<C5250o000OO0o> createEntrySet = createEntrySet();
        this.entrySet = createEntrySet;
        return createEntrySet;
    }

    public final boolean equals(Object obj) {
        return C4924OoooOoO.OooO0O0(this, obj);
    }

    public final int hashCode() {
        return entrySet().hashCode();
    }

    public boolean isEmpty() {
        return entrySet().isEmpty();
    }

    public final boolean remove(Object obj) {
        return remove(obj, 1) > 0;
    }

    public final boolean removeAll(Collection<?> collection) {
        if (collection instanceof o000OOO) {
            collection = ((o000OOO) collection).elementSet();
        }
        return elementSet().removeAll(collection);
    }

    public final boolean retainAll(Collection<?> collection) {
        collection.getClass();
        if (collection instanceof o000OOO) {
            collection = ((o000OOO) collection).elementSet();
        }
        return elementSet().retainAll(collection);
    }

    public boolean setCount(Object obj, int i, int i2) {
        return C4924OoooOoO.OooOOoo(this, obj, i, i2);
    }

    public final String toString() {
        return entrySet().toString();
    }

    public int add(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    public int setCount(Object obj, int i) {
        C8275HISPj7KHQ7.OooO(i, "count");
        int count = count(obj);
        int i2 = i - count;
        if (i2 > 0) {
            add(obj, i2);
        } else if (i2 < 0) {
            remove(obj, -i2);
        }
        return count;
    }
}
