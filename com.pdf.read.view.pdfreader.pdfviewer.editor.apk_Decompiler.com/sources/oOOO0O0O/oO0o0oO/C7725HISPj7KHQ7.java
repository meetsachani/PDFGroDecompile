package oOOO0O0O.oO0O0oO;

import io.ktor.util.collections.HISPj7KHQ7;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8272R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7725HISPj7KHQ7 implements Set, C8272R7N8DF4OVS {
    @NotNull
    private final HISPj7KHQ7 delegate = new HISPj7KHQ7();

    public final boolean add(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "element");
        if (this.delegate.containsKey(obj)) {
            return false;
        }
        this.delegate.put(obj, Unit.INSTANCE);
        return true;
    }

    public final boolean addAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Iterable<Object> iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object add : iterable) {
            if (!add(add)) {
                return false;
            }
        }
        return true;
    }

    public final void clear() {
        this.delegate.clear();
    }

    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        return this.delegate.containsKey(obj);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return collection.containsAll(this.delegate.keySet());
    }

    public final boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    public final Iterator iterator() {
        return this.delegate.keySet().iterator();
    }

    public final boolean remove(Object obj) {
        return (obj == null || this.delegate.remove(obj) == null) ? false : true;
    }

    public final boolean removeAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Iterable<Object> iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object remove : iterable) {
            if (!remove(remove)) {
                return false;
            }
        }
        return true;
    }

    public final boolean retainAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object next : this.delegate.keySet()) {
            if (!collection.contains(next)) {
                linkedHashSet.add(next);
            }
        }
        return removeAll(linkedHashSet);
    }

    public final int size() {
        return this.delegate.size();
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
