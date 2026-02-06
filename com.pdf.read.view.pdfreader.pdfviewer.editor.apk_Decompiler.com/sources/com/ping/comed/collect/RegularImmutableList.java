package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.oOo00Oo0.C9853o000Oooo;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

class RegularImmutableList<E> extends ImmutableList<E> {
    private final transient Object[] array;
    private final transient int offset;
    private final transient int size;

    public RegularImmutableList(Object[] objArr) {
        this(objArr, 0, objArr.length);
    }

    public int copyIntoArray(Object[] objArr, int i) {
        System.arraycopy(this.array, this.offset, objArr, i, this.size);
        return i + this.size;
    }

    public E get(int i) {
        C6887OooO0oo.OooOOO0(i, this.size);
        return this.array[i + this.offset];
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int i = 0; i < this.size; i++) {
            if (this.array[this.offset + i].equals(obj)) {
                return i;
            }
        }
        return -1;
    }

    public boolean isPartialView() {
        return this.size != this.array.length;
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int i = this.size - 1; i >= 0; i--) {
            if (this.array[this.offset + i].equals(obj)) {
                return i;
            }
        }
        return -1;
    }

    public int size() {
        return this.size;
    }

    public ImmutableList<E> subListUnchecked(int i, int i2) {
        return new RegularImmutableList(this.array, this.offset + i, i2 - i);
    }

    public RegularImmutableList(Object[] objArr, int i, int i2) {
        this.offset = i;
        this.size = i2;
        this.array = objArr;
    }

    public C9853o000Oooo listIterator(int i) {
        return o0OOO0o.BsUTWEAMAI(this.array, this.offset, this.size, i);
    }
}
