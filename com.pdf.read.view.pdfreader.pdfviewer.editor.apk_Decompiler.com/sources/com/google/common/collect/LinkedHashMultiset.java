package com.google.common.collect;

import java.util.Set;
import oOOO0O0O.o0Ooo.C5255o000Oo0o;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class LinkedHashMultiset<E> extends AbstractMapBasedMultiset<E> {
    public LinkedHashMultiset(int i) {
        super(i);
    }

    public static <E> LinkedHashMultiset<E> create() {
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
        return new C5255o000Oo0o(i, 0);
    }

    public static <E> LinkedHashMultiset<E> create(int i) {
        return new LinkedHashMultiset<>(i);
    }

    public static <E> LinkedHashMultiset<E> create(Iterable<? extends E> iterable) {
        LinkedHashMultiset<E> create = create(iterable instanceof o000OOO ? ((o000OOO) iterable).elementSet().size() : 11);
        C9591OooOO0o.cWbN6pumKk(iterable, create);
        return create;
    }
}
