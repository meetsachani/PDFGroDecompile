package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.List;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.C9858o00ooo;

final class SingletonImmutableList<E> extends ImmutableList<E> {
    final transient E element;

    public SingletonImmutableList(E e) {
        e.getClass();
        this.element = e;
    }

    public boolean contains(Object obj) {
        return this.element.equals(obj);
    }

    public int copyIntoArray(Object[] objArr, int i) {
        objArr[i] = this.element;
        return i + 1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        return list.size() == 1 && this.element.equals(list.get(0));
    }

    public E get(int i) {
        C6887OooO0oo.OooOOO0(i, 1);
        return this.element;
    }

    public int hashCode() {
        return this.element.hashCode() + 31;
    }

    public int indexOf(Object obj) {
        return this.element.equals(obj) ? 0 : -1;
    }

    public boolean isEmpty() {
        return false;
    }

    public boolean isPartialView() {
        return false;
    }

    public int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    public ImmutableList<E> reverse() {
        return this;
    }

    public int size() {
        return 1;
    }

    public ImmutableList<E> subList(int i, int i2) {
        C6887OooO0oo.OooOOOo(i, i2, 1);
        return i == i2 ? ImmutableList.of() : this;
    }

    public String toString() {
        String obj = this.element.toString();
        StringBuilder sb = new StringBuilder(obj.length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }

    public C9852o000OooO iterator() {
        return new C9858o00ooo(this.element);
    }
}
