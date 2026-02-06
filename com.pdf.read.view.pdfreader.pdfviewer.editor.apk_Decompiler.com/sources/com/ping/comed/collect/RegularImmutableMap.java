package com.ping.comed.collect;

import com.ping.comed.collect.ImmutableMapEntry;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9801OoooOOo;
import oOOO0O0O.oOo00Oo0.C9850o000Ooo;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;

final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    private static final double MAX_LOAD_FACTOR = 1.2d;
    private static final long serialVersionUID = 0;
    /* access modifiers changed from: private */
    public final transient ImmutableMapEntry<K, V>[] entries;
    private final transient int mask;
    private final transient ImmutableMapEntry<K, V>[] table;

    public class EntrySet extends ImmutableMapEntrySet<K, V> {
        private EntrySet() {
        }

        public ImmutableList<Map.Entry<K, V>> createAsList() {
            return new RegularImmutableAsList(this, (Object[]) RegularImmutableMap.this.entries);
        }

        public ImmutableMap<K, V> map() {
            return RegularImmutableMap.this;
        }

        public C9852o000OooO iterator() {
            return asList().iterator();
        }
    }

    public static final class NonTerminalMapEntry<K, V> extends ImmutableMapEntry<K, V> {
        private final ImmutableMapEntry<K, V> nextInKeyBucket;

        public NonTerminalMapEntry(ImmutableMapEntry<K, V> immutableMapEntry, ImmutableMapEntry<K, V> immutableMapEntry2) {
            super(immutableMapEntry);
            this.nextInKeyBucket = immutableMapEntry2;
        }

        public ImmutableMapEntry<K, V> getNextInKeyBucket() {
            return this.nextInKeyBucket;
        }

        public ImmutableMapEntry<K, V> getNextInValueBucket() {
            return null;
        }

        public NonTerminalMapEntry(K k, V v, ImmutableMapEntry<K, V> immutableMapEntry) {
            super(k, v);
            this.nextInKeyBucket = immutableMapEntry;
        }
    }

    public RegularImmutableMap(int i, ImmutableMapEntry.TerminalEntry<?, ?>[] terminalEntryArr) {
        this.entries = createEntryArray(i);
        int HISPj7KHQ7 = C9801OoooOOo.HISPj7KHQ7(i, MAX_LOAD_FACTOR);
        this.table = createEntryArray(HISPj7KHQ7);
        this.mask = HISPj7KHQ7 - 1;
        for (int i2 = 0; i2 < i; i2++) {
            ImmutableMapEntry immutableMapEntry = terminalEntryArr[i2];
            Object key = immutableMapEntry.getKey();
            int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(key.hashCode()) & this.mask;
            ImmutableMapEntry<K, V> immutableMapEntry2 = this.table[eyd3OXAZgV];
            if (immutableMapEntry2 != null) {
                immutableMapEntry = new NonTerminalMapEntry(immutableMapEntry, immutableMapEntry2);
            }
            this.table[eyd3OXAZgV] = immutableMapEntry;
            this.entries[i2] = immutableMapEntry;
            checkNoConflictInBucket(key, immutableMapEntry, immutableMapEntry2);
        }
    }

    private void checkNoConflictInBucket(K k, ImmutableMapEntry<K, V> immutableMapEntry, ImmutableMapEntry<K, V> immutableMapEntry2) {
        while (immutableMapEntry2 != null) {
            ImmutableMap.checkNoConflict(!k.equals(immutableMapEntry2.getKey()), "key", immutableMapEntry, immutableMapEntry2);
            immutableMapEntry2 = immutableMapEntry2.getNextInKeyBucket();
        }
    }

    private ImmutableMapEntry<K, V>[] createEntryArray(int i) {
        return new ImmutableMapEntry[i];
    }

    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new EntrySet();
    }

    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        for (ImmutableMapEntry<K, V> immutableMapEntry = this.table[C9801OoooOOo.eyd3OXAZgV(obj.hashCode()) & this.mask]; immutableMapEntry != null; immutableMapEntry = immutableMapEntry.getNextInKeyBucket()) {
            if (obj.equals(immutableMapEntry.getKey())) {
                return immutableMapEntry.getValue();
            }
        }
        return null;
    }

    public boolean isPartialView() {
        return false;
    }

    public int size() {
        return this.entries.length;
    }

    public RegularImmutableMap(ImmutableMapEntry.TerminalEntry<?, ?>... terminalEntryArr) {
        this(terminalEntryArr.length, terminalEntryArr);
    }

    public RegularImmutableMap(Map.Entry<?, ?>[] entryArr) {
        int length = entryArr.length;
        this.entries = createEntryArray(length);
        int HISPj7KHQ7 = C9801OoooOOo.HISPj7KHQ7(length, MAX_LOAD_FACTOR);
        this.table = createEntryArray(HISPj7KHQ7);
        this.mask = HISPj7KHQ7 - 1;
        for (int i = 0; i < length; i++) {
            Map.Entry<?, ?> entry = entryArr[i];
            Object key = entry.getKey();
            Object value = entry.getValue();
            C9850o000Ooo.SJowARcXwM(key, value);
            int eyd3OXAZgV = C9801OoooOOo.eyd3OXAZgV(key.hashCode()) & this.mask;
            ImmutableMapEntry<K, V> immutableMapEntry = this.table[eyd3OXAZgV];
            ImmutableMapEntry<K, V> terminalEntry = immutableMapEntry == null ? new ImmutableMapEntry.TerminalEntry<>(key, value) : new NonTerminalMapEntry<>(key, value, immutableMapEntry);
            this.table[eyd3OXAZgV] = terminalEntry;
            this.entries[i] = terminalEntry;
            checkNoConflictInBucket(key, terminalEntry, immutableMapEntry);
        }
    }
}
