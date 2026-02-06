package com.ping.comed.cache;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.util.concurrent.ExecutionError;
import com.ping.comed.util.concurrent.UncheckedExecutionException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO00OOOo.C7297OooO0oO;
import oOOO0O0O.oO00OOOo.C7309OooOoOO;
import oOOO0O0O.oO00OOOo.OooO;
import oOOO0O0O.oO00OOOo.OooOOOO;
import oOOO0O0O.oO00OOOo.Wja3o2vx62;
import oOOO0O0O.oO00OOoo.C7323OooO00o;

class LocalCache$Segment<K, V> extends ReentrantLock {
    final Queue<OooO> accessQueue;
    volatile int count;
    final ReferenceQueue<K> keyReferenceQueue;
    final R7N8DF4OVS map;
    final long maxSegmentWeight;
    int modCount;
    final AtomicInteger readCount = new AtomicInteger();
    final Queue<OooO> recencyQueue;
    final Wja3o2vx62 statsCounter;
    volatile AtomicReferenceArray<OooO> table;
    int threshold;
    int totalWeight;
    final ReferenceQueue<V> valueReferenceQueue;
    final Queue<OooO> writeQueue;

    public LocalCache$Segment(R7N8DF4OVS r7n8df4ovs, int i, long j, Wja3o2vx62 wja3o2vx62) {
        this.map = r7n8df4ovs;
        this.maxSegmentWeight = j;
        wja3o2vx62.getClass();
        this.statsCounter = wja3o2vx62;
        initTable(newEntryArray(i));
        LocalCache$Strength localCache$Strength = r7n8df4ovs.o0000o0o;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        ReferenceQueue<V> referenceQueue = null;
        this.keyReferenceQueue = localCache$Strength != localCache$Strength2 ? new ReferenceQueue<>() : null;
        this.valueReferenceQueue = r7n8df4ovs.o000OoO != localCache$Strength2 ? new ReferenceQueue<>() : referenceQueue;
        this.recencyQueue = (r7n8df4ovs.DxDJysLV5r() || r7n8df4ovs.HISPj7KHQ7()) ? new ConcurrentLinkedQueue<>() : R7N8DF4OVS.o000O0O;
        this.writeQueue = r7n8df4ovs.BsUTWEAMAI() ? new eyd3OXAZgV(1) : R7N8DF4OVS.o000O0O;
        this.accessQueue = (r7n8df4ovs.DxDJysLV5r() || r7n8df4ovs.HISPj7KHQ7()) ? new eyd3OXAZgV(0) : R7N8DF4OVS.o000O0O;
    }

    public void cleanUp() {
        runLockedCleanup(this.map.o000.HISPj7KHQ7());
        runUnlockedCleanup();
    }

