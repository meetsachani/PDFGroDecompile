package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.base.DxDJysLV5r;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oo.C5403OooO0OO;
import oOOO0O0O.oO00OOO.C7294OooOOo0;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00Oo0.C9791Oooo0o;
import oOOO0O0O.oOo00Oo0.OooOo00;
import oOOO0O0O.oOo00Oo0.o0000;
import oOOO0O0O.oOo00Oo0.o0000O00;
import oOOO0O0O.oOo00Oo0.o0000O0O;
import oOOO0O0O.oOo00Oo0.o0000OO;

class MapMakerInternalMap<K, V> extends AbstractMap<K, V> implements Serializable, ConcurrentMap<K, V> {
    static final long CLEANUP_EXECUTOR_DELAY_SECS = 60;
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final Queue<? extends Object> DISCARDING_QUEUE = new C5403OooO0OO(2);
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final o0000O0O UNSET = new Object();
    private static final Logger logger = Logger.getLogger(MapMakerInternalMap.class.getName());
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient EntryFactory entryFactory;
    transient Set<Map.Entry<K, V>> entrySet;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final DxDJysLV5r keyEquivalence;
    transient Set<K> keySet;
    final Strength keyStrength;
    final int maximumSize;
    final C6987Oooo0o removalListener;
    final Queue<MapMaker$RemovalNotification<K, V>> removalNotificationQueue;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V>[] segments;
    final C7294OooOOo0 ticker;
    final DxDJysLV5r valueEquivalence;
    final Strength valueStrength;
    transient Collection<V> values;

