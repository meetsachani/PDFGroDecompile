package kotlin.collections.builders;

import com.google.firebase.messaging.Constants;
import com.ironsource.dc;
import java.io.NotSerializableException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oO0.cWbN6pumKk;
import oOOO0O0O.oO0oO0.eyd3OXAZgV;
import oOOO0O0O.oO0oO0O0.C8224DxDJysLV5r;
import oOOO0O0O.oO0oO0O0.C8226OooO00o;
import oOOO0O0O.oO0oO0O0.C8227OooO0O0;
import oOOO0O0O.oO0oO0O0.C8231OyIbF7L6XB;
import oOOO0O0O.oO0oO0O0.C8232R7N8DF4OVS;
import oOOO0O0O.oO0oO0O0.C8233SJowARcXwM;
import oOOO0O0O.oO0oO0O0.C8235cWbN6pumKk;
import oOOO0O0O.oO0oO0O0.C8236eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8269BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MapBuilder<K, V> implements Map<K, V>, Serializable, C8269BsUTWEAMAI {
    @NotNull
    public static final C8236eyd3OXAZgV Companion = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public static final MapBuilder Empty;
    private static final int INITIAL_CAPACITY = 8;
    private static final int INITIAL_MAX_PROBE_DISTANCE = 2;
    private static final int MAGIC = -1640531527;
    private static final int TOMBSTONE = -1;
    @Nullable
    private C8231OyIbF7L6XB entriesView;
    @NotNull
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    /* access modifiers changed from: private */
    @NotNull
    public K[] keysArray;
    @Nullable
    private C8226OooO00o keysView;
    /* access modifiers changed from: private */
    public int length;
    private int maxProbeDistance;
    /* access modifiers changed from: private */
    public int modCount;
    /* access modifiers changed from: private */
    @NotNull
    public int[] presenceArray;
    private int size;
    /* access modifiers changed from: private */
    @Nullable
    public V[] valuesArray;
    @Nullable
    private C8227OooO0O0 valuesView;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO0oO0O0.eyd3OXAZgV] */
    static {
        MapBuilder mapBuilder = new MapBuilder(0);
        mapBuilder.isReadOnly = true;
        Empty = mapBuilder;
    }

    private MapBuilder(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i, int i2) {
        this.keysArray = kArr;
        this.valuesArray = vArr;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i;
        this.length = i2;
        C8236eyd3OXAZgV eyd3oxazgv = Companion;
        int hashSize = getHashSize();
        eyd3oxazgv.getClass();
        this.hashShift = Integer.numberOfLeadingZeros(hashSize) + 1;
    }

    /* access modifiers changed from: private */
    public final V[] allocateValuesArray() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        if (capacity$kotlin_stdlib >= 0) {
            V[] vArr2 = new Object[capacity$kotlin_stdlib];
            this.valuesArray = vArr2;
            return vArr2;
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }

    private final void compact(boolean z) {
        int i;
        V[] vArr = this.valuesArray;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.length;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                K[] kArr = this.keysArray;
                kArr[i3] = kArr[i2];
                if (vArr != null) {
                    vArr[i3] = vArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.hashArray[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        DxDJysLV5r.OooOoO(this.keysArray, i3, i);
        if (vArr != null) {
            DxDJysLV5r.OooOoO(vArr, i3, this.length);
        }
        this.length = i3;
    }

    private final boolean contentEquals(Map<?, ?> map) {
        return size() == map.size() && containsAllEntries$kotlin_stdlib(map.entrySet());
    }

    private final void ensureCapacity(int i) {
        V[] vArr;
        if (i < 0) {
            throw new OutOfMemoryError();
        } else if (i > getCapacity$kotlin_stdlib()) {
            eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
            int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
            eyd3oxazgv.getClass();
            int DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(capacity$kotlin_stdlib, i);
            K[] kArr = this.keysArray;
            C8255OooO0o0.OooOOO0(kArr, "<this>");
            K[] copyOf = Arrays.copyOf(kArr, DxDJysLV5r);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(...)");
            this.keysArray = copyOf;
            V[] vArr2 = this.valuesArray;
            if (vArr2 != null) {
                vArr = Arrays.copyOf(vArr2, DxDJysLV5r);
                C8255OooO0o0.OooOO0o(vArr, "copyOf(...)");
            } else {
                vArr = null;
            }
            this.valuesArray = vArr;
            int[] copyOf2 = Arrays.copyOf(this.presenceArray, DxDJysLV5r);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(...)");
            this.presenceArray = copyOf2;
            Companion.getClass();
            if (DxDJysLV5r < 1) {
                DxDJysLV5r = 1;
            }
            int highestOneBit = Integer.highestOneBit(DxDJysLV5r * 3);
            if (highestOneBit > getHashSize()) {
                rehash(highestOneBit);
            }
        }
    }

    private final void ensureExtraCapacity(int i) {
        if (shouldCompact(i)) {
            compact(true);
        } else {
            ensureCapacity(this.length + i);
        }
    }

    private final int findKey(K k) {
        int hash = hash(k);
        int i = this.maxProbeDistance;
        while (true) {
            int i2 = this.hashArray[hash];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (C8255OooO0o0.OooO0o(this.keysArray[i3], k)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            hash = hash == 0 ? getHashSize() - 1 : hash - 1;
        }
    }

    private final int findValue(V v) {
        int i = this.length;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.presenceArray[i] >= 0) {
                V[] vArr = this.valuesArray;
                C8255OooO0o0.OooOO0(vArr);
                if (C8255OooO0o0.OooO0o(vArr[i], v)) {
                    return i;
                }
            }
        }
    }

    private final int getHashSize() {
        return this.hashArray.length;
    }

    private final int hash(K k) {
        return ((k != null ? k.hashCode() : 0) * MAGIC) >>> this.hashShift;
    }

    private final boolean putAllEntries(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        boolean z = false;
        if (collection.isEmpty()) {
            return false;
        }
        ensureExtraCapacity(collection.size());
        for (Map.Entry putEntry : collection) {
            if (putEntry(putEntry)) {
                z = true;
            }
        }
        return z;
    }

    private final boolean putEntry(Map.Entry<? extends K, ? extends V> entry) {
        int addKey$kotlin_stdlib = addKey$kotlin_stdlib(entry.getKey());
        Object[] allocateValuesArray = allocateValuesArray();
        if (addKey$kotlin_stdlib >= 0) {
            allocateValuesArray[addKey$kotlin_stdlib] = entry.getValue();
            return true;
        }
        int i = (-addKey$kotlin_stdlib) - 1;
        if (C8255OooO0o0.OooO0o(entry.getValue(), allocateValuesArray[i])) {
            return false;
        }
        allocateValuesArray[i] = entry.getValue();
        return true;
    }

    private final boolean putRehash(int i) {
        int hash = hash(this.keysArray[i]);
        int i2 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[hash] == 0) {
                iArr[hash] = i + 1;
                this.presenceArray[i] = hash;
                return true;
            }
            i2--;
            if (i2 < 0) {
                return false;
            }
            hash = hash == 0 ? getHashSize() - 1 : hash - 1;
        }
    }

    private final void registerModification() {
        this.modCount++;
    }

    private final void rehash(int i) {
        registerModification();
        int i2 = 0;
        if (this.length > size()) {
            compact(false);
        }
        this.hashArray = new int[i];
        Companion.getClass();
        this.hashShift = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.length) {
            int i3 = i2 + 1;
            if (putRehash(i2)) {
                i2 = i3;
            } else {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    /* access modifiers changed from: private */
    public final void removeEntryAt(int i) {
        K[] kArr = this.keysArray;
        C8255OooO0o0.OooOOO0(kArr, "<this>");
        kArr[i] = null;
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            vArr[i] = null;
        }
        removeHashAt(this.presenceArray[i]);
        this.presenceArray[i] = -1;
        this.size = size() - 1;
        registerModification();
    }

    private final void removeHashAt(int i) {
        int i2 = this.maxProbeDistance * 2;
        int hashSize = getHashSize() / 2;
        if (i2 > hashSize) {
            i2 = hashSize;
        }
        int i3 = i2;
        int i4 = 0;
        int i5 = i;
        do {
            i = i == 0 ? getHashSize() - 1 : i - 1;
            i4++;
            if (i4 > this.maxProbeDistance) {
                this.hashArray[i5] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i6 = iArr[i];
            if (i6 == 0) {
                iArr[i5] = 0;
                return;
            }
            if (i6 < 0) {
                iArr[i5] = -1;
            } else {
                int i7 = i6 - 1;
                if (((hash(this.keysArray[i7]) - i) & (getHashSize() - 1)) >= i4) {
                    this.hashArray[i5] = i6;
                    this.presenceArray[i7] = i5;
                }
                i3--;
            }
            i5 = i;
            i4 = 0;
            i3--;
        } while (i3 >= 0);
        this.hashArray[i5] = -1;
    }

    private final boolean shouldCompact(int i) {
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        int i2 = this.length;
        int i3 = capacity$kotlin_stdlib - i2;
        int size2 = i2 - size();
        return i3 < i && i3 + size2 >= i && size2 >= getCapacity$kotlin_stdlib() / 4;
    }

    private final Object writeReplace() {
        if (this.isReadOnly) {
            return new SerializedMap(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int addKey$kotlin_stdlib(K k) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int hash = hash(k);
            int i = this.maxProbeDistance * 2;
            int hashSize = getHashSize() / 2;
            if (i > hashSize) {
                i = hashSize;
            }
            int i2 = 0;
            while (true) {
                int i3 = this.hashArray[hash];
                if (i3 <= 0) {
                    if (this.length >= getCapacity$kotlin_stdlib()) {
                        ensureExtraCapacity(1);
                    } else {
                        int i4 = this.length;
                        int i5 = i4 + 1;
                        this.length = i5;
                        this.keysArray[i4] = k;
                        this.presenceArray[i4] = hash;
                        this.hashArray[hash] = i5;
                        this.size = size() + 1;
                        registerModification();
                        if (i2 > this.maxProbeDistance) {
                            this.maxProbeDistance = i2;
                        }
                        return i4;
                    }
                } else if (C8255OooO0o0.OooO0o(this.keysArray[i3 - 1], k)) {
                    return -i3;
                } else {
                    i2++;
                    if (i2 > i) {
                        rehash(getHashSize() * 2);
                        break;
                    }
                    hash = hash == 0 ? getHashSize() - 1 : hash - 1;
                }
            }
        }
    }

    @NotNull
    public final Map<K, V> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder mapBuilder = Empty;
        C8255OooO0o0.OooOO0O(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    public void clear() {
        checkIsMutable$kotlin_stdlib();
        int i = this.length - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.hashArray[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        DxDJysLV5r.OooOoO(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            DxDJysLV5r.OooOoO(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        registerModification();
    }

    public final boolean containsAllEntries$kotlin_stdlib(@NotNull Collection<?> collection) {
        C8255OooO0o0.OooOOO0(collection, "m");
        for (Object next : collection) {
            if (next != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map.Entry) next)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        C8255OooO0o0.OooOOO0(entry, "entry");
        int findKey = findKey(entry.getKey());
        if (findKey < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        C8255OooO0o0.OooOO0(vArr);
        return C8255OooO0o0.OooO0o(vArr[findKey], entry.getValue());
    }

    public boolean containsKey(Object obj) {
        return findKey(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return findValue(obj) >= 0;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oO0O0.DxDJysLV5r, oOOO0O0O.oO0oO0O0.R7N8DF4OVS] */
    @NotNull
    public final C8224DxDJysLV5r entriesIterator$kotlin_stdlib() {
        return new C8232R7N8DF4OVS(this);
    }

    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    public boolean equals(@Nullable Object obj) {
        return obj == this || ((obj instanceof Map) && contentEquals((Map) obj));
    }

    @Nullable
    public V get(Object obj) {
        int findKey = findKey(obj);
        if (findKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        C8255OooO0o0.OooOO0(vArr);
        return vArr[findKey];
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        C8231OyIbF7L6XB oyIbF7L6XB = this.entriesView;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB;
        }
        C8231OyIbF7L6XB oyIbF7L6XB2 = new C8231OyIbF7L6XB(this);
        this.entriesView = oyIbF7L6XB2;
        return oyIbF7L6XB2;
    }

    @NotNull
    public Set<K> getKeys() {
        C8226OooO00o oooO00o = this.keysView;
        if (oooO00o != null) {
            return oooO00o;
        }
        C8226OooO00o oooO00o2 = new C8226OooO00o(this);
        this.keysView = oooO00o2;
        return oooO00o2;
    }

    public int getSize() {
        return this.size;
    }

    @NotNull
    public Collection<V> getValues() {
        C8227OooO0O0 oooO0O0 = this.valuesView;
        if (oooO0O0 != null) {
            return oooO0O0;
        }
        C8227OooO0O0 oooO0O02 = new C8227OooO0O0(this);
        this.valuesView = oooO0O02;
        return oooO0O02;
    }

    public int hashCode() {
        C8224DxDJysLV5r entriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i = 0;
        while (entriesIterator$kotlin_stdlib.hasNext()) {
            if (entriesIterator$kotlin_stdlib.DxDJysLV5r() < entriesIterator$kotlin_stdlib.R7N8DF4OVS().length) {
                int DxDJysLV5r = entriesIterator$kotlin_stdlib.DxDJysLV5r();
                entriesIterator$kotlin_stdlib.SJowARcXwM(DxDJysLV5r + 1);
                entriesIterator$kotlin_stdlib.OooO00o(DxDJysLV5r);
                Object obj = entriesIterator$kotlin_stdlib.R7N8DF4OVS().keysArray[entriesIterator$kotlin_stdlib.BsUTWEAMAI()];
                int hashCode = obj != null ? obj.hashCode() : 0;
                Object[] access$getValuesArray$p = entriesIterator$kotlin_stdlib.R7N8DF4OVS().valuesArray;
                C8255OooO0o0.OooOO0(access$getValuesArray$p);
                Object obj2 = access$getValuesArray$p[entriesIterator$kotlin_stdlib.BsUTWEAMAI()];
                int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
                entriesIterator$kotlin_stdlib.cWbN6pumKk();
                i += hashCode ^ hashCode2;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }

    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oO0O0.R7N8DF4OVS, oOOO0O0O.oO0oO0O0.cWbN6pumKk] */
    @NotNull
    public final C8235cWbN6pumKk keysIterator$kotlin_stdlib() {
        return new C8232R7N8DF4OVS(this);
    }

    @Nullable
    public V put(K k, V v) {
        checkIsMutable$kotlin_stdlib();
        int addKey$kotlin_stdlib = addKey$kotlin_stdlib(k);
        V[] allocateValuesArray = allocateValuesArray();
        if (addKey$kotlin_stdlib < 0) {
            int i = (-addKey$kotlin_stdlib) - 1;
            V v2 = allocateValuesArray[i];
            allocateValuesArray[i] = v;
            return v2;
        }
        allocateValuesArray[addKey$kotlin_stdlib] = v;
        return null;
    }

    public void putAll(@NotNull Map<? extends K, ? extends V> map) {
        C8255OooO0o0.OooOOO0(map, Constants.MessagePayloadKeys.FROM);
        checkIsMutable$kotlin_stdlib();
        putAllEntries(map.entrySet());
    }

    @Nullable
    public V remove(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int findKey = findKey(obj);
        if (findKey < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        C8255OooO0o0.OooOO0(vArr);
        V v = vArr[findKey];
        removeEntryAt(findKey);
        return v;
    }

    public final boolean removeEntry$kotlin_stdlib(@NotNull Map.Entry<? extends K, ? extends V> entry) {
        C8255OooO0o0.OooOOO0(entry, "entry");
        checkIsMutable$kotlin_stdlib();
        int findKey = findKey(entry.getKey());
        if (findKey < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        C8255OooO0o0.OooOO0(vArr);
        if (!C8255OooO0o0.OooO0o(vArr[findKey], entry.getValue())) {
            return false;
        }
        removeEntryAt(findKey);
        return true;
    }

    public final boolean removeKey$kotlin_stdlib(K k) {
        checkIsMutable$kotlin_stdlib();
        int findKey = findKey(k);
        if (findKey < 0) {
            return false;
        }
        removeEntryAt(findKey);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(V v) {
        checkIsMutable$kotlin_stdlib();
        int findValue = findValue(v);
        if (findValue < 0) {
            return false;
        }
        removeEntryAt(findValue);
        return true;
    }

    public final /* bridge */ int size() {
        return getSize();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        C8224DxDJysLV5r entriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i = 0;
        while (entriesIterator$kotlin_stdlib.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            if (entriesIterator$kotlin_stdlib.DxDJysLV5r() < entriesIterator$kotlin_stdlib.R7N8DF4OVS().length) {
                int DxDJysLV5r = entriesIterator$kotlin_stdlib.DxDJysLV5r();
                entriesIterator$kotlin_stdlib.SJowARcXwM(DxDJysLV5r + 1);
                entriesIterator$kotlin_stdlib.OooO00o(DxDJysLV5r);
                Object obj = entriesIterator$kotlin_stdlib.R7N8DF4OVS().keysArray[entriesIterator$kotlin_stdlib.BsUTWEAMAI()];
                if (obj == entriesIterator$kotlin_stdlib.R7N8DF4OVS()) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj);
                }
                sb.append(dc.T);
                Object[] access$getValuesArray$p = entriesIterator$kotlin_stdlib.R7N8DF4OVS().valuesArray;
                C8255OooO0o0.OooOO0(access$getValuesArray$p);
                Object obj2 = access$getValuesArray$p[entriesIterator$kotlin_stdlib.BsUTWEAMAI()];
                if (obj2 == entriesIterator$kotlin_stdlib.R7N8DF4OVS()) {
                    sb.append("(this Map)");
                } else {
                    sb.append(obj2);
                }
                entriesIterator$kotlin_stdlib.cWbN6pumKk();
                i++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb.append("}");
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }

    public final /* bridge */ Collection<V> values() {
        return getValues();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oO0O0.R7N8DF4OVS, oOOO0O0O.oO0oO0O0.SJowARcXwM] */
    @NotNull
    public final C8233SJowARcXwM valuesIterator$kotlin_stdlib() {
        return new C8232R7N8DF4OVS(this);
    }

    public MapBuilder() {
        this(8);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MapBuilder(int r8) {
        /*
            r7 = this;
            if (r8 < 0) goto L_0x001f
            java.lang.Object[] r1 = new java.lang.Object[r8]
            int[] r3 = new int[r8]
            oOOO0O0O.oO0oO0O0.eyd3OXAZgV r0 = Companion
            r0.getClass()
            r0 = 1
            if (r8 >= r0) goto L_0x000f
            r8 = r0
        L_0x000f:
            int r8 = r8 * 3
            int r8 = java.lang.Integer.highestOneBit(r8)
            int[] r4 = new int[r8]
            r6 = 0
            r2 = 0
            r5 = 2
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        L_0x001f:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "capacity must be non-negative."
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.builders.MapBuilder.<init>(int):void");
    }
}
