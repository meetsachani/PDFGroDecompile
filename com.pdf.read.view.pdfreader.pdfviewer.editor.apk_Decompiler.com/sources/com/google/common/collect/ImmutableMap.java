package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5182OooOo0O;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.C5289o00o0O;
import oOOO0O0O.o0Ooo.OooOo;
import oOOO0O0O.o0Ooo.OooOo00;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
    static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
    private static final long serialVersionUID = 912559;
    @RetainedWith
    private transient ImmutableSet<Map.Entry<K, V>> entrySet;
    @RetainedWith
    private transient ImmutableSet<K> keySet;
    private transient ImmutableSetMultimap<K, V> multimapView;
    @RetainedWith
    private transient ImmutableCollection<V> values;

    public static abstract class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
        public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
            return new ImmutableMapEntrySet<K, V>() {
                public ImmutableMap<K, V> map() {
                    return IteratorBasedImmutableMap.this;
                }

                public Object writeReplace() {
                    return super.writeReplace();
                }

                public oOO00O iterator() {
                    return IteratorBasedImmutableMap.this.entryIterator();
                }
            };
        }

        public ImmutableSet<K> createKeySet() {
            return new ImmutableMapKeySet(this);
        }

        public ImmutableCollection<V> createValues() {
            return new ImmutableMapValues(this);
        }

        public abstract oOO00O entryIterator();

        public /* bridge */ /* synthetic */ Set entrySet() {
            return ImmutableMap.super.entrySet();
        }

        public /* bridge */ /* synthetic */ Set keySet() {
            return ImmutableMap.super.keySet();
        }

        public /* bridge */ /* synthetic */ Collection values() {
            return ImmutableMap.super.values();
        }

        public Object writeReplace() {
            return ImmutableMap.super.writeReplace();
        }
    }

    public final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {
        private MapViewOfValuesAsSingletonSets() {
        }

        public boolean containsKey(Object obj) {
            return ImmutableMap.this.containsKey(obj);
        }

        public ImmutableSet<K> createKeySet() {
            return ImmutableMap.this.keySet();
        }

        public oOO00O entryIterator() {
            return new C4909Oooo00o(ImmutableMap.this.entrySet().iterator());
        }

        public int hashCode() {
            return ImmutableMap.this.hashCode();
        }

        public boolean isHashCodeFast() {
            return ImmutableMap.this.isHashCodeFast();
        }

        public boolean isPartialView() {
            return ImmutableMap.this.isPartialView();
        }

        public int size() {
            return ImmutableMap.this.size();
        }

        public Object writeReplace() {
            return super.writeReplace();
        }

        public /* synthetic */ MapViewOfValuesAsSingletonSets(ImmutableMap immutableMap, C5289o00o0O o00o0o) {
            this();
        }

        public ImmutableSet<V> get(Object obj) {
            Object obj2 = ImmutableMap.this.get(obj);
            if (obj2 == null) {
                return null;
            }
            return ImmutableSet.of(obj2);
        }
    }

    public static class SerializedForm<K, V> implements Serializable {
        private static final boolean USE_LEGACY_SERIALIZATION = true;
        private static final long serialVersionUID = 0;
        private final Object keys;
        private final Object values;

        public SerializedForm(ImmutableMap<K, V> immutableMap) {
            Object[] objArr = new Object[immutableMap.size()];
            Object[] objArr2 = new Object[immutableMap.size()];
            oOO00O it2 = immutableMap.entrySet().iterator();
            int i = 0;
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                objArr[i] = entry.getKey();
                objArr2[i] = entry.getValue();
                i++;
            }
            this.keys = objArr;
            this.values = objArr2;
        }

        public final Object legacyReadResolve() {
            Object[] objArr = (Object[]) this.keys;
            Object[] objArr2 = (Object[]) this.values;
            Oooo000 makeBuilder = makeBuilder(objArr.length);
            for (int i = 0; i < objArr.length; i++) {
                makeBuilder.R7N8DF4OVS(objArr[i], objArr2[i]);
            }
            return makeBuilder.eyd3OXAZgV();
        }

        public Oooo000 makeBuilder(int i) {
            return new Oooo000(i);
        }

        public final Object readResolve() {
            Object obj = this.keys;
            if (!(obj instanceof ImmutableSet)) {
                return legacyReadResolve();
            }
            ImmutableSet immutableSet = (ImmutableSet) obj;
            Oooo000 makeBuilder = makeBuilder(immutableSet.size());
            oOO00O it2 = immutableSet.iterator();
            oOO00O it3 = ((ImmutableCollection) this.values).iterator();
            while (it2.hasNext()) {
                makeBuilder.R7N8DF4OVS(it2.next(), it3.next());
            }
            return makeBuilder.eyd3OXAZgV();
        }
    }

    public static <K, V> Oooo000 builder() {
        return new Oooo000(4);
    }

    public static <K, V> Oooo000 builderWithExpectedSize(int i) {
        C8275HISPj7KHQ7.OooO(i, "expectedSize");
        return new Oooo000(i);
    }

    public static void checkNoConflict(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw conflictException(str, obj, obj2);
        }
    }

    public static IllegalArgumentException conflictException(String str, Object obj, Object obj2) {
        return new IllegalArgumentException("Multiple entries with same " + str + ": " + obj + " and " + obj2);
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof ImmutableMap) && !(map instanceof SortedMap)) {
            ImmutableMap<K, V> immutableMap = (ImmutableMap) map;
            if (!immutableMap.isPartialView()) {
                return immutableMap;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> Map.Entry<K, V> entryOf(K k, V v) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        return new AbstractMap.SimpleImmutableEntry(k, v);
    }

    public static <K, V> ImmutableMap<K, V> of() {
        return RegularImmutableMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        function.getClass();
        function2.getClass();
        return Collector.of(new OooOo00(5), new OooOo(function, function2, 1), new C5181OooOo0(6), new C5182OooOo0O(9), new Collector.Characteristics[0]);
    }

    public ImmutableSetMultimap<K, V> asMultimap() {
        if (isEmpty()) {
            return ImmutableSetMultimap.of();
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap = this.multimapView;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<K, V> immutableSetMultimap2 = new ImmutableSetMultimap<>(new MapViewOfValuesAsSingletonSets(this, (C5289o00o0O) null), size(), (Comparator) null);
        this.multimapView = immutableSetMultimap2;
        return immutableSetMultimap2;
    }

    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract ImmutableSet<Map.Entry<K, V>> createEntrySet();

    public abstract ImmutableSet<K> createKeySet();

    public abstract ImmutableCollection<V> createValues();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public abstract V get(Object obj);

    public final V getOrDefault(Object obj, V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    public int hashCode() {
        return C4924OoooOoO.OooO0Oo(entrySet());
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public boolean isHashCodeFast() {
        return false;
    }

    public abstract boolean isPartialView();

    public oOO00O keyIterator() {
        return new C5289o00o0O(entrySet().iterator());
    }

    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return C4924OoooOoO.OooOo00(this);
    }

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        return RegularImmutableMap.create(1, new Object[]{k, v});
    }

    public ImmutableSet<Map.Entry<K, V>> entrySet() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<Map.Entry<K, V>> createEntrySet = createEntrySet();
        this.entrySet = createEntrySet;
        return createEntrySet;
    }

    public ImmutableSet<K> keySet() {
        ImmutableSet<K> immutableSet = this.keySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<K> createKeySet = createKeySet();
        this.keySet = createKeySet;
        return createKeySet;
    }

    public ImmutableCollection<V> values() {
        ImmutableCollection<V> immutableCollection = this.values;
        if (immutableCollection != null) {
            return immutableCollection;
        }
        ImmutableCollection<V> createValues = createValues();
        this.values = createValues;
        return createValues;
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        return RegularImmutableMap.create(2, new Object[]{k, v, k2, v2});
    }

    public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        Oooo000 oooo000 = new Oooo000(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        oooo000.SJowARcXwM(iterable);
        return oooo000.HISPj7KHQ7(true);
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        int i = C5189OooOooO.HISPj7KHQ7;
        function.getClass();
        function2.getClass();
        binaryOperator.getClass();
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new OooOo00(8)), new C5182OooOo0O(13));
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        return RegularImmutableMap.create(3, new Object[]{k, v, k2, v2, k3, v3});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        return RegularImmutableMap.create(4, new Object[]{k, v, k2, v2, k3, v3, k4, v4});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        return RegularImmutableMap.create(5, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        return RegularImmutableMap.create(6, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        C8275HISPj7KHQ7.OooO0oo(k7, v7);
        return RegularImmutableMap.create(7, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        C8275HISPj7KHQ7.OooO0oo(k7, v7);
        C8275HISPj7KHQ7.OooO0oo(k8, v8);
        return RegularImmutableMap.create(8, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        C8275HISPj7KHQ7.OooO0oo(k7, v7);
        C8275HISPj7KHQ7.OooO0oo(k8, v8);
        C8275HISPj7KHQ7.OooO0oo(k9, v9);
        return RegularImmutableMap.create(9, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9});
    }

    public static <K, V> ImmutableMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        C8275HISPj7KHQ7.OooO0oo(k7, v7);
        C8275HISPj7KHQ7.OooO0oo(k8, v8);
        C8275HISPj7KHQ7.OooO0oo(k9, v9);
        C8275HISPj7KHQ7.OooO0oo(k10, v10);
        return RegularImmutableMap.create(10, new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10});
    }
}
