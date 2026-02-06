package com.ping.comed.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO00OOO.OooOOOO;

class Multimaps$CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {
    private static final long serialVersionUID = 0;
    transient OooOOOO factory;

    public Multimaps$CustomListMultimap(Map<K, Collection<V>> map, OooOOOO oooOOOO) {
        super(map);
        oooOOOO.getClass();
        this.factory = oooOOOO;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.factory = (OooOOOO) objectInputStream.readObject();
        setMap((Map) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.factory);
        objectOutputStream.writeObject(backingMap());
    }

    public List<V> createCollection() {
        return (List) this.factory.get();
    }
}
