package oOOO0O0O.o0000ooO;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000ooO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1399eyd3OXAZgV implements Collection, C8271HISPj7KHQ7 {
    private final List<C1398Wja3o2vx62> localeList;
    private final int size;

    public C1399eyd3OXAZgV(ArrayList arrayList) {
        this.localeList = arrayList;
        this.size = arrayList.size();
    }

    public final List DxDJysLV5r() {
        return this.localeList;
    }

    public final C1398Wja3o2vx62 HISPj7KHQ7() {
        return this.localeList.get(0);
    }

    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        if (!(obj instanceof C1398Wja3o2vx62)) {
            return false;
        }
        C1398Wja3o2vx62 wja3o2vx62 = (C1398Wja3o2vx62) obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        return this.localeList.contains(wja3o2vx62);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        return this.localeList.containsAll(collection);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1399eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.localeList, ((C1399eyd3OXAZgV) obj).localeList);
    }

    public final int hashCode() {
        return this.localeList.hashCode();
    }

    public final boolean isEmpty() {
        return this.localeList.isEmpty();
    }

    public final Iterator iterator() {
        return this.localeList.iterator();
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.size;
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.localeList + ')';
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