    public void clear() {
        if (this.count != 0) {
            lock();
            try {
                AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
                for (int i = 0; i < atomicReferenceArray.length(); i++) {
                    for (OooO oooO = atomicReferenceArray.get(i); oooO != null; oooO = oooO.getNext()) {
                        if (oooO.getValueReference().isActive()) {
                            enqueueNotification(oooO, RemovalCause.EXPLICIT);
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
        LocalCache$Strength localCache$Strength = this.map.o0000o0o;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            clearKeyReferenceQueue();
        }
        if (this.map.o000OoO != localCache$Strength2) {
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
                OooO liveEntry = getLiveEntry(obj, i, this.map.o000.HISPj7KHQ7());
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
                long HISPj7KHQ7 = this.map.o000.HISPj7KHQ7();
                AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
                int length = atomicReferenceArray.length();
                for (int i = 0; i < length; i++) {
                    for (OooO oooO = atomicReferenceArray.get(i); oooO != null; oooO = oooO.getNext()) {
                        Object liveValue = getLiveValue(oooO, HISPj7KHQ7);
                        if (liveValue != null) {
                            if (this.map.o000O000.equivalent(obj, liveValue)) {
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

    public OooO copyEntry(OooO oooO, OooO oooO2) {
        if (oooO.getKey() == null) {
            return null;
        }
        OooOOOO valueReference = oooO.getValueReference();
        Object obj = valueReference.get();
        if (obj == null && valueReference.isActive()) {
            return null;
        }
        OooO copyEntry = this.map.o0000OOO.copyEntry(this, oooO, oooO2);
        copyEntry.setValueReference(valueReference.BsUTWEAMAI(this.valueReferenceQueue, obj, copyEntry));
        return copyEntry;
    }

    public void drainKeyReferenceQueue() {
        int i = 0;
        do {
            Reference<? extends K> poll = this.keyReferenceQueue.poll();
            if (poll != null) {
                OooO oooO = (OooO) poll;
                R7N8DF4OVS r7n8df4ovs = this.map;
                r7n8df4ovs.getClass();
                int hash = oooO.getHash();
                r7n8df4ovs.OyIbF7L6XB(hash).reclaimKey(oooO, hash);
                i++;
            } else {
                return;
            }
        } while (i != 16);
    }

    public void drainRecencyQueue() {
        while (true) {
            OooO poll = this.recencyQueue.poll();
            if (poll == null) {
                return;
            }
            if (this.accessQueue.contains(poll)) {
                this.accessQueue.add(poll);
            }
        }
    }

    public void drainReferenceQueues() {
        LocalCache$Strength localCache$Strength = this.map.o0000o0o;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        if (localCache$Strength != localCache$Strength2) {
            drainKeyReferenceQueue();
        }
        if (this.map.o000OoO != localCache$Strength2) {
            drainValueReferenceQueue();
        }
    }

    public void drainValueReferenceQueue() {
        int i = 0;
        do {
            Reference<? extends V> poll = this.valueReferenceQueue.poll();
            if (poll != null) {
                OooOOOO oooOOOO = (OooOOOO) poll;
                R7N8DF4OVS r7n8df4ovs = this.map;
                r7n8df4ovs.getClass();
                OooO HISPj7KHQ7 = oooOOOO.HISPj7KHQ7();
                int hash = HISPj7KHQ7.getHash();
                r7n8df4ovs.OyIbF7L6XB(hash).reclaimValue(HISPj7KHQ7.getKey(), hash, oooOOOO);
                i++;
            } else {
                return;
            }
        } while (i != 16);
    }

    public void enqueueNotification(K k, int i, OooOOOO oooOOOO, RemovalCause removalCause) {
        this.totalWeight -= oooOOOO.DxDJysLV5r();
        if (removalCause.wasEvicted()) {
            this.statsCounter.eyd3OXAZgV();
        }
        if (this.map.o0000oOO != R7N8DF4OVS.o000O0O) {
            this.map.o0000oOO.offer(new C7309OooOoOO(k, oooOOOO.get(), removalCause));
        }
    }

    public void evictEntries() {
        if (this.map.HISPj7KHQ7()) {
            drainRecencyQueue();
            while (((long) this.totalWeight) > this.maxSegmentWeight) {
                OooO nextEvictable = getNextEvictable();
                if (!removeEntry(nextEvictable, nextEvictable.getHash(), RemovalCause.SIZE)) {
                    throw new AssertionError();
                }
            }
        }
    }

    public void expand() {
        AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
        int length = atomicReferenceArray.length();
        if (length < 1073741824) {
            int i = this.count;
            AtomicReferenceArray<OooO> newEntryArray = newEntryArray(length << 1);
            this.threshold = (newEntryArray.length() * 3) / 4;
            int length2 = newEntryArray.length() - 1;
            for (int i2 = 0; i2 < length; i2++) {
                OooO oooO = atomicReferenceArray.get(i2);
                if (oooO != null) {
                    OooO next = oooO.getNext();
                    int hash = oooO.getHash() & length2;
                    if (next == null) {
                        newEntryArray.set(hash, oooO);
                    } else {
                        OooO oooO2 = oooO;
                        while (next != null) {
                            int hash2 = next.getHash() & length2;
                            if (hash2 != hash) {
                                oooO2 = next;
                                hash = hash2;
                            }
                            next = next.getNext();
                        }
                        newEntryArray.set(hash, oooO2);
                        while (oooO != oooO2) {
                            int hash3 = oooO.getHash() & length2;
                            OooO copyEntry = copyEntry(oooO, newEntryArray.get(hash3));
                            if (copyEntry != null) {
                                newEntryArray.set(hash3, copyEntry);
                            } else {
                                removeCollectedEntry(oooO);
                                i--;
                            }
                            oooO = oooO.getNext();
                        }
                    }
                }
            }
            this.table = newEntryArray;
            this.count = i;
        }
    }

    public void expireEntries(long j) {
        OooO peek;
        OooO peek2;
        drainRecencyQueue();
        do {
            peek = this.writeQueue.peek();
            if (peek == null || !this.map.cWbN6pumKk(peek, j)) {
                do {
                    peek2 = this.accessQueue.peek();
                    if (peek2 == null || !this.map.cWbN6pumKk(peek2, j)) {
                        return;
                    }
                } while (removeEntry(peek2, peek2.getHash(), RemovalCause.EXPIRED));
                throw new AssertionError();
            }
        } while (removeEntry(peek, peek.getHash(), RemovalCause.EXPIRED));
        throw new AssertionError();
    }

    public V get(Object obj, int i) {
        try {
            if (this.count != 0) {
                long HISPj7KHQ7 = this.map.o000.HISPj7KHQ7();
                OooO liveEntry = getLiveEntry(obj, i, HISPj7KHQ7);
                if (liveEntry == null) {
                    return null;
                }
                Object obj2 = liveEntry.getValueReference().get();
                if (obj2 != null) {
                    recordRead(liveEntry, HISPj7KHQ7);
                    V scheduleRefresh = scheduleRefresh(liveEntry, liveEntry.getKey(), i, obj2, HISPj7KHQ7, this.map.o0000OO);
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

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public V getAndRecordStats(K r4, int r5, oOOO0O0O.oO00OOOo.C7297OooO0oO r6, oOOO0O0O.oO00OOoo.C7323OooO00o r7) throws java.util.concurrent.ExecutionException {
        /*
            r3 = this;
            java.lang.String r0 = "CacheLoader returned null for key "
            java.lang.Object r7 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOOO0(r7)     // Catch:{ all -> 0x0032 }
            if (r7 == 0) goto L_0x001b
            oOOO0O0O.oO00OOOo.Wja3o2vx62 r0 = r3.statsCounter     // Catch:{ all -> 0x0019 }
            oOOO0O0O.oO00OOO.OooOOO r1 = r6.o0000OOO     // Catch:{ all -> 0x0019 }
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ all -> 0x0019 }
            long r1 = r1.HISPj7KHQ7(r2)     // Catch:{ all -> 0x0019 }
            r0.BsUTWEAMAI(r1)     // Catch:{ all -> 0x0019 }
            r3.storeLoadedValue(r4, r5, r6, r7)     // Catch:{ all -> 0x0019 }
            return r7
        L_0x0019:
            r0 = move-exception
            goto L_0x0034
        L_0x001b:
            com.ping.comed.cache.CacheLoader$InvalidCacheLoadException r1 = new com.ping.comed.cache.CacheLoader$InvalidCacheLoadException     // Catch:{ all -> 0x0019 }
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
            oOOO0O0O.oO00OOOo.Wja3o2vx62 r7 = r3.statsCounter
            oOOO0O0O.oO00OOO.OooOOO r1 = r6.o0000OOO
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r1 = r1.HISPj7KHQ7(r2)
            r7.DxDJysLV5r(r1)
            r3.removeLoadingValue(r4, r5, r6)
        L_0x0046:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.LocalCache$Segment.getAndRecordStats(java.lang.Object, int, oOOO0O0O.oO00OOOo.OooO0oO, oOOO0O0O.oO00OOoo.OooO00o):java.lang.Object");
    }

    public OooO getEntry(Object obj, int i) {
        for (OooO first = getFirst(i); first != null; first = first.getNext()) {
            if (first.getHash() == i) {
                Object key = first.getKey();
                if (key == null) {
                    tryDrainReferenceQueues();
                } else if (this.map.o0000o0.equivalent(obj, key)) {
                    return first;
                }
            }
        }
        return null;
    }

    public OooO getFirst(int i) {
        AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
        return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
    }

    public OooO getLiveEntry(Object obj, int i, long j) {
        OooO entry = getEntry(obj, i);
        if (entry == null) {
            return null;
        }
        if (!this.map.cWbN6pumKk(entry, j)) {
            return entry;
        }
        tryExpireEntries(j);
        return null;
    }

    public V getLiveValue(OooO oooO, long j) {
        if (oooO.getKey() == null) {
            tryDrainReferenceQueues();
            return null;
        }
        V v = oooO.getValueReference().get();
        if (v == null) {
            tryDrainReferenceQueues();
            return null;
        } else if (!this.map.cWbN6pumKk(oooO, j)) {
            return v;
        } else {
            tryExpireEntries(j);
            return null;
        }
    }

    public OooO getNextEvictable() {
        for (OooO next : this.accessQueue) {
            if (next.getValueReference().DxDJysLV5r() > 0) {
                return next;
            }
        }
        throw new AssertionError();
    }

    public void initTable(AtomicReferenceArray<OooO> atomicReferenceArray) {
        int length = (atomicReferenceArray.length() * 3) / 4;
        this.threshold = length;
        if (this.map.o000Ooo == CacheBuilder$OneWeigher.INSTANCE && ((long) length) == this.maxSegmentWeight) {
            this.threshold = length + 1;
        }
        this.table = atomicReferenceArray;
    }

    /* JADX INFO: finally extract failed */
    public C7297OooO0oO insertLoadingValueReference(K k, int i, boolean z) {
        lock();
        try {
            long HISPj7KHQ7 = this.map.o000.HISPj7KHQ7();
            preWriteCleanup(HISPj7KHQ7);
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            OooO oooO = atomicReferenceArray.get(length);
            OooO oooO2 = oooO;
            while (oooO2 != null) {
                Object key = oooO2.getKey();
                if (oooO2.getHash() != i || key == null || !this.map.o0000o0.equivalent(k, key)) {
                    oooO2 = oooO2.getNext();
                } else {
                    OooOOOO valueReference = oooO2.getValueReference();
                    if (!valueReference.isLoading()) {
                        if (z) {
                            long writeTime = HISPj7KHQ7 - oooO2.getWriteTime();
                            this.map.getClass();
                            if (writeTime < 0) {
                            }
                        }
                        this.modCount++;
                        C7297OooO0oO oooO0oO = new C7297OooO0oO(valueReference);
                        oooO2.setValueReference(oooO0oO);
                        unlock();
                        postWriteCleanup();
                        return oooO0oO;
                    }
                    unlock();
                    postWriteCleanup();
                    return null;
                }
            }
            this.modCount++;
            C7297OooO0oO oooO0oO2 = new C7297OooO0oO();
            OooO newEntry = newEntry(k, i, oooO);
            newEntry.setValueReference(oooO0oO2);
            atomicReferenceArray.set(length, newEntry);
            unlock();
            postWriteCleanup();
            return oooO0oO2;
        } catch (Throwable th) {
            unlock();
            postWriteCleanup();
            throw th;
        }
    }

    public C7323OooO00o loadAsync(K k, int i, C7297OooO0oO oooO0oO, Wja3o2vx62 wja3o2vx62) {
        C7323OooO00o R7N8DF4OVS = oooO0oO.R7N8DF4OVS(k, wja3o2vx62);
        R7N8DF4OVS.HISPj7KHQ7(new BsUTWEAMAI(this, k, i, oooO0oO, R7N8DF4OVS), R7N8DF4OVS.o000O00O);
        return R7N8DF4OVS;
    }

    public V loadSync(K k, int i, C7297OooO0oO oooO0oO, Wja3o2vx62 wja3o2vx62) throws ExecutionException {
        return getAndRecordStats(k, i, oooO0oO, oooO0oO.R7N8DF4OVS(k, wja3o2vx62));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0086, code lost:
        r3 = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public V lockedGetOrLoad(K r17, int r18, com.ping.comed.cache.Wja3o2vx62 r19) throws java.util.concurrent.ExecutionException {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            r16.lock()
            com.ping.comed.cache.R7N8DF4OVS r3 = r1.map     // Catch:{ all -> 0x0054 }
            oOOO0O0O.oO00OOO.OooOOo0 r3 = r3.o000     // Catch:{ all -> 0x0054 }
            long r3 = r3.HISPj7KHQ7()     // Catch:{ all -> 0x0054 }
            r1.preWriteCleanup(r3)     // Catch:{ all -> 0x0054 }
            int r5 = r1.count     // Catch:{ all -> 0x0054 }
            java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.oO00OOOo.OooO> r6 = r1.table     // Catch:{ all -> 0x0054 }
            int r7 = r6.length()     // Catch:{ all -> 0x0054 }
            r8 = 1
            int r7 = r7 - r8
            r7 = r7 & r2
            java.lang.Object r9 = r6.get(r7)     // Catch:{ all -> 0x0054 }
            oOOO0O0O.oO00OOOo.OooO r9 = (oOOO0O0O.oO00OOOo.OooO) r9     // Catch:{ all -> 0x0054 }
            r10 = r9
        L_0x0026:
            r11 = 0
            if (r10 == 0) goto L_0x0085
            java.lang.Object r12 = r10.getKey()     // Catch:{ all -> 0x0054 }
            int r13 = r10.getHash()     // Catch:{ all -> 0x0054 }
            if (r13 != r2) goto L_0x0080
            if (r12 == 0) goto L_0x0080
            com.ping.comed.cache.R7N8DF4OVS r13 = r1.map     // Catch:{ all -> 0x0054 }
            com.ping.comed.base.DxDJysLV5r r13 = r13.o0000o0     // Catch:{ all -> 0x0054 }
            boolean r13 = r13.equivalent(r0, r12)     // Catch:{ all -> 0x0054 }
            if (r13 == 0) goto L_0x0080
            oOOO0O0O.oO00OOOo.OooOOOO r13 = r10.getValueReference()     // Catch:{ all -> 0x0054 }
            boolean r14 = r13.isLoading()     // Catch:{ all -> 0x0054 }
            if (r14 == 0) goto L_0x004b
            r3 = 0
            goto L_0x0087
        L_0x004b:
            java.lang.Object r14 = r13.get()     // Catch:{ all -> 0x0054 }
            if (r14 != 0) goto L_0x0056
            com.ping.comed.cache.RemovalCause r3 = com.ping.comed.cache.RemovalCause.COLLECTED     // Catch:{ all -> 0x0054 }
            goto L_0x0060
        L_0x0054:
            r0 = move-exception
            goto L_0x00c3
        L_0x0056:
            com.ping.comed.cache.R7N8DF4OVS r15 = r1.map     // Catch:{ all -> 0x0054 }
            boolean r15 = r15.cWbN6pumKk(r10, r3)     // Catch:{ all -> 0x0054 }
            if (r15 == 0) goto L_0x0071
            com.ping.comed.cache.RemovalCause r3 = com.ping.comed.cache.RemovalCause.EXPIRED     // Catch:{ all -> 0x0054 }
        L_0x0060:
            r1.enqueueNotification(r12, r2, r13, r3)     // Catch:{ all -> 0x0054 }
            java.util.Queue<oOOO0O0O.oO00OOOo.OooO> r3 = r1.writeQueue     // Catch:{ all -> 0x0054 }
            r3.remove(r10)     // Catch:{ all -> 0x0054 }
            java.util.Queue<oOOO0O0O.oO00OOOo.OooO> r3 = r1.accessQueue     // Catch:{ all -> 0x0054 }
            r3.remove(r10)     // Catch:{ all -> 0x0054 }
            int r5 = r5 - r8
            r1.count = r5     // Catch:{ all -> 0x0054 }
            goto L_0x0086
        L_0x0071:
            r1.recordLockedRead(r10, r3)     // Catch:{ all -> 0x0054 }
            oOOO0O0O.oO00OOOo.Wja3o2vx62 r0 = r1.statsCounter     // Catch:{ all -> 0x0054 }
            r0.HISPj7KHQ7(r8)     // Catch:{ all -> 0x0054 }
            r16.unlock()
            r16.postWriteCleanup()
            return r14
        L_0x0080:
            oOOO0O0O.oO00OOOo.OooO r10 = r10.getNext()     // Catch:{ all -> 0x0054 }
            goto L_0x0026
        L_0x0085:
            r13 = r11
        L_0x0086:
            r3 = r8
        L_0x0087:
            if (r3 == 0) goto L_0x009e
            oOOO0O0O.oO00OOOo.OooO0oO r11 = new oOOO0O0O.oO00OOOo.OooO0oO     // Catch:{ all -> 0x0054 }
            r11.<init>()     // Catch:{ all -> 0x0054 }
            if (r10 != 0) goto L_0x009b
            oOOO0O0O.oO00OOOo.OooO r10 = r1.newEntry(r0, r2, r9)     // Catch:{ all -> 0x0054 }
            r10.setValueReference(r11)     // Catch:{ all -> 0x0054 }
            r6.set(r7, r10)     // Catch:{ all -> 0x0054 }
            goto L_0x009e
        L_0x009b:
            r10.setValueReference(r11)     // Catch:{ all -> 0x0054 }
        L_0x009e:
            r16.unlock()
            r16.postWriteCleanup()
            if (r3 == 0) goto L_0x00be
            monitor-enter(r10)     // Catch:{ all -> 0x00b7 }
            r3 = r19
            java.lang.Object r0 = r1.loadSync(r0, r2, r11, r3)     // Catch:{ all -> 0x00b4 }
            monitor-exit(r10)     // Catch:{ all -> 0x00b4 }
            oOOO0O0O.oO00OOOo.Wja3o2vx62 r2 = r1.statsCounter
            r2.Wja3o2vx62(r8)
            return r0
        L_0x00b4:
            r0 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x00b4 }
            throw r0     // Catch:{ all -> 0x00b7 }
        L_0x00b7:
            r0 = move-exception
            oOOO0O0O.oO00OOOo.Wja3o2vx62 r2 = r1.statsCounter
            r2.Wja3o2vx62(r8)
            throw r0
        L_0x00be:
            java.lang.Object r0 = r1.waitForLoadingValue(r10, r0, r13)
            return r0
        L_0x00c3:
            r16.unlock()
            r16.postWriteCleanup()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.LocalCache$Segment.lockedGetOrLoad(java.lang.Object, int, com.ping.comed.cache.Wja3o2vx62):java.lang.Object");
    }

    public OooO newEntry(K k, int i, OooO oooO) {
        LocalCache$EntryFactory localCache$EntryFactory = this.map.o0000OOO;
        k.getClass();
        return localCache$EntryFactory.newEntry(this, k, i, oooO);
    }

    public AtomicReferenceArray<OooO> newEntryArray(int i) {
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

    public V put(K k, int i, V v, boolean z) {
        int i2;
        lock();
        try {
            long HISPj7KHQ7 = this.map.o000.HISPj7KHQ7();
            preWriteCleanup(HISPj7KHQ7);
            if (this.count + 1 > this.threshold) {
                expand();
            }
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            int length = i & (atomicReferenceArray.length() - 1);
            OooO oooO = atomicReferenceArray.get(length);
            OooO oooO2 = oooO;
            while (true) {
                if (oooO2 == null) {
                    this.modCount++;
                    OooO newEntry = newEntry(k, i, oooO);
                    setValue(newEntry, k, v, HISPj7KHQ7);
                    atomicReferenceArray.set(length, newEntry);
                    this.count++;
                    break;
                }
                Object key = oooO2.getKey();
                if (oooO2.getHash() != i || key == null || !this.map.o0000o0.equivalent(k, key)) {
                    oooO2 = oooO2.getNext();
                } else {
                    OooOOOO valueReference = oooO2.getValueReference();
                    V v2 = valueReference.get();
                    if (v2 == null) {
                        this.modCount++;
                        if (valueReference.isActive()) {
                            enqueueNotification(k, i, valueReference, RemovalCause.COLLECTED);
                            setValue(oooO2, k, v, HISPj7KHQ7);
                            i2 = this.count;
                        } else {
                            setValue(oooO2, k, v, HISPj7KHQ7);
                            i2 = this.count + 1;
                        }
                        this.count = i2;
                    } else {
                        if (z) {
                            recordLockedRead(oooO2, HISPj7KHQ7);
                        } else {
                            this.modCount++;
                            enqueueNotification(k, i, valueReference, RemovalCause.REPLACED);
                            setValue(oooO2, k, v, HISPj7KHQ7);
                            evictEntries();
                        }
                        return v2;
                    }
                }
            }
            evictEntries();
            unlock();
            postWriteCleanup();
            return null;
        } finally {
            unlock();
            postWriteCleanup();
        }
    }

    public boolean reclaimKey(OooO oooO, int i) {
        lock();
        try {
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            OooO oooO2 = atomicReferenceArray.get(length);
            for (OooO oooO3 = oooO2; oooO3 != null; oooO3 = oooO3.getNext()) {
                if (oooO3 == oooO) {
                    this.modCount++;
                    OooO removeValueFromChain = removeValueFromChain(oooO2, oooO3, oooO3.getKey(), i, oooO3.getValueReference(), RemovalCause.COLLECTED);
                    int i2 = this.count;
                    atomicReferenceArray.set(length, removeValueFromChain);
                    this.count = i2 - 1;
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

    public boolean reclaimValue(K k, int i, OooOOOO oooOOOO) {
        lock();
        try {
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            OooO oooO = atomicReferenceArray.get(length);
            OooO oooO2 = oooO;
            while (oooO2 != null) {
                Object key = oooO2.getKey();
                if (oooO2.getHash() != i || key == null || !this.map.o0000o0.equivalent(k, key)) {
                    oooO2 = oooO2.getNext();
                } else if (oooO2.getValueReference() == oooOOOO) {
                    this.modCount++;
                    OooO removeValueFromChain = removeValueFromChain(oooO, oooO2, key, i, oooOOOO, RemovalCause.COLLECTED);
                    int i2 = this.count;
                    atomicReferenceArray.set(length, removeValueFromChain);
                    this.count = i2 - 1;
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

    public void recordLockedRead(OooO oooO, long j) {
        if (this.map.DxDJysLV5r()) {
            oooO.setAccessTime(j);
        }
        this.accessQueue.add(oooO);
    }

    public void recordRead(OooO oooO, long j) {
        if (this.map.DxDJysLV5r()) {
            oooO.setAccessTime(j);
        }
        this.recencyQueue.add(oooO);
    }

    public void recordWrite(OooO oooO, int i, long j) {
        drainRecencyQueue();
        this.totalWeight += i;
        if (this.map.DxDJysLV5r()) {
            oooO.setAccessTime(j);
        }
        if (this.map.BsUTWEAMAI()) {
            oooO.setWriteTime(j);
        }
        this.accessQueue.add(oooO);
        this.writeQueue.add(oooO);
    }

    public V refresh(K k, int i, Wja3o2vx62 wja3o2vx62, boolean z) {
        C7297OooO0oO insertLoadingValueReference = insertLoadingValueReference(k, i, z);
        if (insertLoadingValueReference == null) {
            return null;
        }
        C7323OooO00o loadAsync = loadAsync(k, i, insertLoadingValueReference, wja3o2vx62);
        if (loadAsync.isDone()) {
            try {
                return DxDJysLV5r.OooOOO0(loadAsync);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public V remove(Object obj, int i) {
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.o000.HISPj7KHQ7());
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            OooO oooO = atomicReferenceArray.get(length);
            OooO oooO2 = oooO;
            while (true) {
                if (oooO2 == null) {
                    break;
                }
                Object key = oooO2.getKey();
                if (oooO2.getHash() != i || key == null || !this.map.o0000o0.equivalent(obj, key)) {
                    oooO2 = oooO2.getNext();
                } else {
                    OooOOOO valueReference = oooO2.getValueReference();
                    V v = valueReference.get();
                    if (v != null) {
                        removalCause = RemovalCause.EXPLICIT;
                    } else if (valueReference.isActive()) {
                        removalCause = RemovalCause.COLLECTED;
                    }
                    RemovalCause removalCause2 = removalCause;
                    this.modCount++;
                    OooO removeValueFromChain = removeValueFromChain(oooO, oooO2, key, i, valueReference, removalCause2);
                    int i2 = this.count;
                    atomicReferenceArray.set(length, removeValueFromChain);
                    this.count = i2 - 1;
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

    public void removeCollectedEntry(OooO oooO) {
        enqueueNotification(oooO, RemovalCause.COLLECTED);
        this.writeQueue.remove(oooO);
        this.accessQueue.remove(oooO);
    }

    public boolean removeEntry(OooO oooO, int i, RemovalCause removalCause) {
        AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
        int length = (atomicReferenceArray.length() - 1) & i;
        OooO oooO2 = atomicReferenceArray.get(length);
        for (OooO oooO3 = oooO2; oooO3 != null; oooO3 = oooO3.getNext()) {
            if (oooO3 == oooO) {
                this.modCount++;
                OooO removeValueFromChain = removeValueFromChain(oooO2, oooO3, oooO3.getKey(), i, oooO3.getValueReference(), removalCause);
                int i2 = this.count;
                atomicReferenceArray.set(length, removeValueFromChain);
                this.count = i2 - 1;
                return true;
            }
        }
        return false;
    }

    public OooO removeEntryFromChain(OooO oooO, OooO oooO2) {
        int i = this.count;
        OooO next = oooO2.getNext();
        while (oooO != oooO2) {
            OooO copyEntry = copyEntry(oooO, next);
            if (copyEntry != null) {
                next = copyEntry;
            } else {
                removeCollectedEntry(oooO);
                i--;
            }
            oooO = oooO.getNext();
        }
        this.count = i;
        return next;
    }

    public boolean removeLoadingValue(K k, int i, C7297OooO0oO oooO0oO) {
        lock();
        try {
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            OooO oooO = atomicReferenceArray.get(length);
            OooO oooO2 = oooO;
            while (true) {
                if (oooO2 == null) {
                    break;
                }
                Object key = oooO2.getKey();
                if (oooO2.getHash() != i || key == null || !this.map.o0000o0.equivalent(k, key)) {
                    oooO2 = oooO2.getNext();
                } else if (oooO2.getValueReference() == oooO0oO) {
                    if (oooO0oO.o0000OO.isActive()) {
                        oooO2.setValueReference(oooO0oO.o0000OO);
                    } else {
                        atomicReferenceArray.set(length, removeEntryFromChain(oooO, oooO2));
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

    public OooO removeValueFromChain(OooO oooO, OooO oooO2, K k, int i, OooOOOO oooOOOO, RemovalCause removalCause) {
        enqueueNotification(k, i, oooOOOO, removalCause);
        this.writeQueue.remove(oooO2);
        this.accessQueue.remove(oooO2);
        if (!oooOOOO.isLoading()) {
            return removeEntryFromChain(oooO, oooO2);
        }
        oooOOOO.eyd3OXAZgV((Object) null);
        return oooO;
    }

    /* JADX INFO: finally extract failed */
    public V replace(K k, int i, V v) {
        K k2 = k;
        int i2 = i;
        lock();
        try {
            long HISPj7KHQ7 = this.map.o000.HISPj7KHQ7();
            preWriteCleanup(HISPj7KHQ7);
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            int length = i2 & (atomicReferenceArray.length() - 1);
            OooO oooO = atomicReferenceArray.get(length);
            OooO oooO2 = oooO;
            while (true) {
                if (oooO2 == null) {
                    break;
                }
                Object key = oooO2.getKey();
                if (oooO2.getHash() != i2 || key == null || !this.map.o0000o0.equivalent(k, key)) {
                    oooO2 = oooO2.getNext();
                } else {
                    OooOOOO valueReference = oooO2.getValueReference();
                    V v2 = valueReference.get();
                    if (v2 != null) {
                        this.modCount++;
                        enqueueNotification(k, i, valueReference, RemovalCause.REPLACED);
                        setValue(oooO2, k, v, HISPj7KHQ7);
                        evictEntries();
                        unlock();
                        postWriteCleanup();
                        return v2;
                    } else if (valueReference.isActive()) {
                        this.modCount++;
                        OooO removeValueFromChain = removeValueFromChain(oooO, oooO2, key, i, valueReference, RemovalCause.COLLECTED);
                        int i3 = this.count;
                        atomicReferenceArray.set(length, removeValueFromChain);
                        this.count = i3 - 1;
                    }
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
                C7309OooOoOO oooOoOO = (C7309OooOoOO) r7n8df4ovs.o0000oOO.poll();
                if (oooOoOO != null) {
                    try {
                        r7n8df4ovs.o0000oO0.onRemoval(oooOoOO);
                    } catch (Throwable th) {
                        R7N8DF4OVS.o000O00.log(Level.WARNING, "Exception thrown by removal listener", th);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public V scheduleRefresh(OooO oooO, K k, int i, V v, long j, Wja3o2vx62 wja3o2vx62) {
        this.map.getClass();
        return v;
    }

    public void setValue(OooO oooO, K k, V v, long j) {
        OooOOOO valueReference = oooO.getValueReference();
        int weigh = this.map.o000Ooo.weigh(k, v);
        C6887OooO0oo.OooOOo(weigh >= 0, "Weights must be non-negative");
        oooO.setValueReference(this.map.o000OoO.referenceValue(this, oooO, v, weigh));
        recordWrite(oooO, weigh, j);
        valueReference.eyd3OXAZgV(v);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0048, code lost:
        r1 = r2.getValueReference();
        r3 = r1.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0050, code lost:
        if (r13 == r1) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        if (r3 != null) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0056, code lost:
        if (r1 == com.ping.comed.cache.R7N8DF4OVS.o000Oo0) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0059, code lost:
        enqueueNotification(r11, r12, new oOOO0O0O.oO00OOOo.C7305OooOo0O(r14, 0), com.ping.comed.cache.RemovalCause.REPLACED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0064, code lost:
        unlock();
        postWriteCleanup();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x006a, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r10.modCount++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        if (r13.o0000OO.isActive() == false) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0078, code lost:
        if (r3 != null) goto L_0x007d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007a, code lost:
        r1 = com.ping.comed.cache.RemovalCause.COLLECTED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007d, code lost:
        r1 = com.ping.comed.cache.RemovalCause.REPLACED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x007f, code lost:
        enqueueNotification(r11, r12, r13, r1);
        r0 = r0 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0084, code lost:
        setValue(r2, r11, r14, r5);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean storeLoadedValue(K r11, int r12, oOOO0O0O.oO00OOOo.C7297OooO0oO r13, V r14) {
        /*
            r10 = this;
            r10.lock()
            com.ping.comed.cache.R7N8DF4OVS r0 = r10.map     // Catch:{ all -> 0x001d }
            oOOO0O0O.oO00OOO.OooOOo0 r0 = r0.o000     // Catch:{ all -> 0x001d }
            long r5 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x001d }
            r10.preWriteCleanup(r5)     // Catch:{ all -> 0x001d }
            int r0 = r10.count     // Catch:{ all -> 0x001d }
            r7 = 1
            int r0 = r0 + r7
            int r1 = r10.threshold     // Catch:{ all -> 0x001d }
            if (r0 <= r1) goto L_0x0020
            r10.expand()     // Catch:{ all -> 0x001d }
            int r0 = r10.count     // Catch:{ all -> 0x001d }
            int r0 = r0 + r7
            goto L_0x0020
        L_0x001d:
            r11 = move-exception
            goto L_0x00af
        L_0x0020:
            java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.oO00OOOo.OooO> r8 = r10.table     // Catch:{ all -> 0x001d }
            int r1 = r8.length()     // Catch:{ all -> 0x001d }
            int r1 = r1 - r7
            r9 = r12 & r1
            java.lang.Object r1 = r8.get(r9)     // Catch:{ all -> 0x001d }
            oOOO0O0O.oO00OOOo.OooO r1 = (oOOO0O0O.oO00OOOo.OooO) r1     // Catch:{ all -> 0x001d }
            r2 = r1
        L_0x0030:
            if (r2 == 0) goto L_0x0090
            java.lang.Object r3 = r2.getKey()     // Catch:{ all -> 0x001d }
            int r4 = r2.getHash()     // Catch:{ all -> 0x001d }
            if (r4 != r12) goto L_0x008b
            if (r3 == 0) goto L_0x008b
            com.ping.comed.cache.R7N8DF4OVS r4 = r10.map     // Catch:{ all -> 0x001d }
            com.ping.comed.base.DxDJysLV5r r4 = r4.o0000o0     // Catch:{ all -> 0x001d }
            boolean r3 = r4.equivalent(r11, r3)     // Catch:{ all -> 0x001d }
            if (r3 == 0) goto L_0x008b
            oOOO0O0O.oO00OOOo.OooOOOO r1 = r2.getValueReference()     // Catch:{ all -> 0x001d }
            java.lang.Object r3 = r1.get()     // Catch:{ all -> 0x001d }
            if (r13 == r1) goto L_0x006b
            if (r3 != 0) goto L_0x0059
            oOOO0O0O.oO00OOOo.OooO00o r4 = com.ping.comed.cache.R7N8DF4OVS.o000Oo0     // Catch:{ all -> 0x001d }
            if (r1 == r4) goto L_0x0059
            goto L_0x006b
        L_0x0059:
            oOOO0O0O.oO00OOOo.OooOo0O r13 = new oOOO0O0O.oO00OOOo.OooOo0O     // Catch:{ all -> 0x001d }
            r0 = 0
            r13.<init>(r14, r0)     // Catch:{ all -> 0x001d }
            com.ping.comed.cache.RemovalCause r14 = com.ping.comed.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x001d }
            r10.enqueueNotification(r11, r12, r13, r14)     // Catch:{ all -> 0x001d }
            r10.unlock()
            r10.postWriteCleanup()
            return r0
        L_0x006b:
            int r1 = r10.modCount     // Catch:{ all -> 0x001d }
            int r1 = r1 + r7
            r10.modCount = r1     // Catch:{ all -> 0x001d }
            oOOO0O0O.oO00OOOo.OooOOOO r1 = r13.o0000OO     // Catch:{ all -> 0x001d }
            boolean r1 = r1.isActive()     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x0084
            if (r3 != 0) goto L_0x007d
            com.ping.comed.cache.RemovalCause r1 = com.ping.comed.cache.RemovalCause.COLLECTED     // Catch:{ all -> 0x001d }
            goto L_0x007f
        L_0x007d:
            com.ping.comed.cache.RemovalCause r1 = com.ping.comed.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x001d }
        L_0x007f:
            r10.enqueueNotification(r11, r12, r13, r1)     // Catch:{ all -> 0x001d }
            int r0 = r0 + -1
        L_0x0084:
            r1 = r10
            r3 = r11
            r4 = r14
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x001d }
            goto L_0x00a3
        L_0x008b:
            oOOO0O0O.oO00OOOo.OooO r2 = r2.getNext()     // Catch:{ all -> 0x001d }
            goto L_0x0030
        L_0x0090:
            int r13 = r10.modCount     // Catch:{ all -> 0x001d }
            int r13 = r13 + r7
            r10.modCount = r13     // Catch:{ all -> 0x001d }
            oOOO0O0O.oO00OOOo.OooO r12 = r10.newEntry(r11, r12, r1)     // Catch:{ all -> 0x001d }
            r1 = r10
            r2 = r12
            r3 = r11
            r4 = r14
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x001d }
            r8.set(r9, r12)     // Catch:{ all -> 0x001d }
        L_0x00a3:
            r10.count = r0     // Catch:{ all -> 0x001d }
            r10.evictEntries()     // Catch:{ all -> 0x001d }
            r10.unlock()
            r10.postWriteCleanup()
            return r7
        L_0x00af:
            r10.unlock()
            r10.postWriteCleanup()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.LocalCache$Segment.storeLoadedValue(java.lang.Object, int, oOOO0O0O.oO00OOOo.OooO0oO, java.lang.Object):boolean");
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

    public V waitForLoadingValue(OooO oooO, K k, OooOOOO oooOOOO) throws ExecutionException {
        if (oooOOOO.isLoading()) {
            C6887OooO0oo.OooOOoo(!Thread.holdsLock(oooO), "Recursive load of: %s", k);
            try {
                V Wja3o2vx62 = oooOOOO.Wja3o2vx62();
                if (Wja3o2vx62 != null) {
                    recordRead(oooO, this.map.o000.HISPj7KHQ7());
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

    public void enqueueNotification(OooO oooO, RemovalCause removalCause) {
        enqueueNotification(oooO.getKey(), oooO.getHash(), oooO.getValueReference(), removalCause);
    }

    public V get(K k, int i, Wja3o2vx62 wja3o2vx62) throws ExecutionException {
        OooO entry;
        k.getClass();
        wja3o2vx62.getClass();
        try {
            if (!(this.count == 0 || (entry = getEntry(k, i)) == null)) {
                long HISPj7KHQ7 = this.map.o000.HISPj7KHQ7();
                Object liveValue = getLiveValue(entry, HISPj7KHQ7);
                if (liveValue != null) {
                    recordRead(entry, HISPj7KHQ7);
                    this.statsCounter.HISPj7KHQ7(1);
                    V scheduleRefresh = scheduleRefresh(entry, k, i, liveValue, HISPj7KHQ7, wja3o2vx62);
                    postReadCleanup();
                    return scheduleRefresh;
                }
                OooOOOO valueReference = entry.getValueReference();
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

    public boolean remove(Object obj, int i, Object obj2) {
        RemovalCause removalCause;
        lock();
        try {
            preWriteCleanup(this.map.o000.HISPj7KHQ7());
            AtomicReferenceArray<OooO> atomicReferenceArray = this.table;
            boolean z = true;
            int length = (atomicReferenceArray.length() - 1) & i;
            OooO oooO = atomicReferenceArray.get(length);
            OooO oooO2 = oooO;
            while (true) {
                if (oooO2 == null) {
                    break;
                }
                Object key = oooO2.getKey();
                if (oooO2.getHash() != i || key == null || !this.map.o0000o0.equivalent(obj, key)) {
                    oooO2 = oooO2.getNext();
                } else {
                    OooOOOO valueReference = oooO2.getValueReference();
                    Object obj3 = valueReference.get();
                    if (this.map.o000O000.equivalent(obj2, obj3)) {
                        removalCause = RemovalCause.EXPLICIT;
                    } else if (obj3 == null && valueReference.isActive()) {
                        removalCause = RemovalCause.COLLECTED;
                    }
                    this.modCount++;
                    OooO removeValueFromChain = removeValueFromChain(oooO, oooO2, key, i, valueReference, removalCause);
                    int i2 = this.count;
                    atomicReferenceArray.set(length, removeValueFromChain);
                    this.count = i2 - 1;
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

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0043, code lost:
        if (r1 != null) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0049, code lost:
        if (r12.isActive() == false) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004b, code lost:
        r8.modCount++;
        r0 = removeValueFromChain(r2, r3, r4, r15, r12, com.ping.comed.cache.RemovalCause.COLLECTED);
        r1 = r8.count;
        r9.set(r11, r0);
        r8.count = r1 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006e, code lost:
        if (r8.map.o000O000.equivalent(r16, r1) == false) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0070, code lost:
        r8.modCount++;
        enqueueNotification(r14, r15, r12, com.ping.comed.cache.RemovalCause.REPLACED);
        setValue(r3, r14, r17, r6);
        evictEntries();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0086, code lost:
        unlock();
        postWriteCleanup();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008c, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        recordLockedRead(r3, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003b, code lost:
        r12 = r3.getValueReference();
        r1 = r12.get();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean replace(K r14, int r15, V r16, V r17) {
        /*
            r13 = this;
            r8 = r13
            r0 = r14
            r5 = r15
            r13.lock()
            com.ping.comed.cache.R7N8DF4OVS r1 = r8.map     // Catch:{ all -> 0x0062 }
            oOOO0O0O.oO00OOO.OooOOo0 r1 = r1.o000     // Catch:{ all -> 0x0062 }
            long r6 = r1.HISPj7KHQ7()     // Catch:{ all -> 0x0062 }
            r13.preWriteCleanup(r6)     // Catch:{ all -> 0x0062 }
            java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.oO00OOOo.OooO> r9 = r8.table     // Catch:{ all -> 0x0062 }
            int r1 = r9.length()     // Catch:{ all -> 0x0062 }
            r10 = 1
            int r1 = r1 - r10
            r11 = r5 & r1
            java.lang.Object r1 = r9.get(r11)     // Catch:{ all -> 0x0062 }
            r2 = r1
            oOOO0O0O.oO00OOOo.OooO r2 = (oOOO0O0O.oO00OOOo.OooO) r2     // Catch:{ all -> 0x0062 }
            r3 = r2
        L_0x0023:
            if (r3 == 0) goto L_0x0098
            java.lang.Object r4 = r3.getKey()     // Catch:{ all -> 0x0062 }
            int r1 = r3.getHash()     // Catch:{ all -> 0x0062 }
            if (r1 != r5) goto L_0x0091
            if (r4 == 0) goto L_0x0091
            com.ping.comed.cache.R7N8DF4OVS r1 = r8.map     // Catch:{ all -> 0x0062 }
            com.ping.comed.base.DxDJysLV5r r1 = r1.o0000o0     // Catch:{ all -> 0x0062 }
            boolean r1 = r1.equivalent(r14, r4)     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x0091
            oOOO0O0O.oO00OOOo.OooOOOO r12 = r3.getValueReference()     // Catch:{ all -> 0x0062 }
            java.lang.Object r1 = r12.get()     // Catch:{ all -> 0x0062 }
            if (r1 != 0) goto L_0x0064
            boolean r0 = r12.isActive()     // Catch:{ all -> 0x0062 }
            if (r0 == 0) goto L_0x0098
            int r0 = r8.modCount     // Catch:{ all -> 0x0062 }
            int r0 = r0 + r10
            r8.modCount = r0     // Catch:{ all -> 0x0062 }
            com.ping.comed.cache.RemovalCause r7 = com.ping.comed.cache.RemovalCause.COLLECTED     // Catch:{ all -> 0x0062 }
            r1 = r13
            r5 = r15
            r6 = r12
            oOOO0O0O.oO00OOOo.OooO r0 = r1.removeValueFromChain(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0062 }
            int r1 = r8.count     // Catch:{ all -> 0x0062 }
            r9.set(r11, r0)     // Catch:{ all -> 0x0062 }
            int r1 = r1 - r10
            r8.count = r1     // Catch:{ all -> 0x0062 }
            goto L_0x0098
        L_0x0062:
            r0 = move-exception
            goto L_0x00a0
        L_0x0064:
            com.ping.comed.cache.R7N8DF4OVS r2 = r8.map     // Catch:{ all -> 0x0062 }
            com.ping.comed.base.DxDJysLV5r r2 = r2.o000O000     // Catch:{ all -> 0x0062 }
            r4 = r16
            boolean r1 = r2.equivalent(r4, r1)     // Catch:{ all -> 0x0062 }
            if (r1 == 0) goto L_0x008d
            int r1 = r8.modCount     // Catch:{ all -> 0x0062 }
            int r1 = r1 + r10
            r8.modCount = r1     // Catch:{ all -> 0x0062 }
            com.ping.comed.cache.RemovalCause r1 = com.ping.comed.cache.RemovalCause.REPLACED     // Catch:{ all -> 0x0062 }
            r13.enqueueNotification(r14, r15, r12, r1)     // Catch:{ all -> 0x0062 }
            r1 = r13
            r2 = r3
            r3 = r14
            r4 = r17
            r5 = r6
            r1.setValue(r2, r3, r4, r5)     // Catch:{ all -> 0x0062 }
            r13.evictEntries()     // Catch:{ all -> 0x0062 }
            r13.unlock()
            r13.postWriteCleanup()
            return r10
        L_0x008d:
            r13.recordLockedRead(r3, r6)     // Catch:{ all -> 0x0062 }
            goto L_0x0098
        L_0x0091:
            r4 = r16
            oOOO0O0O.oO00OOOo.OooO r3 = r3.getNext()     // Catch:{ all -> 0x0062 }
            goto L_0x0023
        L_0x0098:
            r13.unlock()
            r13.postWriteCleanup()
            r0 = 0
            return r0
        L_0x00a0:
            r13.unlock()
            r13.postWriteCleanup()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.LocalCache$Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
    }
}
