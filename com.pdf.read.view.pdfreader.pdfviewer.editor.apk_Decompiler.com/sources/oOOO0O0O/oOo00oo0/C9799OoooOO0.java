package oOOO0O0O.oOo00Oo0;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooOO0  reason: case insensitive filesystem */
public abstract class C9799OoooOO0 extends C9796OoooO0 implements o000OOoO {
    public boolean contains(Object obj, Object obj2) {
        return delegate().contains(obj, obj2);
    }

    public boolean containsColumn(Object obj) {
        return delegate().containsColumn(obj);
    }

    public boolean containsRow(Object obj) {
        return delegate().containsRow(obj);
    }

    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    public abstract o000OOoO delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public Object get(Object obj, Object obj2) {
        return delegate().get(obj, obj2);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public int size() {
        return delegate().size();
    }
}
