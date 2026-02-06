package com.google.common.cache;

import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.cWbN6pumKk;
import com.google.j2objc.annotations.Weak;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import oOOO0O0O.o0Ooo0oo.C5409OooOO0;
import oOOO0O0O.o0Ooo0oo.C5417OooOOo0;
import oOOO0O0O.o0Ooo0oo.C5426OooOoOO;
import oOOO0O0O.o0Ooo0oo.C5433Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

class LocalCache$Segment<K, V> extends ReentrantLock {
    final Queue<C5426OooOoOO> accessQueue;
    volatile int count;
    final ReferenceQueue<K> keyReferenceQueue;
    @Weak
    final R7N8DF4OVS map;
    final long maxSegmentWeight;
    int modCount;
    final AtomicInteger readCount = new AtomicInteger();
    final Queue<C5426OooOoOO> recencyQueue;
    final C5433Wja3o2vx62 statsCounter;
    volatile AtomicReferenceArray<C5426OooOoOO> table;
    int threshold;
    long totalWeight;
    final ReferenceQueue<V> valueReferenceQueue;
    final Queue<C5426OooOoOO> writeQueue;

    public LocalCache$Segment(R7N8DF4OVS r7n8df4ovs, int i, long j, C5433Wja3o2vx62 wja3o2vx62) {
        this.map = r7n8df4ovs;
        this.maxSegmentWeight = j;
        wja3o2vx62.getClass();
        this.statsCounter = wja3o2vx62;
        initTable(newEntryArray(i));
        LocalCache$Strength localCache$Strength = r7n8df4ovs.o0000OoO;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        ReferenceQueue<V> referenceQueue = null;
        this.keyReferenceQueue = localCache$Strength != localCache$Strength2 ? new ReferenceQueue<>() : null;
        this.valueReferenceQueue = r7n8df4ovs.o0000o0 != localCache$Strength2 ? new ReferenceQueue<>() : referenceQueue;
        this.recencyQueue = (r7n8df4ovs.BsUTWEAMAI() || r7n8df4ovs.DxDJysLV5r()) ? new ConcurrentLinkedQueue<>() : R7N8DF4OVS.o000O00;
        this.writeQueue = r7n8df4ovs.R7N8DF4OVS() ? new eyd3OXAZgV(1) : R7N8DF4OVS.o000O00;
        this.accessQueue = (r7n8df4ovs.BsUTWEAMAI() || r7n8df4ovs.DxDJysLV5r()) ? new eyd3OXAZgV(0) : R7N8DF4OVS.o000O00;
    }

    /* access modifiers changed from: private */
    public void lambda$loadAsync$0(Object obj, int i, C5409OooOO0 oooOO0, C5537OooOoOO oooOoOO) {
        try {
            getAndRecordStats(obj, i, oooOO0, oooOoOO);
        } catch (Throwable th) {
            R7N8DF4OVS.o000O0O.log(Level.WARNING, "Exception thrown during refresh", th);
            oooOO0.o0000OO.OooOOO(th);
        }
    }

    public void cleanUp() {
        runLockedCleanup(this.map.o0000oo0.HISPj7KHQ7());
        runUnlockedCleanup();
    }

