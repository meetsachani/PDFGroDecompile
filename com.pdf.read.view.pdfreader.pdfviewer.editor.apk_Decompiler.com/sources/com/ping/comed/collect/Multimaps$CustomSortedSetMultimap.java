package com.ping.comed.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedSet;
import oOOO0O0O.oO00OOO.OooOOOO;

class Multimaps$CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {
    private static final long serialVersionUID = 0;
    transient OooOOOO factory;
    transient Comparator<? super V> valueComparator;

    public Multimaps$CustomSortedSetMultimap(Map<K, Collection<V>> map, OooOOOO oooOOOO) {
        super(map);
        oooOOOO.getClass();
        this.factory = oooOOOO;
        this.valueComparator = ((SortedSet) oooOOOO.get()).comparator();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        OooOOOO oooOOOO = (OooOOOO) objectInputStream.readObject();
        this.factory = oooOOOO;
        this.valueComparator = ((SortedSet) oooOOOO.get()).comparator();
        setMap((Map) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.factory);
        objectOutputStream.writeObject(backingMap());
    }

    public Comparator<? super V> valueComparator() {
        return this.valueComparator;
    }

    public SortedSet<V> createCollection() {
        return (SortedSet) this.factory.get();
    }
}
