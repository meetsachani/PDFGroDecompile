package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

class Sets$SetFromMap<E> extends AbstractSet<E> implements Serializable, Set<E> {
    private static final long serialVersionUID = 0;
    private final Map<E, Boolean> m;
    private transient Set<E> s;

    public Sets$SetFromMap(Map<E, Boolean> map) {
        C6887OooO0oo.OooOO0(map.isEmpty(), "Map is non-empty");
        this.m = map;
        this.s = map.keySet();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.s = this.m.keySet();
    }

    public boolean add(E e) {
        return this.m.put(e, Boolean.TRUE) == null;
    }

    public void clear() {
        this.m.clear();
    }

    public boolean contains(Object obj) {
        return this.m.containsKey(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return this.s.containsAll(collection);
    }

    public boolean equals(Object obj) {
        return this == obj || this.s.equals(obj);
    }

    public int hashCode() {
        return this.s.hashCode();
    }

    public boolean isEmpty() {
        return this.m.isEmpty();
    }

    public Iterator<E> iterator() {
        return this.s.iterator();
    }

    public boolean remove(Object obj) {
        return this.m.remove(obj) != null;
    }

    public boolean removeAll(Collection<?> collection) {
        return this.s.removeAll(collection);
    }

    public boolean retainAll(Collection<?> collection) {
        return this.s.retainAll(collection);
    }

    public int size() {
        return this.m.size();
    }

    public Object[] toArray() {
        return this.s.toArray();
    }

    public String toString() {
        return this.s.toString();
    }

    public <T> T[] toArray(T[] tArr) {
        return this.s.toArray(tArr);
    }
}