    public enum EntryFactory {
        STRONG {
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                return new C6992OoooO0(k, i, o0000);
            }
        },
        STRONG_EXPIRABLE {
            public <K, V> o0000 copyEntry(Segment<K, V> segment, o0000 o0000, o0000 o00002) {
                o0000 copyEntry = super.copyEntry(segment, o0000, o00002);
                copyExpirableEntry(o0000, copyEntry);
                return copyEntry;
            }

            /* JADX WARNING: type inference failed for: r1v1, types: [com.ping.comed.collect.OoooO0, oOOO0O0O.oOo00Oo0.o0000, oOOO0O0O.oOo00Oo0.o0000oO] */
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                ? ooooO0 = new C6992OoooO0(k, i, o0000);
                ooooO0.o0000OoO = Long.MAX_VALUE;
                ooooO0.o0000Oo0 = MapMakerInternalMap.nullEntry();
                ooooO0.o0000Oo = MapMakerInternalMap.nullEntry();
                return ooooO0;
            }
        },
        STRONG_EVICTABLE {
            public <K, V> o0000 copyEntry(Segment<K, V> segment, o0000 o0000, o0000 o00002) {
                o0000 copyEntry = super.copyEntry(segment, o0000, o00002);
                copyEvictableEntry(o0000, copyEntry);
                return copyEntry;
            }

            /* JADX WARNING: type inference failed for: r1v1, types: [com.ping.comed.collect.OoooO0, oOOO0O0O.oOo00Oo0.o0000, oOOO0O0O.oOo00Oo0.o0000oo] */
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                ? ooooO0 = new C6992OoooO0(k, i, o0000);
                ooooO0.o0000Oo0 = MapMakerInternalMap.nullEntry();
                ooooO0.o0000Oo = MapMakerInternalMap.nullEntry();
                return ooooO0;
            }
        },
        STRONG_EXPIRABLE_EVICTABLE {
            public <K, V> o0000 copyEntry(Segment<K, V> segment, o0000 o0000, o0000 o00002) {
                o0000 copyEntry = super.copyEntry(segment, o0000, o00002);
                copyExpirableEntry(o0000, copyEntry);
                copyEvictableEntry(o0000, copyEntry);
                return copyEntry;
            }

            /* JADX WARNING: type inference failed for: r1v1, types: [com.ping.comed.collect.OoooO0, oOOO0O0O.oOo00Oo0.o0000, oOOO0O0O.oOo00Oo0.o0000O0] */
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                ? ooooO0 = new C6992OoooO0(k, i, o0000);
                ooooO0.o0000o0O = Long.MAX_VALUE;
                ooooO0.o0000Oo = MapMakerInternalMap.nullEntry();
                ooooO0.o0000o0 = MapMakerInternalMap.nullEntry();
                ooooO0.o0000Oo0 = MapMakerInternalMap.nullEntry();
                ooooO0.o0000OoO = MapMakerInternalMap.nullEntry();
                return ooooO0;
            }
        },
        WEAK {
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                return new C6991OoooO(segment.keyReferenceQueue, k, i, o0000);
            }
        },
        WEAK_EXPIRABLE {
            public <K, V> o0000 copyEntry(Segment<K, V> segment, o0000 o0000, o0000 o00002) {
                o0000 copyEntry = super.copyEntry(segment, o0000, o00002);
                copyExpirableEntry(o0000, copyEntry);
                return copyEntry;
            }

            /* JADX WARNING: type inference failed for: r0v0, types: [com.ping.comed.collect.OoooO, oOOO0O0O.oOo00Oo0.o0000, oOOO0O0O.oOo00Oo0.o0000O] */
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                ? ooooO = new C6991OoooO(segment.keyReferenceQueue, k, i, o0000);
                ooooO.o0000Oo = Long.MAX_VALUE;
                ooooO.o0000OOo = MapMakerInternalMap.nullEntry();
                ooooO.o0000Oo0 = MapMakerInternalMap.nullEntry();
                return ooooO;
            }
        },
        WEAK_EVICTABLE {
            public <K, V> o0000 copyEntry(Segment<K, V> segment, o0000 o0000, o0000 o00002) {
                o0000 copyEntry = super.copyEntry(segment, o0000, o00002);
                copyEvictableEntry(o0000, copyEntry);
                return copyEntry;
            }

            /* JADX WARNING: type inference failed for: r0v0, types: [com.ping.comed.collect.OoooO, oOOO0O0O.oOo00Oo0.o0000, oOOO0O0O.oOo00Oo0.o000OO] */
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                ? ooooO = new C6991OoooO(segment.keyReferenceQueue, k, i, o0000);
                ooooO.o0000OOo = MapMakerInternalMap.nullEntry();
                ooooO.o0000Oo0 = MapMakerInternalMap.nullEntry();
                return ooooO;
            }
        },
        WEAK_EXPIRABLE_EVICTABLE {
            public <K, V> o0000 copyEntry(Segment<K, V> segment, o0000 o0000, o0000 o00002) {
                o0000 copyEntry = super.copyEntry(segment, o0000, o00002);
                copyExpirableEntry(o0000, copyEntry);
                copyEvictableEntry(o0000, copyEntry);
                return copyEntry;
            }

            /* JADX WARNING: type inference failed for: r0v0, types: [com.ping.comed.collect.OoooO, oOOO0O0O.oOo00Oo0.o0000, oOOO0O0O.oOo00Oo0.o0000OO0] */
            public <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000) {
                ? ooooO = new C6991OoooO(segment.keyReferenceQueue, k, i, o0000);
                ooooO.o0000o0 = Long.MAX_VALUE;
                ooooO.o0000Oo0 = MapMakerInternalMap.nullEntry();
                ooooO.o0000OoO = MapMakerInternalMap.nullEntry();
                ooooO.o0000OOo = MapMakerInternalMap.nullEntry();
                ooooO.o0000Oo = MapMakerInternalMap.nullEntry();
                return ooooO;
            }
        };
        
        static final int EVICTABLE_MASK = 2;
        static final int EXPIRABLE_MASK = 1;
        static final EntryFactory[][] factories = null;

        static {
            AnonymousClass1 r0;
            AnonymousClass2 r1;
            AnonymousClass3 r3;
            AnonymousClass4 r5;
            AnonymousClass5 r7;
            AnonymousClass6 r9;
            AnonymousClass7 r11;
            AnonymousClass8 r13;
            factories = new EntryFactory[][]{new EntryFactory[]{r0, r1, r3, r5}, new EntryFactory[0], new EntryFactory[]{r7, r9, r11, r13}};
        }

        public static EntryFactory getFactory(Strength strength, boolean z, boolean z2) {
            return factories[strength.ordinal()][z | (z2 ? (char) 2 : 0)];
        }

        public <K, V> o0000 copyEntry(Segment<K, V> segment, o0000 o0000, o0000 o00002) {
            return newEntry(segment, o0000.getKey(), o0000.getHash(), o00002);
        }

        public <K, V> void copyEvictableEntry(o0000 o0000, o0000 o00002) {
            MapMakerInternalMap.connectEvictables(o0000.getPreviousEvictable(), o00002);
            MapMakerInternalMap.connectEvictables(o00002, o0000.getNextEvictable());
            MapMakerInternalMap.nullifyEvictable(o0000);
        }

        public <K, V> void copyExpirableEntry(o0000 o0000, o0000 o00002) {
            o00002.setExpirationTime(o0000.getExpirationTime());
            MapMakerInternalMap.connectExpirables(o0000.getPreviousExpirable(), o00002);
            MapMakerInternalMap.connectExpirables(o00002, o0000.getNextExpirable());
            MapMakerInternalMap.nullifyExpirable(o0000);
        }

        public abstract <K, V> o0000 newEntry(Segment<K, V> segment, K k, int i, o0000 o0000);
    }

    public enum NullEntry implements o0000 {
        INSTANCE;

        public long getExpirationTime() {
            return 0;
        }

        public int getHash() {
            return 0;
        }

        public Object getKey() {
            return null;
        }

        public o0000 getNext() {
            return null;
        }

        public o0000 getNextEvictable() {
            return this;
        }

        public o0000 getNextExpirable() {
            return this;
        }

        public o0000 getPreviousEvictable() {
            return this;
        }

        public o0000 getPreviousExpirable() {
            return this;
        }

        public o0000O0O getValueReference() {
            return null;
        }

        public void setExpirationTime(long j) {
        }

        public void setNextEvictable(o0000 o0000) {
        }

        public void setNextExpirable(o0000 o0000) {
        }

        public void setPreviousEvictable(o0000 o0000) {
        }

        public void setPreviousExpirable(o0000 o0000) {
        }

        public void setValueReference(o0000O0O o0000o0o) {
        }
    }

    public static class Segment<K, V> extends ReentrantLock {
        volatile int count;
        final Queue<o0000> evictionQueue;
        final Queue<o0000> expirationQueue;
        final ReferenceQueue<K> keyReferenceQueue;
        final MapMakerInternalMap<K, V> map;
        final int maxSegmentSize;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        final Queue<o0000> recencyQueue;
        volatile AtomicReferenceArray<o0000> table;
        int threshold;
        final ReferenceQueue<V> valueReferenceQueue;

        public Segment(MapMakerInternalMap<K, V> mapMakerInternalMap, int i, int i2) {
            this.map = mapMakerInternalMap;
            this.maxSegmentSize = i2;
            initTable(newEntryArray(i));
            ReferenceQueue<V> referenceQueue = null;
            this.keyReferenceQueue = mapMakerInternalMap.usesKeyReferences() ? new ReferenceQueue<>() : null;
            this.valueReferenceQueue = mapMakerInternalMap.usesValueReferences() ? new ReferenceQueue<>() : referenceQueue;
            this.recencyQueue = (mapMakerInternalMap.evictsBySize() || mapMakerInternalMap.expiresAfterAccess()) ? new ConcurrentLinkedQueue<>() : MapMakerInternalMap.discardingQueue();
            this.evictionQueue = mapMakerInternalMap.evictsBySize() ? new C6982Oooo(0) : MapMakerInternalMap.discardingQueue();
            this.expirationQueue = mapMakerInternalMap.expires() ? new C6982Oooo(1) : MapMakerInternalMap.discardingQueue();
        }

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                    if (this.map.removalNotificationQueue != MapMakerInternalMap.DISCARDING_QUEUE) {
                        for (int i = 0; i < atomicReferenceArray.length(); i++) {
                            for (o0000 o0000 = atomicReferenceArray.get(i); o0000 != null; o0000 = o0000.getNext()) {
                                if (!o0000.getValueReference().DxDJysLV5r()) {
                                    enqueueNotification(o0000, MapMaker$RemovalCause.EXPLICIT);
                                }
                            }
                        }
                    }
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, (Object) null);
                    }
                    clearReferenceQueues();
                    this.evictionQueue.clear();
                    this.expirationQueue.clear();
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
            if (this.map.usesKeyReferences()) {
                clearKeyReferenceQueue();
            }
            if (this.map.usesValueReferences()) {
                clearValueReferenceQueue();
            }
        }

        public boolean clearValue(K k, int i, o0000O0O o0000o0o) {
            lock();
            try {
                AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000 o0000 = atomicReferenceArray.get(length);
                o0000 o00002 = o0000;
                while (true) {
                    if (o00002 == null) {
                        break;
                    }
                    Object key = o00002.getKey();
                    if (o00002.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o00002 = o00002.getNext();
                    } else if (o00002.getValueReference() == o0000o0o) {
                        atomicReferenceArray.set(length, removeFromChain(o0000, o00002));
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

        public void clearValueReferenceQueue() {
            do {
            } while (this.valueReferenceQueue.poll() != null);
        }

        public boolean containsKey(Object obj, int i) {
            try {
                boolean z = false;
                if (this.count != 0) {
                    o0000 liveEntry = getLiveEntry(obj, i);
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
                    AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (o0000 o0000 = atomicReferenceArray.get(i); o0000 != null; o0000 = o0000.getNext()) {
                            Object liveValue = getLiveValue(o0000);
                            if (liveValue != null) {
                                if (this.map.valueEquivalence.equivalent(obj, liveValue)) {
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

        public o0000 copyEntry(o0000 o0000, o0000 o00002) {
            if (o0000.getKey() == null) {
                return null;
            }
            o0000O0O valueReference = o0000.getValueReference();
            Object obj = valueReference.get();
            if (obj == null && !valueReference.DxDJysLV5r()) {
                return null;
            }
            o0000 copyEntry = this.map.entryFactory.copyEntry(this, o0000, o00002);
            copyEntry.setValueReference(valueReference.BsUTWEAMAI(this.valueReferenceQueue, obj, copyEntry));
            return copyEntry;
        }

        public void drainKeyReferenceQueue() {
            int i = 0;
            do {
                Reference<? extends K> poll = this.keyReferenceQueue.poll();
                if (poll != null) {
                    this.map.reclaimKey((o0000) poll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public void drainRecencyQueue() {
            while (true) {
                o0000 poll = this.recencyQueue.poll();
                if (poll != null) {
                    if (this.evictionQueue.contains(poll)) {
                        this.evictionQueue.add(poll);
                    }
                    if (this.map.expiresAfterAccess() && this.expirationQueue.contains(poll)) {
                        this.expirationQueue.add(poll);
                    }
                } else {
                    return;
                }
            }
        }

        public void drainReferenceQueues() {
            if (this.map.usesKeyReferences()) {
                drainKeyReferenceQueue();
            }
            if (this.map.usesValueReferences()) {
                drainValueReferenceQueue();
            }
        }

        public void drainValueReferenceQueue() {
            int i = 0;
            do {
                Reference<? extends V> poll = this.valueReferenceQueue.poll();
                if (poll != null) {
                    this.map.reclaimValue((o0000O0O) poll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public void enqueueNotification(K k, int i, V v, MapMaker$RemovalCause mapMaker$RemovalCause) {
            if (this.map.removalNotificationQueue != MapMakerInternalMap.DISCARDING_QUEUE) {
                this.map.removalNotificationQueue.offer(new MapMaker$RemovalNotification(k, v, mapMaker$RemovalCause));
            }
        }

        public boolean evictEntries() {
            if (!this.map.evictsBySize() || this.count < this.maxSegmentSize) {
                return false;
            }
            drainRecencyQueue();
            o0000 remove = this.evictionQueue.remove();
            if (removeEntry(remove, remove.getHash(), MapMaker$RemovalCause.SIZE)) {
                return true;
            }
            throw new AssertionError();
        }

        public void expand() {
            AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length < 1073741824) {
                int i = this.count;
                AtomicReferenceArray<o0000> newEntryArray = newEntryArray(length << 1);
                this.threshold = (newEntryArray.length() * 3) / 4;
                int length2 = newEntryArray.length() - 1;
                for (int i2 = 0; i2 < length; i2++) {
                    o0000 o0000 = atomicReferenceArray.get(i2);
                    if (o0000 != null) {
                        o0000 next = o0000.getNext();
                        int hash = o0000.getHash() & length2;
                        if (next == null) {
                            newEntryArray.set(hash, o0000);
                        } else {
                            o0000 o00002 = o0000;
                            while (next != null) {
                                int hash2 = next.getHash() & length2;
                                if (hash2 != hash) {
                                    o00002 = next;
                                    hash = hash2;
                                }
                                next = next.getNext();
                            }
                            newEntryArray.set(hash, o00002);
                            while (o0000 != o00002) {
                                int hash3 = o0000.getHash() & length2;
                                o0000 copyEntry = copyEntry(o0000, newEntryArray.get(hash3));
                                if (copyEntry != null) {
                                    newEntryArray.set(hash3, copyEntry);
                                } else {
                                    removeCollectedEntry(o0000);
                                    i--;
                                }
                                o0000 = o0000.getNext();
                            }
                        }
                    }
                }
                this.table = newEntryArray;
                this.count = i;
            }
        }

        public void expireEntries() {
            o0000 peek;
            drainRecencyQueue();
            if (!this.expirationQueue.isEmpty()) {
                long HISPj7KHQ7 = this.map.ticker.HISPj7KHQ7();
                do {
                    peek = this.expirationQueue.peek();
                    if (peek == null || !this.map.isExpired(peek, HISPj7KHQ7)) {
                        return;
                    }
                } while (removeEntry(peek, peek.getHash(), MapMaker$RemovalCause.EXPIRED));
                throw new AssertionError();
            }
        }

        public V get(Object obj, int i) {
            try {
                o0000 liveEntry = getLiveEntry(obj, i);
                if (liveEntry == null) {
                    postReadCleanup();
                    return null;
                }
                V v = liveEntry.getValueReference().get();
                if (v != null) {
                    recordRead(liveEntry);
                } else {
                    tryDrainReferenceQueues();
                }
                return v;
            } finally {
                postReadCleanup();
            }
        }

        public o0000 getEntry(Object obj, int i) {
            if (this.count == 0) {
                return null;
            }
            for (o0000 first = getFirst(i); first != null; first = first.getNext()) {
                if (first.getHash() == i) {
                    Object key = first.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return first;
                    }
                }
            }
            return null;
        }

        public o0000 getFirst(int i) {
            AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
            return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
        }

        public o0000 getLiveEntry(Object obj, int i) {
            o0000 entry = getEntry(obj, i);
            if (entry == null) {
                return null;
            }
            if (!this.map.expires() || !this.map.isExpired(entry)) {
                return entry;
            }
            tryExpireEntries();
            return null;
        }

        public V getLiveValue(o0000 o0000) {
            if (o0000.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = o0000.getValueReference().get();
            if (v == null) {
                tryDrainReferenceQueues();
                return null;
            } else if (!this.map.expires() || !this.map.isExpired(o0000)) {
                return v;
            } else {
                tryExpireEntries();
                return null;
            }
        }

        public void initTable(AtomicReferenceArray<o0000> atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.threshold = length;
            if (length == this.maxSegmentSize) {
                this.threshold = length + 1;
            }
            this.table = atomicReferenceArray;
        }

        public boolean isCollected(o0000O0O o0000o0o) {
            return !o0000o0o.DxDJysLV5r() && o0000o0o.get() == null;
        }

        public o0000 newEntry(K k, int i, o0000 o0000) {
            return this.map.entryFactory.newEntry(this, k, i, o0000);
        }

        public AtomicReferenceArray<o0000> newEntryArray(int i) {
            return new AtomicReferenceArray<>(i);
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void postWriteCleanup() {
            runUnlockedCleanup();
        }

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:30:0x009d, code lost:
            if (evictEntries() != false) goto L_0x009f;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public V put(K r8, int r9, V r10, boolean r11) {
            /*
                r7 = this;
                r7.lock()
                r7.preWriteCleanup()     // Catch:{ all -> 0x0016 }
                int r0 = r7.count     // Catch:{ all -> 0x0016 }
                int r0 = r0 + 1
                int r1 = r7.threshold     // Catch:{ all -> 0x0016 }
                if (r0 <= r1) goto L_0x0019
                r7.expand()     // Catch:{ all -> 0x0016 }
                int r0 = r7.count     // Catch:{ all -> 0x0016 }
                int r0 = r0 + 1
                goto L_0x0019
            L_0x0016:
                r8 = move-exception
                goto L_0x00ad
            L_0x0019:
                java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.oOo00Oo0.o0000> r1 = r7.table     // Catch:{ all -> 0x0016 }
                int r2 = r1.length()     // Catch:{ all -> 0x0016 }
                int r2 = r2 + -1
                r2 = r2 & r9
                java.lang.Object r3 = r1.get(r2)     // Catch:{ all -> 0x0016 }
                oOOO0O0O.oOo00Oo0.o0000 r3 = (oOOO0O0O.oOo00Oo0.o0000) r3     // Catch:{ all -> 0x0016 }
                r4 = r3
            L_0x0029:
                if (r4 == 0) goto L_0x0089
                java.lang.Object r5 = r4.getKey()     // Catch:{ all -> 0x0016 }
                int r6 = r4.getHash()     // Catch:{ all -> 0x0016 }
                if (r6 != r9) goto L_0x0084
                if (r5 == 0) goto L_0x0084
                com.ping.comed.collect.MapMakerInternalMap<K, V> r6 = r7.map     // Catch:{ all -> 0x0016 }
                com.ping.comed.base.DxDJysLV5r r6 = r6.keyEquivalence     // Catch:{ all -> 0x0016 }
                boolean r5 = r6.equivalent(r8, r5)     // Catch:{ all -> 0x0016 }
                if (r5 == 0) goto L_0x0084
                oOOO0O0O.oOo00Oo0.o0000O0O r1 = r4.getValueReference()     // Catch:{ all -> 0x0016 }
                java.lang.Object r2 = r1.get()     // Catch:{ all -> 0x0016 }
                if (r2 != 0) goto L_0x0069
                int r11 = r7.modCount     // Catch:{ all -> 0x0016 }
                int r11 = r11 + 1
                r7.modCount = r11     // Catch:{ all -> 0x0016 }
                r7.setValue(r4, r10)     // Catch:{ all -> 0x0016 }
                boolean r10 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0016 }
                if (r10 != 0) goto L_0x0062
                com.ping.comed.collect.MapMaker$RemovalCause r10 = com.ping.comed.collect.MapMaker$RemovalCause.COLLECTED     // Catch:{ all -> 0x0016 }
                r7.enqueueNotification(r8, r9, r2, r10)     // Catch:{ all -> 0x0016 }
                int r0 = r7.count     // Catch:{ all -> 0x0016 }
                goto L_0x00a3
            L_0x0062:
                boolean r8 = r7.evictEntries()     // Catch:{ all -> 0x0016 }
                if (r8 == 0) goto L_0x00a3
                goto L_0x009f
            L_0x0069:
                if (r11 == 0) goto L_0x006f
                r7.recordLockedRead(r4)     // Catch:{ all -> 0x0016 }
                goto L_0x007d
            L_0x006f:
                int r11 = r7.modCount     // Catch:{ all -> 0x0016 }
                int r11 = r11 + 1
                r7.modCount = r11     // Catch:{ all -> 0x0016 }
                com.ping.comed.collect.MapMaker$RemovalCause r11 = com.ping.comed.collect.MapMaker$RemovalCause.REPLACED     // Catch:{ all -> 0x0016 }
                r7.enqueueNotification(r8, r9, r2, r11)     // Catch:{ all -> 0x0016 }
                r7.setValue(r4, r10)     // Catch:{ all -> 0x0016 }
            L_0x007d:
                r7.unlock()
                r7.postWriteCleanup()
                return r2
            L_0x0084:
                oOOO0O0O.oOo00Oo0.o0000 r4 = r4.getNext()     // Catch:{ all -> 0x0016 }
                goto L_0x0029
            L_0x0089:
                int r11 = r7.modCount     // Catch:{ all -> 0x0016 }
                int r11 = r11 + 1
                r7.modCount = r11     // Catch:{ all -> 0x0016 }
                oOOO0O0O.oOo00Oo0.o0000 r8 = r7.newEntry(r8, r9, r3)     // Catch:{ all -> 0x0016 }
                r7.setValue(r8, r10)     // Catch:{ all -> 0x0016 }
                r1.set(r2, r8)     // Catch:{ all -> 0x0016 }
                boolean r8 = r7.evictEntries()     // Catch:{ all -> 0x0016 }
                if (r8 == 0) goto L_0x00a3
            L_0x009f:
                int r8 = r7.count     // Catch:{ all -> 0x0016 }
                int r0 = r8 + 1
            L_0x00a3:
                r7.count = r0     // Catch:{ all -> 0x0016 }
                r7.unlock()
                r7.postWriteCleanup()
                r8 = 0
                return r8
            L_0x00ad:
                r7.unlock()
                r7.postWriteCleanup()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.MapMakerInternalMap.Segment.put(java.lang.Object, int, java.lang.Object, boolean):java.lang.Object");
        }

        public boolean reclaimKey(o0000 o0000, int i) {
            lock();
            try {
                AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000 o00002 = atomicReferenceArray.get(length);
                for (o0000 o00003 = o00002; o00003 != null; o00003 = o00003.getNext()) {
                    if (o00003 == o0000) {
                        this.modCount++;
                        enqueueNotification(o00003.getKey(), i, o00003.getValueReference().get(), MapMaker$RemovalCause.COLLECTED);
                        o0000 removeFromChain = removeFromChain(o00002, o00003);
                        int i2 = this.count;
                        atomicReferenceArray.set(length, removeFromChain);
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

        public boolean reclaimValue(K k, int i, o0000O0O o0000o0o) {
            lock();
            try {
                AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000 o0000 = atomicReferenceArray.get(length);
                o0000 o00002 = o0000;
                while (o00002 != null) {
                    Object key = o00002.getKey();
                    if (o00002.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o00002 = o00002.getNext();
                    } else if (o00002.getValueReference() == o0000o0o) {
                        this.modCount++;
                        enqueueNotification(k, i, o0000o0o.get(), MapMaker$RemovalCause.COLLECTED);
                        o0000 removeFromChain = removeFromChain(o0000, o00002);
                        int i2 = this.count;
                        atomicReferenceArray.set(length, removeFromChain);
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

        public void recordExpirationTime(o0000 o0000, long j) {
            o0000.setExpirationTime(this.map.ticker.HISPj7KHQ7() + j);
        }

        public void recordLockedRead(o0000 o0000) {
            this.evictionQueue.add(o0000);
            if (this.map.expiresAfterAccess()) {
                recordExpirationTime(o0000, this.map.expireAfterAccessNanos);
                this.expirationQueue.add(o0000);
            }
        }

        public void recordRead(o0000 o0000) {
            if (this.map.expiresAfterAccess()) {
                recordExpirationTime(o0000, this.map.expireAfterAccessNanos);
            }
            this.recencyQueue.add(o0000);
        }

        public void recordWrite(o0000 o0000) {
            drainRecencyQueue();
            this.evictionQueue.add(o0000);
            if (this.map.expires()) {
                recordExpirationTime(o0000, this.map.expiresAfterAccess() ? this.map.expireAfterAccessNanos : this.map.expireAfterWriteNanos);
                this.expirationQueue.add(o0000);
            }
        }

        public V remove(Object obj, int i) {
            MapMaker$RemovalCause mapMaker$RemovalCause;
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000 o0000 = atomicReferenceArray.get(length);
                o0000 o00002 = o0000;
                while (true) {
                    if (o00002 == null) {
                        break;
                    }
                    Object key = o00002.getKey();
                    if (o00002.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(obj, key)) {
                        o00002 = o00002.getNext();
                    } else {
                        o0000O0O valueReference = o00002.getValueReference();
                        V v = valueReference.get();
                        if (v != null) {
                            mapMaker$RemovalCause = MapMaker$RemovalCause.EXPLICIT;
                        } else if (isCollected(valueReference)) {
                            mapMaker$RemovalCause = MapMaker$RemovalCause.COLLECTED;
                        }
                        this.modCount++;
                        enqueueNotification(key, i, v, mapMaker$RemovalCause);
                        o0000 removeFromChain = removeFromChain(o0000, o00002);
                        int i2 = this.count;
                        atomicReferenceArray.set(length, removeFromChain);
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

        public void removeCollectedEntry(o0000 o0000) {
            enqueueNotification(o0000, MapMaker$RemovalCause.COLLECTED);
            this.evictionQueue.remove(o0000);
            this.expirationQueue.remove(o0000);
        }

        public boolean removeEntry(o0000 o0000, int i, MapMaker$RemovalCause mapMaker$RemovalCause) {
            AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            o0000 o00002 = atomicReferenceArray.get(length);
            for (o0000 o00003 = o00002; o00003 != null; o00003 = o00003.getNext()) {
                if (o00003 == o0000) {
                    this.modCount++;
                    enqueueNotification(o00003.getKey(), i, o00003.getValueReference().get(), mapMaker$RemovalCause);
                    o0000 removeFromChain = removeFromChain(o00002, o00003);
                    int i2 = this.count;
                    atomicReferenceArray.set(length, removeFromChain);
                    this.count = i2 - 1;
                    return true;
                }
            }
            return false;
        }

        public o0000 removeFromChain(o0000 o0000, o0000 o00002) {
            this.evictionQueue.remove(o00002);
            this.expirationQueue.remove(o00002);
            int i = this.count;
            o0000 next = o00002.getNext();
            while (o0000 != o00002) {
                o0000 copyEntry = copyEntry(o0000, next);
                if (copyEntry != null) {
                    next = copyEntry;
                } else {
                    removeCollectedEntry(o0000);
                    i--;
                }
                o0000 = o0000.getNext();
            }
            this.count = i;
            return next;
        }

        /* JADX INFO: finally extract failed */
        public V replace(K k, int i, V v) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000 o0000 = atomicReferenceArray.get(length);
                o0000 o00002 = o0000;
                while (true) {
                    if (o00002 == null) {
                        break;
                    }
                    Object key = o00002.getKey();
                    if (o00002.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o00002 = o00002.getNext();
                    } else {
                        o0000O0O valueReference = o00002.getValueReference();
                        V v2 = valueReference.get();
                        if (v2 != null) {
                            this.modCount++;
                            enqueueNotification(k, i, v2, MapMaker$RemovalCause.REPLACED);
                            setValue(o00002, v);
                            unlock();
                            postWriteCleanup();
                            return v2;
                        } else if (isCollected(valueReference)) {
                            this.modCount++;
                            enqueueNotification(key, i, v2, MapMaker$RemovalCause.COLLECTED);
                            o0000 removeFromChain = removeFromChain(o0000, o00002);
                            int i2 = this.count;
                            atomicReferenceArray.set(length, removeFromChain);
                            this.count = i2 - 1;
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

        public void runCleanup() {
            runLockedCleanup();
            runUnlockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    drainReferenceQueues();
                    expireEntries();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public void runUnlockedCleanup() {
            if (!isHeldByCurrentThread()) {
                this.map.processPendingNotifications();
            }
        }

        public void setValue(o0000 o0000, V v) {
            o0000.setValueReference(this.map.valueStrength.referenceValue(this, o0000, v));
            recordWrite(o0000);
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

        public void tryExpireEntries() {
            if (tryLock()) {
                try {
                    expireEntries();
                } finally {
                    unlock();
                }
            }
        }

        public void enqueueNotification(o0000 o0000, MapMaker$RemovalCause mapMaker$RemovalCause) {
            enqueueNotification(o0000.getKey(), o0000.getHash(), o0000.getValueReference().get(), mapMaker$RemovalCause);
        }

        public boolean remove(Object obj, int i, Object obj2) {
            MapMaker$RemovalCause mapMaker$RemovalCause;
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<o0000> atomicReferenceArray = this.table;
                boolean z = true;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000 o0000 = atomicReferenceArray.get(length);
                o0000 o00002 = o0000;
                while (true) {
                    if (o00002 == null) {
                        break;
                    }
                    Object key = o00002.getKey();
                    if (o00002.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(obj, key)) {
                        o00002 = o00002.getNext();
                    } else {
                        o0000O0O valueReference = o00002.getValueReference();
                        Object obj3 = valueReference.get();
                        if (this.map.valueEquivalence.equivalent(obj2, obj3)) {
                            mapMaker$RemovalCause = MapMaker$RemovalCause.EXPLICIT;
                        } else if (isCollected(valueReference)) {
                            mapMaker$RemovalCause = MapMaker$RemovalCause.COLLECTED;
                        }
                        this.modCount++;
                        enqueueNotification(key, i, obj3, mapMaker$RemovalCause);
                        o0000 removeFromChain = removeFromChain(o0000, o00002);
                        int i2 = this.count;
                        atomicReferenceArray.set(length, removeFromChain);
                        this.count = i2 - 1;
                        if (mapMaker$RemovalCause != MapMaker$RemovalCause.EXPLICIT) {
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
        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0036, code lost:
            if (r7 != null) goto L_0x0057;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x003c, code lost:
            if (isCollected(r6) == false) goto L_0x007e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x003e, code lost:
            r8.modCount++;
            enqueueNotification(r5, r10, r7, com.ping.comed.collect.MapMaker$RemovalCause.COLLECTED);
            r9 = removeFromChain(r3, r4);
            r10 = r8.count;
            r0.set(r1, r9);
            r8.count = r10 - 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x005f, code lost:
            if (r8.map.valueEquivalence.equivalent(r11, r7) == false) goto L_0x0075;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0061, code lost:
            r8.modCount++;
            enqueueNotification(r9, r10, r7, com.ping.comed.collect.MapMaker$RemovalCause.REPLACED);
            setValue(r4, r12);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x006e, code lost:
            unlock();
            postWriteCleanup();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0074, code lost:
            return true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
            recordLockedRead(r4);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x002e, code lost:
            r6 = r4.getValueReference();
            r7 = r6.get();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean replace(K r9, int r10, V r11, V r12) {
            /*
                r8 = this;
                r8.lock()
                r8.preWriteCleanup()     // Catch:{ all -> 0x0055 }
                java.util.concurrent.atomic.AtomicReferenceArray<oOOO0O0O.oOo00Oo0.o0000> r0 = r8.table     // Catch:{ all -> 0x0055 }
                int r1 = r0.length()     // Catch:{ all -> 0x0055 }
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch:{ all -> 0x0055 }
                oOOO0O0O.oOo00Oo0.o0000 r3 = (oOOO0O0O.oOo00Oo0.o0000) r3     // Catch:{ all -> 0x0055 }
                r4 = r3
            L_0x0016:
                if (r4 == 0) goto L_0x007e
                java.lang.Object r5 = r4.getKey()     // Catch:{ all -> 0x0055 }
                int r6 = r4.getHash()     // Catch:{ all -> 0x0055 }
                if (r6 != r10) goto L_0x0079
                if (r5 == 0) goto L_0x0079
                com.ping.comed.collect.MapMakerInternalMap<K, V> r6 = r8.map     // Catch:{ all -> 0x0055 }
                com.ping.comed.base.DxDJysLV5r r6 = r6.keyEquivalence     // Catch:{ all -> 0x0055 }
                boolean r6 = r6.equivalent(r9, r5)     // Catch:{ all -> 0x0055 }
                if (r6 == 0) goto L_0x0079
                oOOO0O0O.oOo00Oo0.o0000O0O r6 = r4.getValueReference()     // Catch:{ all -> 0x0055 }
                java.lang.Object r7 = r6.get()     // Catch:{ all -> 0x0055 }
                if (r7 != 0) goto L_0x0057
                boolean r9 = r8.isCollected(r6)     // Catch:{ all -> 0x0055 }
                if (r9 == 0) goto L_0x007e
                int r9 = r8.modCount     // Catch:{ all -> 0x0055 }
                int r9 = r9 + r2
                r8.modCount = r9     // Catch:{ all -> 0x0055 }
                com.ping.comed.collect.MapMaker$RemovalCause r9 = com.ping.comed.collect.MapMaker$RemovalCause.COLLECTED     // Catch:{ all -> 0x0055 }
                r8.enqueueNotification(r5, r10, r7, r9)     // Catch:{ all -> 0x0055 }
                oOOO0O0O.oOo00Oo0.o0000 r9 = r8.removeFromChain(r3, r4)     // Catch:{ all -> 0x0055 }
                int r10 = r8.count     // Catch:{ all -> 0x0055 }
                r0.set(r1, r9)     // Catch:{ all -> 0x0055 }
                int r10 = r10 - r2
                r8.count = r10     // Catch:{ all -> 0x0055 }
                goto L_0x007e
            L_0x0055:
                r9 = move-exception
                goto L_0x0086
            L_0x0057:
                com.ping.comed.collect.MapMakerInternalMap<K, V> r0 = r8.map     // Catch:{ all -> 0x0055 }
                com.ping.comed.base.DxDJysLV5r r0 = r0.valueEquivalence     // Catch:{ all -> 0x0055 }
                boolean r11 = r0.equivalent(r11, r7)     // Catch:{ all -> 0x0055 }
                if (r11 == 0) goto L_0x0075
                int r11 = r8.modCount     // Catch:{ all -> 0x0055 }
                int r11 = r11 + r2
                r8.modCount = r11     // Catch:{ all -> 0x0055 }
                com.ping.comed.collect.MapMaker$RemovalCause r11 = com.ping.comed.collect.MapMaker$RemovalCause.REPLACED     // Catch:{ all -> 0x0055 }
                r8.enqueueNotification(r9, r10, r7, r11)     // Catch:{ all -> 0x0055 }
                r8.setValue(r4, r12)     // Catch:{ all -> 0x0055 }
                r8.unlock()
                r8.postWriteCleanup()
                return r2
            L_0x0075:
                r8.recordLockedRead(r4)     // Catch:{ all -> 0x0055 }
                goto L_0x007e
            L_0x0079:
                oOOO0O0O.oOo00Oo0.o0000 r4 = r4.getNext()     // Catch:{ all -> 0x0055 }
                goto L_0x0016
            L_0x007e:
                r8.unlock()
                r8.postWriteCleanup()
                r9 = 0
                return r9
            L_0x0086:
                r8.unlock()
                r8.postWriteCleanup()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.collect.MapMakerInternalMap.Segment.replace(java.lang.Object, int, java.lang.Object, java.lang.Object):boolean");
        }
    }

    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        public SerializationProxy(Strength strength, Strength strength2, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, long j, long j2, int i, int i2, C6987Oooo0o oooo0o, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, dxDJysLV5r, dxDJysLV5r2, j, j2, i, i2, oooo0o, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).OooOo00();
            readEntries(objectInputStream);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }
    }

    public enum Strength {
        STRONG {
            public DxDJysLV5r defaultEquivalence() {
                return DxDJysLV5r.equals();
            }

            public <K, V> o0000O0O referenceValue(Segment<K, V> segment, o0000 o0000, V v) {
                return new OooOo00(v, 1);
            }
        },
        SOFT {
            public DxDJysLV5r defaultEquivalence() {
                return DxDJysLV5r.identity();
            }

            public <K, V> o0000O0O referenceValue(Segment<K, V> segment, o0000 o0000, V v) {
                return new o0000O00(segment.valueReferenceQueue, v, o0000);
            }
        },
        WEAK {
            public DxDJysLV5r defaultEquivalence() {
                return DxDJysLV5r.identity();
            }

            public <K, V> o0000O0O referenceValue(Segment<K, V> segment, o0000 o0000, V v) {
                return new o0000OO(segment.valueReferenceQueue, v, o0000);
            }
        };

        public abstract DxDJysLV5r defaultEquivalence();

        public abstract <K, V> o0000O0O referenceValue(Segment<K, V> segment, o0000 o0000, V v);
    }

    public MapMakerInternalMap(C6989Oooo0oO oooo0oO) {
        int i = oooo0oO.o0000OOO;
        this.concurrencyLevel = Math.min(i == -1 ? 4 : i, 65536);
        Strength strength = oooo0oO.o0000o0;
        Strength strength2 = Strength.STRONG;
        Strength strength3 = (Strength) C9591OooOO0o.OooOO0O(strength, strength2);
        this.keyStrength = strength3;
        Strength strength4 = (Strength) C9591OooOO0o.OooOO0O(oooo0oO.o0000oO0, strength2);
        this.valueStrength = strength4;
        this.keyEquivalence = (DxDJysLV5r) C9591OooOO0o.OooOO0O(oooo0oO.o0000OoO, ((Strength) C9591OooOO0o.OooOO0O(oooo0oO.o0000o0, strength2)).defaultEquivalence());
        this.valueEquivalence = strength4.defaultEquivalence();
        int i2 = oooo0oO.o0000o0O;
        this.maximumSize = i2;
        long j = oooo0oO.o0000OOo;
        long j2 = 0;
        this.expireAfterAccessNanos = j == -1 ? 0 : j;
        long j3 = oooo0oO.o0000Oo0;
        this.expireAfterWriteNanos = j3 != -1 ? j3 : j2;
        this.entryFactory = EntryFactory.getFactory(strength3, expires(), evictsBySize());
        this.ticker = (C7294OooOOo0) C9591OooOO0o.OooOO0O((Object) null, C7294OooOOo0.Wja3o2vx62());
        GenericMapMaker$NullListener genericMapMaker$NullListener = GenericMapMaker$NullListener.INSTANCE;
        C6987Oooo0o oooo0o = (C6987Oooo0o) C9591OooOO0o.OooOO0O((C6987Oooo0o) oooo0oO.o0000OO, genericMapMaker$NullListener);
        this.removalListener = oooo0o;
        this.removalNotificationQueue = oooo0o == genericMapMaker$NullListener ? discardingQueue() : new ConcurrentLinkedQueue<>();
        int i3 = oooo0oO.o0000Oo;
        int min = Math.min(i3 == -1 ? 16 : i3, 1073741824);
        min = evictsBySize() ? Math.min(min, i2) : min;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i5 < this.concurrencyLevel && (!evictsBySize() || i5 * 2 <= this.maximumSize)) {
            i6++;
            i5 <<= 1;
        }
        this.segmentShift = 32 - i6;
        this.segmentMask = i5 - 1;
        this.segments = newSegmentArray(i5);
        int i7 = min / i5;
        i7 = i7 * i5 < min ? i7 + 1 : i7;
        int i8 = 1;
        while (i8 < i7) {
            i8 <<= 1;
        }
        if (evictsBySize()) {
            int i9 = this.maximumSize;
            int i10 = (i9 / i5) + 1;
            while (true) {
                Segment<K, V>[] segmentArr = this.segments;
                if (i4 < segmentArr.length) {
                    if (i4 == i9 % i5) {
                        i10--;
                    }
                    segmentArr[i4] = createSegment(i8, i10);
                    i4++;
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                Segment<K, V>[] segmentArr2 = this.segments;
                if (i4 < segmentArr2.length) {
                    segmentArr2[i4] = createSegment(i8, -1);
                    i4++;
                } else {
                    return;
                }
            }
        }
    }

    public static <K, V> void connectEvictables(o0000 o0000, o0000 o00002) {
        o0000.setNextEvictable(o00002);
        o00002.setPreviousEvictable(o0000);
    }

    public static <K, V> void connectExpirables(o0000 o0000, o0000 o00002) {
        o0000.setNextExpirable(o00002);
        o00002.setPreviousExpirable(o0000);
    }

    public static <E> Queue<E> discardingQueue() {
        return DISCARDING_QUEUE;
    }

    public static <K, V> o0000 nullEntry() {
        return NullEntry.INSTANCE;
    }

    public static <K, V> void nullifyEvictable(o0000 o0000) {
        o0000 nullEntry = nullEntry();
        o0000.setNextEvictable(nullEntry);
        o0000.setPreviousEvictable(nullEntry);
    }

    public static <K, V> void nullifyExpirable(o0000 o0000) {
        o0000 nullEntry = nullEntry();
        o0000.setNextExpirable(nullEntry);
        o0000.setPreviousExpirable(nullEntry);
    }

    public static int rehash(int i) {
        int i2 = i + ((i << 15) ^ -12931);
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = (i5 << 2) + (i5 << 14) + i5;
        return (i6 >>> 16) ^ i6;
    }

    public static <K, V> o0000O0O unset() {
        return UNSET;
    }

    public void clear() {
        for (Segment<K, V> clear : this.segments) {
            clear.clear();
        }
    }

    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int hash = hash(obj);
        return segmentFor(hash).containsKey(obj, hash);
    }

    public boolean containsValue(Object obj) {
        Object obj2 = obj;
        boolean z = false;
        if (obj2 == null) {
            return false;
        }
        Segment<K, V>[] segmentArr = this.segments;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = segmentArr.length;
            long j2 = 0;
            int i2 = z;
            while (i2 < length) {
                Segment<K, V> segment = segmentArr[i2];
                int i3 = segment.count;
                AtomicReferenceArray<o0000> atomicReferenceArray = segment.table;
                for (int i4 = z; i4 < atomicReferenceArray.length(); i4++) {
                    for (o0000 o0000 = atomicReferenceArray.get(i4); o0000 != null; o0000 = o0000.getNext()) {
                        V liveValue = segment.getLiveValue(o0000);
                        if (liveValue != null && this.valueEquivalence.equivalent(obj2, liveValue)) {
                            return true;
                        }
                    }
                }
                j2 += (long) segment.modCount;
                i2++;
                z = false;
            }
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
            z = false;
        }
        return z;
    }

    public o0000 copyEntry(o0000 o0000, o0000 o00002) {
        return segmentFor(o0000.getHash()).copyEntry(o0000, o00002);
    }

    public Segment<K, V> createSegment(int i, int i2) {
        return new Segment<>(this, i, i2);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C6990Oooo0oo oooo0oo = new C6990Oooo0oo(this, 0);
        this.entrySet = oooo0oo;
        return oooo0oo;
    }

    public boolean evictsBySize() {
        return this.maximumSize != -1;
    }

    public boolean expires() {
        return expiresAfterWrite() || expiresAfterAccess();
    }

    public boolean expiresAfterAccess() {
        return this.expireAfterAccessNanos > 0;
    }

    public boolean expiresAfterWrite() {
        return this.expireAfterWriteNanos > 0;
    }

    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int hash = hash(obj);
        return segmentFor(hash).get(obj, hash);
    }

    public o0000 getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        int hash = hash(obj);
        return segmentFor(hash).getEntry(obj, hash);
    }

    public V getLiveValue(o0000 o0000) {
        V v;
        if (o0000.getKey() == null || (v = o0000.getValueReference().get()) == null) {
            return null;
        }
        if (!expires() || !isExpired(o0000)) {
            return v;
        }
        return null;
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    public boolean isEmpty() {
        Segment<K, V>[] segmentArr = this.segments;
        long j = 0;
        for (int i = 0; i < segmentArr.length; i++) {
            if (segmentArr[i].count != 0) {
                return false;
            }
            j += (long) segmentArr[i].modCount;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < segmentArr.length; i2++) {
            if (segmentArr[i2].count != 0) {
                return false;
            }
            j -= (long) segmentArr[i2].modCount;
        }
        return j == 0;
    }

    public boolean isExpired(o0000 o0000) {
        return isExpired(o0000, this.ticker.HISPj7KHQ7());
    }

    public boolean isLive(o0000 o0000) {
        return segmentFor(o0000.getHash()).getLiveValue(o0000) != null;
    }

    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C6990Oooo0oo oooo0oo = new C6990Oooo0oo(this, 1);
        this.keySet = oooo0oo;
        return oooo0oo;
    }

    public o0000 newEntry(K k, int i, o0000 o0000) {
        return segmentFor(i).newEntry(k, i, o0000);
    }

    public final Segment<K, V>[] newSegmentArray(int i) {
        return new Segment[i];
    }

    public o0000O0O newValueReference(o0000 o0000, V v) {
        return this.valueStrength.referenceValue(segmentFor(o0000.getHash()), o0000, v);
    }

    public void processPendingNotifications() {
        while (true) {
            MapMaker$RemovalNotification poll = this.removalNotificationQueue.poll();
            if (poll != null) {
                try {
                    this.removalListener.onRemoval(poll);
                } catch (Exception e) {
                    logger.log(Level.WARNING, "Exception thrown by removal listener", e);
                }
            } else {
                return;
            }
        }
    }

    public V put(K k, V v) {
        k.getClass();
        v.getClass();
        int hash = hash(k);
        return segmentFor(hash).put(k, hash, v, false);
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry next : map.entrySet()) {
            put(next.getKey(), next.getValue());
        }
    }

    public V putIfAbsent(K k, V v) {
        k.getClass();
        v.getClass();
        int hash = hash(k);
        return segmentFor(hash).put(k, hash, v, true);
    }

    public void reclaimKey(o0000 o0000) {
        int hash = o0000.getHash();
        segmentFor(hash).reclaimKey(o0000, hash);
    }

    public void reclaimValue(o0000O0O o0000o0o) {
        o0000 HISPj7KHQ7 = o0000o0o.HISPj7KHQ7();
        int hash = HISPj7KHQ7.getHash();
        segmentFor(hash).reclaimValue(HISPj7KHQ7.getKey(), hash, o0000o0o);
    }

    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int hash = hash(obj);
        return segmentFor(hash).remove(obj, hash);
    }

    public V replace(K k, V v) {
        k.getClass();
        v.getClass();
        int hash = hash(k);
        return segmentFor(hash).replace(k, hash, v);
    }

    public Segment<K, V> segmentFor(int i) {
        return this.segments[(i >>> this.segmentShift) & this.segmentMask];
    }

    public int size() {
        Segment<K, V>[] segmentArr = this.segments;
        long j = 0;
        for (Segment<K, V> segment : segmentArr) {
            j += (long) segment.count;
        }
        return C7318Wja3o2vx62.HISPj7KHQ7(j);
    }

    public boolean usesKeyReferences() {
        return this.keyStrength != Strength.STRONG;
    }

    public boolean usesValueReferences() {
        return this.valueStrength != Strength.STRONG;
    }

    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        C6994OoooO0O ooooO0O = new C6994OoooO0O(this, 0);
        this.values = ooooO0O;
        return ooooO0O;
    }

    public Object writeReplace() {
        return new SerializationProxy(this.keyStrength, this.valueStrength, this.keyEquivalence, this.valueEquivalence, this.expireAfterWriteNanos, this.expireAfterAccessNanos, this.maximumSize, this.concurrencyLevel, this.removalListener, this);
    }

    public static abstract class AbstractSerializationProxy<K, V> extends C9791Oooo0o implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<K, V> delegate;
        final long expireAfterAccessNanos;
        final long expireAfterWriteNanos;
        final DxDJysLV5r keyEquivalence;
        final Strength keyStrength;
        final int maximumSize;
        final C6987Oooo0o removalListener;
        final DxDJysLV5r valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength strength, Strength strength2, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, long j, long j2, int i, int i2, C6987Oooo0o oooo0o, ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = dxDJysLV5r;
            this.valueEquivalence = dxDJysLV5r2;
            this.expireAfterWriteNanos = j;
            this.expireAfterAccessNanos = j2;
            this.maximumSize = i;
            this.concurrencyLevel = i2;
            this.removalListener = oooo0o;
            this.delegate = concurrentMap;
        }

        public void readEntries(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            while (true) {
                Object readObject = objectInputStream.readObject();
                if (readObject != null) {
                    this.delegate.put(readObject, objectInputStream.readObject());
                } else {
                    return;
                }
            }
        }

        public C6989Oooo0oO readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            int readInt = objectInputStream.readInt();
            C6989Oooo0oO oooo0oO = new C6989Oooo0oO();
            boolean z = false;
            C6887OooO0oo.OooO(readInt >= 0);
            oooo0oO.o0000Oo = readInt;
            oooo0oO.OooOo0(this.keyStrength);
            Strength strength = this.valueStrength;
            Strength strength2 = oooo0oO.o0000oO0;
            C6887OooO0oo.OooOOoo(strength2 == null, "Value strength was already set to %s", strength2);
            strength.getClass();
            oooo0oO.o0000oO0 = strength;
            if (strength != Strength.STRONG) {
                oooo0oO.o0000o = true;
            }
            DxDJysLV5r dxDJysLV5r = this.keyEquivalence;
            DxDJysLV5r dxDJysLV5r2 = oooo0oO.o0000OoO;
            C6887OooO0oo.OooOOoo(dxDJysLV5r2 == null, "key equivalence was already set to %s", dxDJysLV5r2);
            dxDJysLV5r.getClass();
            oooo0oO.o0000OoO = dxDJysLV5r;
            oooo0oO.o0000o = true;
            int i = this.concurrencyLevel;
            int i2 = oooo0oO.o0000OOO;
            C6887OooO0oo.OooOOoo(i2 == -1, "concurrency level was already set to %s", Integer.valueOf(i2));
            C6887OooO0oo.OooO(i > 0);
            oooo0oO.o0000OOO = i;
            C6987Oooo0o oooo0o = this.removalListener;
            C6887OooO0oo.OooOOo0(((C6987Oooo0o) oooo0oO.o0000OO) == null);
            oooo0o.getClass();
            oooo0oO.o0000OO = oooo0o;
            oooo0oO.o0000o = true;
            long j = this.expireAfterWriteNanos;
            int i3 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            if (i3 > 0) {
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                oooo0oO.OooOOoo(j, timeUnit);
                oooo0oO.o0000Oo0 = timeUnit.toNanos(j);
                if (i3 == 0 && oooo0oO.o0000o0o == null) {
                    oooo0oO.o0000o0o = MapMaker$RemovalCause.EXPIRED;
                }
                oooo0oO.o0000o = true;
            }
            long j2 = this.expireAfterAccessNanos;
            int i4 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
            if (i4 > 0) {
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                oooo0oO.OooOOoo(j2, timeUnit2);
                oooo0oO.o0000OOo = timeUnit2.toNanos(j2);
                if (i4 == 0 && oooo0oO.o0000o0o == null) {
                    oooo0oO.o0000o0o = MapMaker$RemovalCause.EXPIRED;
                }
                oooo0oO.o0000o = true;
            }
            int i5 = this.maximumSize;
            if (i5 != -1) {
                int i6 = oooo0oO.o0000o0O;
                C6887OooO0oo.OooOOoo(i6 == -1, "maximum size was already set to %s", Integer.valueOf(i6));
                if (i5 >= 0) {
                    z = true;
                }
                C6887OooO0oo.OooOO0(z, "maximum size must not be negative");
                oooo0oO.o0000o0O = i5;
                oooo0oO.o0000o = true;
                if (i5 == 0) {
                    oooo0oO.o0000o0o = MapMaker$RemovalCause.SIZE;
                }
            }
            return oooo0oO;
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry next : this.delegate.entrySet()) {
                objectOutputStream.writeObject(next.getKey());
                objectOutputStream.writeObject(next.getValue());
            }
            objectOutputStream.writeObject((Object) null);
        }

        public ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }
    }

    public boolean isExpired(o0000 o0000, long j) {
        return j - o0000.getExpirationTime() > 0;
    }

    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int hash = hash(obj);
        return segmentFor(hash).remove(obj, hash, obj2);
    }

    public boolean replace(K k, V v, V v2) {
        k.getClass();
        v2.getClass();
        if (v == null) {
            return false;
        }
        int hash = hash(k);
        return segmentFor(hash).replace(k, hash, v, v2);
    }
}
