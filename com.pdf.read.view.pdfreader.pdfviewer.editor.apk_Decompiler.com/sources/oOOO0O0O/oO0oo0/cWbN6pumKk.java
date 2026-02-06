package oOOO0O0O.oO0oO0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class cWbN6pumKk extends C8176HISPj7KHQ7 implements List {
    @NotNull
    public static final eyd3OXAZgV Companion = new Object();
    private static final int maxArraySize = 2147483639;

    public void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean addAll(int i, Collection<Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection collection = (Collection) obj;
        Companion.getClass();
        C8255OooO0o0.OooOOO0(collection, "other");
        if (size() == collection.size()) {
            Iterator it2 = collection.iterator();
            for (Object OooO0o : this) {
                if (!C8255OooO0o0.OooO0o(OooO0o, it2.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        Companion.getClass();
        Iterator it2 = iterator();
        int i = 1;
        while (it2.hasNext()) {
            Object next = it2.next();
            i = (i * 31) + (next != null ? next.hashCode() : 0);
        }
        return i;
    }

    public int indexOf(Object obj) {
        int i = 0;
        for (Object OooO0o : this) {
            if (C8255OooO0o0.OooO0o(OooO0o, obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @NotNull
    public Iterator<Object> iterator() {
        return new DxDJysLV5r(this);
    }

    public int lastIndexOf(Object obj) {
        ListIterator listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C8255OooO0o0.OooO0o(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @NotNull
    public ListIterator<Object> listIterator() {
        return new BsUTWEAMAI(this, 0);
    }

    public Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    public List<Object> subList(int i, int i2) {
        return new R7N8DF4OVS(this, i, i2);
    }

    @NotNull
    public ListIterator<Object> listIterator(int i) {
        return new BsUTWEAMAI(this, i);
    }
}
