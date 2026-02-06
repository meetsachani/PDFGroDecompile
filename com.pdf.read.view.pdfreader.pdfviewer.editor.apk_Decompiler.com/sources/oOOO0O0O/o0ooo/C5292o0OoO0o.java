package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Ooo.o0OoO0o  reason: case insensitive filesystem */
public final class C5292o0OoO0o extends OooO00o {
    public final o000OO0O o0000OO0;

    public C5292o0OoO0o(o000OO0O o000oo0o) {
        this.o0000OO0 = o000oo0o;
    }

    public final void clear() {
        this.o0000OO0.clear();
    }

    public final boolean contains(Object obj) {
        return this.o0000OO0.containsKey(obj);
    }

    public final int count(Object obj) {
        Collection collection = (Collection) C4924OoooOoO.OooOOo(obj, this.o0000OO0.asMap());
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public final int distinctElements() {
        return this.o0000OO0.asMap().size();
    }

    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    public final Set elementSet() {
        return this.o0000OO0.keySet();
    }

    public final Iterator entryIterator() {
        return new C5174OooO0oO(this.o0000OO0.asMap().entrySet().iterator(), 2);
    }

    public final Iterator iterator() {
        return new o00O0000(this.o0000OO0.entries().iterator(), 0);
    }

    public final int remove(Object obj, int i) {
        C8275HISPj7KHQ7.OooO(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        Collection collection = (Collection) C4924OoooOoO.OooOOo(obj, this.o0000OO0.asMap());
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i >= size) {
            collection.clear();
        } else {
            Iterator it2 = collection.iterator();
            for (int i2 = 0; i2 < i; i2++) {
                it2.next();
                it2.remove();
            }
        }
        return size;
    }

    public final int size() {
        return this.o0000OO0.size();
    }
}
