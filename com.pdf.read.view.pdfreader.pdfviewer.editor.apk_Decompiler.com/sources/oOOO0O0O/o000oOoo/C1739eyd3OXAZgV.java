package oOOO0O0O.o000oOoo;

import java.util.AbstractList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: oOOO0O0O.o000oOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C1739eyd3OXAZgV extends AbstractList implements C1702OooOooO {
    private boolean isMutable;

    public C1739eyd3OXAZgV(boolean z) {
        this.isMutable = z;
    }

    public final void HISPj7KHQ7() {
        if (!this.isMutable) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean addAll(Collection collection) {
        HISPj7KHQ7();
        return super.addAll(collection);
    }

    public final void clear() {
        HISPj7KHQ7();
        super.clear();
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

    public final boolean isModifiable() {
        return this.isMutable;
    }

    public final void makeImmutable() {
        if (this.isMutable) {
            this.isMutable = false;
        }
    }

    public abstract Object remove(int i);

    public final boolean remove(Object obj) {
        HISPj7KHQ7();
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        HISPj7KHQ7();
        return super.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        HISPj7KHQ7();
        return super.retainAll(collection);
    }

    public final boolean addAll(int i, Collection collection) {
        HISPj7KHQ7();
        return super.addAll(i, collection);
    }
}
