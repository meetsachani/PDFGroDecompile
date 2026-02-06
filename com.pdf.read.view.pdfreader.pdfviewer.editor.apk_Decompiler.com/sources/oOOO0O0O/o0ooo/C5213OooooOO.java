package oOOO0O0O.o0Ooo;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.o0Ooo.OooooOO  reason: case insensitive filesystem */
public abstract class C5213OooooOO extends C5211Ooooo0o implements SortedSet {
    public Comparator<Object> comparator() {
        return delegate().comparator();
    }

    public abstract SortedSet delegate();

    public Object first() {
        return delegate().first();
    }

    public SortedSet<Object> headSet(Object obj) {
        return delegate().headSet(obj);
    }

    public Object last() {
        return delegate().last();
    }

    public boolean standardContains(Object obj) {
        try {
            return C5212OooooO0.unsafeCompare(comparator(), tailSet(obj).first(), obj) == 0;
        } catch (ClassCastException | NullPointerException | NoSuchElementException unused) {
            return false;
        }
    }

    public boolean standardRemove(Object obj) {
        try {
            Iterator it2 = tailSet(obj).iterator();
            if (it2.hasNext()) {
                if (C5212OooooO0.unsafeCompare(comparator(), it2.next(), obj) == 0) {
                    it2.remove();
                    return true;
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public SortedSet<Object> standardSubSet(Object obj, Object obj2) {
        return tailSet(obj).headSet(obj2);
    }

    public SortedSet<Object> subSet(Object obj, Object obj2) {
        return delegate().subSet(obj, obj2);
    }

    public SortedSet<Object> tailSet(Object obj) {
        return delegate().tailSet(obj);
    }
}
