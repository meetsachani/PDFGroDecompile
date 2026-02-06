package com.google.common.collect;

import com.ironsource.d9;
import oOOO0O0O.o0Ooo.o00000O;
import oOOO0O0O.o0Ooo.oOO00O;

final class SingletonImmutableSet<E> extends ImmutableSet<E> {
    final transient E element;

    public SingletonImmutableSet(E e) {
        e.getClass();
        this.element = e;
    }

    public ImmutableList<E> asList() {
        return ImmutableList.of(this.element);
    }

    public boolean contains(Object obj) {
        return this.element.equals(obj);
    }

    public int copyIntoArray(Object[] objArr, int i) {
        objArr[i] = this.element;
        return i + 1;
    }

    public final int hashCode() {
        return this.element.hashCode();
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return 1;
    }

    public String toString() {
        return d9.i.d + this.element.toString() + ']';
    }

    public Object writeReplace() {
        return super.writeReplace();
    }

    public oOO00O iterator() {
        return new o00000O(this.element);
    }
}
