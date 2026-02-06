package com.google.common.collect;

import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

final class Synchronized$SynchronizedNavigableMap<K, V> extends Synchronized$SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
    private static final long serialVersionUID = 0;
    transient NavigableSet<K> descendingKeySet;
    transient NavigableMap<K, V> descendingMap;
    transient NavigableSet<K> navigableKeySet;

    public Synchronized$SynchronizedNavigableMap(NavigableMap<K, V> navigableMap, Object obj) {
        super(navigableMap, obj);
    }

    public Map.Entry<K, V> ceilingEntry(K k) {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().ceilingEntry(k), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public K ceilingKey(K k) {
        K ceilingKey;
        synchronized (this.mutex) {
            ceilingKey = delegate().ceilingKey(k);
        }
        return ceilingKey;
    }

    public NavigableSet<K> descendingKeySet() {
        synchronized (this.mutex) {
            try {
                NavigableSet<K> navigableSet = this.descendingKeySet;
                if (navigableSet != null) {
                    return navigableSet;
                }
                Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().descendingKeySet(), this.mutex);
                this.descendingKeySet = synchronized$SynchronizedNavigableSet;
                return synchronized$SynchronizedNavigableSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public NavigableMap<K, V> descendingMap() {
        synchronized (this.mutex) {
            try {
                NavigableMap<K, V> navigableMap = this.descendingMap;
                if (navigableMap != null) {
                    return navigableMap;
                }
                Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().descendingMap(), this.mutex);
                this.descendingMap = synchronized$SynchronizedNavigableMap;
                return synchronized$SynchronizedNavigableMap;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Map.Entry<K, V> firstEntry() {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().firstEntry(), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public Map.Entry<K, V> floorEntry(K k) {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().floorEntry(k), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public K floorKey(K k) {
        K floorKey;
        synchronized (this.mutex) {
            floorKey = delegate().floorKey(k);
        }
        return floorKey;
    }

    public NavigableMap<K, V> headMap(K k, boolean z) {
        Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().headMap(k, z), this.mutex);
        }
        return synchronized$SynchronizedNavigableMap;
    }

    public Map.Entry<K, V> higherEntry(K k) {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().higherEntry(k), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public K higherKey(K k) {
        K higherKey;
        synchronized (this.mutex) {
            higherKey = delegate().higherKey(k);
        }
        return higherKey;
    }

    public Set<K> keySet() {
        return navigableKeySet();
    }

    public Map.Entry<K, V> lastEntry() {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().lastEntry(), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public Map.Entry<K, V> lowerEntry(K k) {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().lowerEntry(k), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public K lowerKey(K k) {
        K lowerKey;
        synchronized (this.mutex) {
            lowerKey = delegate().lowerKey(k);
        }
        return lowerKey;
    }

    public NavigableSet<K> navigableKeySet() {
        synchronized (this.mutex) {
            try {
                NavigableSet<K> navigableSet = this.navigableKeySet;
                if (navigableSet != null) {
                    return navigableSet;
                }
                Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().navigableKeySet(), this.mutex);
                this.navigableKeySet = synchronized$SynchronizedNavigableSet;
                return synchronized$SynchronizedNavigableSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Map.Entry<K, V> pollFirstEntry() {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().pollFirstEntry(), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public Map.Entry<K, V> pollLastEntry() {
        Map.Entry<K, V> eyd3OXAZgV;
        synchronized (this.mutex) {
            eyd3OXAZgV = C4924OoooOoO.eyd3OXAZgV(delegate().pollLastEntry(), this.mutex);
        }
        return eyd3OXAZgV;
    }

    public NavigableMap<K, V> subMap(K k, boolean z, K k2, boolean z2) {
        Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().subMap(k, z, k2, z2), this.mutex);
        }
        return synchronized$SynchronizedNavigableMap;
    }

    public NavigableMap<K, V> tailMap(K k, boolean z) {
        Synchronized$SynchronizedNavigableMap synchronized$SynchronizedNavigableMap;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableMap = new Synchronized$SynchronizedNavigableMap(delegate().tailMap(k, z), this.mutex);
        }
        return synchronized$SynchronizedNavigableMap;
    }

    public NavigableMap<K, V> delegate() {
        return (NavigableMap) super.delegate();
    }

    public SortedMap<K, V> headMap(K k) {
        return headMap(k, false);
    }

    public SortedMap<K, V> subMap(K k, K k2) {
        return subMap(k, true, k2, false);
    }

    public SortedMap<K, V> tailMap(K k) {
        return tailMap(k, true);
    }
}
