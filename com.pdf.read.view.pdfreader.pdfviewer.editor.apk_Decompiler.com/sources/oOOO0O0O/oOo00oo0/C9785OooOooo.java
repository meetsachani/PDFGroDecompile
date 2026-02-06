package oOOO0O0O.oOo00Oo0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.oOo00Oo0.OooOooo  reason: case insensitive filesystem */
public final class C9785OooOooo extends C9795OoooO implements SortedSet {
    public final SortedSet o0000OO;
    public final C9780OooOoO0 o0000OO0;

    public C9785OooOooo(SortedSet sortedSet, C9780OooOoO0 oooOoO0) {
        sortedSet.getClass();
        this.o0000OO = sortedSet;
        oooOoO0.getClass();
        this.o0000OO0 = oooOoO0;
    }

    public final boolean add(Object obj) {
        this.o0000OO0.BsUTWEAMAI(obj);
        return this.o0000OO.add(obj);
    }

    public final boolean addAll(Collection collection) {
        return this.o0000OO.addAll(C9850o000Ooo.HISPj7KHQ7(collection, this.o0000OO0));
    }

    public final Comparator comparator() {
        return this.o0000OO.comparator();
    }

    public final Object delegate() {
        return this.o0000OO;
    }

    public final Object first() {
        return this.o0000OO.first();
    }

    public final SortedSet headSet(Object obj) {
        return new C9785OooOooo(this.o0000OO.headSet(obj), this.o0000OO0);
    }

    public final Object last() {
        return this.o0000OO.last();
    }

    public final boolean standardContains(Object obj) {
        try {
            Object first = ((C9785OooOooo) tailSet(obj)).o0000OO.first();
            Comparator comparator = this.o0000OO.comparator();
            return (comparator == null ? ((Comparable) first).compareTo(obj) : comparator.compare(first, obj)) == 0;
        } catch (ClassCastException | NullPointerException | NoSuchElementException unused) {
            return false;
        }
    }

    public final boolean standardRemove(Object obj) {
        try {
            Iterator it2 = tailSet(obj).iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                Comparator comparator = this.o0000OO.comparator();
                if ((comparator == null ? ((Comparable) next).compareTo(obj) : comparator.compare(next, obj)) == 0) {
                    it2.remove();
                    return true;
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final SortedSet subSet(Object obj, Object obj2) {
        return new C9785OooOooo(this.o0000OO.subSet(obj, obj2), this.o0000OO0);
    }

    public final SortedSet tailSet(Object obj) {
        return new C9785OooOooo(this.o0000OO.tailSet(obj), this.o0000OO0);
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4438delegate() {
        return this.o0000OO;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Set m4439delegate() {
        return this.o0000OO;
    }
}
