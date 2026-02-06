package com.google.common.collect;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

class Lists$TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {
    private static final long serialVersionUID = 0;
    final List<F> fromList;
    final C5368OooO0o function;

    public Lists$TransformingSequentialList(List<F> list, C5368OooO0o oooO0o) {
        list.getClass();
        this.fromList = list;
        oooO0o.getClass();
        this.function = oooO0o;
    }

    public ListIterator<T> listIterator(int i) {
        return new C4923OoooOo0(this, this.fromList.listIterator(i), 1);
    }

    public void removeRange(int i, int i2) {
        this.fromList.subList(i, i2).clear();
    }

    public int size() {
        return this.fromList.size();
    }
}
