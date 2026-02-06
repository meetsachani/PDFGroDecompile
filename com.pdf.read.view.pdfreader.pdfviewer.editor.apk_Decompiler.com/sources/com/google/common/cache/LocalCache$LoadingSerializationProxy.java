package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0Ooo0oo.C5401OooO00o;

final class LocalCache$LoadingSerializationProxy<K, V> extends LocalCache$ManualSerializationProxy<K, V> implements C5401OooO00o, Serializable {
    private static final long serialVersionUID = 1;
    transient C5401OooO00o autoDelegate;

    public LocalCache$LoadingSerializationProxy(R7N8DF4OVS r7n8df4ovs) {
        super(r7n8df4ovs);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        HISPj7KHQ7 recreateCacheBuilder = recreateCacheBuilder();
        Wja3o2vx62 wja3o2vx62 = this.loader;
        recreateCacheBuilder.HISPj7KHQ7();
        this.autoDelegate = new LocalCache$LocalLoadingCache(recreateCacheBuilder, wja3o2vx62);
    }

    private Object readResolve() {
        return this.autoDelegate;
    }

    public V apply(K k) {
        return this.autoDelegate.apply(k);
    }

    public V get(K k) throws ExecutionException {
        return this.autoDelegate.get(k);
    }

    public ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException {
        return this.autoDelegate.getAll(iterable);
    }

    public V getUnchecked(K k) {
        return this.autoDelegate.getUnchecked(k);
    }

    public void refresh(K k) {
        this.autoDelegate.refresh(k);
    }
}
