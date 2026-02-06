package com.ping.comed.cache;

import com.ping.comed.base.DxDJysLV5r;
import com.ping.comed.util.concurrent.ExecutionError;
import com.ping.comed.util.concurrent.UncheckedExecutionException;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oo.C5403OooO0OO;
import oOOO0O0O.oO00OOO.C7294OooOOo0;
import oOOO0O0O.oO00OOO.OooOOO;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.oO00OOOo.C7300OooOOOo;
import oOOO0O0O.oO00OOOo.C7307OooOoO;
import oOOO0O0O.oO00OOOo.C7313OooOooo;
import oOOO0O0O.oO00OOOo.OooO;
import oOOO0O0O.oO00OOOo.OooO00o;
import oOOO0O0O.oO00OOOo.OooO0o;
import oOOO0O0O.oO00OOOo.Wja3o2vx62;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;
import oOOO0O0O.oO00OOoo.C7325OooO0OO;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class R7N8DF4OVS extends AbstractMap implements ConcurrentMap {
    public static final Logger o000O00 = Logger.getLogger(R7N8DF4OVS.class.getName());
    public static final C7325OooO0OO o000O00O = new C7325OooO0OO();
    public static final C5403OooO0OO o000O0O = new C5403OooO0OO(1);
    public static final OooO00o o000Oo0 = new Object();
    public final C7294OooOOo0 o000;
    public final Wja3o2vx62 o0000OO;
    public final int o0000OO0;
    public final LocalCache$EntryFactory o0000OOO;
    public OooO0o o0000OOo;
    public final long o0000Oo;
    public final long o0000Oo0;
    public final Wja3o2vx62 o0000OoO;
    public final long o0000o;
    public final DxDJysLV5r o0000o0;
    public OooO0o o0000o0O;
    public final LocalCache$Strength o0000o0o;
    public final C7307OooOoO o0000oO0;
    public final AbstractQueue o0000oOO;
    public final int o0000oOo;
    public final int o0000oo0;
    public final LocalCache$Segment[] o0000ooO;
    public final DxDJysLV5r o000O000;
    public C7300OooOOOo o000O0o;
    public final LocalCache$Strength o000OoO;
    public final C7313OooOooo o000Ooo;

    public R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        int i = hISPj7KHQ72.HISPj7KHQ7;
        this.o0000OO0 = Math.min(i == -1 ? 4 : i, 65536);
        LocalCache$Strength localCache$Strength = hISPj7KHQ72.BsUTWEAMAI;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        LocalCache$Strength localCache$Strength3 = (LocalCache$Strength) C9591OooOO0o.OooOO0O(localCache$Strength, localCache$Strength2);
        this.o0000o0o = localCache$Strength3;
        this.o000OoO = (LocalCache$Strength) C9591OooOO0o.OooOO0O(hISPj7KHQ72.OooO0Oo, localCache$Strength2);
        this.o0000o0 = (DxDJysLV5r) C9591OooOO0o.OooOO0O(hISPj7KHQ72.DxDJysLV5r, ((LocalCache$Strength) C9591OooOO0o.OooOO0O(hISPj7KHQ72.BsUTWEAMAI, localCache$Strength2)).defaultEquivalence());
        this.o000O000 = (DxDJysLV5r) C9591OooOO0o.OooOO0O(hISPj7KHQ72.OooO0OO, ((LocalCache$Strength) C9591OooOO0o.OooOO0O(hISPj7KHQ72.OooO0Oo, localCache$Strength2)).defaultEquivalence());
        long j = 0;
        long j2 = (hISPj7KHQ72.eyd3OXAZgV == 0 || hISPj7KHQ72.Wja3o2vx62 == 0) ? 0 : hISPj7KHQ72.OooO0o0 == null ? hISPj7KHQ72.R7N8DF4OVS : hISPj7KHQ72.cWbN6pumKk;
        this.o0000o = j2;
        C7313OooOooo oooOooo = hISPj7KHQ72.OooO0o0;
        CacheBuilder$OneWeigher cacheBuilder$OneWeigher = CacheBuilder$OneWeigher.INSTANCE;
        C7313OooOooo oooOooo2 = (C7313OooOooo) C9591OooOO0o.OooOO0O(oooOooo, cacheBuilder$OneWeigher);
        this.o000Ooo = oooOooo2;
        long j3 = hISPj7KHQ72.Wja3o2vx62;
        this.o0000Oo0 = j3 == -1 ? 0 : j3;
        long j4 = hISPj7KHQ72.eyd3OXAZgV;
        this.o0000Oo = j4 != -1 ? j4 : j;
        C7307OooOoO oooOoO = hISPj7KHQ72.SJowARcXwM;
        CacheBuilder$NullListener cacheBuilder$NullListener = CacheBuilder$NullListener.INSTANCE;
        C7307OooOoO oooOoO2 = (C7307OooOoO) C9591OooOO0o.OooOO0O(oooOoO, cacheBuilder$NullListener);
        this.o0000oO0 = oooOoO2;
        this.o0000oOO = oooOoO2 == cacheBuilder$NullListener ? o000O0O : new ConcurrentLinkedQueue();
        int i2 = 0;
        boolean z = BsUTWEAMAI() || DxDJysLV5r();
        C7294OooOOo0 oooOOo0 = hISPj7KHQ72.OooO0O0;
        if (oooOOo0 == null) {
            oooOOo0 = z ? C7294OooOOo0.Wja3o2vx62() : HISPj7KHQ7.OooO0oo;
        }
        this.o000 = oooOOo0;
        this.o0000OOO = LocalCache$EntryFactory.getFactory(localCache$Strength3, DxDJysLV5r() || HISPj7KHQ7() || DxDJysLV5r(), BsUTWEAMAI() || BsUTWEAMAI());
        OooOOOO oooOOOO = hISPj7KHQ72.OyIbF7L6XB;
        this.o0000OoO = (Wja3o2vx62) oooOOOO.get();
        this.o0000OO = wja3o2vx62;
        int min = Math.min(16, 1073741824);
        if (HISPj7KHQ7() && oooOooo2 == cacheBuilder$OneWeigher) {
            min = Math.min(min, (int) j2);
        }
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.o0000OO0 && (!HISPj7KHQ7() || ((long) (i3 * 20)) <= this.o0000o)) {
            i4++;
            i3 <<= 1;
        }
        this.o0000oo0 = 32 - i4;
        this.o0000oOo = i3 - 1;
        this.o0000ooO = new LocalCache$Segment[i3];
        int i5 = min / i3;
        int i6 = 1;
        while (i6 < (i5 * i3 < min ? i5 + 1 : i5)) {
            i6 <<= 1;
        }
        if (HISPj7KHQ7()) {
            long j5 = this.o0000o;
            long j6 = (long) i3;
            long j7 = (j5 / j6) + 1;
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr = this.o0000ooO;
                if (i2 < localCache$SegmentArr.length) {
                    if (((long) i2) == j5 % j6) {
                        j7--;
                    }
                    long j8 = j7;
                    localCache$SegmentArr[i2] = new LocalCache$Segment(this, i6, j8, (Wja3o2vx62) oooOOOO.get());
                    i2++;
                    j7 = j8;
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr2 = this.o0000ooO;
                if (i2 < localCache$SegmentArr2.length) {
                    localCache$SegmentArr2[i2] = new LocalCache$Segment(this, i6, -1, (Wja3o2vx62) oooOOOO.get());
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean BsUTWEAMAI() {
        return this.o0000Oo > 0;
    }

    public final boolean DxDJysLV5r() {
        return this.o0000Oo0 > 0;
    }

    public final boolean HISPj7KHQ7() {
        return this.o0000o >= 0;
    }

    public final LocalCache$Segment OyIbF7L6XB(int i) {
        return this.o0000ooO[(i >>> this.o0000oo0) & this.o0000oOo];
    }

    public final int R7N8DF4OVS(Object obj) {
        int hash = this.o0000o0.hash(obj);
        int i = hash + ((hash << 15) ^ -12931);
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = (i4 << 2) + (i4 << 14) + i4;
        return (i5 >>> 16) ^ i5;
    }

    public final Map SJowARcXwM(LinkedHashSet linkedHashSet, Wja3o2vx62 wja3o2vx62) {
        Wja3o2vx62 wja3o2vx622 = this.o0000OoO;
        wja3o2vx62.getClass();
        OooOOO oooOOO = new OooOOO();
        oooOOO.Wja3o2vx62();
        boolean z = false;
        try {
            Map<Object, Object> loadAll = wja3o2vx62.loadAll(linkedHashSet);
            if (loadAll != null) {
                oooOOO.eyd3OXAZgV();
                for (Map.Entry next : loadAll.entrySet()) {
                    Object key = next.getKey();
                    Object value = next.getValue();
                    if (key == null || value == null) {
                        z = true;
                    } else {
                        put(key, value);
                    }
                }
                if (!z) {
                    wja3o2vx622.BsUTWEAMAI(oooOOO.HISPj7KHQ7(TimeUnit.NANOSECONDS));
                    return loadAll;
                }
                wja3o2vx622.DxDJysLV5r(oooOOO.HISPj7KHQ7(TimeUnit.NANOSECONDS));
                throw new CacheLoader$InvalidCacheLoadException(wja3o2vx62 + " returned null keys or values from loadAll");
            }
            wja3o2vx622.DxDJysLV5r(oooOOO.HISPj7KHQ7(TimeUnit.NANOSECONDS));
            throw new CacheLoader$InvalidCacheLoadException(wja3o2vx62 + " returned null map from loadAll");
        } catch (CacheLoader$UnsupportedLoadingOperationException e) {
            throw e;
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            throw new ExecutionException(e2);
        } catch (RuntimeException e3) {
            throw new UncheckedExecutionException((Throwable) e3);
        } catch (Exception e4) {
            throw new ExecutionException(e4);
        } catch (Error e5) {
            throw new ExecutionError(e5);
        } catch (Throwable th) {
            th = th;
            z = true;
        }
        if (!z) {
            wja3o2vx622.DxDJysLV5r(oooOOO.HISPj7KHQ7(TimeUnit.NANOSECONDS));
        }
        throw th;
    }

    public final boolean cWbN6pumKk(OooO oooO, long j) {
        oooO.getClass();
        if (!DxDJysLV5r() || j - oooO.getAccessTime() < this.o0000Oo0) {
            return BsUTWEAMAI() && j - oooO.getWriteTime() >= this.o0000Oo;
        }
        return true;
    }

    public final void clear() {
        for (LocalCache$Segment clear : this.o0000ooO) {
            clear.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).containsKey(obj, R7N8DF4OVS);
    }

    public final boolean containsValue(Object obj) {
        Object obj2 = obj;
        boolean z = false;
        if (obj2 == null) {
            return false;
        }
        long HISPj7KHQ7 = this.o000.HISPj7KHQ7();
        LocalCache$Segment[] localCache$SegmentArr = this.o0000ooO;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = localCache$SegmentArr.length;
            long j2 = 0;
            int i2 = z;
            while (i2 < length) {
                LocalCache$Segment localCache$Segment = localCache$SegmentArr[i2];
                int i3 = localCache$Segment.count;
                AtomicReferenceArray<OooO> atomicReferenceArray = localCache$Segment.table;
                for (int i4 = z; i4 < atomicReferenceArray.length(); i4++) {
                    OooO oooO = atomicReferenceArray.get(i4);
                    while (oooO != null) {
                        LocalCache$Segment[] localCache$SegmentArr2 = localCache$SegmentArr;
                        Object liveValue = localCache$Segment.getLiveValue(oooO, HISPj7KHQ7);
                        long j3 = HISPj7KHQ7;
                        if (liveValue != null && this.o000O000.equivalent(obj2, liveValue)) {
                            return true;
                        }
                        oooO = oooO.getNext();
                        localCache$SegmentArr = localCache$SegmentArr2;
                        HISPj7KHQ7 = j3;
                    }
                    long j4 = HISPj7KHQ7;
                    LocalCache$Segment[] localCache$SegmentArr3 = localCache$SegmentArr;
                }
                LocalCache$Segment[] localCache$SegmentArr4 = localCache$SegmentArr;
                j2 += (long) localCache$Segment.modCount;
                i2++;
                HISPj7KHQ7 = HISPj7KHQ7;
                z = false;
            }
            long j5 = HISPj7KHQ7;
            LocalCache$Segment[] localCache$SegmentArr5 = localCache$SegmentArr;
            if (j2 == j) {
                return false;
            }
            i++;
            j = j2;
            localCache$SegmentArr = localCache$SegmentArr5;
            HISPj7KHQ7 = j5;
            z = false;
        }
        return z;
    }

    public final Set entrySet() {
        OooO0o oooO0o = this.o0000OOo;
        if (oooO0o != null) {
            return oooO0o;
        }
        OooO0o oooO0o2 = new OooO0o(this, this, 0);
        this.o0000OOo = oooO0o2;
        return oooO0o2;
    }

    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).get(obj, R7N8DF4OVS);
    }

    public final boolean isEmpty() {
        LocalCache$Segment[] localCache$SegmentArr = this.o0000ooO;
        long j = 0;
        for (int i = 0; i < localCache$SegmentArr.length; i++) {
            if (localCache$SegmentArr[i].count != 0) {
                return false;
            }
            j += (long) localCache$SegmentArr[i].modCount;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < localCache$SegmentArr.length; i2++) {
            if (localCache$SegmentArr[i2].count != 0) {
                return false;
            }
            j -= (long) localCache$SegmentArr[i2].modCount;
        }
        return j == 0;
    }

    public final Set keySet() {
        OooO0o oooO0o = this.o0000o0O;
        if (oooO0o != null) {
            return oooO0o;
        }
        OooO0o oooO0o2 = new OooO0o(this, this, 1);
        this.o0000o0O = oooO0o2;
        return oooO0o2;
    }

    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).put(obj, R7N8DF4OVS, obj2, false);
    }

    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).put(obj, R7N8DF4OVS, obj2, true);
    }

    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).remove(obj, R7N8DF4OVS);
    }

    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).replace(obj, R7N8DF4OVS, obj2);
    }

    public final int size() {
        LocalCache$Segment[] localCache$SegmentArr = this.o0000ooO;
        long j = 0;
        for (LocalCache$Segment localCache$Segment : localCache$SegmentArr) {
            j += (long) localCache$Segment.count;
        }
        return C7318Wja3o2vx62.HISPj7KHQ7(j);
    }

    public final Collection values() {
        C7300OooOOOo oooOOOo = this.o000O0o;
        if (oooOOOo != null) {
            return oooOOOo;
        }
        C7300OooOOOo oooOOOo2 = new C7300OooOOOo(this, this);
        this.o000O0o = oooOOOo2;
        return oooOOOo2;
    }

    public final boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).remove(obj, R7N8DF4OVS, obj2);
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return OyIbF7L6XB(R7N8DF4OVS).replace(obj, R7N8DF4OVS, obj2, obj3);
    }
}
