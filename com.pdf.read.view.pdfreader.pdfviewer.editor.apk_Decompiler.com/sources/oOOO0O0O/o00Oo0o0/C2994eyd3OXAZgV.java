package oOOO0O0O.o00oO0O0;

import java.util.Collection;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8265SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8273Wja3o2vx62;

/* renamed from: oOOO0O0O.o00oO0O0.eyd3OXAZgV  reason: case insensitive filesystem */
public class C2994eyd3OXAZgV implements Collection, C8273Wja3o2vx62 {
    private Collection<Object> _coll;

    public C2994eyd3OXAZgV(Collection collection) {
        this._coll = collection;
    }

    public final void HISPj7KHQ7() {
        this._coll = null;
    }

    public final boolean add(Object obj) {
        Collection<Object> collection = this._coll;
        C8255OooO0o0.OooOO0(collection);
        return collection.add(obj);
    }

    public final boolean addAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Collection<Object> collection2 = this._coll;
        C8255OooO0o0.OooOO0(collection2);
        return collection2.addAll(collection);
    }

    public final void clear() {
        Collection<Object> collection = this._coll;
        C8255OooO0o0.OooOO0(collection);
        collection.clear();
    }

    public final boolean contains(Object obj) {
        Collection<Object> collection = this._coll;
        C8255OooO0o0.OooOO0(collection);
        return collection.contains(obj);
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Collection<Object> collection2 = this._coll;
        C8255OooO0o0.OooOO0(collection2);
        return collection2.containsAll(collection);
    }

    public final boolean isEmpty() {
        Collection<Object> collection = this._coll;
        C8255OooO0o0.OooOO0(collection);
        return collection.isEmpty();
    }

    public final Iterator iterator() {
        Collection<Object> collection = this._coll;
        C8255OooO0o0.OooOO0(collection);
        return collection.iterator();
    }

    public final boolean remove(Object obj) {
        Collection<Object> collection = this._coll;
        C8255OooO0o0.OooOO0(collection);
        return collection.remove(obj);
    }

    public final boolean removeAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Collection<Object> collection2 = this._coll;
        C8255OooO0o0.OooOO0(collection2);
        return collection2.removeAll(collection);
    }

    public final boolean retainAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        Collection<Object> collection2 = this._coll;
        C8255OooO0o0.OooOO0(collection2);
        return collection2.retainAll(collection);
    }

    public final int size() {
        Collection<Object> collection = this._coll;
        C8255OooO0o0.OooOO0(collection);
        return collection.size();
    }

    public final Object[] toArray() {
        return C8265SJowARcXwM.HISPj7KHQ7(this);
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return C8265SJowARcXwM.Wja3o2vx62(this, objArr);
    }
}
