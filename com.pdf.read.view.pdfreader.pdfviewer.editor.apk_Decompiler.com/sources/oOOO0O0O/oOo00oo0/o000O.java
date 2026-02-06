package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.BoundType;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

public final class o000O extends C9822o0000Oo implements SortedSet {
    private final C9840o000O0oo multiset;

    public o000O(C9840o000O0oo o000o0oo) {
        super(1);
        this.multiset = o000o0oo;
    }

    public final o000 Wja3o2vx62() {
        return this.multiset;
    }

    public final Comparator comparator() {
        return this.multiset.comparator();
    }

    public final Object first() {
        C9836o0000ooO firstEntry = this.multiset.firstEntry();
        if (firstEntry != null) {
            return firstEntry.getElement();
        }
        throw new NoSuchElementException();
    }

    public final SortedSet headSet(Object obj) {
        return this.multiset.headMultiset(obj, BoundType.OPEN).elementSet();
    }

    public final Object last() {
        C9836o0000ooO lastEntry = this.multiset.lastEntry();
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
