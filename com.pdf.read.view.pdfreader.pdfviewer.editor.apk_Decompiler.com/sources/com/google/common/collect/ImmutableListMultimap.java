package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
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
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo.C5181OooOo0;
import oOOO0O0O.o0Ooo.C5182OooOo0O;
import oOOO0O0O.o0Ooo.C5185OooOoO0;
import oOOO0O0O.o0Ooo.C5186OooOoOO;
import oOOO0O0O.o0Ooo.C5189OooOooO;
import oOOO0O0O.o0Ooo.OooOo;
import oOOO0O0O.o0Ooo.OooOo00;
import oOOO0O0O.o0Ooo.o0000O0;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0Ooo.o00Ooo;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0Ooo.oo000o;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements o0000O0 {
    private static final long serialVersionUID = 0;
    @RetainedWith
    private transient ImmutableListMultimap<V, K> inverse;

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i) {
        super(immutableMap, i);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.common.collect.Oooo0o0, oOOO0O0O.o0Ooo.o00Ooo] */
    public static <K, V> o00Ooo builder() {
        return new C4913Oooo0o0();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(o000OO0O o000oo0o) {
        if (o000oo0o.isEmpty()) {
            return of();
        }
        if (o000oo0o instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) o000oo0o;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(o000oo0o.asMap().entrySet(), (Comparator) null);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        function.getClass();
        function2.getClass();
        C5185OooOoO0 oooOoO0 = new C5185OooOoO0(function, 0);
        C5185OooOoO0 oooOoO02 = new C5185OooOoO0(function2, 1);
        C8275HISPj7KHQ7.OooO(8, "expectedKeys");
        return Collectors.collectingAndThen(Collector.of(new C5186OooOoOO(new C4942o00oO0o(1).HISPj7KHQ7(), 4), new OooOo(oooOoO0, oooOoO02, 4), new C5181OooOo0(10), new Collector.Characteristics[0]), new C5182OooOo0O(4));
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        Oooo000 oooo000 = new Oooo000(collection.size());
        int i = 0;
        for (Map.Entry entry : collection) {
            Object key = entry.getKey();
            Collection collection2 = (Collection) entry.getValue();
            ImmutableList<E> copyOf = comparator == null ? ImmutableList.copyOf(collection2) : ImmutableList.sortedCopyOf(comparator, collection2);
            if (!copyOf.isEmpty()) {
                oooo000.R7N8DF4OVS(key, copyOf);
                i = copyOf.size() + i;
            }
        }
        return new ImmutableListMultimap<>(oooo000.HISPj7KHQ7(true), i);
    }

    private ImmutableListMultimap<V, K> invert() {
        o00Ooo builder = builder();
        oOO00O it2 = entries().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            builder.cWbN6pumKk(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> R7N8DF4OVS = builder.R7N8DF4OVS();
        R7N8DF4OVS.inverse = this;
        return R7N8DF4OVS;
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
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
                    o00O0O builder2 = ImmutableList.builder();
                    for (int i3 = 0; i3 < readInt2; i3++) {
                        Object readObject2 = objectInputStream.readObject();
                        Objects.requireNonNull(readObject2);
                        builder2.Ooooo0o(readObject2);
                    }
                    builder.R7N8DF4OVS(readObject, builder2.OoooooO());
                    i2 += readInt2;
                    i++;
                } else {
                    throw new InvalidObjectException(C2371HISPj7KHQ7.cWbN6pumKk(readInt2, "Invalid value count "));
                }
            }
            try {
                oo000o.HISPj7KHQ7.Wja3o2vx62(this, builder.eyd3OXAZgV());
                oo000o.Wja3o2vx62.HISPj7KHQ7(i2, this);
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        } else {
            throw new InvalidObjectException(C2371HISPj7KHQ7.cWbN6pumKk(readInt, "Invalid key count "));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        int i = C5189OooOooO.HISPj7KHQ7;
        C5505OooOOO0.OoooO0O(function, "keyFunction");
        C5505OooOOO0.OoooO0O(function2, "valueFunction");
        return Collector.of(new OooOo00(6), new OooOo(function, function2, 2), new C5181OooOo0(8), new C5182OooOo0O(11), new Collector.Characteristics[0]);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        DxDJysLV5r.Oooo000(this, objectOutputStream);
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v) {
        o00Ooo builder = builder();
        builder.cWbN6pumKk(k, v);
        return builder.R7N8DF4OVS();
    }

    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.inverse;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        ImmutableListMultimap<V, K> invert = invert();
        this.inverse = invert;
        return invert;
    }

    public ImmutableList<V> get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    @Deprecated
    public final ImmutableList<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public final ImmutableList<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2) {
        o00Ooo builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        return builder.R7N8DF4OVS();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.common.collect.Oooo0o0, oOOO0O0O.o0Ooo.o00Ooo] */
    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        ? oooo0o0 = new C4913Oooo0o0();
        for (Map.Entry DxDJysLV5r : iterable) {
            oooo0o0.DxDJysLV5r(DxDJysLV5r);
        }
        return oooo0o0.R7N8DF4OVS();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        o00Ooo builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        builder.cWbN6pumKk(k3, v3);
        return builder.R7N8DF4OVS();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        o00Ooo builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        builder.cWbN6pumKk(k3, v3);
        builder.cWbN6pumKk(k4, v4);
        return builder.R7N8DF4OVS();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        o00Ooo builder = builder();
        builder.cWbN6pumKk(k, v);
        builder.cWbN6pumKk(k2, v2);
        builder.cWbN6pumKk(k3, v3);
        builder.cWbN6pumKk(k4, v4);
        builder.cWbN6pumKk(k5, v5);
        return builder.R7N8DF4OVS();
    }
}
