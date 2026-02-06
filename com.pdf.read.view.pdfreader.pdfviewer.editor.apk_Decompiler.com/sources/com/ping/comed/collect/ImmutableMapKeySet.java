package com.ping.comed.collect;

import java.io.Serializable;
import java.util.Map;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;

final class ImmutableMapKeySet<K, V> extends ImmutableSet<K> {
    private final ImmutableMap<K, V> map;

    public static class KeySetSerializedForm<K> implements Serializable {
        private static final long serialVersionUID = 0;
        final ImmutableMap<K, ?> map;

        public KeySetSerializedForm(ImmutableMap<K, ?> immutableMap) {
            this.map = immutableMap;
        }

        public Object readResolve() {
            return this.map.keySet();
        }
    }

    public ImmutableMapKeySet(ImmutableMap<K, V> immutableMap) {
        this.map = immutableMap;
    }

    public boolean contains(Object obj) {
        return this.map.containsKey(obj);
    }

    public ImmutableList<K> createAsList() {
        final ImmutableList<Map.Entry<K, V>> asList = this.map.entrySet().asList();
        return new ImmutableAsList<K>() {
            public ImmutableCollection<K> delegateCollection() {
                return ImmutableMapKeySet.this;
            }

            public K get(int i) {
                return ((Map.Entry) asList.get(i)).getKey();
            }
        };
    }

    public boolean isPartialView() {
        return true;
    }

    public int size() {
        return this.map.size();
    }

    public Object writeReplace() {
        return new KeySetSerializedForm(this.map);
    }

    public C9852o000OooO iterator() {
        return asList().iterator();
    }
}
