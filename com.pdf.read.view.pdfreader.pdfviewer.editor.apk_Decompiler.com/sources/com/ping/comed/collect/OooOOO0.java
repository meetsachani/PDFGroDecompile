package com.ping.comed.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import oOOO0O0O.oOo00Oo0.C9840o000O0oo;
import oOOO0O0O.oOo00Oo0.OooO00o;
import oOOO0O0O.oOo00Oo0.OooO0OO;
import oOOO0O0O.oOo00Oo0.o000O;

public abstract class OooOOO0 extends OooO00o implements C9840o000O0oo {
    final Comparator<Object> comparator;
    private transient C9840o000O0oo descendingMultiset;

    public OooOOO0() {
        this(C7003OooooO0.natural());
    }

    public C9840o000O0oo createDescendingMultiset() {
        return new OooO0OO(this);
    }

    public abstract Iterator descendingEntryIterator();

    public Iterator<Object> descendingIterator() {
        return C7001Ooooo00.DxDJysLV5r(descendingMultiset());
    }

    public C9840o000O0oo descendingMultiset() {
        C9840o000O0oo o000o0oo = this.descendingMultiset;
        if (o000o0oo != null) {
            return o000o0oo;
        }
        C9840o000O0oo createDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = createDescendingMultiset;
        return createDescendingMultiset;
    }

    public OooOOO0(Comparator comparator2) {
        comparator2.getClass();
        this.comparator = comparator2;
    }

    public SortedSet<Object> createElementSet() {
        return new o000O(this);
    }

    public SortedSet elementSet() {
        return (SortedSet) super.elementSet();
    }
}
