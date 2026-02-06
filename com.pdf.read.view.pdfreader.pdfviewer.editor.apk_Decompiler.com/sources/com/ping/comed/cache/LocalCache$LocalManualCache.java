package com.ping.comed.cache;

import com.ping.comed.collect.C6997OoooOOo;
import com.ping.comed.collect.ImmutableMap;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.oO00OOO.OooO0o;
import oOOO0O0O.oO00OOOo.C7298OooO0oo;
import oOOO0O0O.oO00OOOo.HISPj7KHQ7;
import oOOO0O0O.oO00OOOo.OooO00o;
import oOOO0O0O.oO00OOOo.Wja3o2vx62;
import oOOO0O0O.oO00OOOo.cWbN6pumKk;
import oOOO0O0O.oO00OOOo.eyd3OXAZgV;

class LocalCache$LocalManualCache<K, V> implements eyd3OXAZgV, Serializable {
    private static final long serialVersionUID = 1;
    final R7N8DF4OVS localCache;

    public LocalCache$LocalManualCache(HISPj7KHQ7 hISPj7KHQ7) {
        this(new R7N8DF4OVS(hISPj7KHQ7, (Wja3o2vx62) null));
    }

    public ConcurrentMap<K, V> asMap() {
        return this.localCache;
    }

    public void cleanUp() {
        for (LocalCache$Segment cleanUp : this.localCache.o0000ooO) {
            cleanUp.cleanUp();
        }
    }

    public V get(K k, Callable<? extends V> callable) throws ExecutionException {
        callable.getClass();
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        C7298OooO0oo oooO0oo = new C7298OooO0oo(callable);
        r7n8df4ovs.getClass();
        k.getClass();
        int R7N8DF4OVS = r7n8df4ovs.R7N8DF4OVS(k);
        return r7n8df4ovs.OyIbF7L6XB(R7N8DF4OVS).get(k, R7N8DF4OVS, oooO0oo);
    }

    public ImmutableMap<K, V> getAllPresent(Iterable<?> iterable) {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        r7n8df4ovs.getClass();
        OooO0o oooO0o = C6997OoooOOo.HISPj7KHQ7;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        int i2 = 0;
        for (Object next : iterable) {
            Object obj = r7n8df4ovs.get(next);
            if (obj == null) {
                i2++;
            } else {
                linkedHashMap.put(next, obj);
                i++;
            }
        }
        Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.o0000OoO;
        wja3o2vx62.HISPj7KHQ7(i);
        wja3o2vx62.Wja3o2vx62(i2);
        return ImmutableMap.copyOf(linkedHashMap);
    }

    public V getIfPresent(Object obj) {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        r7n8df4ovs.getClass();
        obj.getClass();
        int R7N8DF4OVS = r7n8df4ovs.R7N8DF4OVS(obj);
        V v = r7n8df4ovs.OyIbF7L6XB(R7N8DF4OVS).get(obj, R7N8DF4OVS);
        Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.o0000OoO;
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

    public void invalidateAll() {
        this.localCache.clear();
    }

    public void put(K k, V v) {
        this.localCache.put(k, v);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        this.localCache.putAll(map);
    }

    public long size() {
        LocalCache$Segment[] localCache$SegmentArr = this.localCache.o0000ooO;
        long j = 0;
        for (LocalCache$Segment localCache$Segment : localCache$SegmentArr) {
            j += (long) localCache$Segment.count;
        }
        return j;
    }

    public cWbN6pumKk stats() {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7();
        hISPj7KHQ7.cWbN6pumKk(this.localCache.o0000OoO);
        for (LocalCache$Segment localCache$Segment : this.localCache.o0000ooO) {
            hISPj7KHQ7.cWbN6pumKk(localCache$Segment.statsCounter);
        }
        return hISPj7KHQ7.R7N8DF4OVS();
    }

    public Object writeReplace() {
        return new LocalCache$ManualSerializationProxy(this.localCache);
    }

    private LocalCache$LocalManualCache(R7N8DF4OVS r7n8df4ovs) {
        this.localCache = r7n8df4ovs;
    }

    public void invalidateAll(Iterable<?> iterable) {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        r7n8df4ovs.getClass();
        for (Object remove : iterable) {
            r7n8df4ovs.remove(remove);
        }
    }

    public /* synthetic */ LocalCache$LocalManualCache(R7N8DF4OVS r7n8df4ovs, OooO00o oooO00o) {
        this(r7n8df4ovs);
    }
}
