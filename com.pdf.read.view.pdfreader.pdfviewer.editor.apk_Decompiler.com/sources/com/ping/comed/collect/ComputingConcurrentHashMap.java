package com.ping.comed.collect;

import com.ping.comed.base.DxDJysLV5r;
import com.ping.comed.collect.MapMakerInternalMap;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import oOOO0O0O.oO00OOO.OooO0OO;

class ComputingConcurrentHashMap<K, V> extends MapMakerInternalMap<K, V> {
    private static final long serialVersionUID = 4;
    final OooO0OO computingFunction;

    public static final class ComputingSegment<K, V> extends MapMakerInternalMap.Segment<K, V> {
        public ComputingSegment(MapMakerInternalMap<K, V> mapMakerInternalMap, int i, int i2) {
            super(mapMakerInternalMap, i, i2);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
            if (r3 == null) goto L_0x0030;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0025, code lost:
            if (put(r8, r9, r3, true) == null) goto L_0x0030;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0027, code lost:
            enqueueNotification(r8, r9, r3, com.ping.comed.collect.MapMaker$RemovalCause.REPLACED);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x002d, code lost:
            r10 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x002e, code lost:
            r2 = r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0032, code lost:
            if (r4 != 0) goto L_0x0037;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0034, code lost:
            java.lang.System.nanoTime();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0037, code lost:
            if (r3 != null) goto L_0x003c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0039, code lost:
            clearValue(r8, r9, r11);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x003c, code lost:
            return r3;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public V compute(K r8, int r9, oOOO0O0O.oOo00Oo0.o0000 r10, com.ping.comed.collect.OooOOO r11) throws java.util.concurrent.ExecutionException {
            /*
                r7 = this;
                java.lang.System.nanoTime()
                r0 = 0
                r2 = 0
                monitor-enter(r10)     // Catch:{ all -> 0x0058 }
                r11.getClass()     // Catch:{ all -> 0x0051 }
                oOOO0O0O.oO00OOO.OooO0OO r3 = r11.o0000OO     // Catch:{ all -> 0x0041 }
                java.lang.Object r3 = r3.apply(r8)     // Catch:{ all -> 0x0041 }
                oOOO0O0O.oOo00Oo0.OooOo00 r4 = new oOOO0O0O.oOo00Oo0.OooOo00     // Catch:{ all -> 0x0051 }
                r5 = 0
                r4.<init>(r3, r5)     // Catch:{ all -> 0x0051 }
                r11.R7N8DF4OVS(r4)     // Catch:{ all -> 0x0051 }
                long r4 = java.lang.System.nanoTime()     // Catch:{ all -> 0x003f }
                monitor-exit(r10)     // Catch:{ all -> 0x003d }
                if (r3 == 0) goto L_0x0030
                r10 = 1
                java.lang.Object r10 = r7.put(r8, r9, r3, r10)     // Catch:{ all -> 0x002d }
                if (r10 == 0) goto L_0x0030
                com.ping.comed.collect.MapMaker$RemovalCause r10 = com.ping.comed.collect.MapMaker$RemovalCause.REPLACED     // Catch:{ all -> 0x002d }
                r7.enqueueNotification(r8, r9, r3, r10)     // Catch:{ all -> 0x002d }
                goto L_0x0030
            L_0x002d:
                r10 = move-exception
                r2 = r3
                goto L_0x005a
            L_0x0030:
                int r10 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r10 != 0) goto L_0x0037
                java.lang.System.nanoTime()
            L_0x0037:
                if (r3 != 0) goto L_0x003c
                r7.clearValue(r8, r9, r11)
            L_0x003c:
                return r3
            L_0x003d:
                r2 = move-exception
                goto L_0x0056
            L_0x003f:
                r2 = move-exception
                goto L_0x0055
            L_0x0041:
                r3 = move-exception
                oOOO0O0O.oOo00Oo0.OooOo00 r4 = new oOOO0O0O.oOo00Oo0.OooOo00     // Catch:{ all -> 0x0051 }
                r5 = 2
                r4.<init>(r3, r5)     // Catch:{ all -> 0x0051 }
                r11.R7N8DF4OVS(r4)     // Catch:{ all -> 0x0051 }
                java.util.concurrent.ExecutionException r4 = new java.util.concurrent.ExecutionException     // Catch:{ all -> 0x0051 }
                r4.<init>(r3)     // Catch:{ all -> 0x0051 }
                throw r4     // Catch:{ all -> 0x0051 }
            L_0x0051:
                r3 = move-exception
                r6 = r3
                r3 = r2
                r2 = r6
            L_0x0055:
                r4 = r0
            L_0x0056:
                monitor-exit(r10)     // Catch:{ all -> 0x003d }
                throw r2     // Catch:{ all -> 0x002d }
            L_0x0058:
                r10 = move-exception
                r4 = r0
            L_0x005a:
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 != 0) goto L_0x0061
                java.lang.System.nanoTime()
            L_0x0061:
                if (r2 != 0) goto L_0x0066
                r7.clearValue(r8, r9, r11)
            L_0x0066:
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.ComputingConcurrentHashMap.ComputingSegment.compute(java.lang.Object, int, oOOO0O0O.oOo00Oo0.o0000, com.ping.comed.collect.OooOOO):java.lang.Object");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
            if (r0.getValueReference().DxDJysLV5r() == false) goto L_0x0023;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x005a, code lost:
            if (r5.getValueReference().DxDJysLV5r() == false) goto L_0x005e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x005c, code lost:
            r0 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x005e, code lost:
            r7 = r5.getValueReference().get();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0066, code lost:
            if (r7 != null) goto L_0x006e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0068, code lost:
            r8 = com.ping.comed.collect.MapMaker$RemovalCause.COLLECTED;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:0x0074, code lost:
            if (r9.map.expires() == false) goto L_0x0091;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x007c, code lost:
            if (r9.map.isExpired(r5) == false) goto L_0x0091;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:35:0x007e, code lost:
            r8 = com.ping.comed.collect.MapMaker$RemovalCause.EXPIRED;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:0x0080, code lost:
            enqueueNotification(r6, r11, r7, r8);
            r9.evictionQueue.remove(r5);
            r9.expirationQueue.remove(r5);
            r9.count = r0 - 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:0x0091, code lost:
            recordLockedRead(r5);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
            unlock();
            postWriteCleanup();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:40:0x009a, code lost:
            postReadCleanup();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x009d, code lost:
            return r7;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public V getOrCompute(K r10, int r11, oOOO0O0O.oO00OOO.OooO0OO r12) throws java.util.concurrent.ExecutionException {
            /*
                r9 = this;
            L_0x0000:
                oOOO0O0O.oOo00Oo0.o0000 r0 = r9.getEntry(r10, r11)     // Catch:{ all -> 0x0013 }
                if (r0 == 0) goto L_0x0016
                java.lang.Object r1 = r9.getLiveValue(r0)     // Catch:{ all -> 0x0013 }
                if (r1 == 0) goto L_0x0016
                r9.recordRead(r0)     // Catch:{ all -> 0x0013 }
                r9.postReadCleanup()
                return r1
            L_0x0013:
                r10 = move-exception
                goto L_0x00f1
            L_0x0016:
                r1 = 1
                if (r0 == 0) goto L_0x0023
                oOOO0O0O.oOo00Oo0.o0000O0O r2 = r0.getValueReference()     // Catch:{ all -> 0x0013 }
                boolean r2 = r2.DxDJysLV5r()     // Catch:{ all -> 0x0013 }
                if (r2 != 0) goto L_0x00cf
            L_0x0023:
                r9.lock()     // Catch:{ all -> 0x0013 }
                r9.preWriteCleanup()     // Catch:{ all -> 0x006b }
                int r0 = r9.count     // Catch:{ all -> 0x006b }
                java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.oOo00Oo0.o0000> r2 = r9.table     // Catch:{ all -> 0x006b }
                int r3 = r2.length()     // Catch:{ all -> 0x006b }
                int r3 = r3 - r1
                r3 = r3 & r11
                java.lang.Object r4 = r2.get(r3)     // Catch:{ all -> 0x006b }
                oOOO0O0O.oOo00Oo0.o0000 r4 = (oOOO0O0O.oOo00Oo0.o0000) r4     // Catch:{ all -> 0x006b }
                r5 = r4
            L_0x003a:
                if (r5 == 0) goto L_0x00a3
                java.lang.Object r6 = r5.getKey()     // Catch:{ all -> 0x006b }
                int r7 = r5.getHash()     // Catch:{ all -> 0x006b }
                if (r7 != r11) goto L_0x009e
                if (r6 == 0) goto L_0x009e
                com.ping.comed.collect.MapMakerInternalMap<K, V> r7 = r9.map     // Catch:{ all -> 0x006b }
                com.ping.comed.base.DxDJysLV5r r7 = r7.keyEquivalence     // Catch:{ all -> 0x006b }
                boolean r7 = r7.equivalent(r10, r6)     // Catch:{ all -> 0x006b }
                if (r7 == 0) goto L_0x009e
                oOOO0O0O.oOo00Oo0.o0000O0O r7 = r5.getValueReference()     // Catch:{ all -> 0x006b }
                boolean r7 = r7.DxDJysLV5r()     // Catch:{ all -> 0x006b }
                if (r7 == 0) goto L_0x005e
                r0 = 0
                goto L_0x00a4
            L_0x005e:
                oOOO0O0O.oOo00Oo0.o0000O0O r7 = r5.getValueReference()     // Catch:{ all -> 0x006b }
                java.lang.Object r7 = r7.get()     // Catch:{ all -> 0x006b }
                if (r7 != 0) goto L_0x006e
                com.ping.comed.collect.MapMaker$RemovalCause r8 = com.ping.comed.collect.MapMaker$RemovalCause.COLLECTED     // Catch:{ all -> 0x006b }
                goto L_0x0080
            L_0x006b:
                r10 = move-exception
                goto L_0x00ea
            L_0x006e:
                com.ping.comed.collect.MapMakerInternalMap<K, V> r8 = r9.map     // Catch:{ all -> 0x006b }
                boolean r8 = r8.expires()     // Catch:{ all -> 0x006b }
                if (r8 == 0) goto L_0x0091
                com.ping.comed.collect.MapMakerInternalMap<K, V> r8 = r9.map     // Catch:{ all -> 0x006b }
                boolean r8 = r8.isExpired(r5)     // Catch:{ all -> 0x006b }
                if (r8 == 0) goto L_0x0091
                com.ping.comed.collect.MapMaker$RemovalCause r8 = com.ping.comed.collect.MapMaker$RemovalCause.EXPIRED     // Catch:{ all -> 0x006b }
            L_0x0080:
                r9.enqueueNotification(r6, r11, r7, r8)     // Catch:{ all -> 0x006b }
                java.util.Queue<oOOO0O0O.oOo00Oo0.o0000> r6 = r9.evictionQueue     // Catch:{ all -> 0x006b }
                r6.remove(r5)     // Catch:{ all -> 0x006b }
                java.util.Queue<oOOO0O0O.oOo00Oo0.o0000> r6 = r9.expirationQueue     // Catch:{ all -> 0x006b }
                r6.remove(r5)     // Catch:{ all -> 0x006b }
                int r0 = r0 - r1
                r9.count = r0     // Catch:{ all -> 0x006b }
                goto L_0x00a3
            L_0x0091:
                r9.recordLockedRead(r5)     // Catch:{ all -> 0x006b }
                r9.unlock()     // Catch:{ all -> 0x0013 }
                r9.postWriteCleanup()     // Catch:{ all -> 0x0013 }
                r9.postReadCleanup()
                return r7
            L_0x009e:
                oOOO0O0O.oOo00Oo0.o0000 r5 = r5.getNext()     // Catch:{ all -> 0x006b }
                goto L_0x003a
            L_0x00a3:
                r0 = r1
            L_0x00a4:
                if (r0 == 0) goto L_0x00bd
                com.ping.comed.collect.OooOOO r6 = new com.ping.comed.collect.OooOOO     // Catch:{ all -> 0x006b }
                r6.<init>(r12)     // Catch:{ all -> 0x006b }
                if (r5 != 0) goto L_0x00b9
                oOOO0O0O.oOo00Oo0.o0000 r4 = r9.newEntry(r10, r11, r4)     // Catch:{ all -> 0x006b }
                r4.setValueReference(r6)     // Catch:{ all -> 0x006b }
                r2.set(r3, r4)     // Catch:{ all -> 0x006b }
                r5 = r4
                goto L_0x00be
            L_0x00b9:
                r5.setValueReference(r6)     // Catch:{ all -> 0x006b }
                goto L_0x00be
            L_0x00bd:
                r6 = 0
            L_0x00be:
                r9.unlock()     // Catch:{ all -> 0x0013 }
                r9.postWriteCleanup()     // Catch:{ all -> 0x0013 }
                if (r0 == 0) goto L_0x00ce
                java.lang.Object r10 = r9.compute(r10, r11, r5, r6)     // Catch:{ all -> 0x0013 }
                r9.postReadCleanup()
                return r10
            L_0x00ce:
                r0 = r5
            L_0x00cf:
                boolean r2 = java.lang.Thread.holdsLock(r0)     // Catch:{ all -> 0x0013 }
                r1 = r1 ^ r2
                java.lang.String r2 = "Recursive computation"
                com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOOo(r1, r2)     // Catch:{ all -> 0x0013 }
                oOOO0O0O.oOo00Oo0.o0000O0O r1 = r0.getValueReference()     // Catch:{ all -> 0x0013 }
                java.lang.Object r1 = r1.Wja3o2vx62()     // Catch:{ all -> 0x0013 }
                if (r1 == 0) goto L_0x0000
                r9.recordRead(r0)     // Catch:{ all -> 0x0013 }
                r9.postReadCleanup()
                return r1
            L_0x00ea:
                r9.unlock()     // Catch:{ all -> 0x0013 }
                r9.postWriteCleanup()     // Catch:{ all -> 0x0013 }
                throw r10     // Catch:{ all -> 0x0013 }
            L_0x00f1:
                r9.postReadCleanup()
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.ComputingConcurrentHashMap.ComputingSegment.getOrCompute(java.lang.Object, int, oOOO0O0O.oO00OOO.OooO0OO):java.lang.Object");
        }
    }

    public static final class ComputingSerializationProxy<K, V> extends MapMakerInternalMap.AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 4;
        final OooO0OO computingFunction;

        public ComputingSerializationProxy(MapMakerInternalMap.Strength strength, MapMakerInternalMap.Strength strength2, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, long j, long j2, int i, int i2, C6987Oooo0o oooo0o, ConcurrentMap<K, V> concurrentMap, OooO0OO oooO0OO) {
            super(strength, strength2, dxDJysLV5r, dxDJysLV5r2, j, j2, i, i2, oooo0o, concurrentMap);
            this.computingFunction = oooO0OO;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            objectInputStream.defaultReadObject();
            C6989Oooo0oO readMapMaker = readMapMaker(objectInputStream);
            OooO0OO oooO0OO = this.computingFunction;
            this.delegate = readMapMaker.o0000o0o == null ? new MapMaker$ComputingMapAdapter<>(readMapMaker, oooO0OO) : new MapMaker$NullComputingConcurrentMap<>(readMapMaker, oooO0OO);
            readEntries(objectInputStream);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }

        public Object readResolve() {
            return this.delegate;
        }
    }

    public ComputingConcurrentHashMap(C6989Oooo0oO oooo0oO, OooO0OO oooO0OO) {
        super(oooo0oO);
        oooO0OO.getClass();
        this.computingFunction = oooO0OO;
    }

    public MapMakerInternalMap.Segment<K, V> createSegment(int i, int i2) {
        return new ComputingSegment(this, i, i2);
    }

    public V getOrCompute(K k) throws ExecutionException {
        k.getClass();
        int hash = hash(k);
        return segmentFor(hash).getOrCompute(k, hash, this.computingFunction);
    }

    public ComputingSegment<K, V> segmentFor(int i) {
        return (ComputingSegment) super.segmentFor(i);
    }

    public Object writeReplace() {
        return new ComputingSerializationProxy(this.keyStrength, this.valueStrength, this.keyEquivalence, this.valueEquivalence, this.expireAfterWriteNanos, this.expireAfterAccessNanos, this.maximumSize, this.concurrencyLevel, this.removalListener, this, this.computingFunction);
    }
}
