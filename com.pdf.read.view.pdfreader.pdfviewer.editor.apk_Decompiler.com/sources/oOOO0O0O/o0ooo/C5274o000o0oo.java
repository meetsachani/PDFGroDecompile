package oOOO0O0O.o0Ooo;

import com.google.common.collect.BoundType;
import com.google.j2objc.annotations.Weak;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* renamed from: oOOO0O0O.o0Ooo.o000o0oo  reason: case insensitive filesystem */
public abstract class C5274o000o0oo extends o000O000 implements SortedSet {
    @Weak
    private final C5273o000o0oO multiset;

    public C5274o000o0oo(C5273o000o0oO o000o0oo) {
        super(1);
        this.multiset = o000o0oo;
    }

    public final C5273o000o0oO DxDJysLV5r() {
        return this.multiset;
    }

    public final o000OOO Wja3o2vx62() {
        return this.multiset;
    }

    public final Comparator comparator() {
        return this.multiset.comparator();
    }

    public final Object first() {
        C5250o000OO0o firstEntry = this.multiset.firstEntry();
        if (firstEntry != null) {
            return firstEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    public final SortedSet headSet(Object obj) {
        return this.multiset.headMultiset(obj, BoundType.OPEN).elementSet();
    }

    public final Iterator iterator() {
        return new C5174OooO0oO(this.multiset.entrySet().iterator(), 3);
    }

    public final Object last() {
        C5250o000OO0o lastEntry = this.multiset.lastEntry();
        if (lastEntry != null) {
            return lastEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    public final SortedSet subSet(Object obj, Object obj2) {
        return this.multiset.subMultiset(obj, BoundType.CLOSED, obj2, BoundType.OPEN).elementSet();
    }

    public final SortedSet tailSet(Object obj) {
        return this.multiset.tailMultiset(obj, BoundType.CLOSED).elementSet();
    }
}
