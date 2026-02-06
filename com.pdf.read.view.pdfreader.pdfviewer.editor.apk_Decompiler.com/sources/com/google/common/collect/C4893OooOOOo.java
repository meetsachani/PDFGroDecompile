package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import oOOO0O0O.o0Ooo.C5273o000o0oO;
import oOOO0O0O.o0Ooo.C5274o000o0oo;
import oOOO0O0O.o0Ooo.OooO00o;
import oOOO0O0O.o0Ooo.OooO0o;

/* renamed from: com.google.common.collect.OooOOOo  reason: case insensitive filesystem */
public abstract class C4893OooOOOo extends OooO00o implements C5273o000o0oO {
    final Comparator<Object> comparator;
    private transient C5273o000o0oO descendingMultiset;

    public C4893OooOOOo() {
        this(o0Oo0oo.natural());
    }

    public C5273o000o0oO createDescendingMultiset() {
        return new OooO0o(this);
    }

    public abstract Iterator descendingEntryIterator();

    public Iterator<Object> descendingIterator() {
        return C4924OoooOoO.OooO0oo(descendingMultiset());
    }

    public C5273o000o0oO descendingMultiset() {
        C5273o000o0oO o000o0oo = this.descendingMultiset;
        if (o000o0oo != null) {
            return o000o0oo;
        }
        C5273o000o0oO createDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = createDescendingMultiset;
        return createDescendingMultiset;
    }

    public C4893OooOOOo(Comparator comparator2) {
        comparator2.getClass();
        this.comparator = comparator2;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.NavigableSet<java.lang.Object>, oOOO0O0O.o0Ooo.o000o0oo] */
    public NavigableSet<Object> createElementSet() {
        return new C5274o000o0oo(this);
    }

    public NavigableSet elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
