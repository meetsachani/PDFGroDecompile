package com.google.common.cache;

import com.google.common.base.DxDJysLV5r;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooo0oO.C5390OooOoo0;
import oOOO0O0O.o0Ooo0oo.C5428OooOoo0;
import oOOO0O0O.o0Ooo0oo.C5429OooOooO;
import oOOO0O0O.o0Ooo0oo.C5430OyIbF7L6XB;
import oOOO0O0O.o0Ooo0oo.C5435eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

class LocalCache$ManualSerializationProxy<K, V> extends C5430OyIbF7L6XB implements Serializable {
    private static final long serialVersionUID = 1;
    final int concurrencyLevel;
    transient C5435eyd3OXAZgV delegate;
    final long expireAfterAccessNanos;
    final long expireAfterWriteNanos;
    final DxDJysLV5r keyEquivalence;
    final LocalCache$Strength keyStrength;
    final Wja3o2vx62 loader;
    final long maxWeight;
    final C5428OooOoo0 removalListener;
    final C5390OooOoo0 ticker;
    final DxDJysLV5r valueEquivalence;
    final LocalCache$Strength valueStrength;
    final C5429OooOooO weigher;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public LocalCache$ManualSerializationProxy(com.google.common.cache.R7N8DF4OVS r17) {
        /*
            r16 = this;
            r0 = r17
            com.google.common.cache.LocalCache$Strength r1 = r0.o0000OoO
            oOOO0O0O.o0Ooo0oO.OooOoo0 r14 = r0.o0000oo0
            com.google.common.cache.Wja3o2vx62 r15 = r0.o000O000
            com.google.common.cache.LocalCache$Strength r2 = r0.o0000o0
            com.google.common.base.DxDJysLV5r r3 = r0.o0000Oo0
            com.google.common.base.DxDJysLV5r r4 = r0.o0000Oo
            long r5 = r0.o0000oO0
            long r7 = r0.o0000o
            long r9 = r0.o0000o0O
            oOOO0O0O.o0Ooo0oo.OooOooO r11 = r0.o0000o0o
            int r12 = r0.o0000OOo
            oOOO0O0O.o0Ooo0oo.OooOoo0 r13 = r0.o0000oOo
            r0 = r16
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.LocalCache$ManualSerializationProxy.<init>(com.google.common.cache.R7N8DF4OVS):void");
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

    /* JADX WARNING: type inference failed for: r1v0, types: [com.google.common.cache.HISPj7KHQ7, java.lang.Object] */
    public HISPj7KHQ7 recreateCacheBuilder() {
        ? obj = new Object();
        obj.HISPj7KHQ7 = true;
        obj.Wja3o2vx62 = -1;
        obj.eyd3OXAZgV = -1;
        obj.DxDJysLV5r = -1;
        obj.SJowARcXwM = -1;
        obj.OyIbF7L6XB = -1;
        obj.OooO0o0 = HISPj7KHQ7.OooO0o;
        LocalCache$Strength localCache$Strength = this.keyStrength;
        LocalCache$Strength localCache$Strength2 = obj.R7N8DF4OVS;
        C5505OooOOO0.OoooOOo(localCache$Strength2, "Key strength was already set to %s", localCache$Strength2 == null);
        localCache$Strength.getClass();
        obj.R7N8DF4OVS = localCache$Strength;
        LocalCache$Strength localCache$Strength3 = this.valueStrength;
        LocalCache$Strength localCache$Strength4 = obj.cWbN6pumKk;
        C5505OooOOO0.OoooOOo(localCache$Strength4, "Value strength was already set to %s", localCache$Strength4 == null);
        localCache$Strength3.getClass();
        obj.cWbN6pumKk = localCache$Strength3;
        DxDJysLV5r dxDJysLV5r = this.keyEquivalence;
        DxDJysLV5r dxDJysLV5r2 = obj.OooO00o;
        C5505OooOOO0.OoooOOo(dxDJysLV5r2, "key equivalence was already set to %s", dxDJysLV5r2 == null);
        dxDJysLV5r.getClass();
        obj.OooO00o = dxDJysLV5r;
        DxDJysLV5r dxDJysLV5r3 = this.valueEquivalence;
        DxDJysLV5r dxDJysLV5r4 = obj.OooO0O0;
        C5505OooOOO0.OoooOOo(dxDJysLV5r4, "value equivalence was already set to %s", dxDJysLV5r4 == null);
        dxDJysLV5r3.getClass();
        obj.OooO0O0 = dxDJysLV5r3;
        int i = this.concurrencyLevel;
        int i2 = obj.Wja3o2vx62;
        C5505OooOOO0.OoooOOO(i2, "concurrency level was already set to %s", i2 == -1);
        C5505OooOOO0.Oooo0o(i > 0);
        obj.Wja3o2vx62 = i;
        C5428OooOoo0 oooOoo0 = this.removalListener;
        C5505OooOOO0.OoooOo0(obj.OooO0OO == null);
        oooOoo0.getClass();
        obj.OooO0OO = oooOoo0;
        obj.HISPj7KHQ7 = false;
        long j = this.expireAfterWriteNanos;
        int i3 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i3 > 0) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long j2 = obj.SJowARcXwM;
            C5505OooOOO0.OoooOoo(j2 == -1, "expireAfterWrite was already set to %s ns", j2);
            C5505OooOOO0.Oooo(i3 >= 0, "duration cannot be negative: %s %s", j, timeUnit);
            obj.SJowARcXwM = timeUnit.toNanos(j);
        }
        long j3 = this.expireAfterAccessNanos;
        int i4 = (j3 > 0 ? 1 : (j3 == 0 ? 0 : -1));
        if (i4 > 0) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            long j4 = obj.OyIbF7L6XB;
            C5505OooOOO0.OoooOoo(j4 == -1, "expireAfterAccess was already set to %s ns", j4);
            C5505OooOOO0.Oooo(i4 >= 0, "duration cannot be negative: %s %s", j3, timeUnit2);
            obj.OyIbF7L6XB = timeUnit2.toNanos(j3);
        }
        C5429OooOooO oooOooO = this.weigher;
        if (oooOooO != CacheBuilder$OneWeigher.INSTANCE) {
            C5505OooOOO0.OoooOo0(obj.BsUTWEAMAI == null);
            if (obj.HISPj7KHQ7) {
                long j5 = obj.eyd3OXAZgV;
                C5505OooOOO0.OoooOoo(j5 == -1, "weigher can not be combined with maximum size (%s provided)", j5);
            }
            oooOooO.getClass();
            obj.BsUTWEAMAI = oooOooO;
            long j6 = this.maxWeight;
            if (j6 != -1) {
                long j7 = obj.DxDJysLV5r;
                C5505OooOOO0.OoooOoo(j7 == -1, "maximum weight was already set to %s", j7);
                long j8 = obj.eyd3OXAZgV;
                C5505OooOOO0.OoooOoo(j8 == -1, "maximum size was already set to %s", j8);
                C5505OooOOO0.Oooo0oO(j6 >= 0, "maximum weight must not be negative");
                obj.DxDJysLV5r = j6;
            }
        } else {
            long j9 = this.maxWeight;
            if (j9 != -1) {
                long j10 = obj.eyd3OXAZgV;
                C5505OooOOO0.OoooOoo(j10 == -1, "maximum size was already set to %s", j10);
                long j11 = obj.DxDJysLV5r;
                C5505OooOOO0.OoooOoo(j11 == -1, "maximum weight was already set to %s", j11);
                C5505OooOOO0.OoooOoO(obj.BsUTWEAMAI == null, "maximum size can not be combined with weigher");
                C5505OooOOO0.Oooo0oO(j9 >= 0, "maximum size must not be negative");
                obj.eyd3OXAZgV = j9;
            }
        }
        C5390OooOoo0 oooOoo02 = this.ticker;
        if (oooOoo02 != null) {
            C5505OooOOO0.OoooOo0(obj.OooO0Oo == null);
            obj.OooO0Oo = oooOoo02;
        }
        return obj;
    }

    private LocalCache$ManualSerializationProxy(LocalCache$Strength localCache$Strength, LocalCache$Strength localCache$Strength2, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, long j, long j2, long j3, C5429OooOooO oooOooO, int i, C5428OooOoo0 oooOoo0, C5390OooOoo0 oooOoo02, Wja3o2vx62 wja3o2vx62) {
        this.keyStrength = localCache$Strength;
        this.valueStrength = localCache$Strength2;
        this.keyEquivalence = dxDJysLV5r;
        this.valueEquivalence = dxDJysLV5r2;
        this.expireAfterWriteNanos = j;
        this.expireAfterAccessNanos = j2;
        this.maxWeight = j3;
        this.weigher = oooOooO;
        this.concurrencyLevel = i;
        this.removalListener = oooOoo0;
        this.ticker = (oooOoo02 == C5390OooOoo0.Wja3o2vx62() || oooOoo02 == HISPj7KHQ7.OooO0oo) ? null : oooOoo02;
        this.loader = wja3o2vx62;
    }

    public C5435eyd3OXAZgV delegate() {
        return this.delegate;
    }
}
