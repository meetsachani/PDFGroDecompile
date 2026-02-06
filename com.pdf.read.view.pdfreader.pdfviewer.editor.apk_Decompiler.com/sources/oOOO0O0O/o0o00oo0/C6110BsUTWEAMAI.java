package oOOO0O0O.o0o00oo0;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.o0o00oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6110BsUTWEAMAI extends AbstractList implements C6147OoooOOo {
    protected static final int DEFAULT_CAPACITY = 10;
    private boolean isMutable;

    public C6110BsUTWEAMAI() {
        this(true);
    }

    public boolean add(Object obj) {
        ensureIsMutable();
        return super.add(obj);
    }

    public boolean addAll(Collection<Object> collection) {
        ensureIsMutable();
        return super.addAll(collection);
    }

    public void clear() {
        ensureIsMutable();
        super.clear();
    }

    public void ensureIsMutable() {
        if (!this.isMutable) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!get(i).equals(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = (i * 31) + get(i2).hashCode();
        }
        return i;
    }

    public boolean isModifiable() {
        return this.isMutable;
    }

    public final void makeImmutable() {
        if (this.isMutable) {
            this.isMutable = false;
        }
    }

    public abstract /* synthetic */ C6147OoooOOo mutableCopyWithCapacity(int i);

    public Object remove(int i) {
        ensureIsMutable();
        return super.remove(i);
    }

    public boolean removeAll(Collection<?> collection) {
        ensureIsMutable();
        return super.removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        ensureIsMutable();
        return super.retainAll(collection);
    }

    public Object set(int i, Object obj) {
        ensureIsMutable();
        return super.set(i, obj);
    }

    public C6110BsUTWEAMAI(boolean z) {
        this.isMutable = z;
    }

    public void add(int i, Object obj) {
        ensureIsMutable();
        super.add(i, obj);
    }

    public boolean addAll(int i, Collection<Object> collection) {
        ensureIsMutable();
        return super.addAll(i, collection);
    }

    public boolean remove(Object obj) {
        ensureIsMutable();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }
}
