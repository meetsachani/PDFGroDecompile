package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class Multimaps$CustomMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {
    private static final long serialVersionUID = 0;
    transient C5382OooOo factory;

    public Multimaps$CustomMultimap(Map<K, Collection<V>> map, C5382OooOo oooOo) {
        super(map);
        oooOo.getClass();
        this.factory = oooOo;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Object readObject = objectInputStream.readObject();
        Objects.requireNonNull(readObject);
        this.factory = (C5382OooOo) readObject;
        Object readObject2 = objectInputStream.readObject();
        Objects.requireNonNull(readObject2);
        setMap((Map) readObject2);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.factory);
        objectOutputStream.writeObject(backingMap());
    }

    public Map<K, Collection<V>> createAsMap() {
        return createMaybeNavigableAsMap();
    }

    public Collection<V> createCollection() {
        return (Collection) this.factory.get();
    }

    public Set<K> createKeySet() {
        return createMaybeNavigableKeySet();
    }

    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return collection instanceof NavigableSet ? C4924OoooOoO.OooOo0O((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public Collection<V> wrapCollection(K k, Collection<V> collection) {
        return collection instanceof List ? wrapList(k, (List) collection, (C4891OooO0oo) null) : collection instanceof NavigableSet ? new OooOO0O(this, k, (NavigableSet) collection, (C4891OooO0oo) null) : collection instanceof SortedSet ? new OooOOO0(this, k, (SortedSet) collection, (C4891OooO0oo) null) : collection instanceof Set ? new C4892OooOO0o(this, k, (Set) collection) : new C4891OooO0oo(this, k, collection, (C4891OooO0oo) null);
    }
}
