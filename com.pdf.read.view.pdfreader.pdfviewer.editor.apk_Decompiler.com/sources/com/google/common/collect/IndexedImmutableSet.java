package com.google.common.collect;

import oOOO0O0O.o0Ooo.oOO00O;

abstract class IndexedImmutableSet<E> extends ImmutableSet<E> {
    public int copyIntoArray(Object[] objArr, int i) {
        return asList().copyIntoArray(objArr, i);
    }

    public ImmutableList<E> createAsList() {
        return new ImmutableList<E>() {
            public E get(int i) {
                return IndexedImmutableSet.this.get(i);
            }

            public boolean isPartialView() {
                return IndexedImmutableSet.this.isPartialView();
            }

            public int size() {
                return IndexedImmutableSet.this.size();
            }

            public Object writeReplace() {
                return super.writeReplace();
            }
        };
    }

    public abstract E get(int i);

    public Object writeReplace() {
        return super.writeReplace();
    }

    public oOO00O iterator() {
        return asList().iterator();
    }
}
