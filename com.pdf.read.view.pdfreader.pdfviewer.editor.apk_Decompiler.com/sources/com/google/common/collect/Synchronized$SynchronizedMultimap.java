package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0Ooo.o000OO0O;
import oOOO0O0O.o0Ooo.o000OOO;

class Synchronized$SynchronizedMultimap<K, V> extends Synchronized$SynchronizedObject implements o000OO0O {
    private static final long serialVersionUID = 0;
    transient Map<K, Collection<V>> asMap;
    transient Collection<Map.Entry<K, V>> entries;
    transient Set<K> keySet;
    transient o000OOO keys;
    transient Collection<V> valuesCollection;

    public Synchronized$SynchronizedMultimap(o000OO0O o000oo0o, Object obj) {
        super(o000oo0o, obj);
    }

    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map;
        synchronized (this.mutex) {
            try {
                if (this.asMap == null) {
                    this.asMap = new Synchronized$SynchronizedAsMap(delegate().asMap(), this.mutex);
                }
                map = this.asMap;
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    public void clear() {
        synchronized (this.mutex) {
            delegate().clear();
        }
    }

    public boolean containsEntry(Object obj, Object obj2) {
        boolean containsEntry;
        synchronized (this.mutex) {
            containsEntry = delegate().containsEntry(obj, obj2);
        }
        return containsEntry;
    }

    public boolean containsKey(Object obj) {
        boolean containsKey;
        synchronized (this.mutex) {
            containsKey = delegate().containsKey(obj);
        }
        return containsKey;
    }

    public boolean containsValue(Object obj) {
        boolean containsValue;
        synchronized (this.mutex) {
            containsValue = delegate().containsValue(obj);
        }
        return containsValue;
    }

    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection;
        synchronized (this.mutex) {
            try {
                if (this.entries == null) {
                    this.entries = C4924OoooOoO.Wja3o2vx62(this.mutex, delegate().entries());
                }
                collection = this.entries;
            } catch (Throwable th) {
                throw th;
            }
        }
        return collection;
    }

    public boolean equals(Object obj) {
        boolean equals;
        if (obj == this) {
            return true;
        }
        synchronized (this.mutex) {
            equals = delegate().equals(obj);
        }
        return equals;
    }

    public Collection<V> get(K k) {
        Collection<V> Wja3o2vx62;
        synchronized (this.mutex) {
            Wja3o2vx62 = C4924OoooOoO.Wja3o2vx62(this.mutex, delegate().get(k));
        }
        return Wja3o2vx62;
    }

    public int hashCode() {
        int hashCode;
        synchronized (this.mutex) {
            hashCode = delegate().hashCode();
        }
        return hashCode;
    }

    public boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.mutex) {
            isEmpty = delegate().isEmpty();
        }
        return isEmpty;
    }

    public Set<K> keySet() {
        Set<K> set;
        synchronized (this.mutex) {
            try {
                if (this.keySet == null) {
                    this.keySet = C4924OoooOoO.HISPj7KHQ7(delegate().keySet(), this.mutex);
                }
                set = this.keySet;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    public o000OOO keys() {
        o000OOO o000ooo;
        synchronized (this.mutex) {
            try {
                if (this.keys == null) {
                    o000OOO keys2 = delegate().keys();
                    Object obj = this.mutex;
                    if (!(keys2 instanceof Synchronized$SynchronizedMultiset)) {
                        if (!(keys2 instanceof ImmutableMultiset)) {
                            keys2 = new Synchronized$SynchronizedMultiset(keys2, obj);
                        }
                    }
                    this.keys = keys2;
                }
                o000ooo = this.keys;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o000ooo;
    }

    public boolean put(K k, V v) {
        boolean put;
        synchronized (this.mutex) {
            put = delegate().put(k, v);
        }
        return put;
    }

    public boolean putAll(K k, Iterable<? extends V> iterable) {
        boolean putAll;
        synchronized (this.mutex) {
            putAll = delegate().putAll(k, iterable);
        }
        return putAll;
    }

    public boolean remove(Object obj, Object obj2) {
        boolean remove;
        synchronized (this.mutex) {
            remove = delegate().remove(obj, obj2);
        }
        return remove;
    }

    public Collection<V> removeAll(Object obj) {
        Collection<V> removeAll;
        synchronized (this.mutex) {
            removeAll = delegate().removeAll(obj);
        }
        return removeAll;
    }

    public Collection<V> replaceValues(K k, Iterable<? extends V> iterable) {
        Collection<V> replaceValues;
        synchronized (this.mutex) {
            replaceValues = delegate().replaceValues(k, iterable);
        }
        return replaceValues;
    }

    public int size() {
        int size;
        synchronized (this.mutex) {
            size = delegate().size();
        }
        return size;
    }

    public Collection<V> values() {
        Collection<V> collection;
        synchronized (this.mutex) {
            try {
                if (this.valuesCollection == null) {
                    this.valuesCollection = new Synchronized$SynchronizedCollection(delegate().values(), this.mutex);
                }
                collection = this.valuesCollection;
            } catch (Throwable th) {
                throw th;
            }
        }
        return collection;
    }

    public o000OO0O delegate() {
        return (o000OO0O) super.delegate();
    }

    public boolean putAll(o000OO0O o000oo0o) {
        boolean putAll;
        synchronized (this.mutex) {
            putAll = delegate().putAll(o000oo0o);
        }
        return putAll;
    }
}
