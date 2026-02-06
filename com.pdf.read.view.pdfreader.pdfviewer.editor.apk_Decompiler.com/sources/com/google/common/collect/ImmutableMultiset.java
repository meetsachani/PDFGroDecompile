package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.C5250o000OO0o;
import oOOO0O0O.o0Ooo.C5255o000Oo0o;
import oOOO0O0O.o0Ooo.C5290o00oO0o;
import oOOO0O0O.o0Ooo.o000OOO;
import oOOO0O0O.o0Ooo.o00oO0O;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements o000OOO {
    private static final long serialVersionUID = 912559;
    private transient ImmutableList<E> asList;
    private transient ImmutableSet<C5250o000OO0o> entrySet;

    public final class EntrySet extends IndexedImmutableSet<C5250o000OO0o> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof C5250o000OO0o)) {
                return false;
            }
            C5250o000OO0o o000oo0o = (C5250o000OO0o) obj;
            return o000oo0o.getCount() > 0 && ImmutableMultiset.this.count(o000oo0o.getElement()) == o000oo0o.getCount();
        }

        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        public /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, o00oO0O o00oo0o) {
            this();
        }

        public C5250o000OO0o get(int i) {
            return ImmutableMultiset.this.getEntry(i);
        }
    }

    public static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    public static <E> C4912Oooo0o builder() {
        return new C4912Oooo0o(4);
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... eArr) {
        C4912Oooo0o oooo0o = new C4912Oooo0o(4);
        oooo0o.OooooO0(eArr);
        return oooo0o.OooooOo();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends C5250o000OO0o> collection) {
        C5255o000Oo0o o000oo0o = new C5255o000Oo0o(collection.size());
        loop0:
        while (true) {
            for (C5250o000OO0o o000oo0o2 : collection) {
                Object element = o000oo0o2.getElement();
                int count = o000oo0o2.getCount();
                Objects.requireNonNull(o000oo0o);
                if (count != 0) {
                    if (0 != 0) {
                        o000oo0o = new C5255o000Oo0o(o000oo0o);
                    }
                    element.getClass();
                    o000oo0o.OooO0OO(o000oo0o.DxDJysLV5r(element) + count, element);
                }
            }
            break loop0;
        }
        Objects.requireNonNull(o000oo0o);
        return o000oo0o.eyd3OXAZgV == 0 ? of() : new RegularImmutableMultiset(o000oo0o);
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    private ImmutableSet<C5250o000OO0o> createEntrySet() {
        return isEmpty() ? ImmutableSet.of() : new EntrySet(this, (o00oO0O) null);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$toImmutableMultiset$0(Object obj) {
        return 1;
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return C5189OooOooO.Wja3o2vx62(Function.identity(), new C5290o00oO0o(0));
    }

    @Deprecated
    public final int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> asList2 = super.asList();
        this.asList = asList2;
        return asList2;
    }

    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public int copyIntoArray(Object[] objArr, int i) {
        oOO00O it2 = entrySet().iterator();
        while (it2.hasNext()) {
            C5250o000OO0o o000oo0o = (C5250o000OO0o) it2.next();
            Arrays.fill(objArr, i, o000oo0o.getCount() + i, o000oo0o.getElement());
            i += o000oo0o.getCount();
        }
        return i;
    }

    public abstract /* synthetic */ int count(Object obj);

    public abstract ImmutableSet<E> elementSet();

    public boolean equals(Object obj) {
        return C4924OoooOoO.OooO0O0(this, obj);
    }

    public abstract C5250o000OO0o getEntry(int i);

    public int hashCode() {
        return C4924OoooOoO.OooO0Oo(entrySet());
    }

    @Deprecated
    public final int remove(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final int setCount(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return entrySet().toString();
    }

    public abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        C5255o000Oo0o o000oo0o;
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        boolean z = iterable instanceof o000OOO;
        C4912Oooo0o oooo0o = new C4912Oooo0o(z ? ((o000OOO) iterable).elementSet().size() : 11);
        Objects.requireNonNull(oooo0o.HISPj7KHQ7);
        if (z) {
            o000OOO o000ooo = (o000OOO) iterable;
            if (o000ooo instanceof RegularImmutableMultiset) {
                o000oo0o = ((RegularImmutableMultiset) o000ooo).contents;
            } else {
                o000oo0o = o000ooo instanceof AbstractMapBasedMultiset ? ((AbstractMapBasedMultiset) o000ooo).backingMap : null;
            }
            if (o000oo0o != null) {
                C5255o000Oo0o o000oo0o2 = oooo0o.HISPj7KHQ7;
                o000oo0o2.Wja3o2vx62(Math.max(o000oo0o2.eyd3OXAZgV, o000oo0o.eyd3OXAZgV));
                for (int eyd3OXAZgV = o000oo0o.eyd3OXAZgV(); eyd3OXAZgV >= 0; eyd3OXAZgV = o000oo0o.OooO00o(eyd3OXAZgV)) {
                    C5505OooOOO0.OoooO0(eyd3OXAZgV, o000oo0o.eyd3OXAZgV);
                    oooo0o.OooooOO(o000oo0o.BsUTWEAMAI(eyd3OXAZgV), o000oo0o.HISPj7KHQ7[eyd3OXAZgV]);
                }
            } else {
                Set entrySet2 = o000ooo.entrySet();
                C5255o000Oo0o o000oo0o3 = oooo0o.HISPj7KHQ7;
                o000oo0o3.Wja3o2vx62(Math.max(o000oo0o3.eyd3OXAZgV, entrySet2.size()));
                for (C5250o000OO0o o000oo0o4 : o000ooo.entrySet()) {
                    oooo0o.OooooOO(o000oo0o4.getCount(), o000oo0o4.getElement());
                }
            }
        } else {
            for (Object OooO00o : iterable) {
                oooo0o.OooO00o(OooO00o);
            }
        }
        return oooo0o.OooooOo();
    }

    public static <E> ImmutableMultiset<E> of(E e) {
        return copyFromElements(e);
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return C5189OooOooO.Wja3o2vx62(function, toIntFunction);
    }

    public ImmutableSet<C5250o000OO0o> entrySet() {
        ImmutableSet<C5250o000OO0o> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<C5250o000OO0o> createEntrySet = createEntrySet();
        this.entrySet = createEntrySet;
        return createEntrySet;
    }

    public oOO00O iterator() {
        return new o00oO0O(entrySet().iterator());
    }

    @Deprecated
    public final boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2) {
        return copyFromElements(e, e2);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3) {
        return copyFromElements(e, e2, e3);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4) {
        return copyFromElements(e, e2, e3, e4);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return copyFromElements(e, e2, e3, e4, e5);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        C4912Oooo0o oooo0o = new C4912Oooo0o(4);
        oooo0o.OooooOO(1, e);
        oooo0o.OooooOO(1, e2);
        return oooo0o.OooO00o(e3).OooO00o(e4).OooO00o(e5).OooO00o(e6).OooooO0(eArr).OooooOo();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it2) {
        C4912Oooo0o oooo0o = new C4912Oooo0o(4);
        while (it2.hasNext()) {
            oooo0o.OooO00o(it2.next());
        }
        return oooo0o.OooooOo();
    }
}
