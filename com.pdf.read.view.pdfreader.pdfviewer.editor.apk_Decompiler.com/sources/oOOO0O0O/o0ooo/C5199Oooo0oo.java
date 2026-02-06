package oOOO0O0O.o0Ooo;

import com.google.common.collect.BoundType;
import com.google.common.collect.o0Oo0oo;
import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* renamed from: oOOO0O0O.o0Ooo.Oooo0oo  reason: case insensitive filesystem */
public abstract class C5199Oooo0oo extends C5208OoooOoO implements C5273o000o0oO {
    private transient Comparator<Object> comparator;
    private transient NavigableSet<Object> elementSet;
    private transient Set<C5250o000OO0o> entrySet;

    public final Comparator comparator() {
        Comparator<Object> comparator2 = this.comparator;
        if (comparator2 != null) {
            return comparator2;
        }
        o0Oo0oo reverse = o0Oo0oo.from(((OooO0o) this).o0000OO0.comparator()).reverse();
        this.comparator = reverse;
        return reverse;
    }

    public final Object delegate() {
        return ((OooO0o) this).o0000OO0;
    }

    public final C5273o000o0oO descendingMultiset() {
        return ((OooO0o) this).o0000OO0;
    }

    public final Set entrySet() {
        Set<C5250o000OO0o> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C5219OyIbF7L6XB oyIbF7L6XB = new C5219OyIbF7L6XB(this, 1);
        this.entrySet = oyIbF7L6XB;
        return oyIbF7L6XB;
    }

    public final C5250o000OO0o firstEntry() {
        return ((OooO0o) this).o0000OO0.lastEntry();
    }

    public final C5273o000o0oO headMultiset(Object obj, BoundType boundType) {
        return ((OooO0o) this).o0000OO0.tailMultiset(obj, boundType).descendingMultiset();
    }

    public final C5250o000OO0o lastEntry() {
        return ((OooO0o) this).o0000OO0.firstEntry();
    }

    public final C5250o000OO0o pollFirstEntry() {
        return ((OooO0o) this).o0000OO0.pollLastEntry();
    }

    public final C5250o000OO0o pollLastEntry() {
        return ((OooO0o) this).o0000OO0.pollFirstEntry();
    }

    public final C5273o000o0oO subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return ((OooO0o) this).o0000OO0.subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    public final C5273o000o0oO tailMultiset(Object obj, BoundType boundType) {
        return ((OooO0o) this).o0000OO0.headMultiset(obj, boundType).descendingMultiset();
    }

    public final Object[] toArray() {
        return standardToArray();
    }

    public final String toString() {
        return entrySet().toString();
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.util.NavigableSet<java.lang.Object>, oOOO0O0O.o0Ooo.o000o0oo, java.util.NavigableSet] */
    public final NavigableSet elementSet() {
        NavigableSet<Object> navigableSet = this.elementSet;
        if (navigableSet != null) {
            return navigableSet;
        }
        ? o000o0oo = new C5274o000o0oo(this);
        this.elementSet = o000o0oo;
        return o000o0oo;
    }

    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final Collection m264delegate() {
        return ((OooO0o) this).o0000OO0;
    }

    /* renamed from: delegate  reason: collision with other method in class */
    public final o000OOO m265delegate() {
        return ((OooO0o) this).o0000OO0;
    }
}
