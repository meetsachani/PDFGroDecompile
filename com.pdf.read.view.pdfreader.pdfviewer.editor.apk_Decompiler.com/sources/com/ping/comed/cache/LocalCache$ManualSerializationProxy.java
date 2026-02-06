package com.ping.comed.cache;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.base.DxDJysLV5r;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO00OOO.C7294OooOOo0;
import oOOO0O0O.oO00OOOo.C7307OooOoO;
import oOOO0O0O.oO00OOOo.C7313OooOooo;
import oOOO0O0O.oO00OOOo.SJowARcXwM;
import oOOO0O0O.oO00OOOo.eyd3OXAZgV;

class LocalCache$ManualSerializationProxy<K, V> extends SJowARcXwM implements Serializable {
    private static final long serialVersionUID = 1;
    final int concurrencyLevel;
    transient eyd3OXAZgV delegate;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final DxDJysLV5r keyEquivalence;
    final LocalCache$Strength keyStrength;
    final Wja3o2vx62 loader;
    final long maxWeight;
    final C7307OooOoO removalListener;
    final C7294OooOOo0 ticker;
    final DxDJysLV5r valueEquivalence;
    final LocalCache$Strength valueStrength;
    final C7313OooOooo weigher;

    private LocalCache$ManualSerializationProxy(LocalCache$Strength localCache$Strength, LocalCache$Strength localCache$Strength2, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, long j, long j2, long j3, C7313OooOooo oooOooo, int i, C7307OooOoO oooOoO, C7294OooOOo0 oooOOo0, Wja3o2vx62 wja3o2vx62) {
        this.keyStrength = localCache$Strength;
        this.valueStrength = localCache$Strength2;
        this.keyEquivalence = dxDJysLV5r;
        this.valueEquivalence = dxDJysLV5r2;
        this.expireAfterWriteNanos = j;
        this.expireAfterAccessNanos = j2;
        this.maxWeight = j3;
        this.weigher = oooOooo;
        this.concurrencyLevel = i;
        this.removalListener = oooOoO;
        this.ticker = (oooOOo0 == C7294OooOOo0.Wja3o2vx62() || oooOOo0 == HISPj7KHQ7.OooO0oo) ? null : oooOOo0;
        this.loader = wja3o2vx62;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        HISPj7KHQ7 recreateCacheBuilder = recreateCacheBuilder();
        recreateCacheBuilder.HISPj7KHQ7();
        this.delegate = new LocalCache$LocalManualCache(recreateCacheBuilder);
    }

