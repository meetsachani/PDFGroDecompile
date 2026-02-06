package oOOO0O0O.oOo00Oo0;

import java.util.Collection;
import java.util.Set;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooO  reason: case insensitive filesystem */
public abstract class C9795OoooO extends C9792Oooo0o0 implements Set {
    public abstract Set delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return C9850o000Ooo.OooO0OO(this, obj);
    }

    public int standardHashCode() {
        return C9850o000Ooo.OooO0oo(this);
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        collection.getClass();
        return C9850o000Ooo.OooOOO(this, collection);
    }
}
