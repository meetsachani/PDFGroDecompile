package oOOO0O0O.oOo00Oo0;

import java.util.Collection;
import java.util.Set;

/* renamed from: oOOO0O0O.oOo00Oo0.Oooo  reason: case insensitive filesystem */
public abstract class C9786Oooo extends C9796OoooO0 implements C9832o0000oOO {
    public void clear() {
        delegate().clear();
    }

    public boolean containsEntry(Object obj, Object obj2) {
        return delegate().containsEntry(obj, obj2);
    }

    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    public abstract C9832o0000oOO delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<Object> keySet() {
        return delegate().keySet();
    }

    public o000 keys() {
        return delegate().keys();
    }

    public boolean remove(Object obj, Object obj2) {
        return delegate().remove(obj, obj2);
    }

    public Collection<Object> removeAll(Object obj) {
        return delegate().removeAll(obj);
    }

    public int size() {
        return delegate().size();
    }

    public Collection<Object> values() {
        return delegate().values();
    }
}
