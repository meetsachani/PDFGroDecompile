package com.google.common.collect;

import java.util.Set;
import oOOO0O0O.o0Ooo.C5255o000Oo0o;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class HashMultiset<E> extends AbstractMapBasedMultiset<E> {
    private static final long serialVersionUID = 0;

    public HashMultiset(int i) {
        super(i);
    }

    public static <E> HashMultiset<E> create() {
        return create(3);
    }

    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    public C5255o000Oo0o newBackingMap(int i) {
        return new C5255o000Oo0o(i);
    }

    public static <E> HashMultiset<E> create(int i) {
        return new HashMultiset<>(i);
    }

    public static <E> HashMultiset<E> create(Iterable<? extends E> iterable) {
        HashMultiset<E> create = create(iterable instanceof o000OOO ? ((o000OOO) iterable).elementSet().size() : 11);
        C9591OooOO0o.cWbN6pumKk(iterable, create);
        return create;
    }
}
