package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OOO.C7289OooO0o0;
import oOOO0O0O.oOo00Oo0.C9772OooOOOo;
import oOOO0O0O.oOo00Oo0.C9801OoooOOo;
import oOOO0O0O.oOo00Oo0.C9804OoooOoo;
import oOOO0O0O.oOo00Oo0.C9813Ooooooo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;

public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {
    private static final int CUTOFF = 751619276;
    private static final double DESIRED_LOAD_FACTOR = 0.7d;
    static final int MAX_TABLE_SIZE = 1073741824;

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final Object[] elements;

        public SerializedForm(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return ImmutableSet.copyOf((E[]) this.elements);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOo00Oo0.OoooOoo, oOOO0O0O.oOo00Oo0.Ooooooo] */
    public static <E> C9813Ooooooo builder() {
        return new C9804OoooOoo();
    }

    public static int chooseTableSize(int i) {
        boolean z = true;
        if (i < CUTOFF) {
            int highestOneBit = Integer.highestOneBit(i - 1) << 1;
            while (true) {
                double d = (double) highestOneBit;
                Double.isNaN(d);
                if (C2371HISPj7KHQ7.HISPj7KHQ7(d, d, d, DESIRED_LOAD_FACTOR) >= ((double) i)) {
                    return highestOneBit;
                }
                highestOneBit <<= 1;
            }
        } else {
            if (i >= 1073741824) {
                z = false;
            }
            C6887OooO0oo.OooOO0(z, "collection too large");
            return 1073741824;
        }
    }

    /* access modifiers changed from: private */
    public static <E> ImmutableSet<E> construct(int i, Object... objArr) {
        if (i == 0) {
            return of();
        }
        if (i == 1) {
            return of(objArr[0]);
        }
        int chooseTableSize = chooseTableSize(i);
        Object[] objArr2 = new Object[chooseTableSize];
        int i2 = chooseTableSize - 1;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i) {
            Object obj = objArr[i3];
            if (obj != null) {
                int hashCode = obj.hashCode();
                int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(hashCode);
                while (true) {
                    int i6 = eyd3OXAZgV & i2;
                    Object obj2 = objArr2[i6];
                    if (obj2 == null) {
                        objArr[i4] = obj;
                        objArr2[i6] = obj;
                        i5 += hashCode;
                        i4++;
                        break;
                    } else if (obj2.equals(obj)) {
                        break;
                    } else {
                        eyd3OXAZgV++;
                    }
                }
                i3++;
            } else {
                throw new NullPointerException(C2371HISPj7KHQ7.OooO(i3, "at index ").toString());
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            return new SingletonImmutableSet(objArr[0], i5);
        }
        if (chooseTableSize != chooseTableSize(i4)) {
            return construct(i4, objArr);
        }
        if (i4 < objArr.length) {
            objArr = C9850o000Ooo.R7N8DF4OVS(i4, objArr);
        }
        return new RegularImmutableSet(objArr, i5, objArr2, i2);
    }

    public static <E> ImmutableSet<E> copyOf(Iterable<? extends E> iterable) {
        if (!(iterable instanceof Collection)) {
            return copyOf(iterable.iterator());
        }
        C7289OooO0o0 oooO0o0 = C9772OooOOOo.HISPj7KHQ7;
        return copyOf((Collection) iterable);
    }

    private static <E extends Enum<E>> ImmutableSet<E> copyOfEnumSet(EnumSet<E> enumSet) {
        return ImmutableEnumSet.asImmutable(EnumSet.copyOf(enumSet));
    }

    public static <E> ImmutableSet<E> of() {
        return EmptyImmutableSet.INSTANCE;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableSet) || !isHashCodeFast() || !((ImmutableSet) obj).isHashCodeFast() || hashCode() == obj.hashCode()) {
            return C9850o000Ooo.OooO0OO(this, obj);
        }
        return false;
    }

    public int hashCode() {
        return C9850o000Ooo.OooO0oo(this);
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract C9852o000OooO iterator();

    public Object writeReplace() {
        return new SerializedForm(toArray());
    }

    public static <E> ImmutableSet<E> of(E e) {
        return new SingletonImmutableSet(e);
    }

    public static <E> ImmutableSet<E> copyOf(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof ImmutableSortedSet)) {
            ImmutableSet<E> immutableSet = (ImmutableSet) collection;
            if (!immutableSet.isPartialView()) {
                return immutableSet;
            }
        } else if (collection instanceof EnumSet) {
            return copyOfEnumSet((EnumSet) collection);
        }
        Object[] array = collection.toArray();
        return construct(array.length, array);
    }

    public static <E> ImmutableSet<E> of(E e, E e2) {
        return construct(2, e, e2);
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oOo00Oo0.OoooOoo, oOOO0O0O.oOo00Oo0.Ooooooo, oOOO0O0O.oOo00Oo0.o000Ooo] */
    public static <E> ImmutableSet<E> copyOf(Iterator<? extends E> it2) {
        if (!it2.hasNext()) {
            return of();
        }
        Object next = it2.next();
        if (!it2.hasNext()) {
            return of(next);
        }
        ? ooooOoo = new C9804OoooOoo();
        ooooOoo.OooOo00(next);
        ooooOoo.DxDJysLV5r(it2);
        return ooooOoo.OooOo0O();
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3) {
        return construct(3, e, e2, e3);
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4) {
        return construct(4, e, e2, e3, e4);
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5) {
        return construct(5, e, e2, e3, e4, e5);
    }

    public static <E> ImmutableSet<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        int length = eArr.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(eArr, 0, objArr, 6, eArr.length);
        return construct(length, objArr);
    }

    public static <E> ImmutableSet<E> copyOf(E[] eArr) {
        int length = eArr.length;
        if (length != 0) {
            return length != 1 ? construct(eArr.length, (Object[]) eArr.clone()) : of(eArr[0]);
        }
        return of();
    }
}
