package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5182OooOo0O;
import oOOO0O0O.o0Ooo.C5185OooOoO0;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.C5218Ooooooo;
import oOOO0O0O.o0Ooo.C5247o000O0o0;
import oOOO0O0O.o0Ooo.C5266o000o00o;
import oOOO0O0O.o0Ooo.OooOo;
import oOOO0O0O.o0Ooo.OooOo00;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.o0Ooo.o0Oo0oo;
import oOOO0O0O.o0Ooo.o0ooOOo;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0Ooo.oo000o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements C5266o000o00o {
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;
    @RetainedWith
    private transient ImmutableSet<Map.Entry<K, V>> entries;
    @RetainedWith
    private transient ImmutableSetMultimap<V, K> inverse;

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        @Weak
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

        public Object writeReplace() {
            return super.writeReplace();
        }

        public oOO00O iterator() {
            return this.multimap.entryIterator();
        }
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i, Comparator<? super V> comparator) {
        super(immutableMap, i);
        this.emptySet = emptySet(comparator);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.common.collect.Oooo0o0, com.google.common.collect.OoooO0] */
    public static <K, V> C4917OoooO0 builder() {
        return new C4913Oooo0o0();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(o000OO0O o000oo0o) {
        return copyOf(o000oo0o, (Comparator) null);
    }

    private static <V> ImmutableSet<V> emptySet(Comparator<? super V> comparator) {
        return comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        function.getClass();
        function2.getClass();
        C5185OooOoO0 oooOoO0 = new C5185OooOoO0(function, 2);
        C5185OooOoO0 oooOoO02 = new C5185OooOoO0(function2, 3);
        C8275HISPj7KHQ7.OooO(8, "expectedKeys");
        C4942o00oO0o o00oo0o = new C4942o00oO0o(1);
        C8275HISPj7KHQ7.OooO(2, "expectedValuesPerKey");
        return Collectors.collectingAndThen(Collector.of(new C4895OooOOo0(new C5247o000O0o0(o00oo0o)), new OooOo(oooOoO0, oooOoO02, 4), new C5181OooOo0(10), new Collector.Characteristics[0]), new C5182OooOo0O(6));
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        Oooo000 oooo000 = new Oooo000(collection.size());
        int i = 0;
        for (Map.Entry entry : collection) {
            Object key = entry.getKey();
            ImmutableSet<V> valueSet = valueSet(comparator, (Collection) entry.getValue());
            if (!valueSet.isEmpty()) {
                oooo000.R7N8DF4OVS(key, valueSet);
                i = valueSet.size() + i;
            }
        }
        return new ImmutableSetMultimap<>(oooo000.HISPj7KHQ7(true), i, comparator);
    }

    private ImmutableSetMultimap<V, K> invert() {
        C4917OoooO0 builder = builder();
        oOO00O it2 = entries().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            builder.cWbN6pumKk(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> R7N8DF4OVS = builder.R7N8DF4OVS();
        R7N8DF4OVS.inverse = this;
        return R7N8DF4OVS;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            Oooo000 builder = ImmutableMap.builder();
            int i = 0;
            int i2 = 0;
            while (i < readInt) {
                Object readObject = objectInputStream.readObject();
                Objects.requireNonNull(readObject);
                int readInt2 = objectInputStream.readInt();
                if (readInt2 > 0) {
                    C4918OoooO00 valuesBuilder = valuesBuilder(comparator);
                    for (int i3 = 0; i3 < readInt2; i3++) {
                        Object readObject2 = objectInputStream.readObject();
                        Objects.requireNonNull(readObject2);
                        valuesBuilder.OooO00o(readObject2);
                    }
                    ImmutableSet ooOO = valuesBuilder.ooOO();
                    if (ooOO.size() == readInt2) {
                        builder.R7N8DF4OVS(readObject, ooOO);
                        i2 += readInt2;
                        i++;
                    } else {
                        throw new InvalidObjectException(C0810OooO0o.OooO0O0(readObject, "Duplicate key-value pairs exist for key "));
                    }
                } else {
                    throw new InvalidObjectException(C2371HISPj7KHQ7.cWbN6pumKk(readInt2, "Invalid value count "));
                }
            }
            try {
                oo000o.HISPj7KHQ7.Wja3o2vx62(this, builder.eyd3OXAZgV());
                oo000o.Wja3o2vx62.HISPj7KHQ7(i2, this);
                o0ooOOo.HISPj7KHQ7.Wja3o2vx62(this, emptySet(comparator));
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        } else {
            throw new InvalidObjectException(C2371HISPj7KHQ7.cWbN6pumKk(readInt, "Invalid key count "));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        C5505OooOOO0.OoooO0O(function, "keyFunction");
        C5505OooOOO0.OoooO0O(function2, "valueFunction");
        return Collector.of(new OooOo00(7), new OooOo(function, function2, 3), new C5181OooOo0(9), new C5182OooOo0O(12), new Collector.Characteristics[0]);
    }

    private static <V> ImmutableSet<V> valueSet(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? ImmutableSet.copyOf(collection) : ImmutableSortedSet.copyOf(comparator, collection);
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [com.google.common.collect.OoooO00, oOOO0O0O.o0Ooo.Ooooooo] */
    private static <V> C4918OoooO00 valuesBuilder(Comparator<? super V> comparator) {
        return comparator == null ? new C5218Ooooooo(4) : new o0Oo0oo(comparator);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        DxDJysLV5r.Oooo000(this, objectOutputStream);
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.emptySet;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.common.collect.Oooo0o0, com.google.common.collect.OoooO0] */
    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        ? oooo0o0 = new C4913Oooo0o0();
        for (Map.Entry DxDJysLV5r : iterable) {
            oooo0o0.DxDJysLV5r(DxDJysLV5r);
        }
        return oooo0o0.R7N8DF4OVS();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v) {
        C4917OoooO0 builder = builder();
        builder.cWbN6pumKk(k, v);
        return builder.R7N8DF4OVS();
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
        return (ImmutableSet) C3595DxDJysLV5r.OooOo((ImmutableSet) this.map.get(k), this.emptySet);
    }

    @Deprecated
    public final ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final ImmutableSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2) {
        C4917OoooO0 builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        return builder.R7N8DF4OVS();
    }

    private static <K, V> ImmutableSetMultimap<K, V> copyOf(o000OO0O o000oo0o, Comparator<? super V> comparator) {
        o000oo0o.getClass();
        if (o000oo0o.isEmpty() && comparator == null) {
            return of();
        }
        if (o000oo0o instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) o000oo0o;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(o000oo0o.asMap().entrySet(), comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        C4917OoooO0 builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        builder.cWbN6pumKk(k3, v3);
        return builder.R7N8DF4OVS();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        C4917OoooO0 builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        builder.cWbN6pumKk(k3, v3);
        builder.cWbN6pumKk(k4, v4);
        return builder.R7N8DF4OVS();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        C4917OoooO0 builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        builder.cWbN6pumKk(k3, v3);
        builder.cWbN6pumKk(k4, v4);
        builder.cWbN6pumKk(k5, v5);
        return builder.R7N8DF4OVS();
    }
}
