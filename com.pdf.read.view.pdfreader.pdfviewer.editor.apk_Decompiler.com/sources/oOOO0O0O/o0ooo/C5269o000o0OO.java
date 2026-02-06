package oOOO0O0O.o0Ooo;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

/* renamed from: oOOO0O0O.o0Ooo.o000o0OO  reason: case insensitive filesystem */
public final class C5269o000o0OO extends C5267o000o0O implements SortedSet {
    public final Comparator comparator() {
        return ((SortedSet) this.o0000OO0).comparator();
    }

    public final Object first() {
        Iterator it2 = this.o0000OO0.iterator();
        it2.getClass();
        C5380OooOOo0 oooOOo0 = this.o0000OO;
        oooOOo0.getClass();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (oooOOo0.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, oOOO0O0O.o0Ooo.o000o0O] */
    public final SortedSet headSet(Object obj) {
        return new C5267o000o0O(((SortedSet) this.o0000OO0).headSet(obj), this.o0000OO);
    }

    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.o0000OO0;
        while (true) {
            Object last = sortedSet.last();
            if (this.o0000OO.apply(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, oOOO0O0O.o0Ooo.o000o0O] */
    public final SortedSet subSet(Object obj, Object obj2) {
        return new C5267o000o0O(((SortedSet) this.o0000OO0).subSet(obj, obj2), this.o0000OO);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.SortedSet, oOOO0O0O.o0Ooo.o000o0O] */
    public final SortedSet tailSet(Object obj) {
        return new C5267o000o0O(((SortedSet) this.o0000OO0).tailSet(obj), this.o0000OO);
    }
}
