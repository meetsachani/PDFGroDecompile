package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

final class Synchronized$SynchronizedAsMap<K, V> extends Synchronized$SynchronizedMap<K, Collection<V>> {
    private static final long serialVersionUID = 0;
    transient Set<Map.Entry<K, Collection<V>>> asMapEntrySet;
    transient Collection<Collection<V>> asMapValues;

    public Synchronized$SynchronizedAsMap(Map<K, Collection<V>> map, Object obj) {
        super(map, obj);
    }

    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public Set<Map.Entry<K, Collection<V>>> entrySet() {
        Set<Map.Entry<K, Collection<V>>> set;
        synchronized (this.mutex) {
            try {
                if (this.asMapEntrySet == null) {
                    this.asMapEntrySet = new Synchronized$SynchronizedAsMapEntries(delegate().entrySet(), this.mutex);
                }
                set = this.asMapEntrySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    public Collection<Collection<V>> values() {
        Collection<Collection<V>> collection;
        synchronized (this.mutex) {
            try {
                if (this.asMapValues == null) {
                    this.asMapValues = new Synchronized$SynchronizedAsMapValues(delegate().values(), this.mutex);
                }
                collection = this.asMapValues;
            } catch (Throwable th) {
                throw th;
            }
        }
        return collection;
    }

    public Collection<V> get(Object obj) {
        Collection<V> collection;
        synchronized (this.mutex) {
            Collection collection2 = (Collection) super.get(obj);
            if (collection2 == null) {
                collection = null;
            } else {
                collection = C4924OoooOoO.Wja3o2vx62(this.mutex, collection2);
            }
        }
        return collection;
    }
}
