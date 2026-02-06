package com.google.common.collect;

import com.google.common.base.DxDJysLV5r;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: com.google.common.collect.OoooOoo  reason: case insensitive filesystem */
public final class C4925OoooOoo {
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    public MapMakerInternalMap.Strength BsUTWEAMAI;
    public MapMakerInternalMap.Strength DxDJysLV5r;
    public boolean HISPj7KHQ7;
    public DxDJysLV5r R7N8DF4OVS;
    public int Wja3o2vx62 = -1;
    public int eyd3OXAZgV = -1;

    public final void BsUTWEAMAI() {
        DxDJysLV5r(MapMakerInternalMap.Strength.WEAK);
    }

    public final void DxDJysLV5r(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.DxDJysLV5r;
        C5505OooOOO0.OoooOOo(strength2, "Key strength was already set to %s", strength2 == null);
        strength.getClass();
        this.DxDJysLV5r = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.HISPj7KHQ7 = true;
        }
    }

    public final MapMakerInternalMap.Strength HISPj7KHQ7() {
        return (MapMakerInternalMap.Strength) C3595DxDJysLV5r.OooOo(this.DxDJysLV5r, MapMakerInternalMap.Strength.STRONG);
    }

    public final MapMakerInternalMap.Strength Wja3o2vx62() {
        return (MapMakerInternalMap.Strength) C3595DxDJysLV5r.OooOo(this.BsUTWEAMAI, MapMakerInternalMap.Strength.STRONG);
    }

    public final ConcurrentMap eyd3OXAZgV() {
        if (this.HISPj7KHQ7) {
            return MapMakerInternalMap.create(this);
        }
        int i = this.Wja3o2vx62;
        if (i == -1) {
            i = 16;
        }
        int i2 = this.eyd3OXAZgV;
        if (i2 == -1) {
            i2 = 4;
        }
        return new ConcurrentHashMap(i, 0.75f, i2);
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        int i = this.Wja3o2vx62;
        if (i != -1) {
            o000oOoO.HISPj7KHQ7(i, "initialCapacity");
        }
        int i2 = this.eyd3OXAZgV;
        if (i2 != -1) {
            o000oOoO.HISPj7KHQ7(i2, "concurrencyLevel");
        }
        MapMakerInternalMap.Strength strength = this.DxDJysLV5r;
        if (strength != null) {
            o000oOoO.eyd3OXAZgV(C5362HISPj7KHQ7.eyd3OXAZgV(strength.toString()), "keyStrength");
        }
        MapMakerInternalMap.Strength strength2 = this.BsUTWEAMAI;
        if (strength2 != null) {
            o000oOoO.eyd3OXAZgV(C5362HISPj7KHQ7.eyd3OXAZgV(strength2.toString()), "valueStrength");
        }
        if (this.R7N8DF4OVS != null) {
            o000oOoO.R7N8DF4OVS().Wja3o2vx62 = "keyEquivalence";
        }
        return o000oOoO.toString();
    }
}
