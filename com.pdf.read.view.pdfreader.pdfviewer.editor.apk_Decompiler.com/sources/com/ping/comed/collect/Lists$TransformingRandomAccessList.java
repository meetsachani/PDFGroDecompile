package com.ping.comed.collect;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import oOOO0O0O.oO00OOO.OooO0OO;

class Lists$TransformingRandomAccessList<F, T> extends AbstractList<T> implements Serializable, RandomAccess {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final OooO0OO function;

    public Lists$TransformingRandomAccessList(List<F> list, OooO0OO oooO0OO) {
        list.getClass();
        this.fromList = list;
        oooO0OO.getClass();
        this.function = oooO0OO;
    }

    public void clear() {
        this.fromList.clear();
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
        return new C6985Oooo0O0(this, this.fromList.listIterator(i), 0);
    }

    public T remove(int i) {
        return this.function.apply(this.fromList.remove(i));
    }

    public int size() {
        return this.fromList.size();
    }
}
