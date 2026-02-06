package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.ping.comed.base.DxDJysLV5r;
import com.ping.comed.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OOO.OooO;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: com.ping.comed.collect.Oooo0oO  reason: case insensitive filesystem */
public final class C6989Oooo0oO extends C0501eyd3OXAZgV {
    private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
    private static final int DEFAULT_EXPIRATION_NANOS = 0;
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    public int o0000OOO = -1;
    public long o0000OOo = -1;
    public int o0000Oo = -1;
    public long o0000Oo0 = -1;
    public DxDJysLV5r o0000OoO;
    public boolean o0000o;
    public MapMakerInternalMap.Strength o0000o0;
    public int o0000o0O = -1;
    public MapMaker$RemovalCause o0000o0o;
    public MapMakerInternalMap.Strength o0000oO0;

    public C6989Oooo0oO() {
        super(10, false);
    }

    public final void OooOOoo(long j, TimeUnit timeUnit) {
        long j2 = this.o0000Oo0;
        boolean z = false;
        C6887OooO0oo.OooOOoo(j2 == -1, "expireAfterWrite was already set to %s ns", Long.valueOf(j2));
        long j3 = this.o0000OOo;
        C6887OooO0oo.OooOOoo(j3 == -1, "expireAfterAccess was already set to %s ns", Long.valueOf(j3));
        if (j >= 0) {
            z = true;
        }
        C6887OooO0oo.OooOO0O(z, "duration cannot be negative: %s %s", Long.valueOf(j), timeUnit);
    }

    public final void OooOo0(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.o0000o0;
        boolean z = false;
        C6887OooO0oo.OooOOoo(strength2 == null, "Key strength was already set to %s", strength2);
        strength.getClass();
        this.o0000o0 = strength;
        if (strength != MapMakerInternalMap.Strength.SOFT) {
            z = true;
        }
        C6887OooO0oo.OooOO0(z, "Soft keys are not supported");
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.o0000o = true;
        }
    }

    public final ConcurrentMap OooOo00() {
        if (this.o0000o) {
            return this.o0000o0o == null ? new MapMakerInternalMap(this) : new MapMaker$NullConcurrentMap(this);
        }
        int i = this.o0000Oo;
        if (i == -1) {
            i = 16;
        }
        int i2 = this.o0000OOO;
        if (i2 == -1) {
            i2 = 4;
        }
        return new ConcurrentHashMap(i, 0.75f, i2);
    }

    public final String toString() {
        OooO OoooO00 = C9591OooOO0o.OoooO00(this);
        int i = this.o0000Oo;
        if (i != -1) {
            OoooO00.Wja3o2vx62("initialCapacity", String.valueOf(i));
        }
        int i2 = this.o0000OOO;
        if (i2 != -1) {
            OoooO00.Wja3o2vx62("concurrencyLevel", String.valueOf(i2));
        }
        int i3 = this.o0000o0O;
        if (i3 != -1) {
            OoooO00.Wja3o2vx62("maximumSize", String.valueOf(i3));
        }
        if (this.o0000Oo0 != -1) {
            OoooO00.Wja3o2vx62("expireAfterWrite", C2371HISPj7KHQ7.OooO0o(new StringBuilder(), this.o0000Oo0, "ns"));
        }
        if (this.o0000OOo != -1) {
            OoooO00.Wja3o2vx62("expireAfterAccess", C2371HISPj7KHQ7.OooO0o(new StringBuilder(), this.o0000OOo, "ns"));
        }
        MapMakerInternalMap.Strength strength = this.o0000o0;
        if (strength != null) {
            OoooO00.Wja3o2vx62("keyStrength", Wja3o2vx62.OoooOO0(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.o0000oO0;
        if (strength2 != null) {
            OoooO00.Wja3o2vx62("valueStrength", Wja3o2vx62.OoooOO0(strength2.toString()));
        }
        if (this.o0000OoO != null) {
            OoooO00.eyd3OXAZgV("keyEquivalence");
        }
        if (((C6987Oooo0o) this.o0000OO) != null) {
            OoooO00.eyd3OXAZgV("removalListener");
        }
        return OoooO00.toString();
    }
}
