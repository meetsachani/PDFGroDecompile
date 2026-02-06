package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;

final class Synchronized$SynchronizedAsMapValues<V> extends Synchronized$SynchronizedCollection<Collection<V>> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedAsMapValues(Collection<Collection<V>> collection, Object obj) {
        super(collection, obj);
    }

    public Iterator<Collection<V>> iterator() {
        return new oo000o(this, super.iterator(), 2);
    }
}
