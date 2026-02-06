package com.bytedance.adsdk.vDE;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

abstract class sWS<K, V> {
    sWS<K, V>.vDE vDE;

    public final class Is<T> implements Iterator<T> {
        boolean EM = false;
        int Eq;
        final int Is;
        int vDE;

        public Is(int i) {
            this.Is = i;
            this.vDE = sWS.this.Is();
        }

        public boolean hasNext() {
            return this.Eq < this.vDE;
        }

        public T next() {
            if (hasNext()) {
                T Is2 = sWS.this.Is(this.Eq, this.Is);
                this.Eq++;
                this.EM = true;
                return Is2;
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            if (this.EM) {
                int i = this.Eq - 1;
                this.Eq = i;
                this.vDE--;
                this.EM = false;
                sWS.this.Is(i);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public final class vDE implements Set<K> {
        public vDE() {
        }

        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        public void clear() {
            sWS.this.Eq();
        }

        public boolean contains(Object obj) {
            return sWS.this.Is(obj) >= 0;
        }

        public boolean containsAll(Collection<?> collection) {
            return sWS.Is(sWS.this.vDE(), collection);
        }

        public boolean equals(Object obj) {
            return sWS.Is(this, obj);
        }

        public int hashCode() {
            int i = 0;
            for (int Is2 = sWS.this.Is() - 1; Is2 >= 0; Is2--) {
                Object Is3 = sWS.this.Is(Is2, 0);
                i += Is3 == null ? 0 : Is3.hashCode();
            }
            return i;
        }

        public boolean isEmpty() {
            return sWS.this.Is() == 0;
        }

        public Iterator<K> iterator() {
            return new Is(0);
        }

        public boolean remove(Object obj) {
            int Is2 = sWS.this.Is(obj);
            if (Is2 < 0) {
                return false;
            }
            sWS.this.Is(Is2);
            return true;
        }

        public boolean removeAll(Collection<?> collection) {
            return sWS.vDE(sWS.this.vDE(), collection);
        }

        public boolean retainAll(Collection<?> collection) {
            return sWS.Eq(sWS.this.vDE(), collection);
        }

        public int size() {
            return sWS.this.Is();
        }

        public Object[] toArray() {
            return sWS.this.vDE(0);
        }

        public <T> T[] toArray(T[] tArr) {
            return sWS.this.Is(tArr, 0);
        }
    }

    public static <K, V> boolean Eq(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
            }
        }
        return size != map.size();
    }

    public static <K, V> boolean Is(Map<K, V> map, Collection<?> collection) {
        for (Object containsKey : collection) {
            if (!map.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    public static <K, V> boolean vDE(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        for (Object remove : collection) {
            map.remove(remove);
        }
        return size != map.size();
    }

    public Set<K> EM() {
        if (this.vDE == null) {
            this.vDE = new vDE();
        }
        return this.vDE;
    }

    public abstract void Eq();

    public abstract int Is();

    public abstract int Is(Object obj);

    public abstract Object Is(int i, int i2);

    public abstract void Is(int i);

    public abstract Map<K, V> vDE();

    public <T> T[] Is(T[] tArr, int i) {
        int Is2 = Is();
        if (tArr.length < Is2) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), Is2);
        }
        for (int i2 = 0; i2 < Is2; i2++) {
            tArr[i2] = Is(i2, i);
        }
        if (tArr.length > Is2) {
            tArr[Is2] = null;
        }
        return tArr;
    }

    public Object[] vDE(int i) {
        int Is2 = Is();
        Object[] objArr = new Object[Is2];
        for (int i2 = 0; i2 < Is2; i2++) {
            objArr[i2] = Is(i2, i);
        }
        return objArr;
    }

    public static <T> boolean Is(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }
}
