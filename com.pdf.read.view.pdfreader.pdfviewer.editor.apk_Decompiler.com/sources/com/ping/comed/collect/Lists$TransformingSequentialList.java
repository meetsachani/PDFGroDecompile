package com.ping.comed.collect;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.oO00OOO.OooO0OO;

class Lists$TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final OooO0OO function;

    public Lists$TransformingSequentialList(List<F> list, OooO0OO oooO0OO) {
        list.getClass();
        this.fromList = list;
        oooO0OO.getClass();
        this.function = oooO0OO;
    }

    public void clear() {
        this.fromList.clear();
    }

    public ListIterator<T> listIterator(int i) {
        return new C6985Oooo0O0(this, this.fromList.listIterator(i), 1);
    }

    public int size() {
        return this.fromList.size();
    }
}
