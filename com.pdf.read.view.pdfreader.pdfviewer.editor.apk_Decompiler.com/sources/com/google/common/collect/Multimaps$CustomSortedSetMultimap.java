package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

class Multimaps$CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {
    private static final long serialVersionUID = 0;
    transient C5382OooOo factory;
    transient Comparator<? super V> valueComparator;

    public Multimaps$CustomSortedSetMultimap(Map<K, Collection<V>> map, C5382OooOo oooOo) {
        super(map);
        oooOo.getClass();
        this.factory = oooOo;
        this.valueComparator = ((SortedSet) oooOo.get()).comparator();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Object readObject = objectInputStream.readObject();
        Objects.requireNonNull(readObject);
        C5382OooOo oooOo = (C5382OooOo) readObject;
        this.factory = oooOo;
        this.valueComparator = ((SortedSet) oooOo.get()).comparator();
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

    public Set<K> createKeySet() {
        return createMaybeNavigableKeySet();
    }

    public Comparator<? super V> valueComparator() {
        return this.valueComparator;
    }

    public SortedSet<V> createCollection() {
        return (SortedSet) this.factory.get();
    }
}
