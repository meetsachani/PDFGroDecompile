package oOOO0O0O.o0Ooo;

import com.google.common.collect.C4924OoooOoO;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.Set;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o0Ooo.o000o0O  reason: case insensitive filesystem */
public class C5267o000o0O extends AbstractCollection implements Set {
    public final C5380OooOOo0 o0000OO;
    public final Collection o0000OO0;

    public C5267o000o0O(Set set, C5380OooOOo0 oooOOo0) {
        this.o0000OO0 = set;
        this.o0000OO = oooOOo0;
    }

    public final boolean add(Object obj) {
        C5505OooOOO0.Oooo0o(this.o0000OO.apply(obj));
        return this.o0000OO0.add(obj);
    }

    public final boolean addAll(Collection collection) {
        for (Object apply : collection) {
            C5505OooOOO0.Oooo0o(this.o0000OO.apply(apply));
        }
        return this.o0000OO0.addAll(collection);
    }

    public final void clear() {
        Collection collection = this.o0000OO0;
        boolean z = collection instanceof RandomAccess;
        C5380OooOOo0 oooOOo0 = this.o0000OO;
        if (!z || !(collection instanceof List)) {
            Iterator it2 = collection.iterator();
            oooOOo0.getClass();
            while (it2.hasNext()) {
                if (oooOOo0.apply(it2.next())) {
                    it2.remove();
                }
            }
            return;
        }
        List list = (List) collection;
        oooOOo0.getClass();
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            Object obj = list.get(i2);
            if (!oooOOo0.apply(obj)) {
                if (i2 > i) {
                    try {
                        list.set(i, obj);
                    } catch (UnsupportedOperationException unused) {
                        C9591OooOO0o.Oooo0OO(list, oooOOo0, i, i2);
                        return;
                    } catch (IllegalArgumentException unused2) {
                        C9591OooOO0o.Oooo0OO(list, oooOOo0, i, i2);
                        return;
                    }
                }
                i++;
            }
        }
        list.subList(i, list.size()).clear();
    }

    public final boolean contains(Object obj) {
        if (C8368OooOo0o.OoooOo0(obj, this.o0000OO0)) {
            return this.o0000OO.apply(obj);
        }
        return false;
    }

    public final boolean containsAll(Collection collection) {
        return C8368OooOo0o.OooOo0O(this, collection);
    }

    public final boolean equals(Object obj) {
        return C4924OoooOoO.OooO00o(this, obj);
    }

    public final int hashCode() {
        return C4924OoooOoO.OooO0Oo(this);
    }

    public final boolean isEmpty() {
        Iterator it2 = this.o0000OO0.iterator();
        C5380OooOOo0 oooOOo0 = this.o0000OO;
        C5505OooOOO0.OoooO0O(oooOOo0, "predicate");
        boolean z = false;
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            } else if (oooOOo0.apply(it2.next())) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            z = true;
        }
        return true ^ z;
    }

    public final Iterator iterator() {
        Iterator it2 = this.o0000OO0.iterator();
        it2.getClass();
        C5380OooOOo0 oooOOo0 = this.o0000OO;
        oooOOo0.getClass();
        return new o000000(it2, oooOOo0);
    }

    public final boolean remove(Object obj) {
        return contains(obj) && this.o0000OO0.remove(obj);
    }

    public final boolean removeAll(Collection collection) {
        Iterator it2 = this.o0000OO0.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            Object next = it2.next();
            if (this.o0000OO.apply(next) && collection.contains(next)) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public final boolean retainAll(Collection collection) {
        Iterator it2 = this.o0000OO0.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            Object next = it2.next();
            if (this.o0000OO.apply(next) && !collection.contains(next)) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public final int size() {
        int i = 0;
        for (Object apply : this.o0000OO0) {
            if (this.o0000OO.apply(apply)) {
                i++;
            }
        }
        return i;
    }

    public final Object[] toArray() {
        return C4924OoooOoO.OooOO0o(iterator()).toArray();
    }

    public final Object[] toArray(Object[] objArr) {
        return C4924OoooOoO.OooOO0o(iterator()).toArray(objArr);
    }
}
