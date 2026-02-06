package com.google.common.cache;

import com.google.common.util.concurrent.UncheckedExecutionException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.o0Ooo0oo.C5401OooO00o;
import oOOO0O0O.o0Ooo0oo.C5402OooO0O0;

class LocalCache$LocalLoadingCache<K, V> extends LocalCache$LocalManualCache<K, V> implements C5401OooO00o {
    private static final long serialVersionUID = 1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LocalCache$LocalLoadingCache(HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        super(new R7N8DF4OVS(hISPj7KHQ7, wja3o2vx62), (C5402OooO0O0) null);
        wja3o2vx62.getClass();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use LoadingSerializationProxy");
    }

    public final V apply(K k) {
        return getUnchecked(k);
    }

    public V get(K k) throws ExecutionException {
        R7N8DF4OVS r7n8df4ovs = this.localCache;
        Wja3o2vx62 wja3o2vx62 = r7n8df4ovs.o000O000;
        k.getClass();
        int cWbN6pumKk = r7n8df4ovs.cWbN6pumKk(k);
        return r7n8df4ovs.OooO00o(cWbN6pumKk).get(k, cWbN6pumKk, wja3o2vx62);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:23|24|(2:27|25)|39) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r11 = r4.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007f, code lost:
        if (r11.hasNext() != false) goto L_0x0081;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0081, code lost:
        r4 = r11.next();
        r6 = r6 - 1;
        r4.getClass();
        r7 = r0.cWbN6pumKk(r4);
        r3.put(r4, r0.OooO00o(r7).get(r4, r7, r1));
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0077 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.common.collect.ImmutableMap<K, V> getAll(java.lang.Iterable<? extends K> r11) throws java.util.concurrent.ExecutionException {
        /*
            r10 = this;
            com.google.common.cache.R7N8DF4OVS r0 = r10.localCache
            com.google.common.cache.Wja3o2vx62 r1 = r0.o000O000
            oOOO0O0O.o0Ooo0oo.Wja3o2vx62 r2 = r0.o000
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            java.util.Iterator r11 = r11.iterator()
            r5 = 0
            r6 = r5
        L_0x0016:
            boolean r7 = r11.hasNext()
            if (r7 == 0) goto L_0x0038
            java.lang.Object r7 = r11.next()
            java.lang.Object r8 = r0.get(r7)
            boolean r9 = r3.containsKey(r7)
            if (r9 != 0) goto L_0x0016
            r3.put(r7, r8)
            if (r8 != 0) goto L_0x0035
            int r6 = r6 + 1
            r4.add(r7)
            goto L_0x0016
        L_0x0035:
            int r5 = r5 + 1
            goto L_0x0016
        L_0x0038:
            boolean r11 = r4.isEmpty()     // Catch:{ all -> 0x005e }
            if (r11 != 0) goto L_0x009a
            java.util.Set r11 = java.util.Collections.unmodifiableSet(r4)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            java.util.Map r11 = r0.OyIbF7L6XB(r11, r1)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            java.util.Iterator r7 = r4.iterator()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
        L_0x004a:
            boolean r8 = r7.hasNext()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            if (r8 == 0) goto L_0x009a
            java.lang.Object r8 = r7.next()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            java.lang.Object r9 = r11.get(r8)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            if (r9 == 0) goto L_0x0060
            r3.put(r8, r9)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            goto L_0x004a
        L_0x005e:
            r11 = move-exception
            goto L_0x00a5
        L_0x0060:
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r11 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            r7.<init>()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            java.lang.String r9 = "loadAll failed to return a value for "
            r7.append(r9)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            r7.append(r8)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            java.lang.String r7 = r7.toString()     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            r11.<init>(r7)     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
            throw r11     // Catch:{ CacheLoader$UnsupportedLoadingOperationException -> 0x0077 }
        L_0x0077:
            java.util.Iterator r11 = r4.iterator()     // Catch:{ all -> 0x005e }
        L_0x007b:
            boolean r4 = r11.hasNext()     // Catch:{ all -> 0x005e }
            if (r4 == 0) goto L_0x009a
            java.lang.Object r4 = r11.next()     // Catch:{ all -> 0x005e }
            int r6 = r6 + -1
            r4.getClass()     // Catch:{ all -> 0x005e }
            int r7 = r0.cWbN6pumKk(r4)     // Catch:{ all -> 0x005e }
            com.google.common.cache.LocalCache$Segment r8 = r0.OooO00o(r7)     // Catch:{ all -> 0x005e }
            java.lang.Object r7 = r8.get(r4, r7, r1)     // Catch:{ all -> 0x005e }
            r3.put(r4, r7)     // Catch:{ all -> 0x005e }
            goto L_0x007b
        L_0x009a:
            com.google.common.collect.ImmutableMap r11 = com.google.common.collect.ImmutableMap.copyOf(r3)     // Catch:{ all -> 0x005e }
            r2.HISPj7KHQ7(r5)
            r2.Wja3o2vx62(r6)
            return r11
        L_0x00a5:
            r2.HISPj7KHQ7(r5)
            r2.Wja3o2vx62(r6)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache$LocalLoadingCache.getAll(java.lang.Iterable):com.google.common.collect.ImmutableMap");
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
        int cWbN6pumKk = r7n8df4ovs.cWbN6pumKk(k);
        r7n8df4ovs.OooO00o(cWbN6pumKk).refresh(k, cWbN6pumKk, r7n8df4ovs.o000O000, false);
    }

    public Object writeReplace() {
        return new LocalCache$LoadingSerializationProxy(this.localCache);
    }
}
