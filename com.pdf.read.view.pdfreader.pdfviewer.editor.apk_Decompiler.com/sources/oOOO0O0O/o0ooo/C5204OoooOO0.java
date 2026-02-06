package oOOO0O0O.o0Ooo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0Ooo.OoooOO0  reason: case insensitive filesystem */
public abstract class C5204OoooOO0 extends C5209OoooOoo implements Collection {
    public boolean add(Object obj) {
        return delegate().add(obj);
    }

    public boolean addAll(Collection<Object> collection) {
        return delegate().addAll(collection);
    }

    public void clear() {
        delegate().clear();
    }

    public boolean contains(Object obj) {
        return delegate().contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return delegate().containsAll(collection);
    }

    public abstract Collection delegate();

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Iterator<Object> iterator() {
        return delegate().iterator();
    }

    public boolean remove(Object obj) {
        return delegate().remove(obj);
    }

    public boolean removeAll(Collection<?> collection) {
        return delegate().removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return delegate().retainAll(collection);
    }

    public int size() {
        return delegate().size();
    }

    public boolean standardAddAll(Collection<Object> collection) {
        return C6887OooO0oo.OooO00o(this, collection.iterator());
    }

    public void standardClear() {
        C6887OooO0oo.OooOo00(iterator());
    }

    public boolean standardContains(Object obj) {
        return C6887OooO0oo.OooOo0(obj, iterator());
    }

    public boolean standardContainsAll(Collection<?> collection) {
        return C8368OooOo0o.OooOo0O(this, collection);
    }

    public boolean standardIsEmpty() {
        return !iterator().hasNext();
    }

    public boolean standardRemove(Object obj) {
        Iterator<Object> it2 = iterator();
        while (it2.hasNext()) {
            if (C4651Wja3o2vx62.OooOo00(it2.next(), obj)) {
                it2.remove();
                return true;
            }
        }
        return false;
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        return C6887OooO0oo.Oooo(collection, iterator());
    }

    public boolean standardRetainAll(Collection<?> collection) {
        Iterator<Object> it2 = iterator();
        collection.getClass();
        boolean z = false;
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    public String standardToString() {
        int size = size();
        C8275HISPj7KHQ7.OooO(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824));
        sb.append('[');
        boolean z = true;
        for (Object next : this) {
            if (!z) {
                sb.append(", ");
            }
            if (next == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(next);
            }
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public Object[] toArray() {
        return delegate().toArray();
    }

    public <T> T[] toArray(T[] tArr) {
        return delegate().toArray(tArr);
    }

    public <T> T[] standardToArray(T[] tArr) {
        return eyd3OXAZgV.OooOo00(this, tArr);
    }
}
