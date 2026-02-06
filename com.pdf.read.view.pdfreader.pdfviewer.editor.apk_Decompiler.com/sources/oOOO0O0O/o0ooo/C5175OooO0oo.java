package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4896OooOOoo;
import com.google.common.collect.C4897OooOo0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: oOOO0O0O.o0Ooo.OooO0oo  reason: case insensitive filesystem */
public abstract class C5175OooO0oo implements C5281o000oo0o {
    private transient Set<C5280o000oo0O> cellSet;
    private transient Collection<Object> values;

    public abstract Iterator cellIterator();

    public Set cellSet() {
        Set<C5280o000oo0O> set = this.cellSet;
        if (set != null) {
            return set;
        }
        Set<C5280o000oo0O> createCellSet = createCellSet();
        this.cellSet = createCellSet;
        return createCellSet;
    }

    public Set<C5280o000oo0O> createCellSet() {
        return new C4896OooOOoo(this, 2);
    }

    public Collection<Object> createValues() {
        return new C4897OooOo0(this, 2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5281o000oo0o) {
            return cellSet().equals(((C5281o000oo0o) obj).cellSet());
        }
        return false;
    }

    public int hashCode() {
        return cellSet().hashCode();
    }

    public void putAll(C5281o000oo0o o000oo0o) {
        for (C5280o000oo0O o000oo0o2 : o000oo0o.cellSet()) {
            put(o000oo0o2.getRowKey(), o000oo0o2.getColumnKey(), o000oo0o2.getValue());
        }
    }

    public String toString() {
        return rowMap().toString();
    }

    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> createValues = createValues();
        this.values = createValues;
        return createValues;
    }

    public Iterator<Object> valuesIterator() {
        return new C5174OooO0oO(cellSet().iterator(), 0);
    }
}
