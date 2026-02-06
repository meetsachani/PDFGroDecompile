package com.ping.comed.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9809OooooOo;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o000O0O0;
import oOOO0O0O.oOo00Oo0.o0OoOo0;

public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements o000O0O0 {
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;
    private transient ImmutableSet<Map.Entry<K, V>> entries;
    private transient ImmutableSetMultimap<V, K> inverse;

    public static class BuilderMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {
        private static final long serialVersionUID = 0;

        public BuilderMultimap() {
            super(new LinkedHashMap());
        }

        public Collection<V> createCollection() {
            return new LinkedHashSet();
        }
    }

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        private final transient ImmutableSetMultimap<K, V> multimap;

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.multimap = immutableSetMultimap;
        }

        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        public boolean isPartialView() {
            return false;
        }

        public int size() {
            return this.multimap.size();
        }

        public C9852o000OooO iterator() {
            return this.multimap.entryIterator();
        }
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i, Comparator<? super V> comparator) {
        super(immutableMap, i);
        this.emptySet = emptySet(comparator);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOo00Oo0.o0OoOo0, com.ping.comed.collect.Oooo000] */
    public static <K, V> o0OoOo0 builder() {
        ? oooo000 = new Oooo000();
        oooo000.HISPj7KHQ7 = new BuilderMultimap();
        return oooo000;
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(C9832o0000oOO o0000ooo) {
        return copyOf(o0000ooo, (Comparator) null);
    }

    private static <V> ImmutableSet<V> emptySet(Comparator<? super V> comparator) {
        return comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    private ImmutableSetMultimap<V, K> invert() {
        o0OoOo0 builder = builder();
        Iterator it2 = entries().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            builder.Wja3o2vx62(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> HISPj7KHQ7 = builder.HISPj7KHQ7();
        HISPj7KHQ7.inverse = this;
        return HISPj7KHQ7;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            C6979OooOoo0 builder = ImmutableMap.builder();
            int i = 0;
            int i2 = 0;
            while (i < readInt) {
                Object readObject = objectInputStream.readObject();
                int readInt2 = objectInputStream.readInt();
                if (readInt2 > 0) {
                    Object[] objArr = new Object[readInt2];
                    for (int i3 = 0; i3 < readInt2; i3++) {
                        objArr[i3] = objectInputStream.readObject();
                    }
                    ImmutableSet valueSet = valueSet(comparator, Arrays.asList(objArr));
                    if (valueSet.size() == readInt2) {
                        builder.Wja3o2vx62(readObject, valueSet);
                        i2 += readInt2;
                        i++;
                    } else {
                        throw new InvalidObjectException("Duplicate key-value pairs exist for key " + readObject);
                    }
                } else {
                    throw new InvalidObjectException(C2371HISPj7KHQ7.OooO(readInt2, "Invalid value count ").toString());
                }
            }
            try {
                C9809OooooOo.Wja3o2vx62.Wja3o2vx62(this, builder.HISPj7KHQ7());
                C9809OooooOo.eyd3OXAZgV.HISPj7KHQ7(i2, this);
                C9809OooooOo.HISPj7KHQ7.Wja3o2vx62(this, emptySet(comparator));
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        } else {
            throw new InvalidObjectException(C2371HISPj7KHQ7.OooO(readInt, "Invalid key count ").toString());
        }
    }

    private static <V> ImmutableSet<V> valueSet(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? ImmutableSet.copyOf(collection) : ImmutableSortedSet.copyOf(comparator, collection);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        C9850o000Ooo.OooOOo(this, objectOutputStream);
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.emptySet;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static <K, V> ImmutableSetMultimap<K, V> copyOf(C9832o0000oOO o0000ooo, Comparator<? super V> comparator) {
        o0000ooo.getClass();
        if (o0000ooo.isEmpty() && comparator == null) {
            return of();
        }
        if (o0000ooo instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) o0000ooo;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        C6979OooOoo0 builder = ImmutableMap.builder();
        int i = 0;
        for (Map.Entry entry : o0000ooo.asMap().entrySet()) {
            Object key = entry.getKey();
            ImmutableSet<V> valueSet = valueSet(comparator, (Collection) entry.getValue());
            if (!valueSet.isEmpty()) {
                builder.Wja3o2vx62(key, valueSet);
                i += valueSet.size();
            }
        }
        return new ImmutableSetMultimap<>(builder.HISPj7KHQ7(), i, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v) {
        o0OoOo0 builder = builder();
        builder.Wja3o2vx62(k, v);
        return builder.HISPj7KHQ7();
    }

    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entries;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.entries = entrySet;
        return entrySet;
    }

    public ImmutableSet<V> get(K k) {
        return (ImmutableSet) C9591OooOO0o.OooOO0O((ImmutableSet) this.map.get(k), this.emptySet);
    }

    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.inverse;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<V, K> invert = invert();
        this.inverse = invert;
        return invert;
    }

    @Deprecated
    public ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public ImmutableSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2) {
        o0OoOo0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        return builder.HISPj7KHQ7();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        o0OoOo0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        builder.Wja3o2vx62(k3, v3);
        return builder.HISPj7KHQ7();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        o0OoOo0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        builder.Wja3o2vx62(k3, v3);
        builder.Wja3o2vx62(k4, v4);
        return builder.HISPj7KHQ7();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        o0OoOo0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        builder.Wja3o2vx62(k3, v3);
        builder.Wja3o2vx62(k4, v4);
        builder.Wja3o2vx62(k5, v5);
        return builder.HISPj7KHQ7();
    }
}
