package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.Serializable;
import java.util.Objects;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.C5254o000Oo0O;
import oOOO0O0O.o0Ooo.C5255o000Oo0o;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    static final RegularImmutableMultiset<Object> EMPTY;
    final transient C5255o000Oo0o contents;
    private transient ImmutableSet<E> elementSet;
    private final transient int size;

    public final class ElementSet extends IndexedImmutableSet<E> {
        private ElementSet() {
        }

        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        public E get(int i) {
            C5255o000Oo0o o000oo0o = RegularImmutableMultiset.this.contents;
            C5505OooOOO0.OoooO0(i, o000oo0o.eyd3OXAZgV);
            return o000oo0o.HISPj7KHQ7[i];
        }

        public boolean isPartialView() {
            return true;
        }

        public int size() {
            return RegularImmutableMultiset.this.contents.eyd3OXAZgV;
        }

        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        public SerializedForm(o000OOO o000ooo) {
            int size = o000ooo.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i = 0;
            for (C5250o000OO0o o000oo0o : o000ooo.entrySet()) {
                this.elements[i] = o000oo0o.getElement();
                this.counts[i] = o000oo0o.getCount();
                i++;
            }
        }

        public Object readResolve() {
            C5255o000Oo0o o000oo0o = new C5255o000Oo0o(this.elements.length);
            int i = 0;
            boolean z = false;
            while (true) {
                Object[] objArr = this.elements;
                if (i >= objArr.length) {
                    break;
                }
                Object obj = objArr[i];
                int i2 = this.counts[i];
                Objects.requireNonNull(o000oo0o);
                if (i2 != 0) {
                    if (z) {
                        o000oo0o = new C5255o000Oo0o(o000oo0o);
                    }
                    obj.getClass();
                    o000oo0o.OooO0OO(o000oo0o.DxDJysLV5r(obj) + i2, obj);
                    z = false;
                }
                i++;
            }
            Objects.requireNonNull(o000oo0o);
            return o000oo0o.eyd3OXAZgV == 0 ? ImmutableMultiset.of() : new RegularImmutableMultiset(o000oo0o);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0Ooo.o000Oo0o, java.lang.Object] */
    static {
        ? obj = new Object();
        obj.cWbN6pumKk(3);
        EMPTY = new RegularImmutableMultiset<>(obj);
    }

    public RegularImmutableMultiset(C5255o000Oo0o o000oo0o) {
        this.contents = o000oo0o;
        long j = 0;
        for (int i = 0; i < o000oo0o.eyd3OXAZgV; i++) {
            j += (long) o000oo0o.BsUTWEAMAI(i);
        }
        this.size = HISPj7KHQ7.DxDJysLV5r(j);
    }

    public int count(Object obj) {
        return this.contents.DxDJysLV5r(obj);
    }

    public C5250o000OO0o getEntry(int i) {
        C5255o000Oo0o o000oo0o = this.contents;
        C5505OooOOO0.OoooO0(i, o000oo0o.eyd3OXAZgV);
        return new C5254o000Oo0O(o000oo0o, i);
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return this.size;
    }

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.elementSet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet2 = new ElementSet();
        this.elementSet = elementSet2;
        return elementSet2;
    }
}
