package com.google.common.cache;

import com.google.common.base.DxDJysLV5r;
import com.google.common.primitives.HISPj7KHQ7;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.logging.Logger;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo.o000O0;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.o0Ooo0oO.C5390OooOoo0;
import oOOO0O0O.o0Ooo0oo.C5400OooO;
import oOOO0O0O.o0Ooo0oo.C5402OooO0O0;
import oOOO0O0O.o0Ooo0oo.C5403OooO0OO;
import oOOO0O0O.o0Ooo0oo.C5426OooOoOO;
import oOOO0O0O.o0Ooo0oo.C5428OooOoo0;
import oOOO0O0O.o0Ooo0oo.C5429OooOooO;
import oOOO0O0O.o0Ooo0oo.C5433Wja3o2vx62;

public final class R7N8DF4OVS extends AbstractMap implements ConcurrentMap {
    public static final C5403OooO0OO o000O00 = new C5403OooO0OO(0);
    public static final Logger o000O0O = Logger.getLogger(R7N8DF4OVS.class.getName());
    public static final C5402OooO0O0 o000Oo0 = new Object();
    public final C5433Wja3o2vx62 o000;
    public final int o0000OO;
    public final int o0000OO0;
    public final LocalCache$Segment[] o0000OOO;
    public final int o0000OOo;
    public final DxDJysLV5r o0000Oo;
    public final DxDJysLV5r o0000Oo0;
    public final LocalCache$Strength o0000OoO;
    public final long o0000o;
    public final LocalCache$Strength o0000o0;
    public final long o0000o0O;
    public final C5429OooOooO o0000o0o;
    public final long o0000oO0;
    public final AbstractQueue o0000oOO;
    public final C5428OooOoo0 o0000oOo;
    public final C5390OooOoo0 o0000oo0;
    public final LocalCache$EntryFactory o0000ooO;
    public final Wja3o2vx62 o000O000;
    public o000O0 o000O0o;
    public C5400OooO o000OoO;
    public C5400OooO o000Ooo;

