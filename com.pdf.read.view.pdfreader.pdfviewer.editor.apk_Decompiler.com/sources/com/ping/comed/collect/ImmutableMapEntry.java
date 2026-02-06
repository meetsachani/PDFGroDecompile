package com.ping.comed.collect;

import oOOO0O0O.oOo00Oo0.C9850o000Ooo;

abstract class ImmutableMapEntry<K, V> extends ImmutableEntry<K, V> {

    public static final class TerminalEntry<K, V> extends ImmutableMapEntry<K, V> {
        public TerminalEntry(ImmutableMapEntry<K, V> immutableMapEntry) {
            super(immutableMapEntry);
        }

        public ImmutableMapEntry<K, V> getNextInKeyBucket() {
            return null;
        }

        public ImmutableMapEntry<K, V> getNextInValueBucket() {
            return null;
        }

        public TerminalEntry(K k, V v) {
            super(k, v);
        }
    }

    public ImmutableMapEntry(ImmutableMapEntry<K, V> immutableMapEntry) {
        super(immutableMapEntry.getKey(), immutableMapEntry.getValue());
    }

    public abstract ImmutableMapEntry<K, V> getNextInKeyBucket();

    public abstract ImmutableMapEntry<K, V> getNextInValueBucket();

    public ImmutableMapEntry(K k, V v) {
        super(k, v);
        C9850o000Ooo.SJowARcXwM(k, v);
    }
}