    public void clear() {
        RemovalCause removalCause;
        if (this.count != 0) {
            lock();
            try {
                preWriteCleanup(this.map.o0000oo0.HISPj7KHQ7());
                AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
                for (int i = 0; i < atomicReferenceArray.length(); i++) {
                    for (C5426OooOoOO oooOoOO = atomicReferenceArray.get(i); oooOoOO != null; oooOoOO = oooOoOO.getNext()) {
                        if (oooOoOO.getValueReference().isActive()) {
                            Object key = oooOoOO.getKey();
                            Object obj = oooOoOO.getValueReference().get();
                            if (key != null) {
                                if (obj != null) {
                                    removalCause = RemovalCause.EXPLICIT;
                                    enqueueNotification(key, oooOoOO.getHash(), obj, oooOoOO.getValueReference().DxDJysLV5r(), removalCause);
                                }
                            }
                            removalCause = RemovalCause.COLLECTED;
                            enqueueNotification(key, oooOoOO.getHash(), obj, oooOoOO.getValueReference().DxDJysLV5r(), removalCause);
                        }
                    }
                }
                for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                    atomicReferenceArray.set(i2, (Object) null);
                }
                clearReferenceQueues();
                this.writeQueue.clear();
                this.accessQueue.clear();
                this.readCount.set(0);
                this.modCount++;
                this.count = 0;
                unlock();
                postWriteCleanup();
            } catch (Throwable th) {
                unlock();
                postWriteCleanup();
                throw th;
            }
        }
    }

    public void clearKeyReferenceQueue() {
        do {
        } while (this.keyReferenceQueue.poll() != null);
    }

    public void clearReferenceQueues() {
        LocalCache$Strength localCache$Strength = this.map.o0000OoO;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            clearKeyReferenceQueue();
        }
        if (this.map.o0000o0 != localCache$Strength2) {
            clearValueReferenceQueue();
        }
    }

    public void clearValueReferenceQueue() {
        do {
        } while (this.valueReferenceQueue.poll() != null);
    }

    public boolean containsKey(Object obj, int i) {
        try {
            boolean z = false;
            if (this.count != 0) {
                C5426OooOoOO liveEntry = getLiveEntry(obj, i, this.map.o0000oo0.HISPj7KHQ7());
                if (liveEntry == null) {
                    return false;
                }
                if (liveEntry.getValueReference().get() != null) {
                    z = true;
                }
                postReadCleanup();
                return z;
            }
            postReadCleanup();
            return false;
        } finally {
            postReadCleanup();
        }
    }

    /* JADX INFO: finally extract failed */
    public boolean containsValue(Object obj) {
        try {
            if (this.count != 0) {
                long HISPj7KHQ7 = this.map.o0000oo0.HISPj7KHQ7();
                AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
                int length = atomicReferenceArray.length();
                for (int i = 0; i < length; i++) {
                    for (C5426OooOoOO oooOoOO = atomicReferenceArray.get(i); oooOoOO != null; oooOoOO = oooOoOO.getNext()) {
                        Object liveValue = getLiveValue(oooOoOO, HISPj7KHQ7);
                        if (liveValue != null) {
                            if (this.map.o0000Oo.equivalent(obj, liveValue)) {
                                postReadCleanup();
                                return true;
                            }
                        }
                    }
                }
            }
            postReadCleanup();
            return false;
        } catch (Throwable th) {
            postReadCleanup();
            throw th;
        }
    }

    public C5426OooOoOO copyEntry(C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2) {
        Object key = oooOoOO.getKey();
        if (key == null) {
            return null;
        }
        C5417OooOOo0 valueReference = oooOoOO.getValueReference();
        Object obj = valueReference.get();
        if (obj == null && valueReference.isActive()) {
            return null;
        }
        C5426OooOoOO copyEntry = this.map.o0000ooO.copyEntry(this, oooOoOO, oooOoOO2, key);
        copyEntry.setValueReference(valueReference.BsUTWEAMAI(this.valueReferenceQueue, obj, copyEntry));
        return copyEntry;
    }

    public void drainKeyReferenceQueue() {
        int i = 0;
        do {
            Reference<? extends K> poll = this.keyReferenceQueue.poll();
            if (poll != null) {
                C5426OooOoOO oooOoOO = (C5426OooOoOO) poll;
                R7N8DF4OVS r7n8df4ovs = this.map;
                r7n8df4ovs.getClass();
                int hash = oooOoOO.getHash();
                r7n8df4ovs.OooO00o(hash).reclaimKey(oooOoOO, hash);
                i++;
            } else {
                return;
            }
        } while (i != 16);
    }

    public void drainRecencyQueue() {
        while (true) {
            C5426OooOoOO poll = this.recencyQueue.poll();
            if (poll == null) {
                return;
            }
            if (this.accessQueue.contains(poll)) {
                this.accessQueue.add(poll);
            }
        }
    }

    public void drainReferenceQueues() {
        LocalCache$Strength localCache$Strength = this.map.o0000OoO;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            drainKeyReferenceQueue();
        }
        if (this.map.o0000o0 != localCache$Strength2) {
            drainValueReferenceQueue();
        }
    }

    public void drainValueReferenceQueue() {
        int i = 0;
        do {
            Reference<? extends V> poll = this.valueReferenceQueue.poll();
            if (poll != null) {
                C5417OooOOo0 oooOOo0 = (C5417OooOOo0) poll;
                R7N8DF4OVS r7n8df4ovs = this.map;
                r7n8df4ovs.getClass();
                C5426OooOoOO HISPj7KHQ7 = oooOOo0.HISPj7KHQ7();
                int hash = HISPj7KHQ7.getHash();
                r7n8df4ovs.OooO00o(hash).reclaimValue(HISPj7KHQ7.getKey(), hash, oooOOo0);
                i++;
            } else {
                return;
            }
        } while (i != 16);
    }

    public void enqueueNotification(K k, int i, V v, int i2, RemovalCause removalCause) {
        this.totalWeight -= (long) i2;
        if (removalCause.wasEvicted()) {
            this.statsCounter.eyd3OXAZgV();
        }
        if (this.map.o0000oOO != R7N8DF4OVS.o000O00) {
            this.map.o0000oOO.offer(RemovalNotification.create(k, v, removalCause));
        }
    }

    public void evictEntries(C5426OooOoOO oooOoOO) {
        if (this.map.DxDJysLV5r()) {
            drainRecencyQueue();
            if (((long) oooOoOO.getValueReference().DxDJysLV5r()) <= this.maxSegmentWeight || removeEntry(oooOoOO, oooOoOO.getHash(), RemovalCause.SIZE)) {
                while (this.totalWeight > this.maxSegmentWeight) {
                    C5426OooOoOO nextEvictable = getNextEvictable();
                    if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                        throw new AssertionError();
                    }
                }
                return;
            }
            throw new AssertionError();
        }
    }

    public void expand() {
        AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
        int length = atomicReferenceArray.length();
        if (length < 1073741824) {
            int i = this.count;
            AtomicReferenceArray<C5426OooOoOO> newEntryArray = newEntryArray(length << 1);
            this.threshold = (newEntryArray.length() * 3) / 4;
            int length2 = newEntryArray.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                C5426OooOoOO oooOoOO = atomicReferenceArray.get(i2);
                if (oooOoOO != null) {
                    C5426OooOoOO next = oooOoOO.getNext();
                    int hash = oooOoOO.getHash() & length2;
                    if (next == null) {
                        newEntryArray.set(hash, oooOoOO);
                    } else {
                        C5426OooOoOO oooOoOO2 = oooOoOO;
                        while (next != null) {
                            int hash2 = next.getHash() & length2;
                            if (hash2 != hash) {
                                oooOoOO2 = next;
                                hash = hash2;
                            }
                            next = next.getNext();
                        }
                        newEntryArray.set(hash, oooOoOO2);
                        while (oooOoOO != oooOoOO2) {
                            int hash3 = oooOoOO.getHash() & length2;
                            C5426OooOoOO copyEntry = copyEntry(oooOoOO, newEntryArray.get(hash3));
                            if (copyEntry != null) {
                                newEntryArray.set(hash3, copyEntry);
                            } else {
                                removeCollectedEntry(oooOoOO);
                                i--;
                            }
                            oooOoOO = oooOoOO.getNext();
                        }
                    }
                }
            }
            this.table = newEntryArray;
            this.count = i;
        }
    }

    public void expireEntries(long j) {
        C5426OooOoOO peek;
        C5426OooOoOO peek2;
        drainRecencyQueue();
        do {
            peek = this.writeQueue.peek();
            if (peek == null || !this.map.SJowARcXwM(peek, j)) {
                do {
                    peek2 = this.accessQueue.peek();
                    if (peek2 == null || !this.map.SJowARcXwM(peek2, j)) {
                        return;
                    }
                } while (removeEntry(peek2, peek2.getHash(), RemovalCause.EXPIRED));
                throw new AssertionError();
            }
        } while (removeEntry(peek, peek.getHash(), RemovalCause.EXPIRED));
        throw new AssertionError();
    }

    public V get(K k, int i, Wja3o2vx62 wja3o2vx62) throws ExecutionException {
        C5426OooOoOO entry;
        k.getClass();
        wja3o2vx62.getClass();
        try {
            if (!(this.count == 0 || (entry = getEntry(k, i)) == null)) {
                long HISPj7KHQ7 = this.map.o0000oo0.HISPj7KHQ7();
                Object liveValue = getLiveValue(entry, HISPj7KHQ7);
                if (liveValue != null) {
                    recordRead(entry, HISPj7KHQ7);
                    this.statsCounter.HISPj7KHQ7(1);
                    V scheduleRefresh = scheduleRefresh(entry, k, i, liveValue, HISPj7KHQ7, wja3o2vx62);
                    postReadCleanup();
                    return scheduleRefresh;
                }
                C5417OooOOo0 valueReference = entry.getValueReference();
                if (valueReference.isLoading()) {
                    V waitForLoadingValue = waitForLoadingValue(entry, k, valueReference);
                    postReadCleanup();
                    return waitForLoadingValue;
                }
            }
            V lockedGetOrLoad = lockedGetOrLoad(k, i, wja3o2vx62);
            postReadCleanup();
            return lockedGetOrLoad;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof Error) {
                throw new ExecutionError((Error) cause);
            } else if (cause instanceof RuntimeException) {
                throw new UncheckedExecutionException(cause);
            } else {
                throw e;
            }
        } catch (Throwable th) {
            postReadCleanup();
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public V getAndRecordStats(K r4, int r5, oOOO0O0O.o0Ooo0oo.C5409OooOO0 r6, oOOO0O0O.o0Ooooo0.C5537OooOoOO r7) throws java.util.concurrent.ExecutionException {
        /*
            r3 = this;
            java.lang.String r0 = "CacheLoader returned null for key "
            java.lang.Object r7 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.Oooo000(r7)     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x001b
            oOOO0O0O.o0Ooo0oo.Wja3o2vx62 r0 = r3.statsCounter     // Catch:{ all -> 0x0019 }
            oOOO0O0O.o0Ooo0oO.OooOo0o r1 = r6.o0000OOO     // Catch:{ all -> 0x0019 }
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x0019 }
            long r1 = r1.HISPj7KHQ7(r2)     // Catch:{ all -> 0x0019 }
            r0.BsUTWEAMAI(r1)     // Catch:{ all -> 0x0019 }
            r3.storeLoadedValue(r4, r5, r6, r7)     // Catch:{ all -> 0x0019 }
            return r7
        L_0x0019:
            r0 = move-exception
            goto L_0x0034
        L_0x001b:
            com.google.common.cache.CacheLoader$InvalidCacheLoadException r1 = new com.google.common.cache.CacheLoader$InvalidCacheLoadException     // Catch:{ all -> 0x0019 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0019 }
            r2.<init>(r0)     // Catch:{ all -> 0x0019 }
            r2.append(r4)     // Catch:{ all -> 0x0019 }
            java.lang.String r0 = "."
            r2.append(r0)     // Catch:{ all -> 0x0019 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0019 }
            r1.<init>(r0)     // Catch:{ all -> 0x0019 }
            throw r1     // Catch:{ all -> 0x0019 }
        L_0x0032:
            r0 = move-exception
            r7 = 0
        L_0x0034:
            if (r7 != 0) goto L_0x0046
            oOOO0O0O.o0Ooo0oo.Wja3o2vx62 r7 = r3.statsCounter
            oOOO0O0O.o0Ooo0oO.OooOo0o r1 = r6.o0000OOO
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r1 = r1.HISPj7KHQ7(r2)
            r7.DxDJysLV5r(r1)
            r3.removeLoadingValue(r4, r5, r6)
        L_0x0046:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache$Segment.getAndRecordStats(java.lang.Object, int, oOOO0O0O.o0Ooo0oo.OooOO0, oOOO0O0O.o0Ooooo0.OooOoOO):java.lang.Object");
    }

    public C5426OooOoOO getEntry(Object obj, int i) {
        for (C5426OooOoOO first = getFirst(i); first != null; first = first.getNext()) {
            if (first.getHash() == i) {
                Object key = first.getKey();
                if (key == null) {
                    tryDrainReferenceQueues();
                } else if (this.map.o0000Oo0.equivalent(obj, key)) {
                    return first;
                }
            }
        }
        return null;
    }

    public C5426OooOoOO getFirst(int i) {
        AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
        return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
    }

    public C5426OooOoOO getLiveEntry(Object obj, int i, long j) {
        C5426OooOoOO entry = getEntry(obj, i);
        if (entry == null) {
            return null;
        }
        if (!this.map.SJowARcXwM(entry, j)) {
            return entry;
        }
        tryExpireEntries(j);
        return null;
    }

    public V getLiveValue(C5426OooOoOO oooOoOO, long j) {
        if (oooOoOO.getKey() == null) {
            tryDrainReferenceQueues();
            return null;
        }
        V v = oooOoOO.getValueReference().get();
        if (v == null) {
            tryDrainReferenceQueues();
            return null;
        } else if (!this.map.SJowARcXwM(oooOoOO, j)) {
            return v;
        } else {
            tryExpireEntries(j);
            return null;
        }
    }

    public C5426OooOoOO getNextEvictable() {
        for (C5426OooOoOO next : this.accessQueue) {
            if (next.getValueReference().DxDJysLV5r() > 0) {
                return next;
            }
        }
        throw new AssertionError();
    }

    public void initTable(AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray) {
        int length = (atomicReferenceArray.length() * 3) / 4;
        this.threshold = length;
        if (this.map.o0000o0o == CacheBuilder$OneWeigher.INSTANCE && ((long) length) == this.maxSegmentWeight) {
            this.threshold = length + 1;
        }
        this.table = atomicReferenceArray;
    }

    /* JADX INFO: finally extract failed */
    public C5409OooOO0 insertLoadingValueReference(K k, int i, boolean z) {
        lock();
        try {
            long HISPj7KHQ7 = this.map.o0000oo0.HISPj7KHQ7();
            preWriteCleanup(HISPj7KHQ7);
            AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            C5426OooOoOO oooOoOO = atomicReferenceArray.get(length);
            C5426OooOoOO oooOoOO2 = oooOoOO;
            while (oooOoOO2 != null) {
                Object key = oooOoOO2.getKey();
                if (oooOoOO2.getHash() != i || key == null || !this.map.o0000Oo0.equivalent(k, key)) {
                    oooOoOO2 = oooOoOO2.getNext();
                } else {
                    C5417OooOOo0 valueReference = oooOoOO2.getValueReference();
                    if (!valueReference.isLoading()) {
                        if (z) {
                            long writeTime = HISPj7KHQ7 - oooOoOO2.getWriteTime();
                            this.map.getClass();
                            if (writeTime < 0) {
                            }
                        }
                        this.modCount++;
                        C5409OooOO0 oooOO0 = new C5409OooOO0(valueReference);
                        oooOoOO2.setValueReference(oooOO0);
                        unlock();
                        postWriteCleanup();
                        return oooOO0;
                    }
                    unlock();
                    postWriteCleanup();
                    return null;
                }
            }
            this.modCount++;
            C5409OooOO0 oooOO02 = new C5409OooOO0();
            C5426OooOoOO newEntry = newEntry(k, i, oooOoOO);
            newEntry.setValueReference(oooOO02);
            atomicReferenceArray.set(length, newEntry);
            unlock();
            postWriteCleanup();
            return oooOO02;
        } catch (Throwable th) {
            unlock();
            postWriteCleanup();
            throw th;
        }
    }

    public C5537OooOoOO loadAsync(K k, int i, C5409OooOO0 oooOO0, Wja3o2vx62 wja3o2vx62) {
        C5537OooOoOO R7N8DF4OVS = oooOO0.R7N8DF4OVS(k, wja3o2vx62);
        R7N8DF4OVS.addListener(new BsUTWEAMAI(this, k, i, oooOO0, R7N8DF4OVS), cWbN6pumKk.HISPj7KHQ7());
        return R7N8DF4OVS;
    }

    public V loadSync(K k, int i, C5409OooOO0 oooOO0, Wja3o2vx62 wja3o2vx62) throws ExecutionException {
        return getAndRecordStats(k, i, oooOO0, oooOO0.R7N8DF4OVS(k, wja3o2vx62));
    }

    public V lockedGetOrLoad(K k, int i, Wja3o2vx62 wja3o2vx62) throws ExecutionException {
        C5409OooOO0 oooOO0;
        boolean z;
        C5417OooOOo0 oooOOo0;
        K k2 = k;
        int i2 = i;
        lock();
        try {
            long HISPj7KHQ7 = this.map.o0000oo0.HISPj7KHQ7();
            preWriteCleanup(HISPj7KHQ7);
            int i3 = this.count - 1;
            AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
            int length = i2 & (atomicReferenceArray.length() - 1);
            C5426OooOoOO oooOoOO = atomicReferenceArray.get(length);
            C5426OooOoOO oooOoOO2 = oooOoOO;
            while (true) {
                oooOO0 = null;
                if (oooOoOO2 == null) {
                    z = true;
                    oooOOo0 = null;
                    break;
                }
                Object key = oooOoOO2.getKey();
                if (oooOoOO2.getHash() != i2 || key == null || !this.map.o0000Oo0.equivalent(k2, key)) {
                    oooOoOO2 = oooOoOO2.getNext();
                } else {
                    C5417OooOOo0 valueReference = oooOoOO2.getValueReference();
                    if (valueReference.isLoading()) {
                        z = false;
                    } else {
                        V v = valueReference.get();
                        if (v == null) {
                            enqueueNotification(key, i, v, valueReference.DxDJysLV5r(), RemovalCause.COLLECTED);
                        } else if (this.map.SJowARcXwM(oooOoOO2, HISPj7KHQ7)) {
                            enqueueNotification(key, i, v, valueReference.DxDJysLV5r(), RemovalCause.EXPIRED);
                        } else {
                            recordLockedRead(oooOoOO2, HISPj7KHQ7);
                            this.statsCounter.HISPj7KHQ7(1);
                            unlock();
                            postWriteCleanup();
                            return v;
                        }
                        this.writeQueue.remove(oooOoOO2);
                        this.accessQueue.remove(oooOoOO2);
                        this.count = i3;
                        z = true;
                    }
                    oooOOo0 = valueReference;
                }
            }
            if (z) {
                oooOO0 = new C5409OooOO0();
                if (oooOoOO2 == null) {
                    oooOoOO2 = newEntry(k2, i2, oooOoOO);
                    oooOoOO2.setValueReference(oooOO0);
                    atomicReferenceArray.set(length, oooOoOO2);
                } else {
                    oooOoOO2.setValueReference(oooOO0);
                }
            }
            if (!z) {
                return waitForLoadingValue(oooOoOO2, k2, oooOOo0);
            }
            try {
                V loadSync = loadSync(k2, i2, oooOO0, wja3o2vx62);
                this.statsCounter.Wja3o2vx62(1);
                return loadSync;
            } catch (Throwable th) {
                Throwable th2 = th;
                this.statsCounter.Wja3o2vx62(1);
                throw th2;
            }
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public C5426OooOoOO newEntry(K k, int i, C5426OooOoOO oooOoOO) {
        LocalCache$EntryFactory localCache$EntryFactory = this.map.o0000ooO;
        k.getClass();
        return localCache$EntryFactory.newEntry(this, k, i, oooOoOO);
    }

    public AtomicReferenceArray<C5426OooOoOO> newEntryArray(int i) {
        return new AtomicReferenceArray<>(i);
    }

    public void postReadCleanup() {
        if ((this.readCount.incrementAndGet() & 63) == 0) {
            cleanUp();
        }
    }

    public void postWriteCleanup() {
        runUnlockedCleanup();
    }

    public void preWriteCleanup(long j) {
        runLockedCleanup(j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004b, code lost:
        r1 = r12.getValueReference();
        r10 = r1.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0053, code lost:
        if (r10 != null) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0055, code lost:
        r7.modCount++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005f, code lost:
        if (r1.isActive() == false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0061, code lost:
        enqueueNotification(r15, r16, r10, r1.DxDJysLV5r(), com.google.common.cache.RemovalCause.COLLECTED);
        setValue(r12, r15, r17, r8);
        r0 = r7.count;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007b, code lost:
        setValue(r12, r15, r17, r8);
        r0 = r7.count + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0088, code lost:
        r7.count = r0;
        evictEntries(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0094, code lost:
        if (r18 == false) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        recordLockedRead(r12, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009f, code lost:
        return r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r7.modCount++;
        enqueueNotification(r15, r16, r10, r1.DxDJysLV5r(), com.google.common.cache.RemovalCause.REPLACED);
        setValue(r12, r15, r17, r8);
        evictEntries(r12);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public V put(K r15, int r16, V r17, boolean r18) {
        /*
            r14 = this;
            r7 = r14
            r0 = r15
            r3 = r16
            r14.lock()
            com.google.common.cache.R7N8DF4OVS r1 = r7.map     // Catch:{ all -> 0x001e }
            oOOO0O0O.o0Ooo0oO.OooOoo0 r1 = r1.o0000oo0     // Catch:{ all -> 0x001e }
            long r8 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x001e }
            r14.preWriteCleanup(r8)     // Catch:{ all -> 0x001e }
            int r1 = r7.count     // Catch:{ all -> 0x001e }
            int r1 = r1 + 1
            int r2 = r7.threshold     // Catch:{ all -> 0x001e }
            if (r1 <= r2) goto L_0x0021
            r14.expand()     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r0 = move-exception
            goto L_0x00e7
        L_0x0021:
            java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.o0Ooo0oo.OooOoOO> r10 = r7.table     // Catch:{ all -> 0x001e }
            int r1 = r10.length()     // Catch:{ all -> 0x001e }
            int r1 = r1 + -1
            r11 = r3 & r1
            java.lang.Object r1 = r10.get(r11)     // Catch:{ all -> 0x001e }
            oOOO0O0O.o0Ooo0oo.OooOoOO r1 = (oOOO0O0O.o0Ooo0oo.C5426OooOoOO) r1     // Catch:{ all -> 0x001e }
            r12 = r1
        L_0x0032:
            r13 = 0
            if (r12 == 0) goto L_0x00c7
            java.lang.Object r2 = r12.getKey()     // Catch:{ all -> 0x001e }
            int r4 = r12.getHash()     // Catch:{ all -> 0x001e }
            if (r4 != r3) goto L_0x00c1
            if (r2 == 0) goto L_0x00c1
            com.google.common.cache.R7N8DF4OVS r4 = r7.map     // Catch:{ all -> 0x001e }
            com.google.common.base.DxDJysLV5r r4 = r4.o0000Oo0     // Catch:{ all -> 0x001e }
            boolean r2 = r4.equivalent(r15, r2)     // Catch:{ all -> 0x001e }
            if (r2 == 0) goto L_0x00c1
            oOOO0O0O.o0Ooo0oo.OooOOo0 r1 = r12.getValueReference()     // Catch:{ all -> 0x001e }
            java.lang.Object r10 = r1.get()     // Catch:{ all -> 0x001e }
            if (r10 != 0) goto L_0x0094
            int r2 = r7.modCount     // Catch:{ all -> 0x001e }
            int r2 = r2 + 1
            r7.modCount = r2     // Catch:{ all -> 0x001e }
            boolean r2 = r1.isActive()     // Catch:{ all -> 0x001e }
            if (r2 == 0) goto L_0x007b
            int r5 = r1.DxDJysLV5r()     // Catch:{ all -> 0x001e }
            com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.COLLECTED     // Catch:{ all -> 0x001e }
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r10
            r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x001e }
            r1 = r14
            r2 = r12
            r3 = r15
            r4 = r17
            r5 = r8
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x001e }
            int r0 = r7.count     // Catch:{ all -> 0x001e }
            goto L_0x0088
        L_0x007b:
            r1 = r14
            r2 = r12
            r3 = r15
            r4 = r17
            r5 = r8
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x001e }
            int r0 = r7.count     // Catch:{ all -> 0x001e }
            int r0 = r0 + 1
        L_0x0088:
            r7.count = r0     // Catch:{ all -> 0x001e }
            r14.evictEntries(r12)     // Catch:{ all -> 0x001e }
        L_0x008d:
            r14.unlock()
            r14.postWriteCleanup()
            return r13
        L_0x0094:
            if (r18 == 0) goto L_0x00a0
            r14.recordLockedRead(r12, r8)     // Catch:{ all -> 0x001e }
        L_0x0099:
            r14.unlock()
            r14.postWriteCleanup()
            return r10
        L_0x00a0:
            int r2 = r7.modCount     // Catch:{ all -> 0x001e }
            int r2 = r2 + 1
            r7.modCount = r2     // Catch:{ all -> 0x001e }
            int r5 = r1.DxDJysLV5r()     // Catch:{ all -> 0x001e }
            com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x001e }
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r10
            r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x001e }
            r1 = r14
            r2 = r12
            r3 = r15
            r4 = r17
            r5 = r8
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x001e }
            r14.evictEntries(r12)     // Catch:{ all -> 0x001e }
            goto L_0x0099
        L_0x00c1:
            oOOO0O0O.o0Ooo0oo.OooOoOO r12 = r12.getNext()     // Catch:{ all -> 0x001e }
            goto L_0x0032
        L_0x00c7:
            int r2 = r7.modCount     // Catch:{ all -> 0x001e }
            int r2 = r2 + 1
            r7.modCount = r2     // Catch:{ all -> 0x001e }
            oOOO0O0O.o0Ooo0oo.OooOoOO r12 = r14.newEntry(r15, r3, r1)     // Catch:{ all -> 0x001e }
            r1 = r14
            r2 = r12
            r3 = r15
            r4 = r17
            r5 = r8
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x001e }
            r10.set(r11, r12)     // Catch:{ all -> 0x001e }
            int r0 = r7.count     // Catch:{ all -> 0x001e }
            int r0 = r0 + 1
            r7.count = r0     // Catch:{ all -> 0x001e }
            r14.evictEntries(r12)     // Catch:{ all -> 0x001e }
            goto L_0x008d
        L_0x00e7:
            r14.unlock()
            r14.postWriteCleanup()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache$Segment.put(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
    }

    public boolean reclaimKey(C5426OooOoOO oooOoOO, int i) {
        lock();
        try {
            AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            C5426OooOoOO oooOoOO2 = atomicReferenceArray.get(length);
            for (C5426OooOoOO oooOoOO3 = oooOoOO2; oooOoOO3 != null; oooOoOO3 = oooOoOO3.getNext()) {
                if (oooOoOO3 == oooOoOO) {
                    this.modCount++;
                    atomicReferenceArray.set(length, removeValueFromChain(oooOoOO2, oooOoOO3, oooOoOO3.getKey(), i, oooOoOO3.getValueReference().get(), oooOoOO3.getValueReference(), RemovalCause.COLLECTED));
                    this.count--;
                    return true;
                }
            }
            unlock();
            postWriteCleanup();
            return false;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public boolean reclaimValue(K k, int i, C5417OooOOo0 oooOOo0) {
        lock();
        try {
            AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            C5426OooOoOO oooOoOO = atomicReferenceArray.get(length);
            C5426OooOoOO oooOoOO2 = oooOoOO;
            while (oooOoOO2 != null) {
                Object key = oooOoOO2.getKey();
                if (oooOoOO2.getHash() != i || key == null || !this.map.o0000Oo0.equivalent(k, key)) {
                    oooOoOO2 = oooOoOO2.getNext();
                } else if (oooOoOO2.getValueReference() == oooOOo0) {
                    this.modCount++;
                    atomicReferenceArray.set(length, removeValueFromChain(oooOoOO, oooOoOO2, key, i, oooOOo0.get(), oooOOo0, RemovalCause.COLLECTED));
                    this.count--;
                    return true;
                } else {
                    unlock();
                    if (!isHeldByCurrentThread()) {
                        postWriteCleanup();
                    }
                    return false;
                }
            }
            unlock();
            if (!isHeldByCurrentThread()) {
                postWriteCleanup();
            }
            return false;
        } finally {
            unlock();
            if (!isHeldByCurrentThread()) {
                postWriteCleanup();
            }
        }
    }

    public void recordLockedRead(C5426OooOoOO oooOoOO, long j) {
        if (this.map.BsUTWEAMAI()) {
            oooOoOO.setAccessTime(j);
        }
        this.accessQueue.add(oooOoOO);
    }

    public void recordRead(C5426OooOoOO oooOoOO, long j) {
        if (this.map.BsUTWEAMAI()) {
            oooOoOO.setAccessTime(j);
        }
        this.recencyQueue.add(oooOoOO);
    }

    public void recordWrite(C5426OooOoOO oooOoOO, int i, long j) {
        drainRecencyQueue();
        this.totalWeight += (long) i;
        if (this.map.BsUTWEAMAI()) {
            oooOoOO.setAccessTime(j);
        }
        if (this.map.R7N8DF4OVS()) {
            oooOoOO.setWriteTime(j);
        }
        this.accessQueue.add(oooOoOO);
        this.writeQueue.add(oooOoOO);
    }

    public V refresh(K k, int i, Wja3o2vx62 wja3o2vx62, boolean z) {
        C5409OooOO0 insertLoadingValueReference = insertLoadingValueReference(k, i, z);
        if (insertLoadingValueReference == null) {
            return null;
        }
        C5537OooOoOO loadAsync = loadAsync(k, i, insertLoadingValueReference, wja3o2vx62);
        if (loadAsync.isDone()) {
            try {
                return Wja3o2vx62.Oooo000(loadAsync);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public V remove(Object obj, int i) {
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.o0000oo0.HISPj7KHQ7());
            AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            C5426OooOoOO oooOoOO = atomicReferenceArray.get(length);
            C5426OooOoOO oooOoOO2 = oooOoOO;
            while (true) {
                if (oooOoOO2 == null) {
                    break;
                }
                Object key = oooOoOO2.getKey();
                if (oooOoOO2.getHash() != i || key == null || !this.map.o0000Oo0.equivalent(obj, key)) {
                    oooOoOO2 = oooOoOO2.getNext();
                } else {
                    C5417OooOOo0 valueReference = oooOoOO2.getValueReference();
                    V v = valueReference.get();
                    if (v != null) {
                        removalCause = RemovalCause.EXPLICIT;
                    } else if (valueReference.isActive()) {
                        removalCause = RemovalCause.COLLECTED;
                    }
                    RemovalCause removalCause2 = removalCause;
                    this.modCount++;
                    atomicReferenceArray.set(length, removeValueFromChain(oooOoOO, oooOoOO2, key, i, v, valueReference, removalCause2));
                    this.count--;
                    unlock();
                    postWriteCleanup();
                    return v;
                }
            }
            unlock();
            postWriteCleanup();
            return null;
        } catch (Throwable th) {
            unlock();
            postWriteCleanup();
            throw th;
        }
    }

    public void removeCollectedEntry(C5426OooOoOO oooOoOO) {
        enqueueNotification(oooOoOO.getKey(), oooOoOO.getHash(), oooOoOO.getValueReference().get(), oooOoOO.getValueReference().DxDJysLV5r(), RemovalCause.COLLECTED);
        this.writeQueue.remove(oooOoOO);
        this.accessQueue.remove(oooOoOO);
    }

    public boolean removeEntry(C5426OooOoOO oooOoOO, int i, RemovalCause removalCause) {
        AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
        int length = (atomicReferenceArray.length() - 1) & i;
        C5426OooOoOO oooOoOO2 = atomicReferenceArray.get(length);
        for (C5426OooOoOO oooOoOO3 = oooOoOO2; oooOoOO3 != null; oooOoOO3 = oooOoOO3.getNext()) {
            if (oooOoOO3 == oooOoOO) {
                this.modCount++;
                atomicReferenceArray.set(length, removeValueFromChain(oooOoOO2, oooOoOO3, oooOoOO3.getKey(), i, oooOoOO3.getValueReference().get(), oooOoOO3.getValueReference(), removalCause));
                this.count--;
                return true;
            }
        }
        return false;
    }

    public C5426OooOoOO removeEntryFromChain(C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2) {
        int i = this.count;
        C5426OooOoOO next = oooOoOO2.getNext();
        while (oooOoOO != oooOoOO2) {
            C5426OooOoOO copyEntry = copyEntry(oooOoOO, next);
            if (copyEntry != null) {
                next = copyEntry;
            } else {
                removeCollectedEntry(oooOoOO);
                i--;
            }
            oooOoOO = oooOoOO.getNext();
        }
        this.count = i;
        return next;
    }

    public boolean removeLoadingValue(K k, int i, C5409OooOO0 oooOO0) {
        lock();
        try {
            AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            C5426OooOoOO oooOoOO = atomicReferenceArray.get(length);
            C5426OooOoOO oooOoOO2 = oooOoOO;
            while (true) {
                if (oooOoOO2 == null) {
                    break;
                }
                Object key = oooOoOO2.getKey();
                if (oooOoOO2.getHash() != i || key == null || !this.map.o0000Oo0.equivalent(k, key)) {
                    oooOoOO2 = oooOoOO2.getNext();
                } else if (oooOoOO2.getValueReference() == oooOO0) {
                    if (oooOO0.o0000OO0.isActive()) {
                        oooOoOO2.setValueReference(oooOO0.o0000OO0);
                    } else {
                        atomicReferenceArray.set(length, removeEntryFromChain(oooOoOO, oooOoOO2));
                    }
                    return true;
                }
            }
            unlock();
            postWriteCleanup();
            return false;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public C5426OooOoOO removeValueFromChain(C5426OooOoOO oooOoOO, C5426OooOoOO oooOoOO2, K k, int i, V v, C5417OooOOo0 oooOOo0, RemovalCause removalCause) {
        enqueueNotification(k, i, v, oooOOo0.DxDJysLV5r(), removalCause);
        this.writeQueue.remove(oooOoOO2);
        this.accessQueue.remove(oooOoOO2);
        if (!oooOOo0.isLoading()) {
            return removeEntryFromChain(oooOoOO, oooOoOO2);
        }
        oooOOo0.eyd3OXAZgV((Object) null);
        return oooOoOO;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003f, code lost:
        r16 = r13.getValueReference();
        r6 = r16.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0047, code lost:
        if (r6 != null) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004d, code lost:
        if (r16.isActive() == false) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r9.modCount++;
        r10.set(r12, removeValueFromChain(r2, r13, r4, r19, r6, r16, com.google.common.cache.RemovalCause.COLLECTED));
        r9.count--;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007d, code lost:
        if (r9.map.o0000Oo.equivalent(r20, r6) == false) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007f, code lost:
        r9.modCount++;
        enqueueNotification(r18, r19, r6, r16.DxDJysLV5r(), com.google.common.cache.RemovalCause.REPLACED);
        setValue(r13, r18, r21, r7);
        evictEntries(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a3, code lost:
        unlock();
        postWriteCleanup();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x00a9, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        recordLockedRead(r13, r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean replace(K r18, int r19, V r20, V r21) {
        /*
            r17 = this;
            r9 = r17
            r0 = r19
            r17.lock()
            com.google.common.cache.R7N8DF4OVS r1 = r9.map     // Catch:{ all -> 0x006a }
            oOOO0O0O.o0Ooo0oO.OooOoo0 r1 = r1.o0000oo0     // Catch:{ all -> 0x006a }
            long r7 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x006a }
            r9.preWriteCleanup(r7)     // Catch:{ all -> 0x006a }
            java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.o0Ooo0oo.OooOoOO> r10 = r9.table     // Catch:{ all -> 0x006a }
            int r1 = r10.length()     // Catch:{ all -> 0x006a }
            r11 = 1
            int r1 = r1 - r11
            r12 = r0 & r1
            java.lang.Object r1 = r10.get(r12)     // Catch:{ all -> 0x006a }
            r2 = r1
            oOOO0O0O.o0Ooo0oo.OooOoOO r2 = (oOOO0O0O.o0Ooo0oo.C5426OooOoOO) r2     // Catch:{ all -> 0x006a }
            r13 = r2
        L_0x0024:
            r14 = 0
            if (r13 == 0) goto L_0x006c
            java.lang.Object r4 = r13.getKey()     // Catch:{ all -> 0x006a }
            int r1 = r13.getHash()     // Catch:{ all -> 0x006a }
            if (r1 != r0) goto L_0x00b1
            if (r4 == 0) goto L_0x00b1
            com.google.common.cache.R7N8DF4OVS r1 = r9.map     // Catch:{ all -> 0x006a }
            com.google.common.base.DxDJysLV5r r1 = r1.o0000Oo0     // Catch:{ all -> 0x006a }
            r15 = r18
            boolean r1 = r1.equivalent(r15, r4)     // Catch:{ all -> 0x006a }
            if (r1 == 0) goto L_0x00ae
            oOOO0O0O.o0Ooo0oo.OooOOo0 r16 = r13.getValueReference()     // Catch:{ all -> 0x006a }
            java.lang.Object r6 = r16.get()     // Catch:{ all -> 0x006a }
            if (r6 != 0) goto L_0x0073
            boolean r1 = r16.isActive()     // Catch:{ all -> 0x006a }
            if (r1 == 0) goto L_0x006c
            int r1 = r9.modCount     // Catch:{ all -> 0x006a }
            int r1 = r1 + r11
            r9.modCount = r1     // Catch:{ all -> 0x006a }
            com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch:{ all -> 0x006a }
            r1 = r17
            r3 = r13
            r5 = r19
            r7 = r16
            oOOO0O0O.o0Ooo0oo.OooOoOO r0 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x006a }
            int r1 = r9.count     // Catch:{ all -> 0x006a }
            int r1 = r1 - r11
            r10.set(r12, r0)     // Catch:{ all -> 0x006a }
            r9.count = r1     // Catch:{ all -> 0x006a }
            goto L_0x006c
        L_0x006a:
            r0 = move-exception
            goto L_0x00ba
        L_0x006c:
            r17.unlock()
            r17.postWriteCleanup()
            return r14
        L_0x0073:
            com.google.common.cache.R7N8DF4OVS r1 = r9.map     // Catch:{ all -> 0x006a }
            com.google.common.base.DxDJysLV5r r1 = r1.o0000Oo     // Catch:{ all -> 0x006a }
            r3 = r20
            boolean r1 = r1.equivalent(r3, r6)     // Catch:{ all -> 0x006a }
            if (r1 == 0) goto L_0x00aa
            int r1 = r9.modCount     // Catch:{ all -> 0x006a }
            int r1 = r1 + r11
            r9.modCount = r1     // Catch:{ all -> 0x006a }
            int r5 = r16.DxDJysLV5r()     // Catch:{ all -> 0x006a }
            com.google.common.cache.RemovalCause r10 = com.google.common.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x006a }
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r6
            r6 = r10
            r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x006a }
            r1 = r17
            r2 = r13
            r3 = r18
            r4 = r21
            r5 = r7
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x006a }
            r9.evictEntries(r13)     // Catch:{ all -> 0x006a }
            r17.unlock()
            r17.postWriteCleanup()
            return r11
        L_0x00aa:
            r9.recordLockedRead(r13, r7)     // Catch:{ all -> 0x006a }
            goto L_0x006c
        L_0x00ae:
            r3 = r20
            goto L_0x00b4
        L_0x00b1:
            r15 = r18
            goto L_0x00ae
        L_0x00b4:
            oOOO0O0O.o0Ooo0oo.OooOoOO r13 = r13.getNext()     // Catch:{ all -> 0x006a }
            goto L_0x0024
        L_0x00ba:
            r17.unlock()
            r17.postWriteCleanup()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache$Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
    }

    public void runLockedCleanup(long j) {
        if (tryLock()) {
            try {
                drainReferenceQueues();
                expireEntries(j);
                this.readCount.set(0);
            } finally {
                unlock();
            }
        }
    }

    public void runUnlockedCleanup() {
        if (!isHeldByCurrentThread()) {
            R7N8DF4OVS r7n8df4ovs = this.map;
            while (true) {
                RemovalNotification removalNotification = (RemovalNotification) r7n8df4ovs.o0000oOO.poll();
                if (removalNotification != null) {
                    try {
                        r7n8df4ovs.o0000oOo.onRemoval(removalNotification);
                    } catch (Throwable th) {
                        R7N8DF4OVS.o000O0O.log(Level.WARNING, "Exception thrown by removal listener", th);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public V scheduleRefresh(C5426OooOoOO oooOoOO, K k, int i, V v, long j, Wja3o2vx62 wja3o2vx62) {
        this.map.getClass();
        return v;
    }

    public void setValue(C5426OooOoOO oooOoOO, K k, V v, long j) {
        C5417OooOOo0 valueReference = oooOoOO.getValueReference();
        int weigh = this.map.o0000o0o.weigh(k, v);
        C5505OooOOO0.OoooOoO(weigh >= 0, "Weights must be non-negative");
        oooOoOO.setValueReference(this.map.o0000o0.referenceValue(this, oooOoOO, v, weigh));
        recordWrite(oooOoOO, weigh, j);
        valueReference.eyd3OXAZgV(v);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0050, code lost:
        r2 = r14.getValueReference();
        r4 = r2.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        if (r1 == r2) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x005a, code lost:
        if (r4 != null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005e, code lost:
        if (r2 == com.google.common.cache.R7N8DF4OVS.o000Oo0) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0061, code lost:
        enqueueNotification(r16, r17, r19, 0, com.google.common.cache.RemovalCause.REPLACED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006e, code lost:
        unlock();
        postWriteCleanup();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0075, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r7.modCount++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0081, code lost:
        if (r1.o0000OO0.isActive() == false) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0083, code lost:
        if (r4 != null) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0085, code lost:
        r2 = com.google.common.cache.RemovalCause.COLLECTED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0089, code lost:
        r2 = com.google.common.cache.RemovalCause.REPLACED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x008c, code lost:
        enqueueNotification(r16, r17, r4, r1.o0000OO0.DxDJysLV5r(), r2);
        r11 = r11 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009c, code lost:
        setValue(r14, r16, r19, r8);
        r7.count = r11;
        evictEntries(r14);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean storeLoadedValue(K r16, int r17, oOOO0O0O.o0Ooo0oo.C5409OooOO0 r18, V r19) {
        /*
            r15 = this;
            r7 = r15
            r0 = r16
            r3 = r17
            r1 = r18
            r15.lock()
            com.google.common.cache.R7N8DF4OVS r2 = r7.map     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o0Ooo0oO.OooOoo0 r2 = r2.o0000oo0     // Catch:{ all -> 0x0025 }
            long r8 = r2.HISPj7KHQ7()     // Catch:{ all -> 0x0025 }
            r15.preWriteCleanup(r8)     // Catch:{ all -> 0x0025 }
            int r2 = r7.count     // Catch:{ all -> 0x0025 }
            r10 = 1
            int r2 = r2 + r10
            int r4 = r7.threshold     // Catch:{ all -> 0x0025 }
            if (r2 <= r4) goto L_0x0023
            r15.expand()     // Catch:{ all -> 0x0025 }
            int r2 = r7.count     // Catch:{ all -> 0x0025 }
            int r2 = r2 + r10
        L_0x0023:
            r11 = r2
            goto L_0x0028
        L_0x0025:
            r0 = move-exception
            goto L_0x00d3
        L_0x0028:
            java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.o0Ooo0oo.OooOoOO> r12 = r7.table     // Catch:{ all -> 0x0025 }
            int r2 = r12.length()     // Catch:{ all -> 0x0025 }
            int r2 = r2 - r10
            r13 = r3 & r2
            java.lang.Object r2 = r12.get(r13)     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o0Ooo0oo.OooOoOO r2 = (oOOO0O0O.o0Ooo0oo.C5426OooOoOO) r2     // Catch:{ all -> 0x0025 }
            r14 = r2
        L_0x0038:
            if (r14 == 0) goto L_0x00b7
            java.lang.Object r4 = r14.getKey()     // Catch:{ all -> 0x0025 }
            int r5 = r14.getHash()     // Catch:{ all -> 0x0025 }
            if (r5 != r3) goto L_0x00b2
            if (r4 == 0) goto L_0x00b2
            com.google.common.cache.R7N8DF4OVS r5 = r7.map     // Catch:{ all -> 0x0025 }
            com.google.common.base.DxDJysLV5r r5 = r5.o0000Oo0     // Catch:{ all -> 0x0025 }
            boolean r4 = r5.equivalent(r0, r4)     // Catch:{ all -> 0x0025 }
            if (r4 == 0) goto L_0x00b2
            oOOO0O0O.o0Ooo0oo.OooOOo0 r2 = r14.getValueReference()     // Catch:{ all -> 0x0025 }
            java.lang.Object r4 = r2.get()     // Catch:{ all -> 0x0025 }
            if (r1 == r2) goto L_0x0076
            if (r4 != 0) goto L_0x0061
            oOOO0O0O.o0Ooo0oo.OooO0O0 r5 = com.google.common.cache.R7N8DF4OVS.o000Oo0     // Catch:{ all -> 0x0025 }
            if (r2 == r5) goto L_0x0061
            goto L_0x0076
        L_0x0061:
            com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x0025 }
            r5 = 0
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r19
            r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0025 }
            r15.unlock()
            r15.postWriteCleanup()
            r0 = 0
            return r0
        L_0x0076:
            int r2 = r7.modCount     // Catch:{ all -> 0x0025 }
            int r2 = r2 + r10
            r7.modCount = r2     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o0Ooo0oo.OooOOo0 r2 = r1.o0000OO0     // Catch:{ all -> 0x0025 }
            boolean r2 = r2.isActive()     // Catch:{ all -> 0x0025 }
            if (r2 == 0) goto L_0x009c
            if (r4 != 0) goto L_0x0089
            com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.COLLECTED     // Catch:{ all -> 0x0025 }
        L_0x0087:
            r6 = r2
            goto L_0x008c
        L_0x0089:
            com.google.common.cache.RemovalCause r2 = com.google.common.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x0025 }
            goto L_0x0087
        L_0x008c:
            oOOO0O0O.o0Ooo0oo.OooOOo0 r1 = r1.o0000OO0     // Catch:{ all -> 0x0025 }
            int r5 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0025 }
            r1 = r15
            r2 = r16
            r3 = r17
            r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0025 }
            int r11 = r11 + -1
        L_0x009c:
            r1 = r15
            r2 = r14
            r3 = r16
            r4 = r19
            r5 = r8
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x0025 }
            r7.count = r11     // Catch:{ all -> 0x0025 }
            r15.evictEntries(r14)     // Catch:{ all -> 0x0025 }
        L_0x00ab:
            r15.unlock()
            r15.postWriteCleanup()
            return r10
        L_0x00b2:
            oOOO0O0O.o0Ooo0oo.OooOoOO r14 = r14.getNext()     // Catch:{ all -> 0x0025 }
            goto L_0x0038
        L_0x00b7:
            int r1 = r7.modCount     // Catch:{ all -> 0x0025 }
            int r1 = r1 + r10
            r7.modCount = r1     // Catch:{ all -> 0x0025 }
            oOOO0O0O.o0Ooo0oo.OooOoOO r14 = r15.newEntry(r0, r3, r2)     // Catch:{ all -> 0x0025 }
            r1 = r15
            r2 = r14
            r3 = r16
            r4 = r19
            r5 = r8
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x0025 }
            r12.set(r13, r14)     // Catch:{ all -> 0x0025 }
            r7.count = r11     // Catch:{ all -> 0x0025 }
            r15.evictEntries(r14)     // Catch:{ all -> 0x0025 }
            goto L_0x00ab
        L_0x00d3:
            r15.unlock()
            r15.postWriteCleanup()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache$Segment.storeLoadedValue(java.lang.Object, int, oOOO0O0O.o0Ooo0oo.OooOO0, java.lang.Object):boolean");
    }

    public void tryDrainReferenceQueues() {
        if (tryLock()) {
            try {
                drainReferenceQueues();
            } finally {
                unlock();
            }
        }
    }

    public void tryExpireEntries(long j) {
        if (tryLock()) {
            try {
                expireEntries(j);
            } finally {
                unlock();
            }
        }
    }

    public V waitForLoadingValue(C5426OooOoOO oooOoOO, K k, C5417OooOOo0 oooOOo0) throws ExecutionException {
        if (oooOOo0.isLoading()) {
            if (oooOOo0 instanceof C5409OooOO0) {
                C5505OooOOO0.OoooOOo(k, "Recursive load of: %s", ((C5409OooOO0) oooOOo0).o0000OOo != Thread.currentThread());
            }
            try {
                V Wja3o2vx62 = oooOOo0.Wja3o2vx62();
                if (Wja3o2vx62 != null) {
                    recordRead(oooOoOO, this.map.o0000oo0.HISPj7KHQ7());
                    return Wja3o2vx62;
                }
                throw new CacheLoader$InvalidCacheLoadException("CacheLoader returned null for key " + k + ".");
            } finally {
                this.statsCounter.Wja3o2vx62(1);
            }
        } else {
            throw new AssertionError();
        }
    }

    public V get(Object obj, int i) {
        try {
            if (this.count != 0) {
                long HISPj7KHQ7 = this.map.o0000oo0.HISPj7KHQ7();
                C5426OooOoOO liveEntry = getLiveEntry(obj, i, HISPj7KHQ7);
                if (liveEntry == null) {
                    return null;
                }
                Object obj2 = liveEntry.getValueReference().get();
                if (obj2 != null) {
                    recordRead(liveEntry, HISPj7KHQ7);
                    V scheduleRefresh = scheduleRefresh(liveEntry, liveEntry.getKey(), i, obj2, HISPj7KHQ7, this.map.o000O000);
                    postReadCleanup();
                    return scheduleRefresh;
                }
                tryDrainReferenceQueues();
            }
            postReadCleanup();
            return null;
        } finally {
            postReadCleanup();
        }
    }

    public boolean remove(Object obj, int i, Object obj2) {
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.o0000oo0.HISPj7KHQ7());
            AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = this.table;
            boolean z = true;
            int length = (atomicReferenceArray.length() - 1) & i;
            C5426OooOoOO oooOoOO = atomicReferenceArray.get(length);
            C5426OooOoOO oooOoOO2 = oooOoOO;
            while (true) {
                if (oooOoOO2 == null) {
                    break;
                }
                Object key = oooOoOO2.getKey();
                if (oooOoOO2.getHash() != i || key == null || !this.map.o0000Oo0.equivalent(obj, key)) {
                    oooOoOO2 = oooOoOO2.getNext();
                } else {
                    C5417OooOOo0 valueReference = oooOoOO2.getValueReference();
                    Object obj3 = valueReference.get();
                    if (this.map.o0000Oo.equivalent(obj2, obj3)) {
                        removalCause = RemovalCause.EXPLICIT;
                    } else if (obj3 == null && valueReference.isActive()) {
                        removalCause = RemovalCause.COLLECTED;
                    }
                    this.modCount++;
                    atomicReferenceArray.set(length, removeValueFromChain(oooOoOO, oooOoOO2, key, i, obj3, valueReference, removalCause));
                    this.count--;
                    if (removalCause != RemovalCause.EXPLICIT) {
                        z = false;
                    }
                    unlock();
                    postWriteCleanup();
                    return z;
                }
            }
            unlock();
            postWriteCleanup();
            return false;
        } catch (Throwable th) {
            unlock();
            postWriteCleanup();
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003f, code lost:
        r15 = r12.getValueReference();
        r16 = r15.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0047, code lost:
        if (r16 != null) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004d, code lost:
        if (r15.isActive() == false) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004f, code lost:
        r9.modCount++;
        r10.set(r11, removeValueFromChain(r2, r12, r4, r19, r16, r15, com.google.common.cache.RemovalCause.COLLECTED));
        r9.count--;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
        r9.modCount++;
        enqueueNotification(r18, r19, r16, r15.DxDJysLV5r(), com.google.common.cache.RemovalCause.REPLACED);
        setValue(r12, r18, r20, r7);
        evictEntries(r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x009b, code lost:
        unlock();
        postWriteCleanup();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a1, code lost:
        return r16;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public V replace(K r18, int r19, V r20) {
        /*
            r17 = this;
            r9 = r17
            r0 = r19
            r17.lock()
            com.google.common.cache.R7N8DF4OVS r1 = r9.map     // Catch:{ all -> 0x006d }
            oOOO0O0O.o0Ooo0oO.OooOoo0 r1 = r1.o0000oo0     // Catch:{ all -> 0x006d }
            long r7 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x006d }
            r9.preWriteCleanup(r7)     // Catch:{ all -> 0x006d }
            java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.o0Ooo0oo.OooOoOO> r10 = r9.table     // Catch:{ all -> 0x006d }
            int r1 = r10.length()     // Catch:{ all -> 0x006d }
            int r1 = r1 + -1
            r11 = r0 & r1
            java.lang.Object r1 = r10.get(r11)     // Catch:{ all -> 0x006d }
            r2 = r1
            oOOO0O0O.o0Ooo0oo.OooOoOO r2 = (oOOO0O0O.o0Ooo0oo.C5426OooOoOO) r2     // Catch:{ all -> 0x006d }
            r12 = r2
        L_0x0024:
            r13 = 0
            if (r12 == 0) goto L_0x006f
            java.lang.Object r4 = r12.getKey()     // Catch:{ all -> 0x006d }
            int r1 = r12.getHash()     // Catch:{ all -> 0x006d }
            if (r1 != r0) goto L_0x00a2
            if (r4 == 0) goto L_0x00a2
            com.google.common.cache.R7N8DF4OVS r1 = r9.map     // Catch:{ all -> 0x006d }
            com.google.common.base.DxDJysLV5r r1 = r1.o0000Oo0     // Catch:{ all -> 0x006d }
            r14 = r18
            boolean r1 = r1.equivalent(r14, r4)     // Catch:{ all -> 0x006d }
            if (r1 == 0) goto L_0x00a4
            oOOO0O0O.o0Ooo0oo.OooOOo0 r15 = r12.getValueReference()     // Catch:{ all -> 0x006d }
            java.lang.Object r16 = r15.get()     // Catch:{ all -> 0x006d }
            if (r16 != 0) goto L_0x0076
            boolean r1 = r15.isActive()     // Catch:{ all -> 0x006d }
            if (r1 == 0) goto L_0x006f
            int r1 = r9.modCount     // Catch:{ all -> 0x006d }
            int r1 = r1 + 1
            r9.modCount = r1     // Catch:{ all -> 0x006d }
            com.google.common.cache.RemovalCause r8 = com.google.common.cache.RemovalCause.COLLECTED     // Catch:{ all -> 0x006d }
            r1 = r17
            r3 = r12
            r5 = r19
            r6 = r16
            r7 = r15
            oOOO0O0O.o0Ooo0oo.OooOoOO r0 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x006d }
            int r1 = r9.count     // Catch:{ all -> 0x006d }
            int r1 = r1 + -1
            r10.set(r11, r0)     // Catch:{ all -> 0x006d }
            r9.count = r1     // Catch:{ all -> 0x006d }
            goto L_0x006f
        L_0x006d:
            r0 = move-exception
            goto L_0x00aa
        L_0x006f:
            r17.unlock()
            r17.postWriteCleanup()
            return r13
        L_0x0076:
            int r1 = r9.modCount     // Catch:{ all -> 0x006d }
            int r1 = r1 + 1
            r9.modCount = r1     // Catch:{ all -> 0x006d }
            int r5 = r15.DxDJysLV5r()     // Catch:{ all -> 0x006d }
            com.google.common.cache.RemovalCause r6 = com.google.common.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x006d }
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r16
            r1.enqueueNotification(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x006d }
            r1 = r17
            r2 = r12
            r3 = r18
            r4 = r20
            r5 = r7
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x006d }
            r9.evictEntries(r12)     // Catch:{ all -> 0x006d }
            r17.unlock()
            r17.postWriteCleanup()
            return r16
        L_0x00a2:
            r14 = r18
        L_0x00a4:
            oOOO0O0O.o0Ooo0oo.OooOoOO r12 = r12.getNext()     // Catch:{ all -> 0x006d }
            goto L_0x0024
        L_0x00aa:
            r17.unlock()
            r17.postWriteCleanup()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache$Segment.replace(java.lang.Object, int, java.lang.Object):java.lang.Object");
    }
}
