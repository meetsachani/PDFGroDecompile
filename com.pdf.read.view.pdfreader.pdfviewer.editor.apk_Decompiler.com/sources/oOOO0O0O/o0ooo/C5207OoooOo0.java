package oOOO0O0O.o0Ooo;

/* renamed from: oOOO0O0O.o0Ooo.OoooOo0  reason: case insensitive filesystem */
public abstract class C5207OoooOo0 extends C5209OoooOoo implements o000OO0O {
    public boolean containsEntry(Object obj, Object obj2) {
        return delegate().containsEntry(obj, obj2);
    }

    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    public abstract o000OO0O delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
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
