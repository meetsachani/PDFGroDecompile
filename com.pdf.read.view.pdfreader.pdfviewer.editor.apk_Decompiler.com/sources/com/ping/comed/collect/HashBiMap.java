package com.ping.comed.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9800OoooOOO;
import oOOO0O0O.oOo00Oo0.C9801OoooOOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.OooO;
import oOOO0O0O.oOo00Oo0.OooOOO;

public final class HashBiMap<K, V> extends AbstractMap<K, V> implements OooOOO, Serializable {
    private static final double LOAD_FACTOR = 1.0d;
    private static final long serialVersionUID = 0;
    /* access modifiers changed from: private */
    public transient BiEntry<K, V>[] hashTableKToV;
    private transient BiEntry<K, V>[] hashTableVToK;
    private transient OooOOO inverse;
    private transient int mask;
    /* access modifiers changed from: private */
    public transient int modCount;
    /* access modifiers changed from: private */
    public transient int size;

    public static final class BiEntry<K, V> extends ImmutableEntry<K, V> {
        final int keyHash;
        BiEntry<K, V> nextInKToVBucket;
        BiEntry<K, V> nextInVToKBucket;
        final int valueHash;

        public BiEntry(K k, int i, V v, int i2) {
            super(k, v);
            this.keyHash = i;
            this.valueHash = i2;
        }
    }

    public final class Inverse extends AbstractMap<V, K> implements OooOOO, Serializable {
        private Inverse() {
        }

        public void clear() {
            forward().clear();
        }

        public boolean containsKey(Object obj) {
            return forward().containsValue(obj);
        }

        public Set<Map.Entry<V, K>> entrySet() {
            return new C6974OooOo0o(this);
        }

        public K forcePut(V v, K k) {
            return HashBiMap.this.putInverse(v, k, true);
        }

        public OooOOO forward() {
            return HashBiMap.this;
        }

        public K get(Object obj) {
            BiEntry access$600 = HashBiMap.this.seekByValue(obj, HashBiMap.hash(obj));
            if (access$600 == null) {
                return null;
            }
            return access$600.key;
        }

        public OooOOO inverse() {
            return forward();
        }

        public Set<V> keySet() {
            return new OooO0O0((AbstractMap) this, 1);
        }

        public K put(V v, K k) {
            return HashBiMap.this.putInverse(v, k, false);
        }

        public K remove(Object obj) {
            BiEntry access$600 = HashBiMap.this.seekByValue(obj, HashBiMap.hash(obj));
            if (access$600 == null) {
                return null;
            }
            HashBiMap.this.delete(access$600);
            return access$600.key;
        }

        public int size() {
            return HashBiMap.this.size;
        }

        public Object writeReplace() {
            return new InverseSerializedForm(HashBiMap.this);
        }

        public Set<K> values() {
            return forward().keySet();
        }
    }

    public static final class InverseSerializedForm<K, V> implements Serializable {
        private final HashBiMap<K, V> bimap;

        public InverseSerializedForm(HashBiMap<K, V> hashBiMap) {
            this.bimap = hashBiMap;
        }

        public Object readResolve() {
            return this.bimap.inverse();
        }
    }