    public R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7, Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        int i = hISPj7KHQ72.Wja3o2vx62;
        this.o0000OOo = Math.min(i == -1 ? 4 : i, 65536);
        LocalCache$Strength localCache$Strength = hISPj7KHQ72.R7N8DF4OVS;
        LocalCache$Strength localCache$Strength2 = LocalCache$Strength.STRONG;
        LocalCache$Strength localCache$Strength3 = (LocalCache$Strength) C3595DxDJysLV5r.OooOo(localCache$Strength, localCache$Strength2);
        this.o0000OoO = localCache$Strength3;
        this.o0000o0 = (LocalCache$Strength) C3595DxDJysLV5r.OooOo(hISPj7KHQ72.cWbN6pumKk, localCache$Strength2);
        this.o0000Oo0 = (DxDJysLV5r) C3595DxDJysLV5r.OooOo(hISPj7KHQ72.OooO00o, ((LocalCache$Strength) C3595DxDJysLV5r.OooOo(hISPj7KHQ72.R7N8DF4OVS, localCache$Strength2)).defaultEquivalence());
        this.o0000Oo = (DxDJysLV5r) C3595DxDJysLV5r.OooOo(hISPj7KHQ72.OooO0O0, ((LocalCache$Strength) C3595DxDJysLV5r.OooOo(hISPj7KHQ72.cWbN6pumKk, localCache$Strength2)).defaultEquivalence());
        long j = 0;
        long j2 = (hISPj7KHQ72.SJowARcXwM == 0 || hISPj7KHQ72.OyIbF7L6XB == 0) ? 0 : hISPj7KHQ72.BsUTWEAMAI == null ? hISPj7KHQ72.eyd3OXAZgV : hISPj7KHQ72.DxDJysLV5r;
        this.o0000o0O = j2;
        C5429OooOooO oooOooO = hISPj7KHQ72.BsUTWEAMAI;
        CacheBuilder$OneWeigher cacheBuilder$OneWeigher = CacheBuilder$OneWeigher.INSTANCE;
        C5429OooOooO oooOooO2 = (C5429OooOooO) C3595DxDJysLV5r.OooOo(oooOooO, cacheBuilder$OneWeigher);
        this.o0000o0o = oooOooO2;
        long j3 = hISPj7KHQ72.OyIbF7L6XB;
        this.o0000o = j3 == -1 ? 0 : j3;
        long j4 = hISPj7KHQ72.SJowARcXwM;
        this.o0000oO0 = j4 != -1 ? j4 : j;
        C5428OooOoo0 oooOoo0 = hISPj7KHQ72.OooO0OO;
        CacheBuilder$NullListener cacheBuilder$NullListener = CacheBuilder$NullListener.INSTANCE;
        C5428OooOoo0 oooOoo02 = (C5428OooOoo0) C3595DxDJysLV5r.OooOo(oooOoo0, cacheBuilder$NullListener);
        this.o0000oOo = oooOoo02;
        this.o0000oOO = oooOoo02 == cacheBuilder$NullListener ? o000O00 : new ConcurrentLinkedQueue();
        int i2 = 0;
        boolean z = R7N8DF4OVS() || BsUTWEAMAI();
        C5390OooOoo0 oooOoo03 = hISPj7KHQ72.OooO0Oo;
        if (oooOoo03 == null) {
            oooOoo03 = z ? C5390OooOoo0.Wja3o2vx62() : HISPj7KHQ7.OooO0oo;
        }
        this.o0000oo0 = oooOoo03;
        this.o0000ooO = LocalCache$EntryFactory.getFactory(localCache$Strength3, BsUTWEAMAI() || DxDJysLV5r() || BsUTWEAMAI(), R7N8DF4OVS() || R7N8DF4OVS());
        C5382OooOo oooOo = hISPj7KHQ72.OooO0o0;
        this.o000 = (C5433Wja3o2vx62) oooOo.get();
        this.o000O000 = wja3o2vx62;
        int min = Math.min(16, 1073741824);
        if (DxDJysLV5r() && oooOooO2 == cacheBuilder$OneWeigher) {
            min = (int) Math.min((long) min, j2);
        }
        int i3 = 1;
        int i4 = 0;
        while (i3 < this.o0000OOo && (!DxDJysLV5r() || ((long) i3) * 20 <= this.o0000o0O)) {
            i4++;
            i3 <<= 1;
        }
        this.o0000OO = 32 - i4;
        this.o0000OO0 = i3 - 1;
        this.o0000OOO = new LocalCache$Segment[i3];
        int i5 = min / i3;
        int i6 = 1;
        while (i6 < (i5 * i3 < min ? i5 + 1 : i5)) {
            i6 <<= 1;
        }
        if (DxDJysLV5r()) {
            long j5 = this.o0000o0O;
            long j6 = (long) i3;
            long j7 = (j5 / j6) + 1;
            long j8 = j5 % j6;
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr = this.o0000OOO;
                if (i2 < localCache$SegmentArr.length) {
                    if (((long) i2) == j8) {
                        j7--;
                    }
                    long j9 = j7;
                    localCache$SegmentArr[i2] = new LocalCache$Segment(this, i6, j9, (C5433Wja3o2vx62) oooOo.get());
                    i2++;
                    j7 = j9;
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                LocalCache$Segment[] localCache$SegmentArr2 = this.o0000OOO;
                if (i2 < localCache$SegmentArr2.length) {
                    localCache$SegmentArr2[i2] = new LocalCache$Segment(this, i6, -1, (C5433Wja3o2vx62) oooOo.get());
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    public static ArrayList HISPj7KHQ7(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        C6887OooO0oo.OooO00o(arrayList, collection.iterator());
        return arrayList;
    }

    public final boolean BsUTWEAMAI() {
        return this.o0000o > 0;
    }

    public final boolean DxDJysLV5r() {
        return this.o0000o0O >= 0;
    }

    public final LocalCache$Segment OooO00o(int i) {
        return this.o0000OOO[(i >>> this.o0000OO) & this.o0000OO0];
    }

    public final Map OyIbF7L6XB(Set set, Wja3o2vx62 wja3o2vx62) {
        C5433Wja3o2vx62 wja3o2vx622 = this.o000;
        wja3o2vx62.getClass();
        set.getClass();
        C5386OooOo0o oooOo0o = new C5386OooOo0o();
        oooOo0o.eyd3OXAZgV();
        boolean z = true;
        boolean z2 = false;
        try {
            Map<Object, Object> loadAll = wja3o2vx62.loadAll(set);
            if (loadAll != null) {
                oooOo0o.DxDJysLV5r();
                for (Map.Entry next : loadAll.entrySet()) {
                    Object key = next.getKey();
                    Object value = next.getValue();
                    if (key == null || value == null) {
                        z2 = true;
                    } else {
                        put(key, value);
                    }
                }
                if (!z2) {
                    wja3o2vx622.BsUTWEAMAI(oooOo0o.HISPj7KHQ7(TimeUnit.NANOSECONDS));
                    return loadAll;
                }
                wja3o2vx622.DxDJysLV5r(oooOo0o.HISPj7KHQ7(TimeUnit.NANOSECONDS));
                throw new CacheLoader$InvalidCacheLoadException(wja3o2vx62 + " returned null keys or values from loadAll");
            }
            wja3o2vx622.DxDJysLV5r(oooOo0o.HISPj7KHQ7(TimeUnit.NANOSECONDS));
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
        }
        if (!z) {
            wja3o2vx622.DxDJysLV5r(oooOo0o.HISPj7KHQ7(TimeUnit.NANOSECONDS));
        }
        throw th;
    }

    public final boolean R7N8DF4OVS() {
        return this.o0000oO0 > 0;
    }

    public final boolean SJowARcXwM(C5426OooOoOO oooOoOO, long j) {
        oooOoOO.getClass();
        if (!BsUTWEAMAI() || j - oooOoOO.getAccessTime() < this.o0000o) {
            return R7N8DF4OVS() && j - oooOoOO.getWriteTime() >= this.o0000oO0;
        }
        return true;
    }

    public final int cWbN6pumKk(Object obj) {
        int hash = this.o0000Oo0.hash(obj);
        int i = hash + ((hash << 15) ^ -12931);
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = (i4 << 2) + (i4 << 14) + i4;
        return (i5 >>> 16) ^ i5;
    }

    public final void clear() {
        for (LocalCache$Segment clear : this.o0000OOO) {
            clear.clear();
        }
    }

    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).containsKey(obj, cWbN6pumKk);
    }

    public final boolean containsValue(Object obj) {
        Object obj2 = obj;
        boolean z = false;
        if (obj2 == null) {
            return false;
        }
        long HISPj7KHQ7 = this.o0000oo0.HISPj7KHQ7();
        LocalCache$Segment[] localCache$SegmentArr = this.o0000OOO;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = localCache$SegmentArr.length;
            long j2 = 0;
            int i2 = z;
            while (i2 < length) {
                LocalCache$Segment localCache$Segment = localCache$SegmentArr[i2];
                int i3 = localCache$Segment.count;
                AtomicReferenceArray<C5426OooOoOO> atomicReferenceArray = localCache$Segment.table;
                for (int i4 = z; i4 < atomicReferenceArray.length(); i4++) {
                    C5426OooOoOO oooOoOO = atomicReferenceArray.get(i4);
                    while (oooOoOO != null) {
                        LocalCache$Segment[] localCache$SegmentArr2 = localCache$SegmentArr;
                        Object liveValue = localCache$Segment.getLiveValue(oooOoOO, HISPj7KHQ7);
                        long j3 = HISPj7KHQ7;
                        if (liveValue != null && this.o0000Oo.equivalent(obj2, liveValue)) {
                            return true;
                        }
                        oooOoOO = oooOoOO.getNext();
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
        C5400OooO oooO = this.o000Ooo;
        if (oooO != null) {
            return oooO;
        }
        C5400OooO oooO2 = new C5400OooO(this, 0);
        this.o000Ooo = oooO2;
        return oooO2;
    }

    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).get(obj, cWbN6pumKk);
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    public final boolean isEmpty() {
        LocalCache$Segment[] localCache$SegmentArr = this.o0000OOO;
        long j = 0;
        for (LocalCache$Segment localCache$Segment : localCache$SegmentArr) {
            if (localCache$Segment.count != 0) {
                return false;
            }
            j += (long) localCache$Segment.modCount;
        }
        if (j == 0) {
            return true;
        }
        for (LocalCache$Segment localCache$Segment2 : localCache$SegmentArr) {
            if (localCache$Segment2.count != 0) {
                return false;
            }
            j -= (long) localCache$Segment2.modCount;
        }
        return j == 0;
    }

    public final Set keySet() {
        C5400OooO oooO = this.o000OoO;
        if (oooO != null) {
            return oooO;
        }
        C5400OooO oooO2 = new C5400OooO(this, 1);
        this.o000OoO = oooO2;
        return oooO2;
    }

    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).put(obj, cWbN6pumKk, obj2, false);
    }

    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).put(obj, cWbN6pumKk, obj2, true);
    }

    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).remove(obj, cWbN6pumKk);
    }

    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).replace(obj, cWbN6pumKk, obj2);
    }

    public final int size() {
        long j = 0;
        for (LocalCache$Segment localCache$Segment : this.o0000OOO) {
            j += (long) Math.max(0, localCache$Segment.count);
        }
        return HISPj7KHQ7.DxDJysLV5r(j);
    }

    public final Collection values() {
        o000O0 o000o0 = this.o000O0o;
        if (o000o0 != null) {
            return o000o0;
        }
        o000O0 o000o02 = new o000O0(this);
        this.o000O0o = o000o02;
        return o000o02;
    }

    public final boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).remove(obj, cWbN6pumKk, obj2);
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int cWbN6pumKk = cWbN6pumKk(obj);
        return OooO00o(cWbN6pumKk).replace(obj, cWbN6pumKk, obj2, obj3);
    }
}