    private Object readResolve() {
        return this.delegate;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [com.ping.comed.cache.HISPj7KHQ7, java.lang.Object] */
    public HISPj7KHQ7 recreateCacheBuilder() {
        ? obj = new Object();
        boolean z = true;
        obj.OooO00o = true;
        obj.HISPj7KHQ7 = -1;
        obj.R7N8DF4OVS = -1;
        obj.cWbN6pumKk = -1;
        obj.eyd3OXAZgV = -1;
        obj.Wja3o2vx62 = -1;
        obj.OyIbF7L6XB = HISPj7KHQ7.OooO0oO;
        LocalCache$Strength localCache$Strength = this.keyStrength;
        LocalCache$Strength localCache$Strength2 = obj.BsUTWEAMAI;
        C6887OooO0oo.OooOOoo(localCache$Strength2 == null, "Key strength was already set to %s", localCache$Strength2);
        localCache$Strength.getClass();
        obj.BsUTWEAMAI = localCache$Strength;
        LocalCache$Strength localCache$Strength3 = this.valueStrength;
        LocalCache$Strength localCache$Strength4 = obj.OooO0Oo;
        C6887OooO0oo.OooOOoo(localCache$Strength4 == null, "Value strength was already set to %s", localCache$Strength4);
        localCache$Strength3.getClass();
        obj.OooO0Oo = localCache$Strength3;
        DxDJysLV5r dxDJysLV5r = this.keyEquivalence;
        DxDJysLV5r dxDJysLV5r2 = obj.DxDJysLV5r;
        C6887OooO0oo.OooOOoo(dxDJysLV5r2 == null, "key equivalence was already set to %s", dxDJysLV5r2);
        dxDJysLV5r.getClass();
        obj.DxDJysLV5r = dxDJysLV5r;
        DxDJysLV5r dxDJysLV5r3 = this.valueEquivalence;
        DxDJysLV5r dxDJysLV5r4 = obj.OooO0OO;
        C6887OooO0oo.OooOOoo(dxDJysLV5r4 == null, "value equivalence was already set to %s", dxDJysLV5r4);
        dxDJysLV5r3.getClass();
        obj.OooO0OO = dxDJysLV5r3;
        int i = this.concurrencyLevel;
        int i2 = obj.HISPj7KHQ7;
        C6887OooO0oo.OooOOoo(i2 == -1, "concurrency level was already set to %s", Integer.valueOf(i2));
        C6887OooO0oo.OooO(i > 0);
        obj.HISPj7KHQ7 = i;
        C7307OooOoO oooOoO = this.removalListener;
        C6887OooO0oo.OooOOo0(obj.SJowARcXwM == null);
        oooOoO.getClass();
        obj.SJowARcXwM = oooOoO;
        obj.OooO00o = false;
        long j = this.expireAfterWriteNanos;
        int i3 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i3 > 0) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long j2 = obj.eyd3OXAZgV;
            C6887OooO0oo.OooOOoo(j2 == -1, "expireAfterWrite was already set to %s ns", Long.valueOf(j2));
            C6887OooO0oo.OooOO0O(i3 >= 0, "duration cannot be negative: %s %s", Long.valueOf(j), timeUnit);
            obj.eyd3OXAZgV = timeUnit.toNanos(j);
        }
        long j3 = this.expireAfterAccessNanos;
        int i4 = (j3 > 0 ? 1 : (j3 == 0 ? 0 : -1));
        if (i4 > 0) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            long j4 = obj.Wja3o2vx62;
            C6887OooO0oo.OooOOoo(j4 == -1, "expireAfterAccess was already set to %s ns", Long.valueOf(j4));
            C6887OooO0oo.OooOO0O(i4 >= 0, "duration cannot be negative: %s %s", Long.valueOf(j3), timeUnit2);
            obj.Wja3o2vx62 = timeUnit2.toNanos(j3);
        }
        C7313OooOooo oooOooo = this.weigher;
        if (oooOooo != CacheBuilder$OneWeigher.INSTANCE) {
            C6887OooO0oo.OooOOo0(obj.OooO0o0 == null);
            if (obj.OooO00o) {
                long j5 = obj.R7N8DF4OVS;
                C6887OooO0oo.OooOOoo(j5 == -1, "weigher can not be combined with maximum size", Long.valueOf(j5));
            }
            oooOooo.getClass();
            obj.OooO0o0 = oooOooo;
            long j6 = this.maxWeight;
            if (j6 != -1) {
                long j7 = obj.cWbN6pumKk;
                C6887OooO0oo.OooOOoo(j7 == -1, "maximum weight was already set to %s", Long.valueOf(j7));
                long j8 = obj.R7N8DF4OVS;
                C6887OooO0oo.OooOOoo(j8 == -1, "maximum size was already set to %s", Long.valueOf(j8));
                obj.cWbN6pumKk = j6;
                C6887OooO0oo.OooOO0(j6 >= 0, "maximum weight must not be negative");
            }
        } else {
            long j9 = this.maxWeight;
            if (j9 != -1) {
                long j10 = obj.R7N8DF4OVS;
                C6887OooO0oo.OooOOoo(j10 == -1, "maximum size was already set to %s", Long.valueOf(j10));
                long j11 = obj.cWbN6pumKk;
                C6887OooO0oo.OooOOoo(j11 == -1, "maximum weight was already set to %s", Long.valueOf(j11));
                C6887OooO0oo.OooOOo(obj.OooO0o0 == null, "maximum size can not be combined with weigher");
                C6887OooO0oo.OooOO0(j9 >= 0, "maximum size must not be negative");
                obj.R7N8DF4OVS = j9;
            }
        }
        C7294OooOOo0 oooOOo0 = this.ticker;
        if (oooOOo0 != null) {
            if (obj.OooO0O0 != null) {
                z = false;
            }
            C6887OooO0oo.OooOOo0(z);
            obj.OooO0O0 = oooOOo0;
        }
        return obj;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public LocalCache$ManualSerializationProxy(com.ping.comed.cache.R7N8DF4OVS r17) {
        /*
            r16 = this;
            r0 = r17
            com.ping.comed.cache.LocalCache$Strength r1 = r0.o0000o0o
            oOOO0O0O.oO00OOO.OooOOo0 r14 = r0.o000
            com.ping.comed.cache.Wja3o2vx62 r15 = r0.o0000OO
            com.ping.comed.cache.LocalCache$Strength r2 = r0.o000OoO
            com.ping.comed.base.DxDJysLV5r r3 = r0.o0000o0
            com.ping.comed.base.DxDJysLV5r r4 = r0.o000O000
            long r5 = r0.o0000Oo
            long r7 = r0.o0000Oo0
            long r9 = r0.o0000o
            oOOO0O0O.oO00OOOo.OooOooo r11 = r0.o000Ooo
            int r12 = r0.o0000OO0
            oOOO0O0O.oO00OOOo.OooOoO r13 = r0.o0000oO0
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ping.comed.cache.LocalCache$ManualSerializationProxy.<init>(com.ping.comed.cache.R7N8DF4OVS):void");
    }

    public eyd3OXAZgV delegate() {
        return this.delegate;
    }
}
