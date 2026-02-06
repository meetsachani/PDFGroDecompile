package com.ping.comed.collect;

import com.ping.comed.collect.ImmutableMapEntry;
import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oOo00Oo0.C9801OoooOOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;

class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    static final double MAX_LOAD_FACTOR = 1.2d;
    /* access modifiers changed from: private */
    public final transient ImmutableMapEntry<K, V>[] entries;
    /* access modifiers changed from: private */
    public final transient int hashCode;
    private transient ImmutableBiMap<V, K> inverse;
    private final transient ImmutableMapEntry<K, V>[] keyTable;
    /* access modifiers changed from: private */
    public final transient int mask;
    /* access modifiers changed from: private */
    public final transient ImmutableMapEntry<K, V>[] valueTable;

    public final class Inverse extends ImmutableBiMap<V, K> {

        public final class InverseEntrySet extends ImmutableMapEntrySet<V, K> {
            public InverseEntrySet() {
            }

            public ImmutableList<Map.Entry<V, K>> createAsList() {
                return new ImmutableAsList<Map.Entry<V, K>>() {
                    public ImmutableCollection<Map.Entry<V, K>> delegateCollection() {
                        return InverseEntrySet.this;
                    }

                    public Map.Entry<V, K> get(int i) {
                        ImmutableMapEntry immutableMapEntry = RegularImmutableBiMap.this.entries[i];
                        Object value = immutableMapEntry.getValue();
                        Object key = immutableMapEntry.getKey();
                        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
                        return new ImmutableEntry(value, key);
                    }
                };
            }

            public int hashCode() {
                return RegularImmutableBiMap.this.hashCode;
            }

            public boolean isHashCodeFast() {
                return true;
            }

            public ImmutableMap<V, K> map() {
                return Inverse.this;
            }

            public C9852o000OooO iterator() {
                return asList().iterator();
            }
        }

        private Inverse() {
        }

        public ImmutableSet<Map.Entry<V, K>> createEntrySet() {
            return new InverseEntrySet();
        }

        public K get(Object obj) {
            if (obj == null) {
                return null;
            }
            for (ImmutableMapEntry immutableMapEntry = RegularImmutableBiMap.this.valueTable[C9801OoooOOo.eyd3OXAZgV(obj.hashCode()) & RegularImmutableBiMap.this.mask]; immutableMapEntry != null; immutableMapEntry = immutableMapEntry.getNextInValueBucket()) {
                if (obj.equals(immutableMapEntry.getValue())) {
                    return immutableMapEntry.getKey();
                }
            }
            return null;
        }

        public ImmutableBiMap<K, V> inverse() {
            return RegularImmutableBiMap.this;
        }

        public boolean isPartialView() {
            return false;
        }

        public int size() {
            return inverse().size();
        }

        public Object writeReplace() {
            return new InverseSerializedForm(RegularImmutableBiMap.this);
        }
    }

    public static class InverseSerializedForm<K, V> implements Serializable {
        private static final long serialVersionUID = 1;
        private final ImmutableBiMap<K, V> forward;

        public InverseSerializedForm(ImmutableBiMap<K, V> immutableBiMap) {
            this.forward = immutableBiMap;
        }

        public Object readResolve() {
            return this.forward.inverse();
        }
    }

    public static final class NonTerminalBiMapEntry<K, V> extends ImmutableMapEntry<K, V> {
        private final ImmutableMapEntry<K, V> nextInKeyBucket;
        private final ImmutableMapEntry<K, V> nextInValueBucket;

        public NonTerminalBiMapEntry(ImmutableMapEntry<K, V> immutableMapEntry, ImmutableMapEntry<K, V> immutableMapEntry2, ImmutableMapEntry<K, V> immutableMapEntry3) {
            super(immutableMapEntry);
            this.nextInKeyBucket = immutableMapEntry2;
            this.nextInValueBucket = immutableMapEntry3;
        }

        public ImmutableMapEntry<K, V> getNextInKeyBucket() {
            return this.nextInKeyBucket;
        }

        public ImmutableMapEntry<K, V> getNextInValueBucket() {
            return this.nextInValueBucket;
        }

        public NonTerminalBiMapEntry(K k, V v, ImmutableMapEntry<K, V> immutableMapEntry, ImmutableMapEntry<K, V> immutableMapEntry2) {
            super(k, v);
            this.nextInKeyBucket = immutableMapEntry;
            this.nextInValueBucket = immutableMapEntry2;
        }
    }

    public RegularImmutableBiMap(int i, ImmutableMapEntry.TerminalEntry<?, ?>[] terminalEntryArr) {
        int i2 = i;
        int HISPj7KHQ7 = C9801OoooOOo.HISPj7KHQ7(i2, MAX_LOAD_FACTOR);
        this.mask = HISPj7KHQ7 - 1;
        ImmutableMapEntry<K, V>[] createEntryArray = createEntryArray(HISPj7KHQ7);
        ImmutableMapEntry<K, V>[] createEntryArray2 = createEntryArray(HISPj7KHQ7);
        ImmutableMapEntry<K, V>[] createEntryArray3 = createEntryArray(i);
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            ImmutableMapEntry immutableMapEntry = terminalEntryArr[i3];
            Object key = immutableMapEntry.getKey();
            Object value = immutableMapEntry.getValue();
            int hashCode2 = key.hashCode();
            int hashCode3 = value.hashCode();
            int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(hashCode2) & this.mask;
            int eyd3OXAZgV2 = C9801OoooOOo.eyd3OXAZgV(hashCode3) & this.mask;
            ImmutableMapEntry<K, V> immutableMapEntry2 = createEntryArray[eyd3OXAZgV];
            ImmutableMapEntry<K, V> immutableMapEntry3 = immutableMapEntry2;
            while (immutableMapEntry3 != null) {
                ImmutableMap.checkNoConflict(!key.equals(immutableMapEntry3.getKey()), "key", immutableMapEntry, immutableMapEntry3);
                immutableMapEntry3 = immutableMapEntry3.getNextInKeyBucket();
                int i5 = i;
                key = key;
            }
            ImmutableMapEntry<K, V> immutableMapEntry4 = createEntryArray2[eyd3OXAZgV2];
            ImmutableMapEntry<K, V> immutableMapEntry5 = immutableMapEntry4;
            while (immutableMapEntry5 != null) {
                ImmutableMap.checkNoConflict(!value.equals(immutableMapEntry5.getValue()), "value", immutableMapEntry, immutableMapEntry5);
                immutableMapEntry5 = immutableMapEntry5.getNextInValueBucket();
                value = value;
            }
            if (immutableMapEntry2 != null || immutableMapEntry4 != null) {
                immutableMapEntry = new NonTerminalBiMapEntry(immutableMapEntry, immutableMapEntry2, immutableMapEntry4);
            }
            createEntryArray[eyd3OXAZgV] = immutableMapEntry;
            createEntryArray2[eyd3OXAZgV2] = immutableMapEntry;
            createEntryArray3[i3] = immutableMapEntry;
            i4 += hashCode2 ^ hashCode3;
            i3++;
            i2 = i;
        }
        this.keyTable = createEntryArray;
        this.valueTable = createEntryArray2;
        this.entries = createEntryArray3;
        this.hashCode = i4;
    }

    private static <K, V> ImmutableMapEntry<K, V>[] createEntryArray(int i) {
        return new ImmutableMapEntry[i];
    }

    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new ImmutableMapEntrySet<K, V>() {
            public ImmutableList<Map.Entry<K, V>> createAsList() {
                return new RegularImmutableAsList(this, (Object[]) RegularImmutableBiMap.this.entries);
            }

            public int hashCode() {
                return RegularImmutableBiMap.this.hashCode;
            }

            public boolean isHashCodeFast() {
                return true;
            }

            public ImmutableMap<K, V> map() {
                return RegularImmutableBiMap.this;
            }

            public C9852o000OooO iterator() {
                return asList().iterator();
            }
        };
    }

    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        for (ImmutableMapEntry<K, V> immutableMapEntry = this.keyTable[C9801OoooOOo.eyd3OXAZgV(obj.hashCode()) & this.mask]; immutableMapEntry != null; immutableMapEntry = immutableMapEntry.getNextInKeyBucket()) {
            if (obj.equals(immutableMapEntry.getKey())) {
                return immutableMapEntry.getValue();
            }
        }
        return null;
    }

    public ImmutableBiMap<V, K> inverse() {
        ImmutableBiMap<V, K> immutableBiMap = this.inverse;
        if (immutableBiMap != null) {
            return immutableBiMap;
        }
        Inverse inverse2 = new Inverse();
        this.inverse = inverse2;
        return inverse2;
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return this.entries.length;
    }

    public RegularImmutableBiMap(ImmutableMapEntry.TerminalEntry<?, ?>... terminalEntryArr) {
        this(terminalEntryArr.length, terminalEntryArr);
    }

    public RegularImmutableBiMap(Map.Entry<?, ?>[] entryArr) {
        int i;
        RegularImmutableBiMap regularImmutableBiMap = this;
        Map.Entry<?, ?>[] entryArr2 = entryArr;
        int length = entryArr2.length;
        int HISPj7KHQ7 = C9801OoooOOo.HISPj7KHQ7(length, MAX_LOAD_FACTOR);
        regularImmutableBiMap.mask = HISPj7KHQ7 - 1;
        ImmutableMapEntry<K, V>[] createEntryArray = createEntryArray(HISPj7KHQ7);
        ImmutableMapEntry<K, V>[] createEntryArray2 = createEntryArray(HISPj7KHQ7);
        ImmutableMapEntry<K, V>[] createEntryArray3 = createEntryArray(length);
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            Map.Entry<?, ?> entry = entryArr2[i2];
            Object key = entry.getKey();
            Object value = entry.getValue();
            C9850o000Ooo.SJowARcXwM(key, value);
            int hashCode2 = key.hashCode();
            int hashCode3 = value.hashCode();
            int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(hashCode2) & regularImmutableBiMap.mask;
            int eyd3OXAZgV2 = C9801OoooOOo.eyd3OXAZgV(hashCode3) & regularImmutableBiMap.mask;
            ImmutableMapEntry<K, V> immutableMapEntry = createEntryArray[eyd3OXAZgV];
            ImmutableMapEntry<K, V> immutableMapEntry2 = immutableMapEntry;
            while (true) {
                i = length;
                if (immutableMapEntry2 == null) {
                    break;
                }
                ImmutableMap.checkNoConflict(!key.equals(immutableMapEntry2.getKey()), "key", entry, immutableMapEntry2);
                immutableMapEntry2 = immutableMapEntry2.getNextInKeyBucket();
                length = i;
            }
            ImmutableMapEntry<K, V> immutableMapEntry3 = createEntryArray2[eyd3OXAZgV2];
            ImmutableMapEntry<K, V> immutableMapEntry4 = immutableMapEntry3;
            while (immutableMapEntry4 != null) {
                ImmutableMap.checkNoConflict(!value.equals(immutableMapEntry4.getValue()), "value", entry, immutableMapEntry4);
                immutableMapEntry4 = immutableMapEntry4.getNextInValueBucket();
                i3 = i3;
            }
            int i4 = i3;
            ImmutableMapEntry<K, V> terminalEntry = (immutableMapEntry == null && immutableMapEntry3 == null) ? new ImmutableMapEntry.TerminalEntry<>(key, value) : new NonTerminalBiMapEntry<>(key, value, immutableMapEntry, immutableMapEntry3);
            createEntryArray[eyd3OXAZgV] = terminalEntry;
            createEntryArray2[eyd3OXAZgV2] = terminalEntry;
            createEntryArray3[i2] = terminalEntry;
            i3 = i4 + (hashCode2 ^ hashCode3);
            i2++;
            regularImmutableBiMap = this;
            entryArr2 = entryArr;
            length = i;
        }
        regularImmutableBiMap.keyTable = createEntryArray;
        regularImmutableBiMap.valueTable = createEntryArray2;
        regularImmutableBiMap.entries = createEntryArray3;
        regularImmutableBiMap.hashCode = i3;
    }
}
