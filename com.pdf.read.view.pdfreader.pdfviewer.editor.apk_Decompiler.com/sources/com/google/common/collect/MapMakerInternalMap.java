package com.google.common.collect;

import com.google.common.base.DxDJysLV5r;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.primitives.HISPj7KHQ7;
import com.google.j2objc.annotations.Weak;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo.C5230o0000OOo;
import oOOO0O0O.o0Ooo.C5233o0000OoO;
import oOOO0O0O.o0Ooo.C5235o0000o;
import oOOO0O0O.o0Ooo.C5237o0000o0O;
import oOOO0O0O.o0Ooo.C5238o0000o0o;
import oOOO0O0O.o0Ooo.C5275o000oOoO;
import oOOO0O0O.o0Ooo.o0000OO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class MapMakerInternalMap<K, V, E extends o0000OO, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final C5238o0000o0o UNSET_WEAK_VALUE_REFERENCE = new Object();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient C4928OooooO0 entryHelper;
    transient Set<Map.Entry<K, V>> entrySet;
    final DxDJysLV5r keyEquivalence;
    transient Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V, E, S>[] segments;
    transient Collection<V> values;

    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        public SerializationProxy(Strength strength, Strength strength2, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, int i, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, dxDJysLV5r, dxDJysLV5r2, i, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).eyd3OXAZgV();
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
        },
        WEAK {
            public DxDJysLV5r defaultEquivalence() {
                return DxDJysLV5r.identity();
            }
        };

        public abstract DxDJysLV5r defaultEquivalence();
    }

    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, C4932Oooooo0, StrongKeyDummyValueSegment<K>> {
        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, C4932Oooooo0, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i) {
            super(mapMakerInternalMap, i);
        }

        public StrongKeyDummyValueSegment<K> self() {
            return this;
        }

        public C4932Oooooo0 castForTesting(o0000OO o0000oo) {
            return (C4932Oooooo0) o0000oo;
        }
    }

    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, C5230o0000OOo, StrongKeyStrongValueSegment<K, V>> {
        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, C5230o0000OOo, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i) {
            super(mapMakerInternalMap, i);
        }

        public StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }

        public C5230o0000OOo castForTesting(o0000OO o0000oo) {
            return (C5230o0000OOo) o0000oo;
        }
    }

    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, C4934Ooooooo, StrongKeyWeakValueSegment<K, V>> {
        /* access modifiers changed from: private */
        public final ReferenceQueue<V> queueForValues = new ReferenceQueue<>();

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, C4934Ooooooo, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i) {
            super(mapMakerInternalMap, i);
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        public C5238o0000o0o getWeakValueReferenceForTesting(o0000OO o0000oo) {
            return castForTesting(o0000oo).getValueReference();
        }

        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        public C5238o0000o0o newWeakValueReferenceForTesting(o0000OO o0000oo, V v) {
            return new C5235o0000o(this.queueForValues, v, castForTesting(o0000oo));
        }

        public StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }

        public void setWeakValueReferenceForTesting(o0000OO o0000oo, C5238o0000o0o o0000o0o) {
            C4934Ooooooo castForTesting = castForTesting(o0000oo);
            C5238o0000o0o HISPj7KHQ7 = castForTesting.valueReference;
            castForTesting.valueReference = o0000o0o;
            HISPj7KHQ7.clear();
        }

        public C4934Ooooooo castForTesting(o0000OO o0000oo) {
            return (C4934Ooooooo) o0000oo;
        }
    }

    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, o00O0O, WeakKeyDummyValueSegment<K>> {
        /* access modifiers changed from: private */
        public final ReferenceQueue<K> queueForKeys = new ReferenceQueue<>();

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, o00O0O, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i) {
            super(mapMakerInternalMap, i);
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        public WeakKeyDummyValueSegment<K> self() {
            return this;
        }

        public o00O0O castForTesting(o0000OO o0000oo) {
            return (o00O0O) o0000oo;
        }
    }

    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, C5233o0000OoO, WeakKeyStrongValueSegment<K, V>> {
        /* access modifiers changed from: private */
        public final ReferenceQueue<K> queueForKeys = new ReferenceQueue<>();

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, C5233o0000OoO, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i) {
            super(mapMakerInternalMap, i);
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        public WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }

        public C5233o0000OoO castForTesting(o0000OO o0000oo) {
            return (C5233o0000OoO) o0000oo;
        }
    }

    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, C4941o00o0O, WeakKeyWeakValueSegment<K, V>> {
        /* access modifiers changed from: private */
        public final ReferenceQueue<K> queueForKeys = new ReferenceQueue<>();
        /* access modifiers changed from: private */
        public final ReferenceQueue<V> queueForValues = new ReferenceQueue<>();

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, C4941o00o0O, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i) {
            super(mapMakerInternalMap, i);
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        public C5238o0000o0o getWeakValueReferenceForTesting(o0000OO o0000oo) {
            return castForTesting(o0000oo).getValueReference();
        }

        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        public C5238o0000o0o newWeakValueReferenceForTesting(o0000OO o0000oo, V v) {
            return new C5235o0000o(this.queueForValues, v, castForTesting(o0000oo));
        }

        public WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }

        public void setWeakValueReferenceForTesting(o0000OO o0000oo, C5238o0000o0o o0000o0o) {
            C4941o00o0O castForTesting = castForTesting(o0000oo);
            C5238o0000o0o HISPj7KHQ7 = castForTesting.valueReference;
            castForTesting.valueReference = o0000o0o;
            HISPj7KHQ7.clear();
        }

        public C4941o00o0O castForTesting(o0000OO o0000oo) {
            return (C4941o00o0O) o0000oo;
        }
    }

    private MapMakerInternalMap(C4925OoooOoo ooooOoo, C4928OooooO0 oooooO0) {
        int i = ooooOoo.eyd3OXAZgV;
        this.concurrencyLevel = Math.min(i == -1 ? 4 : i, 65536);
        this.keyEquivalence = (DxDJysLV5r) C3595DxDJysLV5r.OooOo(ooooOoo.R7N8DF4OVS, ooooOoo.HISPj7KHQ7().defaultEquivalence());
        this.entryHelper = oooooO0;
        int i2 = ooooOoo.Wja3o2vx62;
        int min = Math.min(i2 == -1 ? 16 : i2, 1073741824);
        int i3 = 1;
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        while (i5 < this.concurrencyLevel) {
            i6++;
            i5 <<= 1;
        }
        this.segmentShift = 32 - i6;
        this.segmentMask = i5 - 1;
        this.segments = newSegmentArray(i5);
        int i7 = min / i5;
        while (i3 < (i5 * i7 < min ? i7 + 1 : i7)) {
            i3 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i4 < segmentArr.length) {
                segmentArr[i4] = createSegment(i3);
                i4++;
            } else {
                return;
            }
        }
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends o0000OO, ?> create(C4925OoooOoo ooooOoo) {
        Strength HISPj7KHQ7 = ooooOoo.HISPj7KHQ7();
        Strength strength = Strength.STRONG;
        if (HISPj7KHQ7 == strength && ooooOoo.Wja3o2vx62() == strength) {
            return new MapMakerInternalMap<>(ooooOoo, C4931Oooooo.cWbN6pumKk());
        }
        if (ooooOoo.HISPj7KHQ7() == strength && ooooOoo.Wja3o2vx62() == Strength.WEAK) {
            return new MapMakerInternalMap<>(ooooOoo, C4933OoooooO.cWbN6pumKk());
        }
        Strength HISPj7KHQ72 = ooooOoo.HISPj7KHQ7();
        Strength strength2 = Strength.WEAK;
        if (HISPj7KHQ72 == strength2 && ooooOoo.Wja3o2vx62() == strength) {
            return new MapMakerInternalMap<>(ooooOoo, o00Oo0.cWbN6pumKk());
        }
        if (ooooOoo.HISPj7KHQ7() == strength2 && ooooOoo.Wja3o2vx62() == strength2) {
            return new MapMakerInternalMap<>(ooooOoo, o00Ooo.cWbN6pumKk());
        }
        throw new AssertionError();
    }

    public static <K> MapMakerInternalMap<K, MapMaker$Dummy, ? extends o0000OO, ?> createWithDummyValues(C4925OoooOoo ooooOoo) {
        Strength HISPj7KHQ7 = ooooOoo.HISPj7KHQ7();
        Strength strength = Strength.STRONG;
        if (HISPj7KHQ7 == strength && ooooOoo.Wja3o2vx62() == strength) {
            return new MapMakerInternalMap<>(ooooOoo, C4929OooooOO.cWbN6pumKk());
        }
        Strength HISPj7KHQ72 = ooooOoo.HISPj7KHQ7();
        Strength strength2 = Strength.WEAK;
        if (HISPj7KHQ72 == strength2 && ooooOoo.Wja3o2vx62() == strength) {
            return new MapMakerInternalMap<>(ooooOoo, o0OoOo0.cWbN6pumKk());
        }
        if (ooooOoo.Wja3o2vx62() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public static int rehash(int i) {
        int i2 = i + ((i << 15) ^ -12931);
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = (i5 << 2) + (i5 << 14) + i5;
        return (i6 >>> 16) ^ i6;
    }

    /* access modifiers changed from: private */
    public static <E> ArrayList<E> toArrayList(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        C6887OooO0oo.OooO00o(arrayList, collection.iterator());
        return arrayList;
    }

    public static <K, V, E extends o0000OO> C5238o0000o0o unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    public void clear() {
        for (Segment<K, V, E, S> clear : this.segments) {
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
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = segmentArr.length;
            long j2 = 0;
            int i2 = z;
            while (i2 < length) {
                Segment<K, V, E, S> segment = segmentArr[i2];
                int i3 = segment.count;
                AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                for (int i4 = z; i4 < atomicReferenceArray.length(); i4++) {
                    for (o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(i4); o0000oo != null; o0000oo = o0000oo.getNext()) {
                        V liveValue = segment.getLiveValue(o0000oo);
                        if (liveValue != null && valueEquivalence().equivalent(obj2, liveValue)) {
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

    public E copyEntry(E e, E e2) {
        return segmentFor(e.getHash()).copyEntry(e, e2);
    }

    public Segment<K, V, E, S> createSegment(int i) {
        return this.entryHelper.HISPj7KHQ7(this, i);
    }

    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C4926Ooooo00 ooooo00 = new C4926Ooooo00(this, 0);
        this.entrySet = ooooo00;
        return ooooo00;
    }

    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int hash = hash(obj);
        return segmentFor(hash).get(obj, hash);
    }

    public E getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        int hash = hash(obj);
        return segmentFor(hash).getEntry(obj, hash);
    }

    public V getLiveValue(E e) {
        if (e.getKey() == null) {
            return null;
        }
        return e.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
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

    public boolean isLiveForTesting(o0000OO o0000oo) {
        return segmentFor(o0000oo.getHash()).getLiveValueForTesting(o0000oo) != null;
    }

    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C4926Ooooo00 ooooo00 = new C4926Ooooo00(this, 1);
        this.keySet = ooooo00;
        return ooooo00;
    }

    public Strength keyStrength() {
        return this.entryHelper.DxDJysLV5r();
    }

    public final Segment<K, V, E, S>[] newSegmentArray(int i) {
        return new Segment[i];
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

    public void reclaimKey(E e) {
        int hash = e.getHash();
        segmentFor(hash).reclaimKey(e, hash);
    }

    public void reclaimValue(C5238o0000o0o o0000o0o) {
        o0000OO HISPj7KHQ7 = o0000o0o.HISPj7KHQ7();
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

    public Segment<K, V, E, S> segmentFor(int i) {
        return this.segments[(i >>> this.segmentShift) & this.segmentMask];
    }

    public int size() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j = 0;
        for (Segment<K, V, E, S> segment : segmentArr) {
            j += (long) segment.count;
        }
        return HISPj7KHQ7.DxDJysLV5r(j);
    }

    public DxDJysLV5r valueEquivalence() {
        return this.entryHelper.Wja3o2vx62().defaultEquivalence();
    }

    public Strength valueStrength() {
        return this.entryHelper.Wja3o2vx62();
    }

    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        C4897OooOo0 oooOo0 = new C4897OooOo0(this, 1);
        this.values = oooOo0;
        return oooOo0;
    }

    public Object writeReplace() {
        return new SerializationProxy(this.entryHelper.DxDJysLV5r(), this.entryHelper.Wja3o2vx62(), this.keyEquivalence, this.entryHelper.Wja3o2vx62().defaultEquivalence(), this.concurrencyLevel, this);
    }

    public static abstract class AbstractSerializationProxy<K, V> extends C5275o000oOoO implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<K, V> delegate;
        final DxDJysLV5r keyEquivalence;
        final Strength keyStrength;
        final DxDJysLV5r valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength strength, Strength strength2, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, int i, ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = dxDJysLV5r;
            this.valueEquivalence = dxDJysLV5r2;
            this.concurrencyLevel = i;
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

        public C4925OoooOoo readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            int readInt = objectInputStream.readInt();
            C4925OoooOoo ooooOoo = new C4925OoooOoo();
            boolean z = true;
            C5505OooOOO0.Oooo0o(readInt >= 0);
            ooooOoo.Wja3o2vx62 = readInt;
            ooooOoo.DxDJysLV5r(this.keyStrength);
            Strength strength = this.valueStrength;
            Strength strength2 = ooooOoo.BsUTWEAMAI;
            C5505OooOOO0.OoooOOo(strength2, "Value strength was already set to %s", strength2 == null);
            strength.getClass();
            ooooOoo.BsUTWEAMAI = strength;
            if (strength != Strength.STRONG) {
                ooooOoo.HISPj7KHQ7 = true;
            }
            DxDJysLV5r dxDJysLV5r = this.keyEquivalence;
            DxDJysLV5r dxDJysLV5r2 = ooooOoo.R7N8DF4OVS;
            C5505OooOOO0.OoooOOo(dxDJysLV5r2, "key equivalence was already set to %s", dxDJysLV5r2 == null);
            dxDJysLV5r.getClass();
            ooooOoo.R7N8DF4OVS = dxDJysLV5r;
            ooooOoo.HISPj7KHQ7 = true;
            int i = this.concurrencyLevel;
            int i2 = ooooOoo.eyd3OXAZgV;
            C5505OooOOO0.OoooOOO(i2, "concurrency level was already set to %s", i2 == -1);
            if (i <= 0) {
                z = false;
            }
            C5505OooOOO0.Oooo0o(z);
            ooooOoo.eyd3OXAZgV = i;
            return ooooOoo;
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

    public static abstract class Segment<K, V, E extends o0000OO, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;
        @Weak
        final MapMakerInternalMap<K, V, E, S> map;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        volatile AtomicReferenceArray<E> table;
        int threshold;

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i) {
            this.map = mapMakerInternalMap;
            initTable(newEntryArray(i));
        }

        public static <K, V, E extends o0000OO> boolean isCollected(E e) {
            return e.getValue() == null;
        }

        public abstract E castForTesting(o0000OO o0000oo);

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, (Object) null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                    unlock();
                } catch (Throwable th) {
                    unlock();
                    throw th;
                }
            }
        }

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            do {
            } while (referenceQueue.poll() != null);
        }

        public boolean clearValueForTesting(K k, int i, C5238o0000o0o o0000o0o) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(length);
                o0000OO o0000oo2 = o0000oo;
                while (o0000oo2 != null) {
                    Object key = o0000oo2.getKey();
                    if (o0000oo2.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o0000oo2 = o0000oo2.getNext();
                    } else if (((C5237o0000o0O) o0000oo2).getValueReference() == o0000o0o) {
                        atomicReferenceArray.set(length, removeFromChain(o0000oo, o0000oo2));
                        return true;
                    } else {
                        unlock();
                        return false;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        public boolean containsKey(Object obj, int i) {
            try {
                boolean z = false;
                if (this.count != 0) {
                    o0000OO liveEntry = getLiveEntry(obj, i);
                    if (!(liveEntry == null || liveEntry.getValue() == null)) {
                        z = true;
                    }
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
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i = 0; i < length; i++) {
                        for (o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(i); o0000oo != null; o0000oo = o0000oo.getNext()) {
                            Object liveValue = getLiveValue(o0000oo);
                            if (liveValue != null) {
                                if (this.map.valueEquivalence().equivalent(obj, liveValue)) {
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

        public E copyEntry(E e, E e2) {
            return this.map.entryHelper.R7N8DF4OVS(self(), e, e2);
        }

        public E copyForTesting(o0000OO o0000oo, o0000OO o0000oo2) {
            return this.map.entryHelper.R7N8DF4OVS(self(), castForTesting(o0000oo), castForTesting(o0000oo2));
        }

        public void drainKeyReferenceQueue(ReferenceQueue<K> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends K> poll = referenceQueue.poll();
                if (poll != null) {
                    this.map.reclaimKey((o0000OO) poll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue<V> referenceQueue) {
            int i = 0;
            do {
                Reference<? extends V> poll = referenceQueue.poll();
                if (poll != null) {
                    this.map.reclaimValue((C5238o0000o0o) poll);
                    i++;
                } else {
                    return;
                }
            } while (i != 16);
        }

        public void expand() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length < 1073741824) {
                int i = this.count;
                AtomicReferenceArray<E> newEntryArray = newEntryArray(length << 1);
                this.threshold = (newEntryArray.length() * 3) / 4;
                int length2 = newEntryArray.length() - 1;
                for (int i2 = 0; i2 < length; i2++) {
                    o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(i2);
                    if (o0000oo != null) {
                        o0000OO next = o0000oo.getNext();
                        int hash = o0000oo.getHash() & length2;
                        if (next == null) {
                            newEntryArray.set(hash, o0000oo);
                        } else {
                            o0000OO o0000oo2 = o0000oo;
                            while (next != null) {
                                int hash2 = next.getHash() & length2;
                                if (hash2 != hash) {
                                    o0000oo2 = next;
                                    hash = hash2;
                                }
                                next = next.getNext();
                            }
                            newEntryArray.set(hash, o0000oo2);
                            while (o0000oo != o0000oo2) {
                                int hash3 = o0000oo.getHash() & length2;
                                o0000OO copyEntry = copyEntry(o0000oo, (o0000OO) newEntryArray.get(hash3));
                                if (copyEntry != null) {
                                    newEntryArray.set(hash3, copyEntry);
                                } else {
                                    i--;
                                }
                                o0000oo = o0000oo.getNext();
                            }
                        }
                    }
                }
                this.table = newEntryArray;
                this.count = i;
            }
        }

        /* JADX INFO: finally extract failed */
        public V get(Object obj, int i) {
            try {
                o0000OO liveEntry = getLiveEntry(obj, i);
                if (liveEntry == null) {
                    postReadCleanup();
                    return null;
                }
                V value = liveEntry.getValue();
                if (value == null) {
                    tryDrainReferenceQueues();
                }
                postReadCleanup();
                return value;
            } catch (Throwable th) {
                postReadCleanup();
                throw th;
            }
        }

        public E getEntry(Object obj, int i) {
            if (this.count == 0) {
                return null;
            }
            for (E first = getFirst(i); first != null; first = first.getNext()) {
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

        public E getFirst(int i) {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            return (o0000OO) atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public E getLiveEntry(Object obj, int i) {
            return getEntry(obj, i);
        }

        public V getLiveValue(E e) {
            if (e.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V value = e.getValue();
            if (value != null) {
                return value;
            }
            tryDrainReferenceQueues();
            return null;
        }

        public V getLiveValueForTesting(o0000OO o0000oo) {
            return getLiveValue(castForTesting(o0000oo));
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public C5238o0000o0o getWeakValueReferenceForTesting(o0000OO o0000oo) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<E> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            this.table = atomicReferenceArray;
        }

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public AtomicReferenceArray<E> newEntryArray(int i) {
            return new AtomicReferenceArray<>(i);
        }

        public E newEntryForTesting(K k, int i, o0000OO o0000oo) {
            return this.map.entryHelper.BsUTWEAMAI(self(), k, i, castForTesting(o0000oo));
        }

        public C5238o0000o0o newWeakValueReferenceForTesting(o0000OO o0000oo, V v) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public V put(K k, int i, V v, boolean z) {
            lock();
            try {
                preWriteCleanup();
                int i2 = this.count + 1;
                if (i2 > this.threshold) {
                    expand();
                    i2 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(length);
                o0000OO o0000oo2 = o0000oo;
                while (o0000oo2 != null) {
                    Object key = o0000oo2.getKey();
                    if (o0000oo2.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o0000oo2 = o0000oo2.getNext();
                    } else {
                        V value = o0000oo2.getValue();
                        if (value == null) {
                            this.modCount++;
                            setValue(o0000oo2, v);
                            this.count = this.count;
                            unlock();
                            return null;
                        } else if (z) {
                            unlock();
                            return value;
                        } else {
                            this.modCount++;
                            setValue(o0000oo2, v);
                            unlock();
                            return value;
                        }
                    }
                }
                this.modCount++;
                o0000OO BsUTWEAMAI = this.map.entryHelper.BsUTWEAMAI(self(), k, i, o0000oo);
                setValue(BsUTWEAMAI, v);
                atomicReferenceArray.set(length, BsUTWEAMAI);
                this.count = i2;
                unlock();
                return null;
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }

        public boolean reclaimKey(E e, int i) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i & (atomicReferenceArray.length() - 1);
                E e2 = (o0000OO) atomicReferenceArray.get(length);
                for (E e3 = e2; e3 != null; e3 = e3.getNext()) {
                    if (e3 == e) {
                        this.modCount++;
                        atomicReferenceArray.set(length, removeFromChain(e2, e3));
                        this.count--;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        public boolean reclaimValue(K k, int i, C5238o0000o0o o0000o0o) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(length);
                o0000OO o0000oo2 = o0000oo;
                while (o0000oo2 != null) {
                    Object key = o0000oo2.getKey();
                    if (o0000oo2.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o0000oo2 = o0000oo2.getNext();
                    } else if (((C5237o0000o0O) o0000oo2).getValueReference() == o0000o0o) {
                        this.modCount++;
                        atomicReferenceArray.set(length, removeFromChain(o0000oo, o0000oo2));
                        this.count--;
                        return true;
                    } else {
                        unlock();
                        return false;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        public V remove(Object obj, int i) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(length);
                o0000OO o0000oo2 = o0000oo;
                while (o0000oo2 != null) {
                    Object key = o0000oo2.getKey();
                    if (o0000oo2.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(obj, key)) {
                        o0000oo2 = o0000oo2.getNext();
                    } else {
                        V value = o0000oo2.getValue();
                        if (value == null) {
                            if (!isCollected(o0000oo2)) {
                                unlock();
                                return null;
                            }
                        }
                        this.modCount++;
                        atomicReferenceArray.set(length, removeFromChain(o0000oo, o0000oo2));
                        this.count--;
                        return value;
                    }
                }
                unlock();
                return null;
            } finally {
                unlock();
            }
        }

        public boolean removeEntryForTesting(E e) {
            int hash = e.getHash();
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = hash & (atomicReferenceArray.length() - 1);
            E e2 = (o0000OO) atomicReferenceArray.get(length);
            for (E e3 = e2; e3 != null; e3 = e3.getNext()) {
                if (e3 == e) {
                    this.modCount++;
                    atomicReferenceArray.set(length, removeFromChain(e2, e3));
                    this.count--;
                    return true;
                }
            }
            return false;
        }

        public E removeFromChain(E e, E e2) {
            int i = this.count;
            E next = e2.getNext();
            while (e != e2) {
                E copyEntry = copyEntry(e, next);
                if (copyEntry != null) {
                    next = copyEntry;
                } else {
                    i--;
                }
                e = e.getNext();
            }
            this.count = i;
            return next;
        }

        public E removeFromChainForTesting(o0000OO o0000oo, o0000OO o0000oo2) {
            return removeFromChain(castForTesting(o0000oo), castForTesting(o0000oo2));
        }

        public boolean removeTableEntryForTesting(o0000OO o0000oo) {
            return removeEntryForTesting(castForTesting(o0000oo));
        }

        public boolean replace(K k, int i, V v, V v2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(length);
                o0000OO o0000oo2 = o0000oo;
                while (o0000oo2 != null) {
                    Object key = o0000oo2.getKey();
                    if (o0000oo2.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o0000oo2 = o0000oo2.getNext();
                    } else {
                        Object value = o0000oo2.getValue();
                        if (value == null) {
                            if (isCollected(o0000oo2)) {
                                this.modCount++;
                                atomicReferenceArray.set(length, removeFromChain(o0000oo, o0000oo2));
                                this.count--;
                            }
                            return false;
                        } else if (this.map.valueEquivalence().equivalent(v, value)) {
                            this.modCount++;
                            setValue(o0000oo2, v2);
                            unlock();
                            return true;
                        } else {
                            unlock();
                            return false;
                        }
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S self();

        public void setTableEntryForTesting(int i, o0000OO o0000oo) {
            this.table.set(i, castForTesting(o0000oo));
        }

        public void setValue(E e, V v) {
            this.map.entryHelper.eyd3OXAZgV(self(), e, v);
        }

        public void setValueForTesting(o0000OO o0000oo, V v) {
            this.map.entryHelper.eyd3OXAZgV(self(), castForTesting(o0000oo), v);
        }

        public void setWeakValueReferenceForTesting(o0000OO o0000oo, C5238o0000o0o o0000o0o) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public boolean remove(Object obj, int i, Object obj2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(length);
                o0000OO o0000oo2 = o0000oo;
                while (true) {
                    boolean z = false;
                    if (o0000oo2 != null) {
                        Object key = o0000oo2.getKey();
                        if (o0000oo2.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(obj, key)) {
                            o0000oo2 = o0000oo2.getNext();
                        } else {
                            if (this.map.valueEquivalence().equivalent(obj2, o0000oo2.getValue())) {
                                z = true;
                            } else if (!isCollected(o0000oo2)) {
                                unlock();
                                return false;
                            }
                            this.modCount++;
                            atomicReferenceArray.set(length, removeFromChain(o0000oo, o0000oo2));
                            this.count--;
                            return z;
                        }
                    } else {
                        unlock();
                        return false;
                    }
                }
            } finally {
                unlock();
            }
        }

        public V replace(K k, int i, V v) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i;
                o0000OO o0000oo = (o0000OO) atomicReferenceArray.get(length);
                o0000OO o0000oo2 = o0000oo;
                while (o0000oo2 != null) {
                    Object key = o0000oo2.getKey();
                    if (o0000oo2.getHash() != i || key == null || !this.map.keyEquivalence.equivalent(k, key)) {
                        o0000oo2 = o0000oo2.getNext();
                    } else {
                        V value = o0000oo2.getValue();
                        if (value == null) {
                            if (isCollected(o0000oo2)) {
                                this.modCount++;
                                atomicReferenceArray.set(length, removeFromChain(o0000oo, o0000oo2));
                                this.count--;
                            }
                            return null;
                        }
                        this.modCount++;
                        setValue(o0000oo2, v);
                        unlock();
                        return value;
                    }
                }
                unlock();
                return null;
            } finally {
                unlock();
            }
        }
    }
}
