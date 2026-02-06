package oOOO0O0O.o0000OO;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class Oooo000 implements Collection, C8271HISPj7KHQ7 {
    private final Set<Object> set = new LinkedHashSet();

    public final void HISPj7KHQ7(Object obj) {
        this.set.add(obj);
    }

    public final boolean add(Object obj) {
        return this.set.add(obj);
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        this.set.clear();
    }

    public final boolean contains(Object obj) {
        return this.set.contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.set.containsAll(collection);
    }

    public final boolean isEmpty() {
        return this.set.isEmpty();
    }

    public final Iterator iterator() {
        return this.set.iterator();
    }

    public final boolean remove(Object obj) {
        return this.set.remove(obj);
    }

    public final boolean removeAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "slotIds");
        return this.set.remove(collection);
    }

    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "slotIds");
        return this.set.retainAll(collection);
    }

    public final int size() {
        return this.set.size();
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
