package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import java.util.Collection;
import java.util.Set;

/* renamed from: oOOO0O0O.o0Ooo.Ooooo0o  reason: case insensitive filesystem */
public abstract class C5211Ooooo0o extends C5204OoooOO0 implements Set {
    public abstract Set delegate();

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return C4924OoooOoO.OooO00o(this, obj);
    }

    public int standardHashCode() {
        return C4924OoooOoO.OooO0Oo(this);
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        collection.getClass();
        return C4924OoooOoO.OooOOOO(this, collection);
    }
}
