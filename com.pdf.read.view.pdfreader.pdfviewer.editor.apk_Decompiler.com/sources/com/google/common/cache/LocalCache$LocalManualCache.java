package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0Ooo0oo.C5399HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oo.C5402OooO0O0;
import oOOO0O0O.o0Ooo0oo.C5410OooOO0O;
import oOOO0O0O.o0Ooo0oo.C5432SJowARcXwM;
import oOOO0O0O.o0Ooo0oo.C5433Wja3o2vx62;
import oOOO0O0O.o0Ooo0oo.C5435eyd3OXAZgV;

class LocalCache$LocalManualCache<K, V> implements C5435eyd3OXAZgV, Serializable {
    private static final long serialVersionUID = 1;
    final R7N8DF4OVS localCache;

    public /* synthetic */ LocalCache$LocalManualCache(R7N8DF4OVS r7n8df4ovs, C5402OooO0O0 oooO0O0) {
        this(r7n8df4ovs);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use ManualSerializationProxy");
    }

    public ConcurrentMap<K, V> asMap() {
        return this.localCache;
    }

    public void cleanUp() {
        for (LocalCache$Segment cleanUp : this.localCache.o0000OOO) {
            cleanUp.cleanUp();
        }
    }

    public V get(K k, Callable<? extends V> callable) throws ExecutionException {
        callable.getClass();
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        C5410OooOO0O oooOO0O = new C5410OooOO0O(callable);
        r7n8df4ovs.getClass();
        k.getClass();
        int cWbN6pumKk = r7n8df4ovs.cWbN6pumKk(k);
        return r7n8df4ovs.OooO00o(cWbN6pumKk).get(k, cWbN6pumKk, oooOO0O);
    }

    public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        r7n8df4ovs.getClass();
        Oooo000 builder = ImmutableMap.builder();
        int i = 0;
        int i2 = 0;
        for (Object next : iterable) {
            Object obj = r7n8df4ovs.get(next);
            if (obj == null) {
                i2++;
            } else {
                builder.R7N8DF4OVS(next, obj);
                i++;
            }
        }
        C5433Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.o000;
        wja3o2vx62.HISPj7KHQ7(i);
        wja3o2vx62.Wja3o2vx62(i2);
        return builder.Wja3o2vx62();
    }

    public V getIfPresent(Object obj) {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        r7n8df4ovs.getClass();
        obj.getClass();
        int cWbN6pumKk = r7n8df4ovs.cWbN6pumKk(obj);
        V v = r7n8df4ovs.OooO00o(cWbN6pumKk).get(obj, cWbN6pumKk);
        C5433Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.o000;
        if (v == null) {
            wja3o2vx62.Wja3o2vx62(1);
        } else {
            wja3o2vx62.HISPj7KHQ7(1);
        }
        return v;
    }

    public void invalidate(Object obj) {
        obj.getClass();
        this.localCache.remove(obj);
    }

    public void invalidateAll(Iterable<?> iterable) {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        r7n8df4ovs.getClass();
        for (Object remove : iterable) {
            r7n8df4ovs.remove(remove);
        }
    }

    public void put(K k, V v) {
        this.localCache.put(k, v);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        this.localCache.putAll(map);
    }

    public long size() {
        long j = 0;
        for (LocalCache$Segment localCache$Segment : this.localCache.o0000OOO) {
            j += (long) Math.max(0, localCache$Segment.count);
        }
        return j;
    }

    public C5432SJowARcXwM stats() {
        C5399HISPj7KHQ7 hISPj7KHQ7 = new C5399HISPj7KHQ7();
        hISPj7KHQ7.cWbN6pumKk(this.localCache.o000);
        for (LocalCache$Segment localCache$Segment : this.localCache.o0000OOO) {
            hISPj7KHQ7.cWbN6pumKk(localCache$Segment.statsCounter);
        }
        return hISPj7KHQ7.R7N8DF4OVS();
    }

    public Object writeReplace() {
        return new LocalCache$ManualSerializationProxy(this.localCache);
    }

    public LocalCache$LocalManualCache(HISPj7KHQ7 hISPj7KHQ7) {
        this(new R7N8DF4OVS(hISPj7KHQ7, (Wja3o2vx62) null));
    }

    private LocalCache$LocalManualCache(R7N8DF4OVS r7n8df4ovs) {
        this.localCache = r7n8df4ovs;
    }

    public void invalidateAll() {
        this.localCache.clear();
    }
}
