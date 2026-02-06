package com.ping.comed.cache;

import com.ping.comed.util.concurrent.UncheckedExecutionException;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.oO00OOOo.OooO00o;
import oOOO0O0O.oO00OOOo.OyIbF7L6XB;

class LocalCache$LocalLoadingCache<K, V> extends LocalCache$LocalManualCache<K, V> implements OyIbF7L6XB {
    private static final long serialVersionUID = 1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LocalCache$LocalLoadingCache(HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        super(new R7N8DF4OVS(hISPj7KHQ7, wja3o2vx62), (OooO00o) null);
        wja3o2vx62.getClass();
    }

    public final V apply(K k) {
        return getUnchecked(k);
    }

    public V get(K k) throws ExecutionException {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.o0000OO;
        k.getClass();
        int R7N8DF4OVS = r7n8df4ovs.R7N8DF4OVS(k);
        return r7n8df4ovs.OyIbF7L6XB(R7N8DF4OVS).get(k, R7N8DF4OVS, wja3o2vx62);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:23|24|(2:27|25)|39) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r11 = r4.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007d, code lost:
        if (r11.hasNext() != false) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
        r4 = r11.next();
        r5 = r5 - 1;
        r4.getClass();
        r7 = r0.R7N8DF4OVS(r4);
        r3.put(r4, r0.OyIbF7L6XB(r7).get(r4, r7, r1));
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0075 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.ping.comed.collect.ImmutableMap<K, V> getAll(java.lang.Iterable<? extends K> r11) throws java.util.concurrent.ExecutionException {
        /*
            r10 = this;
            com.ping.comed.cache.R7N8DF4OVS r0 = r10.localCache
            com.ping.comed.cache.Wja3o2vx62 r1 = r0.o0000OO
            oOOO0O0O.oO00OOOo.Wja3o2vx62 r2 = r0.o0000OoO
            oOOO0O0O.oO00OOO.OooO0o r3 = com.ping.comed.collect.C6997OoooOOo.HISPj7KHQ7
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            java.util.Iterator r11 = r11.iterator()
            r5 = 0
            r6 = r5
        L_0x0018:
            boolean r7 = r11.hasNext()
            if (r7 == 0) goto L_0x003a
            java.lang.Object r7 = r11.next()
            java.lang.Object r8 = r0.get(r7)
            boolean r9 = r3.containsKey(r7)
            if (r9 != 0) goto L_0x0018
            r3.put(r7, r8)
            if (r8 != 0) goto L_0x0037
            int r5 = r5 + 1
            r4.add(r7)
            goto L_0x0018
        L_0x0037:
            int r6 = r6 + 1
            goto L_0x0018
        L_0x003a:
            boolean r11 = r4.isEmpty()     // Catch:{ all -> 0x005c }
            if (r11 != 0) goto L_0x0098
            java.util.Map r11 = r0.SJowARcXwM(r4, r1)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            java.util.Iterator r7 = r4.iterator()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
        L_0x0048:
            boolean r8 = r7.hasNext()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            if (r8 == 0) goto L_0x0098
            java.lang.Object r8 = r7.next()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            java.lang.Object r9 = r11.get(r8)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            if (r9 == 0) goto L_0x005e
            r3.put(r8, r9)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            goto L_0x0048
        L_0x005c:
            r11 = move-exception
            goto L_0x00a3
        L_0x005e:
            com.ping.comed.cache.CacheLoader$InvalidCacheLoadException r11 = new com.ping.comed.cache.CacheLoader$InvalidCacheLoadException     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            r7.<init>()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            java.lang.String r9 = "loadAll failed to return a value for "
            r7.append(r9)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            r7.append(r8)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            java.lang.String r7 = r7.toString()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            r11.<init>(r7)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
            throw r11     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0075 }
        L_0x0075:
            java.util.Iterator r11 = r4.iterator()     // Catch:{ all -> 0x005c }
        L_0x0079:
            boolean r4 = r11.hasNext()     // Catch:{ all -> 0x005c }
            if (r4 == 0) goto L_0x0098
            java.lang.Object r4 = r11.next()     // Catch:{ all -> 0x005c }
            int r5 = r5 + -1
            r4.getClass()     // Catch:{ all -> 0x005c }
            int r7 = r0.R7N8DF4OVS(r4)     // Catch:{ all -> 0x005c }
            com.ping.comed.cache.LocalCache$Segment r8 = r0.OyIbF7L6XB(r7)     // Catch:{ all -> 0x005c }
            java.lang.Object r7 = r8.get(r4, r7, r1)     // Catch:{ all -> 0x005c }
            r3.put(r4, r7)     // Catch:{ all -> 0x005c }
            goto L_0x0079
        L_0x0098:
            com.ping.comed.collect.ImmutableMap r11 = com.ping.comed.collect.ImmutableMap.copyOf(r3)     // Catch:{ all -> 0x005c }
            r2.HISPj7KHQ7(r6)
            r2.Wja3o2vx62(r5)
            return r11
        L_0x00a3:
            r2.HISPj7KHQ7(r6)
            r2.Wja3o2vx62(r5)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.LocalCache$LocalLoadingCache.getAll(java.lang.Iterable):com.ping.comed.collect.ImmutableMap");
    }

    public V getUnchecked(K k) {
        try {
            return get(k);
        } catch (ExecutionException e) {
            throw new UncheckedExecutionException(e.getCause());
        }
    }

    public void refresh(K k) {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        r7n8df4ovs.getClass();
        k.getClass();
        int R7N8DF4OVS = r7n8df4ovs.R7N8DF4OVS(k);
        r7n8df4ovs.OyIbF7L6XB(R7N8DF4OVS).refresh(k, R7N8DF4OVS, r7n8df4ovs.o0000OO, false);
    }

    public Object writeReplace() {
        return new LocalCache$LoadingSerializationProxy(this.localCache);
    }
}
