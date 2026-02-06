package com.ping.comed.collect;

import oOOO0O0O.oOo00Oo0.C9801OoooOOo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

final class RegularImmutableSet<E> extends ImmutableSet<E> {
    private final Object[] elements;
    private final transient int hashCode;
    private final transient int mask;
    final transient Object[] table;

    public RegularImmutableSet(Object[] objArr, int i, Object[] objArr2, int i2) {
        this.elements = objArr;
        this.table = objArr2;
        this.mask = i2;
        this.hashCode = i;
    }

    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(obj.hashCode());
        while (true) {
            Object obj2 = this.table[this.mask & eyd3OXAZgV];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            eyd3OXAZgV++;
        }
    }

    public int copyIntoArray(Object[] objArr, int i) {
        Object[] objArr2 = this.elements;
        System.arraycopy(objArr2, 0, objArr, i, objArr2.length);
        return i + this.elements.length;
    }

    public ImmutableList<E> createAsList() {
        return new RegularImmutableAsList(this, this.elements);
    }

    public int hashCode() {
        return this.hashCode;
    }

    public boolean isHashCodeFast() {
        return true;
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return this.elements.length;
    }

    public C9852o000OooO iterator() {
        Object[] objArr = this.elements;
        return o0OOO0o.BsUTWEAMAI(objArr, 0, objArr.length, 0);
    }
}
