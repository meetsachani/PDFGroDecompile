package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

class Lists$TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final C5368OooO0o function;

    public Lists$TransformingRandomAccessList(List<F> list, C5368OooO0o oooO0o) {
        list.getClass();
        this.fromList = list;
        oooO0o.getClass();
        this.function = oooO0o;
    }

    public T get(int i) {
        return this.function.apply(this.fromList.get(i));
    }

    public boolean isEmpty() {
        return this.fromList.isEmpty();
    }

    public Iterator<T> iterator() {
        return listIterator();
    }

    public ListIterator<T> listIterator(int i) {
        return new C4923OoooOo0(this, this.fromList.listIterator(i), 0);
    }

    public T remove(int i) {
        return this.function.apply(this.fromList.remove(i));
    }

    public void removeRange(int i, int i2) {
        this.fromList.subList(i, i2).clear();
    }

    public int size() {
        return this.fromList.size();
    }
}
