package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.C6990Oooo0oo;
import com.ping.comed.collect.C6994OoooO0O;
import com.ping.comed.collect.C6997OoooOOo;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: oOOO0O0O.oOo00Oo0.OooO0o0  reason: case insensitive filesystem */
public abstract class C9768OooO0o0 implements o000OOoO {
    private transient Set<o000OOo0> cellSet;
    private transient Collection<Object> values;

    public abstract Iterator cellIterator();

    public Set cellSet() {
        Set<o000OOo0> set = this.cellSet;
        if (set != null) {
            return set;
        }
        Set<o000OOo0> createCellSet = createCellSet();
        this.cellSet = createCellSet;
        return createCellSet;
    }

    public abstract void clear();

    public boolean containsColumn(Object obj) {
        return C6997OoooOOo.cWbN6pumKk(obj, columnMap());
    }

    public boolean containsRow(Object obj) {
        return C6997OoooOOo.cWbN6pumKk(obj, rowMap());
    }

    public Set<o000OOo0> createCellSet() {
        return new C6990Oooo0oo(this, 2);
    }

    public Collection<Object> createValues() {
        return new C6994OoooO0O(this, 2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o000OOoO) {
            return cellSet().equals(((o000OOoO) obj).cellSet());
        }
        return false;
    }

    public Object get(Object obj, Object obj2) {
        Map map = (Map) C6997OoooOOo.SJowARcXwM(obj, rowMap());
        if (map == null) {
            return null;
        }
        return C6997OoooOOo.SJowARcXwM(obj2, map);
    }

    public int hashCode() {
        return cellSet().hashCode();
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public abstract Object put(Object obj, Object obj2, Object obj3);

    public void putAll(o000OOoO o000oooo) {
        for (o000OOo0 o000ooo0 : o000oooo.cellSet()) {
            put(o000ooo0.getRowKey(), o000ooo0.getColumnKey(), o000ooo0.getValue());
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
        return new C9767OooO0Oo(cellSet().iterator(), 0);
    }
}
