package com.ping.comed.collect;

import java.util.Collection;
import java.util.Iterator;

class Synchronized$SynchronizedAsMapValues<V> extends Synchronized$SynchronizedCollection<Collection<V>> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedAsMapValues(Collection<Collection<V>> collection, Object obj) {
        super(collection, obj);
    }

    public Iterator<Collection<V>> iterator() {
        return new C7013o0ooOO0(this, super.iterator(), 1);
    }
}
