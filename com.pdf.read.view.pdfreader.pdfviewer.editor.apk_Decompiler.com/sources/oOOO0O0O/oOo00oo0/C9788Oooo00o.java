package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.BoundType;
import com.ping.comed.collect.C7003OooooO0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.oOo00Oo0.Oooo00o  reason: case insensitive filesystem */
public abstract class C9788Oooo00o extends C9797OoooO00 implements C9840o000O0oo {
    private transient Comparator<Object> comparator;
    private transient SortedSet<Object> elementSet;
    private transient Set<C9836o0000ooO> entrySet;

    public final Comparator comparator() {
        Comparator<Object> comparator2 = this.comparator;
        if (comparator2 != null) {
            return comparator2;
        }
        C7003OooooO0 reverse = C7003OooooO0.from(((OooO0OO) this).o0000OO0.comparator()).reverse();
        this.comparator = reverse;
        return reverse;
    }

    public final Object delegate() {
        return ((OooO0OO) this).o0000OO0;
    }

    public final C9840o000O0oo descendingMultiset() {
        return ((OooO0OO) this).o0000OO0;
    }

    public final Set entrySet() {
        Set<C9836o0000ooO> set = this.entrySet;
        if (set != null) {
            return set;
        }
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(this, 1);
        this.entrySet = oyIbF7L6XB;
        return oyIbF7L6XB;
    }

    public final C9836o0000ooO firstEntry() {
        return ((OooO0OO) this).o0000OO0.lastEntry();
    }

    public final C9840o000O0oo headMultiset(Object obj, BoundType boundType) {
        return ((OooO0OO) this).o0000OO0.tailMultiset(obj, boundType).descendingMultiset();
    }

    public final C9836o0000ooO lastEntry() {
        return ((OooO0OO) this).o0000OO0.firstEntry();
    }

    public final C9840o000O0oo subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return ((OooO0OO) this).o0000OO0.subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    public final C9840o000O0oo tailMultiset(Object obj, BoundType boundType) {
        return ((OooO0OO) this).o0000OO0.headMultiset(obj, boundType).descendingMultiset();
    }

    public final Object[] toArray() {
        return standardToArray();
    }

    public final String toString() {
        return entrySet().toString();
    }

    public final SortedSet elementSet() {
        SortedSet<Object> sortedSet = this.elementSet;
        if (sortedSet != null) {
            return sortedSet;
        }
        o000O o000o = new o000O(this);
        this.elementSet = o000o;
        return o000o;
    }

    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m4440delegate() {
        return ((OooO0OO) this).o0000OO0;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final o000 m4441delegate() {
        return ((OooO0OO) this).o0000OO0;
    }
}
