package com.google.common.collect;

import com.google.common.collect.ImmutableMap;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import oOOO0O0O.o0Ooo.C5178OooOOo;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5182OooOo0O;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.OooOo;
import oOOO0O0O.o0Ooo.OooOo00;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements C5178OooOOo {
    private static final long serialVersionUID = 912559;

    public static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        public SerializedForm(ImmutableBiMap<K, V> immutableBiMap) {
            super(immutableBiMap);
        }

        /* JADX WARNING: type inference failed for: r0v0, types: [com.google.common.collect.Oooo000, com.google.common.collect.OooOooo] */
        public C4906OooOooo makeBuilder(int i) {
            return new Oooo000(i);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.common.collect.Oooo000, com.google.common.collect.OooOooo] */
    public static <K, V> C4906OooOooo builder() {
        return new Oooo000(4);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.google.common.collect.Oooo000, com.google.common.collect.OooOooo] */
    public static <K, V> C4906OooOooo builderWithExpectedSize(int i) {
        C8275HISPj7KHQ7.OooO(i, "expectedSize");
        return new Oooo000(i);
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if (map instanceof ImmutableBiMap) {
            ImmutableBiMap<K, V> immutableBiMap = (ImmutableBiMap) map;
            if (!immutableBiMap.isPartialView()) {
                return immutableBiMap;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> ImmutableBiMap<K, V> of() {
        return RegularImmutableBiMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf(Arrays.asList(entryArr));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> toImmutableBiMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        function.getClass();
        function2.getClass();
        return Collector.of(new OooOo00(9), new OooOo(function, function2, 6), new C5181OooOo0(0), new C5182OooOo0O(0), new Collector.Characteristics[0]);
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final V forcePut(K k, V v) {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableBiMap<V, K> inverse();

    public Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        return new RegularImmutableBiMap(new Object[]{k, v}, 1);
    }

    @Deprecated
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        throw new UnsupportedOperationException();
    }

    public final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2}, 2);
    }

    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.common.collect.Oooo000, com.google.common.collect.OooOooo] */
    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        ? oooo000 = new Oooo000(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        oooo000.OooO0Oo(iterable);
        return oooo000.eyd3OXAZgV();
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3}, 3);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3, k4, v4}, 4);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5}, 5);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6}, 6);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        C8275HISPj7KHQ7.OooO0oo(k7, v7);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7}, 7);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        C8275HISPj7KHQ7.OooO0oo(k7, v7);
        C8275HISPj7KHQ7.OooO0oo(k8, v8);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8}, 8);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        C8275HISPj7KHQ7.OooO0oo(k, v);
        C8275HISPj7KHQ7.OooO0oo(k2, v2);
        C8275HISPj7KHQ7.OooO0oo(k3, v3);
        C8275HISPj7KHQ7.OooO0oo(k4, v4);
        C8275HISPj7KHQ7.OooO0oo(k5, v5);
        C8275HISPj7KHQ7.OooO0oo(k6, v6);
        C8275HISPj7KHQ7.OooO0oo(k7, v7);
        C8275HISPj7KHQ7.OooO0oo(k8, v8);
        C8275HISPj7KHQ7.OooO0oo(k9, v9);
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9}, 9);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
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
        return new RegularImmutableBiMap(new Object[]{k, v, k2, v2, k3, v3, k4, v4, k5, v5, k6, v6, k7, v7, k8, v8, k9, v9, k10, v10}, 10);
    }
}
