package oOOO0O0O.oO0oO0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0.OooO0o0  reason: case insensitive filesystem */
public final class C8178OooO0o0 implements Collection, C8271HISPj7KHQ7 {
    private final boolean isVarargs;
    @NotNull
    private final Object[] values;

    public C8178OooO0o0(Object[] objArr, boolean z) {
        C8255OooO0o0.OooOOO0(objArr, "values");
        this.values = objArr;
        this.isVarargs = z;
    }

    public final boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean contains(Object obj) {
        return C8179OooO0oO.Ooooo00(this.values, obj);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Iterable<Object> iterable = collection;
        if (((Collection) iterable).isEmpty()) {
            return true;
        }
        for (Object Ooooo00 : iterable) {
            if (!C8179OooO0oO.Ooooo00(this.values, Ooooo00)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEmpty() {
        return this.values.length == 0;
    }

    public final Iterator iterator() {
        return C3595DxDJysLV5r.Oooo00o(this.values);
    }

    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final int size() {
        return this.values.length;
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }

    public final Object[] toArray() {
        Object[] objArr = this.values;
        boolean z = this.isVarargs;
        C8255OooO0o0.OooOOO0(objArr, "<this>");
        Class<Object[]> cls = Object[].class;
        if (z && objArr.getClass().equals(cls)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, cls);
        C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
        return copyOf;
    }
}
