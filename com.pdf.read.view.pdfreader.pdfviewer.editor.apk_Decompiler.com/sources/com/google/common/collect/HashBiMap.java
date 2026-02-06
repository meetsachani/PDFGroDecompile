package com.google.common.collect;

import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5178OooOOo;
import oOOO0O0O.o0Ooo.C5216Oooooo0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class HashBiMap<K, V> extends AbstractMap<K, V> implements C5178OooOOo, Serializable {
    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient Set<Map.Entry<K, V>> entrySet;
    /* access modifiers changed from: private */
    public transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;
    /* access modifiers changed from: private */
    @RetainedWith
    public transient C5178OooOOo inverse;
    private transient Set<K> keySet;
    transient K[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    /* access modifiers changed from: private */
    public transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set<V> valueSet;
    transient V[] values;

    public static class Inverse<K, V> extends AbstractMap<V, K> implements C5178OooOOo, Serializable {
        private final HashBiMap<K, V> forward;
        private transient Set<Map.Entry<V, K>> inverseEntrySet;

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.forward = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            C5178OooOOo unused = this.forward.inverse = this;
        }

        public void clear() {
            this.forward.clear();
        }

        public boolean containsKey(Object obj) {
            return this.forward.containsValue(obj);
        }

        public boolean containsValue(Object obj) {
            return this.forward.containsKey(obj);
        }

        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.inverseEntrySet;
            if (set != null) {
                return set;
            }
            C4905OooOooO oooOooO = new C4905OooOooO(this.forward);
            this.inverseEntrySet = oooOooO;
            return oooOooO;
        }

        public K forcePut(V v, K k) {
            return this.forward.putInverse(v, k, true);
        }

        public K get(Object obj) {
            return this.forward.getInverse(obj);
        }

        public C5178OooOOo inverse() {
            return this.forward;
        }

        public Set<V> keySet() {
            return this.forward.values();
        }

        public K put(V v, K k) {
            return this.forward.putInverse(v, k, false);
        }

        public K remove(Object obj) {
            return this.forward.removeInverse(obj);
        }

        public int size() {
            return this.forward.size;
        }

        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    private HashBiMap(int i) {
        init(i);
    }

    private int bucket(int i) {
        return i & (this.hashTableKToV.length - 1);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private static int[] createFilledWithAbsent(int i) {
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void deleteFromTableKToV(int i, int i2) {
        C5505OooOOO0.Oooo0o(i != -1);
        int bucket = bucket(i2);
        int[] iArr = this.hashTableKToV;
        int i3 = iArr[bucket];
        if (i3 == i) {
            int[] iArr2 = this.nextInBucketKToV;
            iArr[bucket] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.nextInBucketKToV[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            int i6 = i5;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.keys[i]);
            } else if (i3 == i) {
                int[] iArr3 = this.nextInBucketKToV;
                iArr3[i6] = iArr3[i];
                iArr3[i] = -1;
                return;
            } else {
                i4 = this.nextInBucketKToV[i3];
            }
        }
    }

    private void deleteFromTableVToK(int i, int i2) {
        C5505OooOOO0.Oooo0o(i != -1);
        int bucket = bucket(i2);
        int[] iArr = this.hashTableVToK;
        int i3 = iArr[bucket];
        if (i3 == i) {
            int[] iArr2 = this.nextInBucketVToK;
            iArr[bucket] = iArr2[i];
            iArr2[i] = -1;
            return;
        }
        int i4 = this.nextInBucketVToK[i3];
        while (true) {
            int i5 = i3;
            i3 = i4;
            int i6 = i5;
            if (i3 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.values[i]);
            } else if (i3 == i) {
                int[] iArr3 = this.nextInBucketVToK;
                iArr3[i6] = iArr3[i];
                iArr3[i] = -1;
                return;
            } else {
                i4 = this.nextInBucketVToK[i3];
            }
        }
    }

    private void ensureCapacity(int i) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i) {
            int OooOOo = Wja3o2vx62.OooOOo(iArr.length, i);
            this.keys = Arrays.copyOf(this.keys, OooOOo);
            this.values = Arrays.copyOf(this.values, OooOOo);
            this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, OooOOo);
            this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, OooOOo);
            this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, OooOOo);
            this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, OooOOo);
        }
        if (this.hashTableKToV.length < i) {
            int HISPj7KHQ7 = C5216Oooooo0.HISPj7KHQ7(i, 1.0d);
            this.hashTableKToV = createFilledWithAbsent(HISPj7KHQ7);
            this.hashTableVToK = createFilledWithAbsent(HISPj7KHQ7);
            for (int i2 = 0; i2 < this.size; i2++) {
                int bucket = bucket(C5216Oooooo0.eyd3OXAZgV(this.keys[i2]));
                int[] iArr2 = this.nextInBucketKToV;
                int[] iArr3 = this.hashTableKToV;
                iArr2[i2] = iArr3[bucket];
                iArr3[bucket] = i2;
                int bucket2 = bucket(C5216Oooooo0.eyd3OXAZgV(this.values[i2]));
                int[] iArr4 = this.nextInBucketVToK;
                int[] iArr5 = this.hashTableVToK;
                iArr4[i2] = iArr5[bucket2];
                iArr5[bucket2] = i2;
            }
        }
    }

    private static int[] expandAndFillWithAbsent(int[] iArr, int i) {
        int length = iArr.length;
        int[] copyOf = Arrays.copyOf(iArr, i);
        Arrays.fill(copyOf, length, i, -1);
        return copyOf;
    }

    private void insertIntoTableKToV(int i, int i2) {
        C5505OooOOO0.Oooo0o(i != -1);
        int bucket = bucket(i2);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[i] = iArr2[bucket];
        iArr2[bucket] = i;
    }

    private void insertIntoTableVToK(int i, int i2) {
        C5505OooOOO0.Oooo0o(i != -1);
        int bucket = bucket(i2);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[i] = iArr2[bucket];
        iArr2[bucket] = i;
    }

    private void moveEntryToIndex(int i, int i2) {
        int i3;
        int i4;
        if (i != i2) {
            int i5 = this.prevInInsertionOrder[i];
            int i6 = this.nextInInsertionOrder[i];
            setSucceeds(i5, i2);
            setSucceeds(i2, i6);
            K[] kArr = this.keys;
            K k = kArr[i];
            V[] vArr = this.values;
            V v = vArr[i];
            kArr[i2] = k;
            vArr[i2] = v;
            int bucket = bucket(C5216Oooooo0.eyd3OXAZgV(k));
            int[] iArr = this.hashTableKToV;
            int i7 = iArr[bucket];
            if (i7 == i) {
                iArr[bucket] = i2;
            } else {
                int i8 = this.nextInBucketKToV[i7];
                while (true) {
                    int i9 = i7;
                    i7 = i8;
                    i4 = i9;
                    if (i7 == i) {
                        break;
                    }
                    i8 = this.nextInBucketKToV[i7];
                }
                this.nextInBucketKToV[i4] = i2;
            }
            int[] iArr2 = this.nextInBucketKToV;
            iArr2[i2] = iArr2[i];
            iArr2[i] = -1;
            int bucket2 = bucket(C5216Oooooo0.eyd3OXAZgV(v));
            int[] iArr3 = this.hashTableVToK;
            int i10 = iArr3[bucket2];
            if (i10 == i) {
                iArr3[bucket2] = i2;
            } else {
                int i11 = this.nextInBucketVToK[i10];
                while (true) {
                    int i12 = i10;
                    i10 = i11;
                    i3 = i12;
                    if (i10 == i) {
                        break;
                    }
                    i11 = this.nextInBucketVToK[i10];
                }
                this.nextInBucketVToK[i3] = i2;
            }
            int[] iArr4 = this.nextInBucketVToK;
            iArr4[i2] = iArr4[i];
            iArr4[i] = -1;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        init(16);
        DxDJysLV5r.OooOo0(this, objectInputStream, readInt);
    }

    /* access modifiers changed from: private */
    public void replaceKeyInEntry(int i, K k, boolean z) {
        int i2;
        C5505OooOOO0.Oooo0o(i != -1);
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(k);
        int findEntryByKey = findEntryByKey(k, eyd3OXAZgV);
        int i3 = this.lastInInsertionOrder;
        if (findEntryByKey == -1) {
            i2 = -2;
        } else if (z) {
            i3 = this.prevInInsertionOrder[findEntryByKey];
            i2 = this.nextInInsertionOrder[findEntryByKey];
            removeEntryKeyHashKnown(findEntryByKey, eyd3OXAZgV);
            if (i == this.size) {
                i = findEntryByKey;
            }
        } else {
            throw new IllegalArgumentException(C0810OooO0o.OooO0O0(k, "Key already present in map: "));
        }
        if (i3 == i) {
            i3 = this.prevInInsertionOrder[i];
        } else if (i3 == this.size) {
            i3 = findEntryByKey;
        }
        if (i2 == i) {
            findEntryByKey = this.nextInInsertionOrder[i];
        } else if (i2 != this.size) {
            findEntryByKey = i2;
        }
        setSucceeds(this.prevInInsertionOrder[i], this.nextInInsertionOrder[i]);
        deleteFromTableKToV(i, C5216Oooooo0.eyd3OXAZgV(this.keys[i]));
        this.keys[i] = k;
        insertIntoTableKToV(i, C5216Oooooo0.eyd3OXAZgV(k));
        setSucceeds(i3, i);
        setSucceeds(i, findEntryByKey);
    }

    /* access modifiers changed from: private */
    public void replaceValueInEntry(int i, V v, boolean z) {
        C5505OooOOO0.Oooo0o(i != -1);
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(v);
        int findEntryByValue = findEntryByValue(v, eyd3OXAZgV);
        if (findEntryByValue != -1) {
            if (z) {
                removeEntryValueHashKnown(findEntryByValue, eyd3OXAZgV);
                if (i == this.size) {
                    i = findEntryByValue;
                }
            } else {
                throw new IllegalArgumentException(C0810OooO0o.OooO0O0(v, "Value already present in map: "));
            }
        }
        deleteFromTableVToK(i, C5216Oooooo0.eyd3OXAZgV(this.values[i]));
        this.values[i] = v;
        insertIntoTableVToK(i, eyd3OXAZgV);
    }

    private void setSucceeds(int i, int i2) {
        if (i == -2) {
            this.firstInInsertionOrder = i2;
        } else {
            this.nextInInsertionOrder[i] = i2;
        }
        if (i2 == -2) {
            this.lastInInsertionOrder = i;
        } else {
            this.prevInInsertionOrder[i2] = i;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        DxDJysLV5r.OooOooo(this, objectOutputStream);
    }

    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    public boolean containsKey(Object obj) {
        return findEntryByKey(obj) != -1;
    }

    public boolean containsValue(Object obj) {
        return findEntryByValue(obj) != -1;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C4902OooOoOO oooOoOO = new C4902OooOoOO(this, 0);
        this.entrySet = oooOoOO;
        return oooOoOO;
    }

    public int findEntry(Object obj, int i, int[] iArr, int[] iArr2, Object[] objArr) {
        int i2 = iArr[bucket(i)];
        while (i2 != -1) {
            if (C4651Wja3o2vx62.OooOo00(objArr[i2], obj)) {
                return i2;
            }
            i2 = iArr2[i2];
        }
        return -1;
    }

    public int findEntryByKey(Object obj) {
        return findEntryByKey(obj, C5216Oooooo0.eyd3OXAZgV(obj));
    }

    public int findEntryByValue(Object obj) {
        return findEntryByValue(obj, C5216Oooooo0.eyd3OXAZgV(obj));
    }

    public V forcePut(K k, V v) {
        return put(k, v, true);
    }

    public V get(Object obj) {
        int findEntryByKey = findEntryByKey(obj);
        if (findEntryByKey == -1) {
            return null;
        }
        return this.values[findEntryByKey];
    }

    public K getInverse(Object obj) {
        int findEntryByValue = findEntryByValue(obj);
        if (findEntryByValue == -1) {
            return null;
        }
        return this.keys[findEntryByValue];
    }

    public void init(int i) {
        C8275HISPj7KHQ7.OooO(i, "expectedSize");
        int HISPj7KHQ7 = C5216Oooooo0.HISPj7KHQ7(i, 1.0d);
        this.size = 0;
        this.keys = new Object[i];
        this.values = new Object[i];
        this.hashTableKToV = createFilledWithAbsent(HISPj7KHQ7);
        this.hashTableVToK = createFilledWithAbsent(HISPj7KHQ7);
        this.nextInBucketKToV = createFilledWithAbsent(i);
        this.nextInBucketVToK = createFilledWithAbsent(i);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(i);
        this.nextInInsertionOrder = createFilledWithAbsent(i);
    }

    public C5178OooOOo inverse() {
        C5178OooOOo oooOOo = this.inverse;
        if (oooOOo != null) {
            return oooOOo;
        }
        Inverse inverse2 = new Inverse(this);
        this.inverse = inverse2;
        return inverse2;
    }

    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C4902OooOoOO oooOoOO = new C4902OooOoOO(this, 1);
        this.keySet = oooOoOO;
        return oooOoOO;
    }

    public V put(K k, V v) {
        return put(k, v, false);
    }

    public K putInverse(V v, K k, boolean z) {
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(v);
        int findEntryByValue = findEntryByValue(v, eyd3OXAZgV);
        if (findEntryByValue != -1) {
            K k2 = this.keys[findEntryByValue];
            if (C4651Wja3o2vx62.OooOo00(k2, k)) {
                return k;
            }
            replaceKeyInEntry(findEntryByValue, k, z);
            return k2;
        }
        int i = this.lastInInsertionOrder;
        int eyd3OXAZgV2 = C5216Oooooo0.eyd3OXAZgV(k);
        int findEntryByKey = findEntryByKey(k, eyd3OXAZgV2);
        if (!z) {
            C5505OooOOO0.Oooo0o0(k, "Key already present: %s", findEntryByKey == -1);
        } else if (findEntryByKey != -1) {
            i = this.prevInInsertionOrder[findEntryByKey];
            removeEntryKeyHashKnown(findEntryByKey, eyd3OXAZgV2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i2 = this.size;
        kArr[i2] = k;
        this.values[i2] = v;
        insertIntoTableKToV(i2, eyd3OXAZgV2);
        insertIntoTableVToK(this.size, eyd3OXAZgV);
        int i3 = i == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[i];
        setSucceeds(i, this.size);
        setSucceeds(this.size, i3);
        this.size++;
        this.modCount++;
        return null;
    }

    public V remove(Object obj) {
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj);
        int findEntryByKey = findEntryByKey(obj, eyd3OXAZgV);
        if (findEntryByKey == -1) {
            return null;
        }
        V v = this.values[findEntryByKey];
        removeEntryKeyHashKnown(findEntryByKey, eyd3OXAZgV);
        return v;
    }

    public void removeEntry(int i) {
        removeEntryKeyHashKnown(i, C5216Oooooo0.eyd3OXAZgV(this.keys[i]));
    }

    public void removeEntryKeyHashKnown(int i, int i2) {
        removeEntry(i, i2, C5216Oooooo0.eyd3OXAZgV(this.values[i]));
    }

    public void removeEntryValueHashKnown(int i, int i2) {
        removeEntry(i, C5216Oooooo0.eyd3OXAZgV(this.keys[i]), i2);
    }

    public K removeInverse(Object obj) {
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj);
        int findEntryByValue = findEntryByValue(obj, eyd3OXAZgV);
        if (findEntryByValue == -1) {
            return null;
        }
        K k = this.keys[findEntryByValue];
        removeEntryValueHashKnown(findEntryByValue, eyd3OXAZgV);
        return k;
    }

    public int size() {
        return this.size;
    }

    public static <K, V> HashBiMap<K, V> create(int i) {
        return new HashBiMap<>(i);
    }

    private void removeEntry(int i, int i2, int i3) {
        C5505OooOOO0.Oooo0o(i != -1);
        deleteFromTableKToV(i, i2);
        deleteFromTableVToK(i, i3);
        setSucceeds(this.prevInInsertionOrder[i], this.nextInInsertionOrder[i]);
        moveEntryToIndex(this.size - 1, i);
        K[] kArr = this.keys;
        int i4 = this.size;
        kArr[i4 - 1] = null;
        this.values[i4 - 1] = null;
        this.size = i4 - 1;
        this.modCount++;
    }

    public int findEntryByKey(Object obj, int i) {
        return findEntry(obj, i, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    public int findEntryByValue(Object obj, int i) {
        return findEntry(obj, i, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    public V put(K k, V v, boolean z) {
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(k);
        int findEntryByKey = findEntryByKey(k, eyd3OXAZgV);
        if (findEntryByKey != -1) {
            V v2 = this.values[findEntryByKey];
            if (C4651Wja3o2vx62.OooOo00(v2, v)) {
                return v;
            }
            replaceValueInEntry(findEntryByKey, v, z);
            return v2;
        }
        int eyd3OXAZgV2 = C5216Oooooo0.eyd3OXAZgV(v);
        int findEntryByValue = findEntryByValue(v, eyd3OXAZgV2);
        if (!z) {
            C5505OooOOO0.Oooo0o0(v, "Value already present: %s", findEntryByValue == -1);
        } else if (findEntryByValue != -1) {
            removeEntryValueHashKnown(findEntryByValue, eyd3OXAZgV2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i = this.size;
        kArr[i] = k;
        this.values[i] = v;
        insertIntoTableKToV(i, eyd3OXAZgV);
        insertIntoTableVToK(this.size, eyd3OXAZgV2);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        C4902OooOoOO oooOoOO = new C4902OooOoOO(this, 2);
        this.valueSet = oooOoOO;
        return oooOoOO;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> create = create(map.size());
        create.putAll(map);
        return create;
    }
}
