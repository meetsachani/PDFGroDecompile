package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo.C5190OooOooo;
import oOOO0O0O.o0Ooo.C5216Oooooo0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    /* access modifiers changed from: private */
    public static final Object NOT_FOUND = new Object();
    transient int[] entries;
    private transient Set<Map.Entry<K, V>> entrySetView;
    private transient Set<K> keySetView;
    transient Object[] keys;
    /* access modifiers changed from: private */
    public transient int metadata;
    private transient int size;
    private transient Object table;
    transient Object[] values;
    private transient Collection<V> valuesView;

    public CompactHashMap() {
        init(3);
    }

    public static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i = compactHashMap.size;
        compactHashMap.size = i - 1;
        return i;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i) {
        return new CompactHashMap<>(i);
    }

    private int entry(int i) {
        return requireEntries()[i];
    }

    /* access modifiers changed from: private */
    public int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    /* access modifiers changed from: private */
    public int indexOf(Object obj) {
        int eyd3OXAZgV;
        int hashTableMask;
        int BsUTWEAMAI;
        if (needsAllocArrays() || (BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(eyd3OXAZgV & hashTableMask, requireTable())) == 0) {
            return -1;
        }
        int i = ~(hashTableMask = hashTableMask());
        int eyd3OXAZgV2 = (eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj)) & i;
        do {
            int i2 = BsUTWEAMAI - 1;
            int entry = entry(i2);
            if ((entry & i) == eyd3OXAZgV2 && C4651Wja3o2vx62.OooOo00(obj, key(i2))) {
                return i2;
            }
            BsUTWEAMAI = entry & hashTableMask;
        } while (BsUTWEAMAI != 0);
        return -1;
    }

    /* access modifiers changed from: private */
    public K key(int i) {
        return requireKeys()[i];
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt >= 0) {
            init(readInt);
            for (int i = 0; i < readInt; i++) {
                put(objectInputStream.readObject(), objectInputStream.readObject());
            }
            return;
        }
        throw new InvalidObjectException(C2371HISPj7KHQ7.cWbN6pumKk(readInt, "Invalid size: "));
    }

    /* access modifiers changed from: private */
    public Object removeHelper(Object obj) {
        if (needsAllocArrays()) {
            return NOT_FOUND;
        }
        int hashTableMask = hashTableMask();
        int DxDJysLV5r = C5190OooOooo.DxDJysLV5r(obj, (Object) null, hashTableMask, requireTable(), requireEntries(), requireKeys(), (Object[]) null);
        if (DxDJysLV5r == -1) {
            return NOT_FOUND;
        }
        Object value = value(DxDJysLV5r);
        moveLastEntry(DxDJysLV5r, hashTableMask);
        this.size--;
        incrementModCount();
        return value;
    }

    /* access modifiers changed from: private */
    public int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* access modifiers changed from: private */
    public Object[] requireKeys() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* access modifiers changed from: private */
    public Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
    }

    /* access modifiers changed from: private */
    public Object[] requireValues() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void resizeMeMaybe(int i) {
        int min;
        int length = requireEntries().length;
        if (i > length && (min = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            resizeEntries(min);
        }
    }

    private int resizeTable(int i, int i2, int i3, int i4) {
        Object HISPj7KHQ7 = C5190OooOooo.HISPj7KHQ7(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            C5190OooOooo.R7N8DF4OVS(i3 & i5, i4 + 1, HISPj7KHQ7);
        }
        Object requireTable = requireTable();
        int[] requireEntries = requireEntries();
        for (int i6 = 0; i6 <= i; i6++) {
            int BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(i6, requireTable);
            while (BsUTWEAMAI != 0) {
                int i7 = BsUTWEAMAI - 1;
                int i8 = requireEntries[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int BsUTWEAMAI2 = C5190OooOooo.BsUTWEAMAI(i10, HISPj7KHQ7);
                C5190OooOooo.R7N8DF4OVS(i10, BsUTWEAMAI, HISPj7KHQ7);
                requireEntries[i7] = C5190OooOooo.Wja3o2vx62(i9, BsUTWEAMAI2, i5);
                BsUTWEAMAI = i8 & i;
            }
        }
        this.table = HISPj7KHQ7;
        setHashTableMask(i5);
        return i5;
    }

    private void setEntry(int i, int i2) {
        requireEntries()[i] = i2;
    }

    private void setHashTableMask(int i) {
        this.metadata = C5190OooOooo.Wja3o2vx62(this.metadata, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private void setKey(int i, K k) {
        requireKeys()[i] = k;
    }

    /* access modifiers changed from: private */
    public void setValue(int i, V v) {
        requireValues()[i] = v;
    }

    /* access modifiers changed from: private */
    public V value(int i) {
        return requireValues()[i];
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator entrySetIterator = entrySetIterator();
        while (entrySetIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) entrySetIterator.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public void accessEntry(int i) {
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    public int allocArrays() {
        C5505OooOOO0.OoooOoO(needsAllocArrays(), "Arrays already allocated");
        int i = this.metadata;
        int cWbN6pumKk = C5190OooOooo.cWbN6pumKk(i);
        this.table = C5190OooOooo.HISPj7KHQ7(cWbN6pumKk);
        setHashTableMask(cWbN6pumKk - 1);
        this.entries = new int[i];
        this.keys = new Object[i];
        this.values = new Object[i];
        return i;
    }

    public void clear() {
        if (!needsAllocArrays()) {
            incrementModCount();
            Map delegateOrNull = delegateOrNull();
            if (delegateOrNull != null) {
                this.metadata = HISPj7KHQ7.eyd3OXAZgV(size(), 3);
                delegateOrNull.clear();
                this.table = null;
                this.size = 0;
                return;
            }
            Arrays.fill(requireKeys(), 0, this.size, (Object) null);
            Arrays.fill(requireValues(), 0, this.size, (Object) null);
            Object requireTable = requireTable();
            if (requireTable instanceof byte[]) {
                Arrays.fill((byte[]) requireTable, (byte) 0);
            } else if (requireTable instanceof short[]) {
                Arrays.fill((short[]) requireTable, 0);
            } else {
                Arrays.fill((int[]) requireTable, 0);
            }
            Arrays.fill(requireEntries(), 0, this.size, 0);
            this.size = 0;
        }
    }

    public boolean containsKey(Object obj) {
        Map delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.containsKey(obj) : indexOf(obj) != -1;
    }

    public boolean containsValue(Object obj) {
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.containsValue(obj);
        }
        for (int i = 0; i < this.size; i++) {
            if (C4651Wja3o2vx62.OooOo00(obj, value(i))) {
                return true;
            }
        }
        return false;
    }

    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> createHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int firstEntryIndex = firstEntryIndex();
        while (firstEntryIndex >= 0) {
            createHashFloodingResistantDelegate.put(key(firstEntryIndex), value(firstEntryIndex));
            firstEntryIndex = getSuccessor(firstEntryIndex);
        }
        this.table = createHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return createHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new C4896OooOOoo(this, 0);
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    public Set<K> createKeySet() {
        return new C4896OooOOoo(this, 1);
    }

    public Collection<V> createValues() {
        return new C4897OooOo0(this, 0);
    }

    public Map<K, V> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySetView;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> createEntrySet = createEntrySet();
        this.entrySetView = createEntrySet;
        return createEntrySet;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.entrySet().iterator() : new C4894OooOOo(this, 1);
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    public V get(Object obj) {
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.get(obj);
        }
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return null;
        }
        accessEntry(indexOf);
        return value(indexOf);
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 < this.size) {
            return i2;
        }
        return -1;
    }

    public void incrementModCount() {
        this.metadata += 32;
    }

    public void init(int i) {
        C5505OooOOO0.Oooo0oO(i >= 0, "Expected size must be >= 0");
        this.metadata = HISPj7KHQ7.eyd3OXAZgV(i, 1);
    }

    public void insertEntry(int i, K k, V v, int i2, int i3) {
        setEntry(i, C5190OooOooo.Wja3o2vx62(i2, 0, i3));
        setKey(i, k);
        setValue(i, v);
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public Set<K> keySet() {
        Set<K> set = this.keySetView;
        if (set != null) {
            return set;
        }
        Set<K> createKeySet = createKeySet();
        this.keySetView = createKeySet;
        return createKeySet;
    }

    public Iterator<K> keySetIterator() {
        Map delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.keySet().iterator() : new C4894OooOOo(this, 0);
    }

    public void moveLastEntry(int i, int i2) {
        Object requireTable = requireTable();
        int[] requireEntries = requireEntries();
        Object[] requireKeys = requireKeys();
        Object[] requireValues = requireValues();
        int size2 = size();
        int i3 = size2 - 1;
        if (i < i3) {
            Object obj = requireKeys[i3];
            requireKeys[i] = obj;
            requireValues[i] = requireValues[i3];
            requireKeys[i3] = null;
            requireValues[i3] = null;
            requireEntries[i] = requireEntries[i3];
            requireEntries[i3] = 0;
            int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(obj) & i2;
            int BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(eyd3OXAZgV, requireTable);
            if (BsUTWEAMAI == size2) {
                C5190OooOooo.R7N8DF4OVS(eyd3OXAZgV, i + 1, requireTable);
                return;
            }
            while (true) {
                int i4 = BsUTWEAMAI - 1;
                int i5 = requireEntries[i4];
                int i6 = i5 & i2;
                if (i6 == size2) {
                    requireEntries[i4] = C5190OooOooo.Wja3o2vx62(i5, i + 1, i2);
                    return;
                }
                BsUTWEAMAI = i6;
            }
        } else {
            requireKeys[i] = null;
            requireValues[i] = null;
            requireEntries[i] = 0;
        }
    }

    public boolean needsAllocArrays() {
        return this.table == null;
    }

    public V put(K k, V v) {
        int i;
        int resizeTable;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.put(k, v);
        }
        int[] requireEntries = requireEntries();
        Object[] requireKeys = requireKeys();
        V[] requireValues = requireValues();
        int i2 = this.size;
        int i3 = i2 + 1;
        int eyd3OXAZgV = C5216Oooooo0.eyd3OXAZgV(k);
        int hashTableMask = hashTableMask();
        int i4 = eyd3OXAZgV & hashTableMask;
        int BsUTWEAMAI = C5190OooOooo.BsUTWEAMAI(i4, requireTable());
        if (BsUTWEAMAI != 0) {
            int i5 = ~hashTableMask;
            int i6 = eyd3OXAZgV & i5;
            int i7 = 0;
            while (true) {
                int i8 = BsUTWEAMAI - 1;
                int i9 = requireEntries[i8];
                if ((i9 & i5) != i6 || !C4651Wja3o2vx62.OooOo00(k, requireKeys[i8])) {
                    int i10 = i9 & hashTableMask;
                    i7++;
                    if (i10 != 0) {
                        BsUTWEAMAI = i10;
                    } else if (i7 >= 9) {
                        return convertToHashFloodingResistantImplementation().put(k, v);
                    } else {
                        if (i3 > hashTableMask) {
                            resizeTable = resizeTable(hashTableMask, C5190OooOooo.eyd3OXAZgV(hashTableMask), eyd3OXAZgV, i2);
                        } else {
                            requireEntries[i8] = C5190OooOooo.Wja3o2vx62(i9, i3, hashTableMask);
                        }
                    }
                } else {
                    V v2 = requireValues[i8];
                    requireValues[i8] = v;
                    accessEntry(i8);
                    return v2;
                }
            }
            i = hashTableMask;
            resizeMeMaybe(i3);
            insertEntry(i2, k, v, eyd3OXAZgV, i);
            this.size = i3;
            incrementModCount();
            return null;
        } else if (i3 > hashTableMask) {
            resizeTable = resizeTable(hashTableMask, C5190OooOooo.eyd3OXAZgV(hashTableMask), eyd3OXAZgV, i2);
        } else {
            C5190OooOooo.R7N8DF4OVS(i4, i3, requireTable());
            i = hashTableMask;
            resizeMeMaybe(i3);
            insertEntry(i2, k, v, eyd3OXAZgV, i);
            this.size = i3;
            incrementModCount();
            return null;
        }
        i = resizeTable;
        resizeMeMaybe(i3);
        insertEntry(i2, k, v, eyd3OXAZgV, i);
        this.size = i3;
        incrementModCount();
        return null;
    }

    public V remove(Object obj) {
        Map delegateOrNull = delegateOrNull();
        if (delegateOrNull != null) {
            return delegateOrNull.remove(obj);
        }
        V removeHelper = removeHelper(obj);
        if (removeHelper == NOT_FOUND) {
            return null;
        }
        return removeHelper;
    }

    public void resizeEntries(int i) {
        this.entries = Arrays.copyOf(requireEntries(), i);
        this.keys = Arrays.copyOf(requireKeys(), i);
        this.values = Arrays.copyOf(requireValues(), i);
    }

    public int size() {
        Map delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.size() : this.size;
    }

    public void trimToSize() {
        if (!needsAllocArrays()) {
            Map delegateOrNull = delegateOrNull();
            if (delegateOrNull != null) {
                Map createHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
                createHashFloodingResistantDelegate.putAll(delegateOrNull);
                this.table = createHashFloodingResistantDelegate;
                return;
            }
            int i = this.size;
            if (i < requireEntries().length) {
                resizeEntries(i);
            }
            int cWbN6pumKk = C5190OooOooo.cWbN6pumKk(i);
            int hashTableMask = hashTableMask();
            if (cWbN6pumKk < hashTableMask) {
                resizeTable(hashTableMask, cWbN6pumKk, 0, 0);
            }
        }
    }

    public Collection<V> values() {
        Collection<V> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        Collection<V> createValues = createValues();
        this.valuesView = createValues;
        return createValues;
    }

    public Iterator<V> valuesIterator() {
        Map delegateOrNull = delegateOrNull();
        return delegateOrNull != null ? delegateOrNull.values().iterator() : new C4894OooOOo(this, 2);
    }

    public CompactHashMap(int i) {
        init(i);
    }
}
