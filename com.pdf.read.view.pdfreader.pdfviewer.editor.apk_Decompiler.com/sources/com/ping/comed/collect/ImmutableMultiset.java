package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oOo00Oo0.C9810Oooooo;
import oOOO0O0O.oOo00Oo0.C9812OoooooO;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o000;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

public abstract class ImmutableMultiset<E> extends ImmutableCollection<E> implements o000 {
    private static final ImmutableMultiset<Object> EMPTY = new RegularImmutableMultiset(ImmutableMap.of(), 0);
    private transient ImmutableSet<C9836o0000ooO> entrySet;

    public final class EntrySet extends ImmutableSet<C9836o0000ooO> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof C9836o0000ooO)) {
                return false;
            }
            C9836o0000ooO o0000ooo = (C9836o0000ooO) obj;
            return o0000ooo.getCount() > 0 && ImmutableMultiset.this.count(o0000ooo.getElement()) == o0000ooo.getCount();
        }

        public ImmutableList<C9836o0000ooO> createAsList() {
            return new ImmutableAsList<C9836o0000ooO>() {
                public ImmutableCollection<C9836o0000ooO> delegateCollection() {
                    return EntrySet.this;
                }

                public C9836o0000ooO get(int i) {
                    return ImmutableMultiset.this.getEntry(i);
                }
            };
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

        public /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, C9810Oooooo oooooo) {
            this();
        }

        public C9852o000OooO iterator() {
            return asList().iterator();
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

    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        public SerializedForm(o000 o000) {
            int size = o000.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i = 0;
            for (C9836o0000ooO o0000ooo : o000.entrySet()) {
                this.elements[i] = o0000ooo.getElement();
                this.counts[i] = o0000ooo.getCount();
                i++;
            }
        }

        public Object readResolve() {
            LinkedHashMultiset create = LinkedHashMultiset.create(this.elements.length);
            int i = 0;
            while (true) {
                Object[] objArr = this.elements;
                if (i >= objArr.length) {
                    return ImmutableMultiset.copyOf(create);
                }
                create.add(objArr[i], this.counts[i]);
                i++;
            }
        }
    }

    public static <E> C9812OoooooO builder() {
        return new C9812OoooooO();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends C9836o0000ooO> collection) {
        C6979OooOoo0 builder = ImmutableMap.builder();
        long j = 0;
        for (C9836o0000ooO o0000ooo : collection) {
            int count = o0000ooo.getCount();
            if (count > 0) {
                builder.Wja3o2vx62(o0000ooo.getElement(), Integer.valueOf(count));
                j += (long) count;
            }
        }
        return j == 0 ? of() : new RegularImmutableMultiset(builder.HISPj7KHQ7(), C7318Wja3o2vx62.HISPj7KHQ7(j));
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Iterable<? extends E>, java.lang.Iterable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <E> com.ping.comed.collect.ImmutableMultiset<E> copyOf(java.lang.Iterable<? extends E> r2) {
        /*
            boolean r0 = r2 instanceof com.ping.comed.collect.ImmutableMultiset
            if (r0 == 0) goto L_0x000e
            r0 = r2
            com.ping.comed.collect.ImmutableMultiset r0 = (com.ping.comed.collect.ImmutableMultiset) r0
            boolean r1 = r0.isPartialView()
            if (r1 != 0) goto L_0x000e
            return r0
        L_0x000e:
            boolean r0 = r2 instanceof oOOO0O0O.oOo00Oo0.o000
            if (r0 == 0) goto L_0x0017
            int r0 = com.ping.comed.collect.C7001Ooooo00.HISPj7KHQ7
            oOOO0O0O.oOo00Oo0.o000 r2 = (oOOO0O0O.oOo00Oo0.o000) r2
            goto L_0x001b
        L_0x0017:
            com.ping.comed.collect.LinkedHashMultiset r2 = com.ping.comed.collect.LinkedHashMultiset.create(r2)
        L_0x001b:
            com.ping.comed.collect.ImmutableMultiset r2 = copyOfInternal((oOOO0O0O.oOo00Oo0.o000) r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.ImmutableMultiset.copyOf(java.lang.Iterable):com.ping.comed.collect.ImmutableMultiset");
    }

    private static <E> ImmutableMultiset<E> copyOfInternal(o000 o000) {
        return copyFromEntries(o000.entrySet());
    }

    private final ImmutableSet<C9836o0000ooO> createEntrySet() {
        return isEmpty() ? ImmutableSet.of() : new EntrySet(this, (C9810Oooooo) null);
    }

    public static <E> ImmutableMultiset<E> of() {
        return EMPTY;
    }

    @Deprecated
    public final int add(E e, int i) {
        throw new UnsupportedOperationException();
    }

    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public boolean containsAll(Collection<?> collection) {
        return elementSet().containsAll(collection);
    }

    public int copyIntoArray(Object[] objArr, int i) {
        Iterator it2 = entrySet().iterator();
        while (it2.hasNext()) {
            C9836o0000ooO o0000ooo = (C9836o0000ooO) it2.next();
            Arrays.fill(objArr, i, o0000ooo.getCount() + i, o0000ooo.getElement());
            i += o0000ooo.getCount();
        }
        return i;
    }

    public abstract /* synthetic */ int count(Object obj);

    public abstract /* synthetic */ Set elementSet();

    public ImmutableSet<C9836o0000ooO> entrySet() {
        ImmutableSet<C9836o0000ooO> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<C9836o0000ooO> createEntrySet = createEntrySet();
        this.entrySet = createEntrySet;
        return createEntrySet;
    }

    public boolean equals(Object obj) {
        return C7001Ooooo00.Wja3o2vx62(this, obj);
    }

    public abstract C9836o0000ooO getEntry(int i);

    public int hashCode() {
        return C9850o000Ooo.OooO0oo(entrySet());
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

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    private static <E> ImmutableMultiset<E> copyOfInternal(E... eArr) {
        return copyOf(Arrays.asList(eArr));
    }

    public static <E> ImmutableMultiset<E> of(E e) {
        return copyOfInternal((E[]) new Object[]{e});
    }

    public C9852o000OooO iterator() {
        return new C9810Oooooo(entrySet().iterator());
    }

    @Deprecated
    public final boolean setCount(E e, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it2) {
        LinkedHashMultiset create = LinkedHashMultiset.create();
        o0OOO0o.HISPj7KHQ7(create, it2);
        return copyOfInternal((o000) create);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2) {
        return copyOfInternal((E[]) new Object[]{e, e2});
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyOf(Arrays.asList(eArr));
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3) {
        return copyOfInternal((E[]) new Object[]{e, e2, e3});
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4) {
        return copyOfInternal((E[]) new Object[]{e, e2, e3, e4});
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return copyOfInternal((E[]) new Object[]{e, e2, e3, e4, e5});
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        C9812OoooooO ooooooO = new C9812OoooooO();
        ooooooO.eyd3OXAZgV(e);
        ooooooO.eyd3OXAZgV(e2);
        ooooooO.eyd3OXAZgV(e3);
        ooooooO.eyd3OXAZgV(e4);
        ooooooO.eyd3OXAZgV(e5);
        ooooooO.eyd3OXAZgV(e6);
        for (E eyd3OXAZgV : eArr) {
            ooooooO.eyd3OXAZgV(eyd3OXAZgV);
        }
        return copyOf(ooooooO.Wja3o2vx62);
    }
}
