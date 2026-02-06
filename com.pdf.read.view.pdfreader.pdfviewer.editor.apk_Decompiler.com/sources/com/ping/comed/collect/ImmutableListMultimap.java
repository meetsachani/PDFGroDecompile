package com.ping.comed.collect;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOo00Oo0.C9807OooooO0;
import oOOO0O0O.oOo00Oo0.C9809OooooOo;
import oOOO0O0O.oOo00Oo0.C9832o0000oOO;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.o000000O;

public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements o000000O {
    private static final long serialVersionUID = 0;
    private transient ImmutableListMultimap<V, K> inverse;

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i) {
        super(immutableMap, i);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOo00Oo0.OooooO0, com.ping.comed.collect.Oooo000] */
    public static <K, V> C9807OooooO0 builder() {
        return new Oooo000();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(C9832o0000oOO o0000ooo) {
        if (o0000ooo.isEmpty()) {
            return of();
        }
        if (o0000ooo instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) o0000ooo;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        C6979OooOoo0 builder = ImmutableMap.builder();
        int i = 0;
        for (Map.Entry entry : o0000ooo.asMap().entrySet()) {
            ImmutableList copyOf = ImmutableList.copyOf((Collection) entry.getValue());
            if (!copyOf.isEmpty()) {
                builder.Wja3o2vx62(entry.getKey(), copyOf);
                i += copyOf.size();
            }
        }
        return new ImmutableListMultimap<>(builder.HISPj7KHQ7(), i);
    }

    private ImmutableListMultimap<V, K> invert() {
        C9807OooooO0 builder = builder();
        Iterator it2 = entries().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            builder.Wja3o2vx62(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> HISPj7KHQ7 = builder.HISPj7KHQ7();
        HISPj7KHQ7.inverse = this;
        return HISPj7KHQ7;
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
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
                    builder.Wja3o2vx62(readObject, ImmutableList.copyOf((E[]) objArr));
                    i2 += readInt2;
                    i++;
                } else {
                    throw new InvalidObjectException(C2371HISPj7KHQ7.OooO(readInt2, "Invalid value count ").toString());
                }
            }
            try {
                C9809OooooOo.Wja3o2vx62.Wja3o2vx62(this, builder.HISPj7KHQ7());
                C9809OooooOo.eyd3OXAZgV.HISPj7KHQ7(i2, this);
            } catch (IllegalArgumentException e) {
                throw ((InvalidObjectException) new InvalidObjectException(e.getMessage()).initCause(e));
            }
        } else {
            throw new InvalidObjectException(C2371HISPj7KHQ7.OooO(readInt, "Invalid key count ").toString());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        C9850o000Ooo.OooOOo(this, objectOutputStream);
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

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v) {
        C9807OooooO0 builder = builder();
        builder.Wja3o2vx62(k, v);
        return builder.HISPj7KHQ7();
    }

    public ImmutableList<V> get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    @Deprecated
    public ImmutableList<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public ImmutableList<V> replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2) {
        C9807OooooO0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        return builder.HISPj7KHQ7();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        C9807OooooO0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        builder.Wja3o2vx62(k3, v3);
        return builder.HISPj7KHQ7();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        C9807OooooO0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        builder.Wja3o2vx62(k3, v3);
        builder.Wja3o2vx62(k4, v4);
        return builder.HISPj7KHQ7();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        C9807OooooO0 builder = builder();
        builder.Wja3o2vx62(k, v);
        builder.Wja3o2vx62(k2, v2);
        builder.Wja3o2vx62(k3, v3);
        builder.Wja3o2vx62(k4, v4);
        builder.Wja3o2vx62(k5, v5);
        return builder.HISPj7KHQ7();
    }
}