    private HashBiMap(int i) {
        init(i);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private BiEntry<K, V>[] createTable(int i) {
        return new BiEntry[i];
    }

    /* access modifiers changed from: private */
    public void delete(BiEntry<K, V> biEntry) {
        int i = biEntry.keyHash & this.mask;
        BiEntry<K, V> biEntry2 = null;
        BiEntry<K, V> biEntry3 = null;
        for (BiEntry<K, V> biEntry4 = this.hashTableKToV[i]; biEntry4 != biEntry; biEntry4 = biEntry4.nextInKToVBucket) {
            biEntry3 = biEntry4;
        }
        if (biEntry3 == null) {
            this.hashTableKToV[i] = biEntry.nextInKToVBucket;
        } else {
            biEntry3.nextInKToVBucket = biEntry.nextInKToVBucket;
        }
        int i2 = biEntry.valueHash & this.mask;
        for (BiEntry<K, V> biEntry5 = this.hashTableVToK[i2]; biEntry5 != biEntry; biEntry5 = biEntry5.nextInVToKBucket) {
            biEntry2 = biEntry5;
        }
        if (biEntry2 == null) {
            this.hashTableVToK[i2] = biEntry.nextInVToKBucket;
        } else {
            biEntry2.nextInVToKBucket = biEntry.nextInVToKBucket;
        }
        this.size--;
        this.modCount++;
    }

    /* access modifiers changed from: private */
    public static int hash(Object obj) {
        return C9801OoooOOo.eyd3OXAZgV(obj == null ? 0 : obj.hashCode());
    }

    private void init(int i) {
        C9850o000Ooo.OyIbF7L6XB(i, "expectedSize");
        int HISPj7KHQ7 = C9801OoooOOo.HISPj7KHQ7(i, 1.0d);
        this.hashTableKToV = createTable(HISPj7KHQ7);
        this.hashTableVToK = createTable(HISPj7KHQ7);
        this.mask = HISPj7KHQ7 - 1;
        this.modCount = 0;
        this.size = 0;
    }

    /* access modifiers changed from: private */
    public void insert(BiEntry<K, V> biEntry) {
        int i = biEntry.keyHash;
        int i2 = this.mask;
        int i3 = i & i2;
        BiEntry<K, V>[] biEntryArr = this.hashTableKToV;
        biEntry.nextInKToVBucket = biEntryArr[i3];
        biEntryArr[i3] = biEntry;
        int i4 = biEntry.valueHash & i2;
        BiEntry<K, V>[] biEntryArr2 = this.hashTableVToK;
        biEntry.nextInVToKBucket = biEntryArr2[i4];
        biEntryArr2[i4] = biEntry;
        this.size++;
        this.modCount++;
    }

    /* access modifiers changed from: private */
    public K putInverse(V v, K k, boolean z) {
        int hash = hash(v);
        int hash2 = hash(k);
        BiEntry seekByValue = seekByValue(v, hash);
        if (seekByValue != null && hash2 == seekByValue.keyHash && C9591OooOO0o.OooO0oo(k, seekByValue.key)) {
            return k;
        }
        BiEntry seekByKey = seekByKey(k, hash2);
        if (seekByKey != null) {
            if (z) {
                delete(seekByKey);
            } else {
                throw new IllegalArgumentException("value already present: " + k);
            }
        }
        if (seekByValue != null) {
            delete(seekByValue);
        }
        insert(new BiEntry(k, hash2, v, hash));
        rehashIfNecessary();
        if (seekByValue == null) {
            return null;
        }
        return seekByValue.key;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        init(readInt);
        C9850o000Ooo.OooOO0O(this, objectInputStream, readInt);
    }

    private void rehashIfNecessary() {
        BiEntry<K, V>[] biEntryArr = this.hashTableKToV;
        if (C9801OoooOOo.Wja3o2vx62(this.size, biEntryArr.length)) {
            int length = biEntryArr.length * 2;
            this.hashTableKToV = createTable(length);
            this.hashTableVToK = createTable(length);
            this.mask = length - 1;
            this.size = 0;
            for (BiEntry<K, V> biEntry : biEntryArr) {
                while (biEntry != null) {
                    BiEntry<K, V> biEntry2 = biEntry.nextInKToVBucket;
                    insert(biEntry);
                    biEntry = biEntry2;
                }
            }
            this.modCount++;
        }
    }

    /* access modifiers changed from: private */
    public BiEntry<K, V> seekByKey(Object obj, int i) {
        for (BiEntry<K, V> biEntry = this.hashTableKToV[this.mask & i]; biEntry != null; biEntry = biEntry.nextInKToVBucket) {
            if (i == biEntry.keyHash && C9591OooOO0o.OooO0oo(obj, biEntry.key)) {
                return biEntry;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public BiEntry<K, V> seekByValue(Object obj, int i) {
        for (BiEntry<K, V> biEntry = this.hashTableVToK[this.mask & i]; biEntry != null; biEntry = biEntry.nextInVToKBucket) {
            if (i == biEntry.valueHash && C9591OooOO0o.OooO0oo(obj, biEntry.value)) {
                return biEntry;
            }
        }
        return null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        C9850o000Ooo.OooOOo0(this, objectOutputStream);
    }

    public void clear() {
        this.size = 0;
        Arrays.fill(this.hashTableKToV, (Object) null);
        Arrays.fill(this.hashTableVToK, (Object) null);
        this.modCount++;
    }

    public boolean containsKey(Object obj) {
        return seekByKey(obj, hash(obj)) != null;
    }

    public boolean containsValue(Object obj) {
        return seekByValue(obj, hash(obj)) != null;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        return new OooO(this, 1);
    }

    public V forcePut(K k, V v) {
        return put(k, v, true);
    }

    public V get(Object obj) {
        BiEntry seekByKey = seekByKey(obj, hash(obj));
        if (seekByKey == null) {
            return null;
        }
        return seekByKey.value;
    }

    public OooOOO inverse() {
        OooOOO oooOOO = this.inverse;
        if (oooOOO != null) {
            return oooOOO;
        }
        Inverse inverse2 = new Inverse();
        this.inverse = inverse2;
        return inverse2;
    }

    public Set<K> keySet() {
        return new C9800OoooOOO(this);
    }

    public V put(K k, V v) {
        return put(k, v, false);
    }

    public V remove(Object obj) {
        BiEntry seekByKey = seekByKey(obj, hash(obj));
        if (seekByKey == null) {
            return null;
        }
        delete(seekByKey);
        return seekByKey.value;
    }

    public int size() {
        return this.size;
    }

    public static <K, V> HashBiMap<K, V> create(int i) {
        return new HashBiMap<>(i);
    }

    private V put(K k, V v, boolean z) {
        int hash = hash(k);
        int hash2 = hash(v);
        BiEntry seekByKey = seekByKey(k, hash);
        if (seekByKey != null && hash2 == seekByKey.valueHash && C9591OooOO0o.OooO0oo(v, seekByKey.value)) {
            return v;
        }
        BiEntry seekByValue = seekByValue(v, hash2);
        if (seekByValue != null) {
            if (z) {
                delete(seekByValue);
            } else {
                throw new IllegalArgumentException("value already present: " + v);
            }
        }
        if (seekByKey != null) {
            delete(seekByKey);
        }
        insert(new BiEntry(k, hash, v, hash2));
        rehashIfNecessary();
        if (seekByKey == null) {
            return null;
        }
        return seekByKey.value;
    }

    public Set<V> values() {
        return inverse().keySet();
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> create = create(map.size());
        create.putAll(map);
        return create;
    }
}
